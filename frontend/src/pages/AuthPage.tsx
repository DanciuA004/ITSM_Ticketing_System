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
    const [regName, setRegName] = useState('')
    const [regEmail, setRegEmail] = useState('')
    const [regPass, setRegPass] = useState('')
    const [regConfirm, setRegConfirm] = useState('')
    const [regErr, setRegErr] = useState<{ name?: string; email?: string; password?: string; confirm?: string }>({})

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
        const e: { name?: string; email?: string; password?: string; confirm?: string } = {};

        // fill container with error messages
        if (!regName) e.name = 'Name is required'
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
            body: JSON.stringify({ name: regName, email: regEmail, password: regPass, confirm: regConfirm })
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
        <div class="flex min-h-screen min-w-screen flex-col items-center justify-center space-y-6 bg-gray-200">
            <h1 class="mt-3 text-center text-3xl text-black">Authentication Page</h1>
            <div class="flex flex-col items-center justify-center space-y-6 rounded-2xl bg-white">
                <TextField className="text-2xl text-black" 
                    id="login-email" 
                    label="Input Email: "/>
                <PasswordField className="text-2xl text-black"
                    id="login-password" 
                    label="Input Password: "/>   
                <div class="flex items-center justify-center space-x-6">
                    <button type="submit">Submit Sign-In</button>
                    <NavButton to="/tickets/new" label="Go to TicketCreate"/>
                </div>
            </div>
        </div>
    )
}