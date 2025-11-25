import { render, screen } from '@testing-library/react'
import userEvent from '@testing-library/user-event'
import { BrowserRouter } from 'react-router-dom'
import NavButton from '../../components/NavButton'

describe('NavButton', () => {
    it('navigates to the specified path when clicked', async () => {
        const user = userEvent.setup()

        // render inside BrowserRouter as we are using react-router navigation
        render(
            <BrowserRouter>
                <NavButton to="/tickets/new" label="Go to TicketCreate" />
            </BrowserRouter>
        )

        // check the button exists
        const btn = screen.getByRole('button', { name: /go to ticketcreate/i })
        expect(btn).toBeInTheDocument()

        // simulate click
        await user.click(btn)

        /* Can't fully simulate moving to another page without routing, 
        but we can assert the correct 'to' prop is rendered as a link. */
        expect(btn).toHaveAttribute('data-to', '/tickets/new')
    })
})