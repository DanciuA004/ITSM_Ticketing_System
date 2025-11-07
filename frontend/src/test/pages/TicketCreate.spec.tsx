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
});