import React, { useState } from 'react'
import TextField from '../components/TextField'
import PasswordField from '../components/PasswordField'
import Tabs from '../components/Tabs'


export default function AuthPage() {
    // Reacting state check to see which 'page' is active
    const [tab, setTab] = useState(0)

    // login state setup
    const [logEmail, setLogEmail] = useState('')
    const [logPass, setLogPass] = useState('')
    const [logErr, setLogErr] = useState<{ email?: string; password?: string }>({})


    // register state setup 
    const [regName, setRegName] = useState('')
    const [regEmail, setRegEmail] = useState('')
    const [regPass, setRegPass] = useState('')
    const [regConfirm, setRegConfirm] = useState('')
    const [regErr, setRegErr] = useState<{ name?: string; email?: string; password?: string; confirm?: string }>({})

    function validateLogin() {
        // temp error container
        const e: any = {}

        // fill container with error messages
        if (!logEmail) e.email = 'Email is required'
        if (!logPass) e.password = 'Password is required'

        // retain error messages
        setLogErr(e)

        // return 0 if no errors, 1 otherwise
        return Object.keys(e).length === 0
    }

    function validateRegister() {
        // temp error container
        const e: any = {}

        // fill container with error messages
        if (!regName) e.name = 'Name is required'
        if (!regEmail) e.email = 'Email is required'
        if (!regPass) e.password = 'Password is required'
        if (regConfirm !== regPass) e.confirm = 'Passwords do not match'

        // retain error messages
        setRegErr(e)

        // return 0 if no errors, 1 otherwise
        return Object.keys(e).length === 0
    }

    return (
        <div>
            {/* Tabs component displays buttons ("Log in" | "Register") 
                allows switching between them */}
            <Tabs index={tab} setIndex={setTab} />

            {tab === 0 ? ( // 0 Show former, 1 show latter
                <form onSubmit={(e) => { e.preventDefault(); validateLogin() }}>
                    {/* preventDefault stops the browser from reloading the page and attempting to handle submit's itself. 
                    Let's us handle scenarios with our own logic; validateLogin in this scenario. */}

                    <TextField id="login-email" label="Email" value={logEmail} onChange={setLogEmail} />
                    {/* If there's an email error message in state, display it below the field */}
                        {logErr.email && <p>{logErr.email}</p>}

                    <PasswordField id="login-password" label="Password" value={logPass} onChange={setLogPass} />
                        {logErr.password && <p>{logErr.password}</p>}

                    <button type="submit">Submit Sign in</button>
                </form>
            ) :
            (
                <form onSubmit={(e) => { e.preventDefault(); validateRegister() }}>
                        {/* similar concept to above */}
                    <TextField id="reg-name" label="Full name" value={regName} onChange={setRegName} />
                        {regErr.name && <p>{regErr.name}</p>}

                    <TextField id="reg-email" label="Email" value={regEmail} onChange={setRegEmail} />
                        {regErr.email && <p>{regErr.email}</p>}

                    <PasswordField id="reg-password" label="Password" value={regPass} onChange={setRegPass} />
                        {regErr.password && <p>{regErr.password}</p>}

                    <PasswordField id="reg-confirm" label="Confirm password" value={regConfirm} onChange={setRegConfirm} />
                        {regErr.confirm && <p>{regErr.confirm}</p>}

                    <button type="submit">Create account</button>
                </form>
            )}
        </div>
    )
}