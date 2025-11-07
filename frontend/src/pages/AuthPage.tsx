import React, { useState } from 'react'
import TextField from '../components/TextField'
import PasswordField from '../components/PasswordField'
import Tabs from '../components/Tabs'


export default function AuthPage() {
    // Reacting state check to see which 'page' is active
    const [tab, setTab] = useState(0)
    return (
        <div>
            {/* Tabs component displays buttons ("Log in" | "Register") 
                allows switching between them */}
            <Tabs index={tab} setIndex={setTab} />

            {tab === 0 ? ( // 0 Show former, 1 show latter
                <form>
                    <TextField id="login-email" label="Email" value="" />
                    <PasswordField id="login-password" label="Password" value="" />
                </form>
            ) :
            (
                <form>
                    <TextField id="reg-name" label="Full name" value="" />
                    <TextField id="reg-email" label="Email" value="" />
                    <PasswordField id="reg-password" label="Password" value="" />
                    <PasswordField id="reg-confirm" label="Confirm password" value="" />
                </form>
            )}
        </div>
    )
}