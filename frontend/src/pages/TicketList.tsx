import NavButton from "../components/NavButton";
import TextField from "../components/TextField";

export async function getList() {
    console.log("Hello");
    const response = await fetch('/api/tickets', {
        method: 'GET',
    });

    if(!response.ok){
        return (
        <li key='1'>
            List cannot render
        </li>
        )
    } else {
        const result = Object.values(response.json());
        console.log(result);
        
        const display = (result).map(item => 
            <li key={item.id}>
                {item.title}
            </li>
        )
        return display;
    }
    
}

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
                        {getList()}
                    </div>

                    {/* Back to hub */}
                    <NavButton to="/hub" label="Go to the main hub" />
            </div>
        </div>
    );
}
