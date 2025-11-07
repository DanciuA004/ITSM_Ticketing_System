import TextField from './TextField'
export default function PasswordField(props: any) {
    {/* Applies incoming data into TextField (e.g., id, label, value, onChange)
    finally overrides 'type' to always be 'password' */}
    return <TextField {...props} type="password" />
}