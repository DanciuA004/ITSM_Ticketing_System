import React, { useState } from 'react'
import TextField from '../components/TextField'
import PasswordField from '../components/PasswordField'
import Tabs from '../components/Tabs'
import NavButton from '../components/NavButton'

type HubPageProps = {
    onLogout?: () => void;
};

export default function HubPage({ onLogout }: HubPageProps) {
    function handleLogout() {
        // clear stored auth token
        localStorage.removeItem('auth_token');
        // notify parent
        onLogout?.();
    }

    return (
        <div className="flex flex-col min-h-screen min-w-screen items-center justify-center bg-purple-100">
            <div className="flex flex-col items-center space-y-6 rounded-2xl bg-white m-6 p-6">
                <h1 className="text-3xl text-black">Main Hub</h1>

                <p className="text-lg text-black">
                    Select what you want to do:
                </p>

                <div className="flex flex-row gap-4">
                    {/* button to go to ticket creation */}
                    <NavButton to="/tickets/new" label="Create Ticket" />

                    {/* button to go to ticket list */}
                    <NavButton to="/tickets/list" label="View Tickets" />

                    {/* logout button */}
                    <button
                        type="button"
                        onClick={handleLogout}
                        className="px-4 py-2 rounded-lg border border-gray-400"
                    >
                        Log out
                    </button>
                </div>
            </div>
        </div>
    );
}
