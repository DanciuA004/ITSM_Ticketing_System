import React, { useState } from 'react'
import TextField from '../components/TextField'
import PasswordField from '../components/PasswordField'
import Tabs from '../components/Tabs'
import NavButton from '../components/NavButton'

/* set a payload 'onAuth' that can be safely called whenever 
    notifications are needed and want to be observed.
    specifically used to notify when login succeeds. */
export default function AuthPage({ onAuth }: { onAuth?: (payload: any) => void }) {
    // Reacting state check to see which 'page' is active
    const [tab, setTab] = useState(0)

    // login state setup
    const [logEmail, setLogEmail] = useState('')
    const [logPass, setLogPass] = useState('')
    const [logErr, setLogErr] = useState<{ email?: string; password?: string }>({})


    // register state setup 
    const [regFirstName, setRegFirstName] = useState('');
    const [regLastName, setRegLastName] = useState('');
    const [regEmail, setRegEmail] = useState('');
    const [regPass, setRegPass] = useState('');
    const [regConfirm, setRegConfirm] = useState('');

    const [regErr, setRegErr] = useState<{ firstName?: string; lastName?: string; email?: string; password?: string; confirm?: string }>({})

    // server message state setup
    const [serverMsg, setServerMsg] = useState<string | null>(null);

    // email format state setup
    const emailRegex = /[^@\s]+@[^@\s]+\.[^@\s]+/i;


    function validateLogin() {
        // temp error container
        const e: { email?: string; password?: string } = {};

        // fill container with error messages
        if (!logEmail) e.email = 'Email is required'
        else if (!emailRegex.test(logEmail)) e.email = 'Enter a valid email';
        if (!logPass) e.password = 'Password is required'

        // retain error messages
        setLogErr(e)

        // return 0 if no errors, 1 otherwise
        return Object.keys(e).length === 0
    }

    function validateRegister() {
        // temp error container
        const e: { firstName?: string; lastName?: string; email?: string; password?: string; confirm?: string } = {};

        // fill container with error messages
        if (!regFirstName) e.firstName = 'First name is required'
        if (!regLastName) e.lastName = 'Last name is required'
        if (!regEmail) e.email = 'Email is required'
        else if (!emailRegex.test(regEmail)) e.email = 'Enter a valid email';
        if (!regPass) e.password = 'Password is required'
        if (regConfirm !== regPass) e.confirm = 'Passwords do not match'

        // retain error messages
        setRegErr(e)

        // return 0 if no errors, 1 otherwise
        return Object.keys(e).length === 0
    }

    async function login() {
        // upon validateLogin being successful, sends POST request to login API
        if (!validateLogin()) return;
        const res = await fetch('/api/auth/login', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ email: logEmail, password: logPass })
        });

        // parses response body as JSON
        const data = await res.json().catch(() => ({}));

        // errors for 'bad' HTML login responses
        if (!res.ok) {
            setLogErr({ ...logErr }); // keep error fields
            (window as any).lastError = data; // debug hook
            setServerMsg(data.message || data.error || 'Login failed');
            return;
        }
        if (data.token) localStorage.setItem('auth_token', data.token); // stores token
        setServerMsg(null); // clear previous errors
        onAuth?.(data); // notifies parent on success
    }

    async function register() {
        // upon validateLogin being successful, sends POST request to login API
        if (!validateRegister()) return;
        const res = await fetch('/api/auth/register', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ firstName: regFirstName, lastName: regLastName, email: regEmail, password: regPass, confirm: regConfirm })
        });

        // parses response body as JSON
        const data = await res.json().catch(() => ({}));

        // errors for 'bad' HTML login responses
        if (!res.ok) {
            setRegErr({ ...regErr }); // keep error fields
            (window as any).lastError = data; // debug hook
            setServerMsg(data.message || data.error || 'Login failed');
            return;
        }
        if (data.token) localStorage.setItem('auth_token', data.token); // stores token
        setServerMsg(null); // clear previous errors
        onAuth?.(data); // notifies parent on success
    }

    return (
        <div className="flex flex-col min-h-screen min-w-screen items-center justify-center space-y-6 bg-purple-100">
            <div className="flex flex-col items-center justify-center space-y-6 rounded-2xl bg-white m-6 p-6">
                {/* Tabs component displays buttons ("Log in" | "Register") allows switching between them */}
                <Tabs index={tab} setIndex={setTab} />

                {tab === 0 ? ( // 0 Show former, 1 show latter
                    <>
                        <h1 className="text-3xl text-black">Authentication Page</h1>
                        <form className="flex flex-col items-center justify-center space-y-6" onSubmit={(e) => { e.preventDefault(); login() }}>
                            {/* preventDefault stops the browser from reloading the page and attempting to handle submit's itself. 
                            Let's us handle scenarios with our own logic; validateLogin in this scenario. */}
    
                            <TextField className="text-2xl text-black m-6" id="login-email" label="Input Email: " value={logEmail} onChange={setLogEmail} ariaInvalid={!!logErr.email} />
                            {/* If there's an email error message in state, display it below the field */}
                                {logErr.email && <p className="text-black m-3" role="alert" aria-live="polite">{logErr.email}</p>}
    
                            <PasswordField className="text-2xl text-black m-6" id="login-password" label="Input Password: " value={logPass} onChange={setLogPass} />
                                {logErr.password && <p className="text-black m-3">{logErr.password}</p>}
    
    
                            {/* render server side errors */}
                            {serverMsg && (
                                <p role="alert" aria-live="polite">
                                    {serverMsg}
                                </p>
                            )}
    
                            <button type="submit">Submit Sign in</button>
                        </form>
                    </>
                ) :
                (
                    <>
                        <h1 className="text-3xl text-black">Register Page</h1>
                        <form className="flex flex-col items-center justify-center space-y-6" onSubmit={(e) => { e.preventDefault(); register() }}>
                                {/* similar concept to above */}
                            <TextField className="text-2xl text-black m-6" id="reg-firstname" label="First Name: " value={regFirstName} onChange={setRegFirstName} ariaInvalid={!!regErr.firstName} />
                                {regErr.firstName && <p className="text-black m-3" role="alert" aria-live="polite">{regErr.firstName}</p>}

                            <TextField className="text-2xl text-black m-6" id="reg-lastname" label="Last Name: " value={regLastName} onChange={setRegLastName} ariaInvalid={!!regErr.lastName} />
                                {regErr.lastName && <p className="text-black m-3" role="alert" aria-live="polite">{regErr.lastName}</p>}

                            <TextField className="text-2xl text-black m-6" id="reg-email" label="Input Email: " value={regEmail} onChange={setRegEmail} ariaInvalid={!!regErr.email} />
                                {regErr.email && <p className="text-black m-3" role="alert" aria-live="polite">{regErr.email}</p>}
    
                            <PasswordField className="text-2xl text-black m-6" id="reg-password" label="Input Password: " value={regPass} onChange={setRegPass} />
                                {regErr.password && <p className="text-black m-3">{regErr.password}</p>}
    
                            <PasswordField className="text-2xl text-black m-6" id="reg-confirm" label="Confirm Password: " value={regConfirm} onChange={setRegConfirm} />
                                {regErr.confirm && <p className="text-black m-3">{regErr.confirm}</p>}
    
                            {/* render server side errors */}
                            {serverMsg && (
                                <p role="alert" aria-live="polite">
                                    {serverMsg}
                                </p>
                            )}
    
                            <button type="submit">Create account</button>
                        </form>
                    </>
                )}

                {/* Button to navigate to ticket creation page */}
                <NavButton to="/tickets/new" label="Go to TicketCreate" />
            </div>
        </div>
    )
}