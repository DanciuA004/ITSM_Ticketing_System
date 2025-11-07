import React from 'react'
import { useNavigate } from 'react-router-dom'

/* defines a button that lets the to & label be defined.
    Provides a modular navigation button. */
export default function NavButton({
    to,
    label,
}: {
    to: string
    label: string
}) {
    const navigate = useNavigate()

    function handleClick() {
        navigate(to)
    }

    return (
        <button onClick={handleClick} data-to={to}>
            {label}
        </button>
    )
}

