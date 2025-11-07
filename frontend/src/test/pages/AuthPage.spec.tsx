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
})