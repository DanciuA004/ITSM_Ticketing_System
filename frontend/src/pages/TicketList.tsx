import NavButton from "../components/NavButton";
import TextField from "../components/TextField";

export default function TicketList() {

    return (
        <div>
            <div>
                <h1 className="text-3xl text-black">Ticket List</h1>
                
                    {/* Search Bar */}
                    <TextField
                        id="search"
                        variant="outlined"
                        fullWidth
                        label="Search"
                    />

                    {/* Div to hold list of tickets */}
                    <div data-testid="List view">
                         
                    </div>

                    {/* Back to hub */}
                    <NavButton to="/hub" label="Go to the main hub" />
            </div>
        </div>
    );
}
