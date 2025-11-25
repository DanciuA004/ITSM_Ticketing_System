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
    const emailRegex = /[^@\s]+@[^@\s]+\.[^@\s]+/i;
    const [err, setErr] = useState<{ title?: string; description?: string; email?: string }>({});
    const [submitting, setSubmitting] = useState(false);
    const [serverMsg, setServerMsg] = useState<string | null>(null);

    // ensures fields are not empty/incorrect
    function validate() {
        const e: typeof err = {};
        if (!title.trim()) e.title = 'Title is required';
        if (!description.trim()) e.description = 'Description is required';
        if (!email) e.email = 'Contact email is required';
        else if (!emailRegex.test(email)) e.email = 'Enter a valid email';
        setErr(e);
        return Object.keys(e).length === 0;
    }

    async function submitToServer(payload: any) {
        // update appropriate flag
        setSubmitting(true);

        // sends POST request to api 
        const res = await fetch('/api/tickets', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(payload),
        });

        // parses response body as JSON
        const data = await res.json().catch(() => ({} as any));

        // update appropriate flag
        setSubmitting(false);

        // sets error message for 'bad' responses
        if (!res.ok) { setServerMsg(data.message || data.error || 'Could not create ticket'); return; }
        onCreate?.({ ...payload, ...data });
    }

    // decides format after validation
    function handleSubmit(ev: React.FormEvent) {
        ev.preventDefault();
        if (!validate()) return;
        // onCreate? now replaced with custom server-side submission & response handling.
        setServerMsg(null);
        submitToServer({ title, description, type, priority, category, email });
    }

    return (
        <div>
            <form onSubmit={handleSubmit}>
                {/* reusable input for the ticket title */}
                <TextField id="t-title" label="Title" value={title} onChange={setTitle} ariaInvalid={!!err.title} />
                {err.title && <p role="alert">{err.title}</p>}

                {/* multi line area for description */}
                <div>
                    <label htmlFor="t-desc">Description</label>
                    <textarea id="t-desc" value={description} onChange={(e) => setDescription(e.target.value)} aria-invalid={!!err.description} />
                    {err.description && <p role="alert">{err.description}</p>}
                </div>

                {/* dropdown for ticket type (Incident / Request) */}
                <div>
                    <label htmlFor="t-type">Type</label>
                    <select id="t-type" value={type} onChange={(e) => setType(e.target.value as any)}>
                        <option>Incident</option>
                        <option>Request</option>
                    </select>
                </div>

                {/* dropdown for ticket priority (P1–P3) */}
                <div>
                    <label htmlFor="t-priority">Priority</label>
                    <select id="t-priority" value={priority} onChange={(e) => setPriority(e.target.value as any)}>
                        <option>P1</option>
                        <option>P2</option>
                        <option>P3</option>
                    </select>
                </div>

                {/* reusable input for Category & Contact Email */}
                <TextField id="t-category" label="Category" value={category} onChange={setCategory} />
                <TextField id="t-email" label="Contact Email" value={email} onChange={setEmail} ariaInvalid={!!err.email} />
                {err.email && <p role="alert">{err.email}</p>}

                {/* submit button*/}
                {serverMsg && <p role="alert">{serverMsg}</p>}
                <button type="submit" disabled={submitting}>
                    {submitting ? 'Creating…' : 'Create Ticket'}
                </button>
            </form>

            {/* Button to navigate to authentication page */ }
            <NavButton to="/auth" label="Go to authentication page" />
        </div>
    );
}