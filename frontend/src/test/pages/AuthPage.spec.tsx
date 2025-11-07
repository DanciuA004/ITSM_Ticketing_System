import { render, screen } from '@testing-library/react'
import userEvent from '@testing-library/user-event'
import AuthPage from '../../pages/AuthPage'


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
        expect(screen.getByLabelText(/full name/i)).toBeInTheDocument()
        expect(screen.getByLabelText(/^confirm password$/i)).toBeInTheDocument()
    })

    it('validates login fields and blocks submit', async () => {
        const user = userEvent.setup()
        render(<AuthPage />)

        // simulate user clicking sign in, then submutting without entering info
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
        expect(screen.getByText(/name is required/i)).toBeInTheDocument()
        expect(screen.getByText(/email is required/i)).toBeInTheDocument()
        expect(screen.getByText(/password is required/i)).toBeInTheDocument()


        // enter different passwords
        await user.type(screen.getByLabelText(/^password$/i), 'password123')
        await user.type(screen.getByLabelText(/^confirm password$/i), 'nope')
        // trigger re-validate
        await user.click(screen.getByRole('button', { name: /create account/i }))
        expect(screen.getByText(/passwords do not match/i)).toBeInTheDocument()
    })
})