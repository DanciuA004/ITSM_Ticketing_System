import { render, screen } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import HubPage from '../../pages/HubPage';
import { vi } from 'vitest';

// prevent router methods being considered for these tests
vi.mock('../../components/NavButton', () => ({
    default: (props: any) => <button data-to={props.to}>{props.label}</button>,
}));

beforeEach(() => {
    localStorage.clear();
    vi.restoreAllMocks();
});

describe('HubPage', () => {
    it('Ensures a heading, logout, ticket create and ticket list button appear on the page', () => {
        render(<HubPage />);

        // hub heading
        expect(screen.getByRole('heading', { name: /hub/i })).toBeInTheDocument();

        // ticket navigation button (NavButton mocked as normal <button>)
        const ticketBtn = screen.getByRole('button', { name: /create ticket/i });
        expect(ticketBtn).toBeInTheDocument();
        expect(ticketBtn).toHaveAttribute('data-to', '/tickets/new');

        // ticket list navigation button
        const ticketListBtn = screen.getByRole('button', { name: /view tickets/i });
        expect(ticketListBtn).toBeInTheDocument();
        expect(ticketListBtn).toHaveAttribute('data-to', '/tickets/list');

        // logout button
        expect(screen.getByRole('button', { name: /log out/i })).toBeInTheDocument();
    });

    it('clears auth token and calls onLogout when Log out is clicked', async () => {
        const user = userEvent.setup();

        // preset token to make sure it gets cleared
        localStorage.setItem('auth_token', 'dummy-token');

        const onLogout = vi.fn();
        render(<HubPage onLogout={onLogout} />);

        await user.click(screen.getByRole('button', { name: /log out/i }));

        // token removed
        expect(localStorage.getItem('auth_token')).toBeNull();
        // callback invoked
        expect(onLogout).toHaveBeenCalled();
    });
});
