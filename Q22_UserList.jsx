// Q22 — React UserList: Bug Fix + Loading State
// ----------------------------------------------
// (a) The Bug:
//     useEffect(() => { ... });   <-- no dependency array!
//     Without a dependency array, the effect runs after EVERY render.
//     setUsers(data) inside it triggers a re-render, which triggers the
//     effect again → infinite fetch loop.
//
// (b) Fix:
//     Pass an empty array [] as the second argument to useEffect.
//     This tells React to run the effect only once, on mount.
//     useEffect(() => { ... }, []);
//
// (c) Loading state:
//     Add a `loading` state variable.  Set it true before fetching,
//     false after.  Conditionally render "Loading..." while true.

import { useState, useEffect } from "react";

function UserList() {
    const [users, setUsers]     = useState([]);
    const [loading, setLoading] = useState(true);   // (c) loading state

    useEffect(() => {
        setLoading(true);   // show spinner/message before fetch starts

        fetch('/api/users')
            .then(res => res.json())
            .then(data => {
                setUsers(data);
                setLoading(false);  // hide spinner once data arrives
            })
            .catch(err => {
                console.error("Failed to fetch users:", err);
                setLoading(false);
            });

    }, []);   // (b) FIXED: empty dependency array — runs only once on mount

    // (c) Show loading indicator while data is being fetched
    if (loading) {
        return <p>Loading...</p>;
    }

    return (
        <ul>
            {users.map(u => <li key={u.id}>{u.name}</li>)}
        </ul>
    );
}

export default UserList;
