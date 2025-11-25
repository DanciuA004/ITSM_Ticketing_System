import React, { useState } from 'react'
import {
    BrowserRouter,
    Routes,
    Route,
    Navigate,
} from 'react-router-dom'

import AuthPage from './pages/AuthPage'
import HubPage from './pages/HubPage'
import TicketCreate from './pages/TicketCreate'

export default function App() {
    const [authed, setAuthed] = useState(() => !!localStorage.getItem('auth_token'))

    function handleAuth(_payload: any) {
        // AuthPage itself sets the token; here we just track "I’m logged in"
        setAuthed(true)
    }

    function handleLogout() {
        // HubPage will clear localStorage in its own logout handler
        setAuthed(false)
    }

    return (
        <BrowserRouter>
            <Routes>
                <Route
                    path="/auth"
                    element={<AuthPage onAuth={handleAuth} />}
                />

                <Route
                    path="/hub"
                    element={
                        authed ? (
                            <HubPage onLogout={handleLogout} />
                        ) : (
                            <Navigate to="/auth" replace />
                        )
                    }
                />

                <Route
                    path="/tickets/new"
                    element={
                        authed ? (
                            <TicketCreate />
                        ) : (
                            <Navigate to="/auth" replace />
                        )
                    }
                />

                {/* default / catch-all: decide based on authed */}
                <Route
                    path="*"
                    element={
                        authed ? (
                            <Navigate to="/hub" replace />
                        ) : (
                            <Navigate to="/auth" replace />
                        )
                    }
                />
            </Routes>
        </BrowserRouter>
    )
}
