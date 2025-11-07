import React, { useState } from 'react'
import TextField from '../components/TextField'
import PasswordField from '../components/PasswordField'
import Tabs from '../components/Tabs'


export default function AuthPage() {
    // Reacting state check to see which 'page' is active
    const [tab, setTab] = useState(0)

    // login state setup
    const [logEmail, setLogEmail] = useState('')
    const [logPass, setLlogPass] = useState('')
    const [logErr, setLogErr] = useState<{ email?: string; password?: string }>({})


    // register state setup 
    const [regName, setRegName] = useState('')
    const [regEmail, setRegEmail] = useState('')
    const [regPass, setRegPass] = useState('')
    const [regConfirm, setRegConfirm] = useState('')
    const [regErr, setRegErr] = useState<{ name?: string; email?: string; password?: string; confirm?: string }>({})

    function validateLogin() {
        // temp error container
        const txt: any = {}

        // fill container with error messages
        if (!logEmail) txt.email = 'Email is required'
        if (!logPass) txt.password = 'Password is required'

        // retain error messages
        setLogErr(txt)

        // return 0 if no errors, 1 otherwise
        return Object.keys(txt).length === 0
    }

    function validateRegister() {
        // temp error container
        const txt: any = {}

        // fill container with error messages
        if (!regName) txt.name = 'Name is required'
        if (!regEmail) txt.email = 'Email is required'
        if (!regPass) txt.password = 'Password is required'
        if (regConfirm !== regPass) txt.confirm = 'Passwords do not match'

        // retain error messages
        setRegErr(txt)

        // return 0 if no errors, 1 otherwise
        return Object.keys(txt).length === 0
    }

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