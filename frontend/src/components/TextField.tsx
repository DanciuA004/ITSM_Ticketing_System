import React from 'react'

export default function TextField({ id, label, type = 'text', value, onChange, className = ""  }: any) {
    function handleChange(event: React.ChangeEvent<HTMLInputElement>) {
        if (onChange) {
            onChange(event.target.value)
        }
    }

    return (
        <div className={`${className}`}>
            <label htmlFor={id}>{label}</label>
            <input id={id} type={type} value={value} onChange={handleChange} />
        </div>
    )
}
