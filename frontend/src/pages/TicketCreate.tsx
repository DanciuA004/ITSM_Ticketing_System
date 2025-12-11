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
        <div className="flex flex-col min-h-screen min-w-screen items-center justify-center space-y-6 bg-purple-100">
            <div className="flex flex-col items-center justify-center space-y-6 rounded-2xl bg-white m-6 p-6">

                <h1 className="text-3xl text-black">Create Ticket</h1>

                <form
                    className="flex flex-col items-center justify-center space-y-6"
                    onSubmit={handleSubmit}
                >

                    {/* Title */}
                    <TextField
                        className="text-2xl text-black m-6"
                        id="t-title"
                        label="Title"
                        value={title}
                        onChange={setTitle}
                        ariaInvalid={!!err.title}
                    />
                    {err.title && (
                        <p className="text-black m-3" role="alert">
                            {err.title}
                        </p>
                    )}

                    {/* Description */}
                    <div className="flex flex-col items-center">
                        <label
                            htmlFor="t-desc"
                            className="text-2xl text-black m-2"
                        >
                            Description
                        </label>
                        <textarea
                            id="t-desc"
                            className="border rounded p-2 w-64 h-32 text-black m-2"
                            value={description}
                            onChange={(e) => setDescription(e.target.value)}
                            aria-invalid={!!err.description}
                        />
                        {err.description && (
                            <p className="text-black m-3" role="alert">
                                {err.description}
                            </p>
                        )}
                    </div>

                    {/* Type */}
                    <div className="flex flex-col items-center">
                        <label
                            htmlFor="t-type"
                            className="text-2xl text-black m-2"
                        >
                            Type
                        </label>
                        <select
                            id="t-type"
                            className="border rounded p-2 w-64 text-black m-2"
                            value={type}
                            onChange={(e) => setType(e.target.value as any)}
                        >
                            <option>Incident</option>
                            <option>Request</option>
                        </select>
                    </div>

                    {/* Priority */}
                    <div className="flex flex-col items-center">
                        <label
                            htmlFor="t-priority"
                            className="text-2xl text-black m-2"
                        >
                            Priority
                        </label>
                        <select
                            id="t-priority"
                            className="border rounded p-2 w-64 text-black m-2"
                            value={priority}
                            onChange={(e) => setPriority(e.target.value as any)}
                        >
                            <option>P1</option>
                            <option>P2</option>
                            <option>P3</option>
                        </select>
                    </div>

                    {/* Category */}
                    <TextField
                        className="text-2xl text-black m-6"
                        id="t-category"
                        label="Category"
                        value={category}
                        onChange={setCategory}
                    />

                    {/* Email */}
                    <TextField
                        className="text-2xl text-black m-6"
                        id="t-email"
                        label="Contact Email"
                        value={email}
                        onChange={setEmail}
                        ariaInvalid={!!err.email}
                    />
                    {err.email && (
                        <p className="text-black m-3" role="alert">
                            {err.email}
                        </p>
                    )}

                    {/* Server Message */}
                    {serverMsg && (
                        <p className="text-black m-3" role="alert">
                            {serverMsg}
                        </p>
                    )}

                    {/* Submit */}
                    <button
                        type="submit"
                        className="px-6 py-3 bg-purple-300 text-white rounded-lg shadow"
                        disabled={submitting}
                    >
                        {submitting ? 'Creating…' : 'Create Ticket'}
                    </button>
                </form>

                {/* Back to hub */}
                <NavButton to="/hub" label="Go to the main hub" />
            </div>
        </div>
    );

}