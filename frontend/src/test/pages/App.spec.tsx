import { render, screen } from '@testing-library/react'
import { vi } from 'vitest'
import App from '../../App'
import userEvent from '@testing-library/user-event';

// Mock child pages so we can assert by simple text
vi.mock('../../pages/AuthPage', () => ({
    default: ({ onAuth }: any) => (
        <div>
            <p>AuthPage</p>
            <button onClick={() => {
                // simulate AuthPage setting the token
                localStorage.setItem('auth_token', 'test-token')
                onAuth?.({})
            }}>
                Mock Login
            </button>
        </div>
    ),
}));

vi.mock('../../pages/HubPage', () => ({
    default: ({ onLogout }: any) => (
        <div>
            <p>Main Hub</p>
            <button onClick={() => onLogout?.()}>
                Mock Logout
            </button>
        </div>
    ),
}));


vi.mock('../../pages/TicketCreate', () => ({
    default: () => <p>TicketCreatePage</p>,
}))

describe('App routing', () => {
    beforeEach(() => {
        localStorage.clear()
        vi.restoreAllMocks()
        // pretend the user is at the root path
        window.history.pushState({}, '', '/')
    })

    it('shows AuthPage when not authenticated', () => {
        render(<App />)

        expect(screen.getByText('AuthPage')).toBeInTheDocument()
    })

    it('shows HubPage when authenticated and visiting root', () => {
        localStorage.setItem('auth_token', 'abc123')
        window.history.pushState({}, '', '/')

        render(<App />)

        expect(screen.getByText('Main Hub')).toBeInTheDocument()
    })

    it('navigates to HubPage after login', async () => {
        const user = userEvent.setup();

        // Start on /auth
        window.history.pushState({}, '', '/auth');

        render(<App />);

        // Should show the mocked AuthPage text
        expect(screen.getByText('AuthPage')).toBeInTheDocument();

        // Click the mocked login button
        await user.click(screen.getByRole('button', { name: 'Mock Login' }));

        // Should now be on Main Hub
        expect(screen.getByText('Main Hub')).toBeInTheDocument();

        // Token should be set by AuthPage
        expect(localStorage.getItem('auth_token')).toBeTruthy();
    });

    it('navigates back to AuthPage after logout', async () => {
        const user = userEvent.setup();

        // start authed
        localStorage.setItem('auth_token', 'xyz');
        window.history.pushState({}, '', '/hub');

        render(<App />);

        expect(screen.getByText('Main Hub')).toBeInTheDocument();

        // Click the mocked logout button
        await user.click(screen.getByRole('button', { name: 'Mock Logout' }));

        expect(screen.getByText('AuthPage')).toBeInTheDocument();
        expect(localStorage.getItem('auth_token')).toBeNull();
    });


})
