import { useEffect, useState } from "react";
import NavButton from "../components/NavButton";
import TextField from "../components/TextField";
let ticketList = [{id: 0, title:""}];
let filteredList = [{id: 0, title:""}];

/**
 * Getter function used for testing.
 */
export function getTickets(){
    return ticketList;
}

/**
 * Default function to build webpage for /tickets/list pathway.
 * @returns built webpage for /tickets/list pathway
 */
export default function TicketList() {
    
    /**
     * Fetches list of tickets from backend and formats json into unordered list.
     * @returns Loading if list is loading, Error message if an error occurs or List of tickets if successful
     */
    function getList(){
        const [tickets, setTickets] = useState([{id: 0, title: "", type: null, description: null, priority: null}]);
        const [state, setState] = useState(true);
        const [error, setError] = useState("");

        {/* part of code used from: https://dev.to/elfrontend/how-to-fetch-data-in-react-5-methods-compared-55nf */}

        {/* Fetch list of tickets from backend */}
        useEffect(() => {
            fetch('/api/tickets', {
                method: 'GET'
            })
            .then((res) => res.json())
            .then((data) => setTickets(data))
            .then(() => setState(false))
            .catch((err) => setError(err));
        }, []);

        {/* If fetch not done yet present loading */}
        if(state) {return <p>Loading List...</p>}

        {/* If error in fetch present error */}
        if(error != "") {return <p>Error: {error}</p>}

        let ticketArr = Object.values(tickets);
        ticketList = ticketArr;
        return (
            <ul>
            {ticketList.map((ticket) => (
            <li key={ticket.id}>{ticket.title}</li>
            ))}
            </ul>);
    }

    /**
     * Updates the displayed list of tickets depending on the user input of the search bar.
     * @param str The string input of the user in the search bar
     */
    function updateList(str: any){
        filteredList = ticketList.filter(ticket => ticket.title.toLowerCase().includes(str.toString().toLowerCase()));
        const list = document.getElementById("List");

        if(filteredList.length == 0){
            
        } else if (list != null){
            list.innerHTML = "";
            filteredList.forEach (ticket =>             
            {
            const li = document.createElement('li');
            li.textContent = ticket.title;
            list.appendChild(li);
            });
        }

    }

    // initialise the list of all tickets through one fetch
    let display = getList();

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
                        onChange={(e: any) => updateList(e)}
                    />

                    {/* Div to hold list of tickets */}
                    <div id="List" data-testid="List">
                       {display}
                    </div>

                    {/* Back to hub */}
                    <NavButton to="/hub" label="Go to the main hub" />
            </div>
        </div>
    );
}
