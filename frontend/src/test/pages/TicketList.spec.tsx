import { render,screen } from "@testing-library/react";
import { beforeEach, describe, expect, it, vi } from "vitest";
import TicketList from '../../pages/TicketList';
import { getList } from '../../pages/TicketList';
 
/* Mock NavButton as normal button to retrieve from screen */
vi.mock('../../components/NavButton', () => ({
    default: (props: any) => <button data-to={props.to}>{props.label}</button>,
}));

vi.mock('../../pages/TicketList', () => ({
    getList: vi.fn(() =>
            Promise.resolve({
            json: () => Promise.resolve(                
                {
                id: 1,
                title: 'Title 4',
                associated_end_user: 'User3',
                ticket_type: 'INCIDENT',
                category: 'Fault',
                priority: 'P1',
                email: 'user@gmail.com'
                },),
            }),
        )
}))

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
        expect(screen.getByTestId("List view")).toBeInTheDocument();
    });

    it('Test ability to get to main hub from ticket list page', () => {
        render(<TicketList />);
        const hubButton = screen.getByRole('button', { name: /Go to the main hub/i });
        expect(hubButton).toHaveAttribute('data-to', '/hub');
    });

    it('Test displaying list of tickets from database', async () => {

        { /* Part of test code from: https://stevekinney.com/courses/testing/mocking-fetch-and-network-requests */}
        render(<TicketList />);

        {/* Waits until call to backend is made and ticket information is displayed*/}
        await screen.findByText('Title 1');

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
        ]

        const result = await getList();
        expect(result).toEqual(listResponse);
        expect(getList).toHaveBeenCalledTimes(1);


    });
});