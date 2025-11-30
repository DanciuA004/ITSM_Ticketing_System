import { render,screen } from "@testing-library/react";
import { beforeEach, describe, expect, it, vi } from "vitest";
import TicketList from '../../pages/TicketList';
 
{/* Mock NavButton as normal button to retrieve from screen */}
vi.mock('../../components/NavButton', () => ({
    default: (props: any) => <button data-to={props.to}>{props.label}</button>,
}));

beforeEach(() => {
    localStorage.clear();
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
});