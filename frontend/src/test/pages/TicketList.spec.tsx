import { render,screen } from "@testing-library/react";
import { beforeEach, describe, expect, it, vi } from "vitest";
import TicketList, { getList, getTickets } from '../../pages/TicketList';
import userEvent from "@testing-library/user-event";
 
/* Mock NavButton as normal button to retrieve from screen */
vi.mock('../../components/NavButton', () => ({
    default: (props: any) => <button data-to={props.to}>{props.label}</button>,
}));

beforeEach(() => {
    localStorage.clear();
    vi.restoreAllMocks();
});

describe('TicketList', () => {
    it('Ensures a heading, hub return button, list view and search bar are in the page', () => {
        render(<TicketList />);
        expect(screen.getByRole('heading', { name: /Ticket List/i })).toBeInTheDocument();
        expect(screen.getByRole('button', { name: /Go to the main hub/i })).toBeInTheDocument();
        expect(screen.getByLabelText(/Search/i)).toBeInTheDocument();
        expect(screen.getByTestId("List")).toBeInTheDocument();
    });

    it('Test ability to get to main hub from ticket list page', () => {
        render(<TicketList />);
        const hubButton = screen.getByRole('button', { name: /Go to the main hub/i });
        expect(hubButton).toHaveAttribute('data-to', '/hub');
    });

    it('Test displaying list of tickets from database', async () => {
        const listResponse = [
            {
            id: 1,
            title: 'Title 4',
            associated_end_user: 'User3',
            ticket_type: 'INCIDENT',
            category: 'Fault',
            priority: 'P1',
            email: 'user@gmail.com'
            }
        ]
        
        /* Use vitest to return the mocked response when fetch is called */
        vi.spyOn(global, 'fetch' as any).mockResolvedValueOnce(
            new Response(JSON.stringify(listResponse))
        );

        render(<TicketList />);

        /* Waits until call to backend is made and ticket information is displayed */
        await screen.findByText('Title 4');

        /* Check all data is displayed and the fetch response is same as mocked value */
        expect(screen.findAllByText('Title 4')).toBeInTheDocument;
        expect(getTickets()).toStrictEqual(listResponse);
        expect(fetch).toBeCalledTimes(1);
        
    });

    it('Test Search bar function', async () => {
        //filter list by changing based on input of search bar 
        const user = userEvent.setup();

        const listResponse = [
            {
            id: 1,
            title: 'Title 4',
            associated_end_user: 'User3',
            ticket_type: 'INCIDENT',
            category: 'Fault',
            priority: 'P1',
            email: 'user@gmail.com'
            },
            
            {
            id: 2,
            title: 'Title 10',
            associated_end_user: 'User3',
            ticket_type: 'INCIDENT',
            category: 'Fault',
            priority: 'P1',
            email: 'user@gmail.com'
            }
        ]
        
        /* Use vitest to return the mocked response when fetch is called */
        vi.spyOn(global, 'fetch' as any).mockResolvedValueOnce(
            new Response(JSON.stringify(listResponse))
        );

        render(<TicketList />);
        await screen.findByText('Title 4');
        await user.type(screen.getByLabelText(/Search/i), 'Title 4');

        const list = screen.findByTestId(/List/i);

        expect((await list).innerHTML == "Title 4");
    });

    
});