import { useEffect, useState } from "react";
import NavButton from "../components/NavButton";
import TextField from "../components/TextField";
let ticketList = [{id: 0, title: "", type: null, description: null, priority: null}];
let filteredList = [{id: 0, title: "", type: null, description: null, priority: null}];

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
            <table>
            <tr>
                <th>Title</th>
                <th>Type</th>
                <th>Priority</th>
            </tr>
            {ticketList.map((ticket) => (
            <><tr><th>{ticket.title}</th><th>{ticket.type}</th><th>{ticket.priority}</th></tr></>
            ))}
            </table>
            );
    }

    /**
     * Updates the displayed list of tickets depending on the user input of the search bar.
     * @param str The string input of the user in the search bar
     */
    function updateList(str: any){
        filteredList = ticketList.filter(ticket => ticket.title.toLowerCase().includes(str.toString().toLowerCase()));
        const list = document.getElementById("List");
        const table = document.createElement('table');

        let row = document.createElement('tr');
        let title = document.createElement('th');
        let type = document.createElement('th');
        let priority = document.createElement('th');
        title.textContent = "Title";
        type.textContent = "Type";
        priority.textContent = "Priority"

        row.appendChild(title);
        row.appendChild(type);
        row.appendChild(priority);

        table.appendChild(row);

        if(filteredList.length == 0 && list != null){
            const notFound = document.createElement('p');
            notFound.textContent = "No tickets found";
            list.innerHTML = "";
            list.append(notFound);
            
        } else if (list != null){
            list.innerHTML = "";
            filteredList.forEach (ticket =>             
            {
            row = document.createElement('tr');
            title = document.createElement('th');
            type = document.createElement('th');
            priority = document.createElement('th');

            title.textContent = ticket.title;
            type.textContent = ticket.type;
            priority.textContent = ticket.priority;

            row.appendChild(title);
            row.appendChild(type);
            row.appendChild(priority);

            table.appendChild(row);
            });
            list.appendChild(table);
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
