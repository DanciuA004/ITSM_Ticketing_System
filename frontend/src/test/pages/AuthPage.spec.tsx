import { render, screen } from '@testing-library/react'
import userEvent from '@testing-library/user-event'
import AuthPage from '../../pages/AuthPage'
import { vi } from 'vitest';

// prevent router  methods being considered for these tests
vi.mock('../../components/NavButton', () => ({
    default: (props: any) => <button data-to={props.to}>{props.label}</button>,
}));

beforeEach(() => {
    localStorage.clear();
    vi.restoreAllMocks();
});

describe('AuthPage', () => {
    it('Displays Log in and Register tabs, defaulting to Log in', async () => {
        // render() mounts AuthPage in a virtual DOM
        render(<AuthPage />)

        // check to see if both tabs appear on screen
        expect(screen.getByRole('button', { name: /log in/i })).toBeInTheDocument()
        expect(screen.getByRole('button', { name: /register/i })).toBeInTheDocument()

        // default form should contain Email and Password fields
        expect(screen.getByLabelText(/email/i)).toBeInTheDocument()
        expect(screen.getByLabelText(/password/i)).toBeInTheDocument()
    })

    it('switches to Register when clicking the tab', async () => {
        const user = userEvent.setup() // simulates user behaviour (clicks, typing, etc.)
        render(<AuthPage />)

        // simulate clicking on "Register" tab
        await user.click(screen.getByRole('button', { name: /register/i }))

        // after switching tabs, Register form should appear
        expect(screen.getByLabelText(/first name/i)).toBeInTheDocument()
        expect(screen.getByLabelText(/last name/i)).toBeInTheDocument()
        expect(screen.getByLabelText(/confirm password/i)).toBeInTheDocument()
    })

    it('validates login fields and blocks submit', async () => {
        const user = userEvent.setup()
        render(<AuthPage />)

        // simulate user clicking sign in, then submitting without entering info
        await user.click(screen.getByRole('button', { name: /sign in/i }))
        await user.click(screen.getByRole('button', { name: /submit sign in/i }))

        // expects error message to be displayed
        expect(screen.getByText(/email is required/i)).toBeInTheDocument()
        expect(screen.getByText(/password is required/i)).toBeInTheDocument()
    })

    it('validates register fields and confirms password match', async () => {
        const user = userEvent.setup()
        render(<AuthPage />)

        // simulate clicking register, then create account
        await user.click(screen.getByRole('button', { name: /register/i }))
        await user.click(screen.getByRole('button', { name: /create account/i }))

        // expects user detail fields to be displayed
        expect(screen.getByText(/first name is required/i)).toBeInTheDocument()
        expect(screen.getByText(/last name is required/i)).toBeInTheDocument()
        expect(screen.getByText(/email is required/i)).toBeInTheDocument()
        expect(screen.getByText(/password is required/i)).toBeInTheDocument()

        // enter different passwords
        await user.type(screen.getByLabelText(/input password/i), 'password123')
        await user.type(screen.getByLabelText(/confirm password/i), 'nope')
        // trigger re-validate
        await user.click(screen.getByRole('button', { name: /create account/i }))
        expect(screen.getByText(/passwords do not match/i)).toBeInTheDocument()
    })

    it('posts to /auth/login and stores token on success', async () => {
        // start session with userEvent
        const user = userEvent.setup()

        const onAuth = vi.fn()
        const fetchMock = vi.spyOn(global, 'fetch' as any)
        fetchMock.mockResolvedValueOnce(
            new Response(
                JSON.stringify({ token: 't0k3n', user: { id: 1 } }),
                { status: 200 }
            )
        )

        // simulates entering details and logging in
        render(<AuthPage onAuth={onAuth as any} />)
        await user.type(screen.getByLabelText(/email/i), 'a@b.com')
        await user.type(screen.getByLabelText(/password/i), 'secret123')
        await user.click(screen.getByRole('button', { name: /submit sign in/i }))

        // simulates successful login and storing success token
        expect(fetchMock).toHaveBeenCalledWith('/api/auth/login', expect.any(Object))
        expect(localStorage.getItem('auth_token')).toBe('t0k3n')
        expect(onAuth).toHaveBeenCalled()
    })

    it('shows server error on failed login', async () => {
        const user = userEvent.setup()
        vi.spyOn(global, 'fetch' as any).mockResolvedValueOnce(
            new Response(JSON.stringify({ error: 'Invalid' }), { status: 401 })
        )

        render(<AuthPage />)
        await user.type(screen.getByLabelText(/email/i), 'a@b.com')
        await user.type(screen.getByLabelText(/password/i), 'bad')
        await user.click(screen.getByRole('button', { name: /submit sign in/i }))

        // simulates error message for incorrect login
        expect(await screen.findByText(/invalid/i)).toBeInTheDocument()
    })

    it('posts to /auth/register and stores token on success', async () => {
        const user = userEvent.setup()
        const onAuth = vi.fn()
        const fetchMock = vi
            .spyOn(global, 'fetch' as any)
            .mockResolvedValueOnce(
                new Response(JSON.stringify({ token: 't0k3n', user: { id: 1 } }), { status: 200 })
            )

        render(<AuthPage onAuth={onAuth as any} />)

        // switch to register tab
        await user.click(screen.getByRole('button', { name: /register/i }))

        // simulates successful register
        await user.type(screen.getByLabelText(/first name/i), 'bob')
        await user.type(screen.getByLabelText(/last name/i), 'smith')
        await user.type(screen.getByLabelText(/email/i), 'a@b.com')
        await user.type(screen.getByLabelText(/input password/i), 'secret123')
        await user.type(screen.getByLabelText(/confirm password/i), 'secret123')

        await user.click(screen.getByRole('button', { name: /create account/i }))

        // expects POST request
        expect(fetchMock).toHaveBeenCalledWith(
            expect.stringMatching(/\/auth\/register$/),
            expect.objectContaining({ method: 'POST' })
        )

        // expects successful token
        expect(localStorage.getItem('auth_token')).toBe('t0k3n')
        expect(onAuth).toHaveBeenCalled()
    })

    it('shows server error on failed register', async () => {
        const user = userEvent.setup();
        vi.spyOn(global, 'fetch' as any).mockResolvedValueOnce(
            new Response(JSON.stringify({ error: 'Invalid' }), { status: 401 })
        )

        render(<AuthPage />)

        // Switch to Register tab
        await user.click(screen.getByRole('button', { name: /register/i }))

        await user.type(screen.getByLabelText(/first name/i), 'bob')
        await user.type(screen.getByLabelText(/last name/i), 'smith')
        await user.type(screen.getByLabelText(/email/i), 'a@b.com')
        await user.type(screen.getByLabelText(/input password/i), 'secret123')
        await user.type(screen.getByLabelText(/confirm password/i), 'secret123')

        await user.click(screen.getByRole('button', { name: /create account/i }))

        // expects error message for invalid register
        expect(await screen.findByText(/invalid/i)).toBeInTheDocument()
    })

    it('forces emails to be the correct format in the login form', async () => {
        const user = userEvent.setup()
        vi.spyOn(global, 'fetch' as any).mockResolvedValueOnce(
            new Response(JSON.stringify({ error: 'Invalid' }), { status: 401 })
        )
        render(<AuthPage />)

        // simulate user clicking sign in, then submitting wrong email format
        await user.click(screen.getByRole('button', { name: /sign in/i }))

        await user.type(screen.getByLabelText(/email/i), 'wrong')
        await user.type(screen.getByLabelText(/password/i), 'secret123')

        await user.click(screen.getByRole('button', { name: /submit sign in/i }))

        // expects error message to be displayed
        expect(screen.getByText(/enter a valid email/i)).toBeInTheDocument();
    })

    it('forces emails to be the correct format in the register form', async () => {
        const user = userEvent.setup()
        vi.spyOn(global, 'fetch' as any).mockResolvedValueOnce(
            new Response(JSON.stringify({ error: 'Invalid' }), { status: 401 })
        )
        render(<AuthPage />)

        // Switch to Register tab
        await user.click(screen.getByRole('button', { name: /register/i }))

        // enter incorrect email format
        await user.type(screen.getByLabelText(/first name/i), 'bob')
        await user.type(screen.getByLabelText(/last name/i), 'smith')
        await user.type(screen.getByLabelText(/email/i), 'wrong')
        await user.type(screen.getByLabelText(/input password/i), 'secret123')
        await user.type(screen.getByLabelText(/confirm password/i), 'secret123')

        await user.click(screen.getByRole('button', { name: /create account/i }))

        // expects error message to be displayed
        expect(screen.getByText(/enter a valid email/i)).toBeInTheDocument();
    })
})
