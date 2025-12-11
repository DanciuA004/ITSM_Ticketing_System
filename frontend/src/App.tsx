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
import TicketList from './pages/TicketList'

export default function App() {
    const [authed, setAuthed] = useState(() => !!localStorage.getItem('auth_token'))

    function handleAuth(_payload: any) {
        // AuthPage sets token; we can flip it for development
        setAuthed(true)
    }

    function handleLogout() {
        localStorage.removeItem('auth_token')
        setAuthed(false)
    }

    return (
        <BrowserRouter>
            <Routes>
                <Route
                    path="/auth"
                    element={
                        authed ? (
                            <Navigate to="/hub" replace />
                        ) : (
                            <AuthPage onAuth={handleAuth} />
                        )
                    }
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

                <Route
                    path="/tickets/list"
                    element={
                        authed ? (
                            <TicketList />
                        ) : (
                            <Navigate to="/auth" replace />
                        )
                    }
                />

                {/* default / catch-all */}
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
