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

    it('posts to /api/tickets and calls onCreate with server payload', async () => {
        // start session with userEvent
        const user = userEvent.setup();

        /* vi (via Vitest) is a global mock utility object.
            fn makes a mock function. Does nothing by default but records when/how it's called */
        const onCreate = vi.fn();
        /* mocks network response; thinks server replied { id of 42 } with 201.
            Watches real fetch function but allows intercepting/control. */
        vi.spyOn(global, 'fetch' as any).mockResolvedValueOnce(
            new Response(JSON.stringify({ id: 42 }), { status: 201 })
        );

        // simulates entering information and creating a ticket
        render(<TicketCreate onCreate={onCreate} />);
        await user.type(screen.getByLabelText(/title/i), 'Printer jammed');
        await user.type(screen.getByLabelText(/description/i), '3rd floor printer shows E05');
        await user.selectOptions(screen.getByLabelText(/type/i), 'Incident');
        await user.selectOptions(screen.getByLabelText(/priority/i), 'P2');
        await user.type(screen.getByLabelText(/category/i), 'Hardware');
        await user.type(screen.getByLabelText(/contact email/i), 'user@example.com');
        await user.click(screen.getByRole('button', { name: /create ticket/i }));

        // simulates successful ticket creation thus POST request to have been dispatched
        expect(global.fetch).toHaveBeenCalledWith(
            '/api/tickets',
            expect.objectContaining({ method: 'POST' })
        );

        // expects the correct JSON response to have been issued
        expect(onCreate).toHaveBeenCalledWith(expect.objectContaining({ id: 42 }))
    });
});