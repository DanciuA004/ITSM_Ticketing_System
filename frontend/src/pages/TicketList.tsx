import { useEffect, useState } from "react";
import NavButton from "../components/NavButton";
import TextField from "../components/TextField";
let ticketList = [{}]

/**
 * Getter function used for testing
 */
export function getTickets(){
    return ticketList;
}

/**
 * Default function to build webpage for /tickets/list pathway
 * @returns built webpage for /tickets/list pathway
 */
export default function TicketList() {

    /**
     * Fetches list of tickets from backend and formats json into unordered list
     * @returns Loading if list is loading, Error message if an error occurs or List of tickets if successful
     */
    function getList(){
        const [tickets, setTickets] = useState([{id: null, title: null, type: null, description: null, priority: null}]);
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

        {/* When fetch complete present fetched list */}
        return (
            <>
            <ul>
                {ticketArr.map((ticket) => (
                <li key={ticket.id}>{ticket.title}</li>
                ))}
            </ul>
            </>
        );
    }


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
                    <div>
                        <h2>List View</h2>
                        {getList()}
                    </div>

                    {/* Back to hub */}
                    <NavButton to="/hub" label="Go to the main hub" />
            </div>
        </div>
    );
}
