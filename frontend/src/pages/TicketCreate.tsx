import React, { useState } from 'react'
import TextField from '../components/TextField'
import PasswordField from '../components/PasswordField'
import Tabs from '../components/Tabs'
import NavButton from '../components/NavButton'

export default function TicketCreate({ onCreate }: { onCreate?: (payload: any) => void }) {
    const [title, setTitle] = useState('');
    const [description, setDescription] = useState('');
    const [type, setType] = useState<'Incident' | 'Request'>('Incident');
    const [priority, setPriority] = useState<'P1' | 'P2' | 'P3'>('P3');
    const [category, setCategory] = useState('');
    const [email, setEmail] = useState('');


    return (
        <form onSubmit={(e) => e.preventDefault()}>
            {/* reusable input for the ticket title */}
            <TextField id="t-title" label="Title" value={title} onChange={setTitle} />

            {/* multi line area for description */}
            <div>
                <label htmlFor="t-desc">Description</label>
                <textarea
                    id="t-desc"
                    value={description}
                    onChange={(e) => setDescription(e.target.value)}
                />
            </div>

            {/* dropdown for ticket type (Incident / Request) */}
            <div>
                <label htmlFor="t-type">Type</label>
                <select
                    id="t-type"
                    value={type}
                    onChange={(e) => setType(e.target.value as any)}
                >
                    <option>Incident</option>
                    <option>Request</option>
                </select>
            </div>

            {/* dropdown for ticket priority (P1–P3) */}
            <div>
                <label htmlFor="t-priority">Priority</label>
                <select
                    id="t-priority"
                    value={priority}
                    onChange={(e) => setPriority(e.target.value as any)}
                >
                    <option>P1</option>
                    <option>P2</option>
                    <option>P3</option>
                </select>
            </div>

            {/* reusable input for Category */}
            <TextField id="t-category" label="Category" value={category} onChange={setCategory} />

            {/* reusable input for Contact Email */}
            <TextField id="t-email" label="Contact Email" value={email} onChange={setEmail} />

            {/* submit button*/}
            <button type="submit">Create Ticket</button>
        </form>
    );

}