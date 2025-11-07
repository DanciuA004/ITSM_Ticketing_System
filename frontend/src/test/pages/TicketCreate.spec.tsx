import { render, screen } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import TicketCreate from '../../pages/TicketCreate';
import { vi } from 'vitest';

// prevent router  methods being considered for these tests
vi.mock('../../components/NavButton', () => ({
    default: (props: any) => <button data-to={props.to}>{props.label}</button>,
}));

beforeEach(() => {
    localStorage.clear();
    vi.restoreAllMocks();
});

describe('TicketCreate', () => {
    it('renders base fields', () => {
        // Checks to see if ticket relevant fields load
        render(<TicketCreate />);
        expect(screen.getByLabelText(/title/i)).toBeInTheDocument();
        expect(screen.getByLabelText(/description/i)).toBeInTheDocument();
        expect(screen.getByLabelText(/type/i)).toBeInTheDocument();
        expect(screen.getByLabelText(/priority/i)).toBeInTheDocument();
        expect(screen.getByLabelText(/category/i)).toBeInTheDocument();
        expect(screen.getByLabelText(/contact email/i)).toBeInTheDocument();
        expect(screen.getByRole('button', { name: /create ticket/i })).toBeInTheDocument();
    });

    it('validates the required fields and forces correct email format', async () => {
        const user = userEvent.setup();
        render(<TicketCreate />);

        // simulates the user clicking create ticket
        await user.click(screen.getByRole('button', { name: /create ticket/i }));

        // displays error messages for fields
        expect(screen.getByText(/title is required/i)).toBeInTheDocument();
        expect(screen.getByText(/description is required/i)).toBeInTheDocument();
        expect(screen.getByText(/contact email is required/i)).toBeInTheDocument();

        // simulates entering incorrect email type and getting an error message
        await user.type(screen.getByLabelText(/contact email/i), 'not-an-email');
        await user.click(screen.getByRole('button', { name: /create ticket/i }));
        expect(screen.getByText(/enter a valid email/i)).toBeInTheDocument();
    });
});