import React, { useState } from 'react'
import TextField from '../components/TextField'
import PasswordField from '../components/PasswordField'
import Tabs from '../components/Tabs'
import NavButton from '../components/NavButton'

export default function TicketCreate() {
    return (
        <div>
            {/* Button to navigate to authentication page */}
            <NavButton to="/auth" label="Go to login/register page" />
        </div>
    )
}