import { useEffect, useState } from "react";
import NavButton from "../components/NavButton";
import { DataGrid } from "@mui/x-data-grid/DataGrid";
import Paper from "@mui/material/Paper";
let ticketList = [{ id: 0, title: "", type: null, description: null, priority: null, category: null, endUser: null }];

/**
 * Getter function used for testing.
 */
export function getTickets() {
    return ticketList;
}

/**
 * Default function to build webpage for /tickets/list pathway.
 * @returns built webpage for /tickets/list pathway
 */
export default function TicketList() {

    /**
     * Fetches list of tickets from backend and formats json into table for webpage.
     * @returns Loading if list is loading, Error message if an error occurs or table of tickets.
     */
    function getList() {
        const [tickets, setTickets] = useState([{ id: 0, title: "", type: null, description: null, priority: null, category: null, endUser: null }]);
        const [state, setState] = useState(true);
        const [error, setError] = useState("");

        {/* part of code used from: https://dev.to/elfrontend/how-to-fetch-data-in-react-5-methods-compared-55nf */ }

        {/* Fetch list of tickets from backend */ }
        useEffect(() => {
            fetch('/api/tickets', {
                method: 'GET'
            })
                .then((res) => res.json())
                .then((data) => setTickets(data))
                .then(() => setState(false))
                .catch((err) => setError(err));
        }, []);

        /* { If fetch not done yet present loading } */
        if (state) { return "Loading Tickets" }

        /* { If error in fetch present error } */
        if (error != "") { return "Error: ${error}" }

        let ticketArr = Object.values(tickets);
        ticketList = ticketArr;

        const list = document.getElementById("List");
        let width = list?.offsetWidth;

        if (width == null) {
            width = 130;
        }

        /* { Some code below used from : https://mui.com/material-ui/react-table/ } */

        const columns = [
            { field: 'id', headerName: 'ID', width: 70 },
            { field: 'title', headerName: 'Title', width: (width - 75) / 5 },
            { field: 'type', headerName: 'Type', width: (width - 75) / 5 },
            { field: 'priority', headerName: 'Priority', width: (width - 75) / 5 },
            { field: 'endUser', headerName: 'End User', width: (width - 75) / 5 },
            { field: 'category', headerName: 'Category', width: (width - 75) / 5 }
        ];

        const rows = ticketList;
        const paginationModel = { page: 0, pageSize: 5 };

        try {
            return (
                <Paper sx={{ height: 400, width: '100%', textAlign: "center", alignContent: "center" }}>
                    <DataGrid
                        rows={rows}
                        columns={columns}
                        initialState={{ pagination: { paginationModel } }}
                        pageSizeOptions={[5, 10]}
                        sx={{ border: 0 }}
                        disableRowSelectionOnClick
                        text-align="center"
                    />
                </Paper>
            )
        } catch (error) {
            return <p>Error has occurred</p>
        }

    }

    // initialise the list of all tickets through one fetch
    let display = getList();

    return (
        <div className="flex flex-col min-w-screen min-h-screen items-center bg-purple-100 p-6">
            <div className="self-center items-center w-5/6 items-center rounded-2xl bg-white m-6 p-6">

                <h1 className="space-y-2 text-center text-3xl text-black">Ticket List</h1>
                <div id="List" data-testid="List" className="self-auto items-center text-center py-6">
                    {display}
                </div>

                {/* Back to hub */}
                <div className="self-auto text-center">
                    <NavButton to="/hub" label="Go to the main hub" />
                </div>
            </div>
        </div>
    );
}
