import React from "react";
import { BrowserRouter, Routes, Route, Navigate } from "react-router-dom"
import AuthPage from "./pages/AuthPage"
import TicketCreate from "./pages/TicketCreate"

export default function App() {
    return (
        <BrowserRouter>
            <Routes>
                {/* default route page (root “/”) redirects to the auth page */}
                <Route path="/" element={<Navigate to="/auth" replace />} />

                {/* Auth and Ticket pages details for the BrowserRouter configuration */}
                <Route path="/auth" element={<AuthPage />} />
                <Route path="/tickets/new" element={<TicketCreate />} />
            </Routes>
        </BrowserRouter>
    )
}

