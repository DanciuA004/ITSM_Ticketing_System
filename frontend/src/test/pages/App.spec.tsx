import { render, screen } from '@testing-library/react'
import { vi } from 'vitest'
import App from '../../App'

// Mock child pages so we can assert by simple text
vi.mock('../../pages/AuthPage', () => ({
    default: () => <p>AuthPage</p>,
}))

vi.mock('../../pages/HubPage', () => ({
    default: () => <p>HubPage</p>,
}))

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

        expect(screen.getByText('HubPage')).toBeInTheDocument()
    })

})
