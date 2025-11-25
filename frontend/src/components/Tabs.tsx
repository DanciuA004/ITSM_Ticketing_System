// Expects a index prop that’s a number, and setIndex prop that’s a function taking a number and returning nothing
export default function Tabs({ index, setIndex }: { index: number; setIndex: (n: number) => void }) {
    return (
        <div>
            <button onClick={() => setIndex(0)}>Log in</button>
            <button onClick={() => setIndex(1)}>Register</button>
        </div>
    )
}