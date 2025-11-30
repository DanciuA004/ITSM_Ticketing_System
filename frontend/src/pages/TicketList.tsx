import TextField from "../components/TextField";

export default function TicketList() {

    return (
        <div>
            <div>
                <h1 className="text-3xl text-black">Ticket List</h1>
                
                    <TextField
                        id="search"
                        variant="outlined"
                        fullWidth
                        label="Search"
                    />

                    <div data-testid="List view">
                         
                    </div>

                    <button
                        type="button"
                        data-testid="button2"
                    >
                        Go to the main hub
                    </button>
            </div>
        </div>
    );
}
