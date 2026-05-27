// Q21 — loadUsers(): fetch GET /api/users and render into the DOM
// ----------------------------------------------------------------

async function loadUsers() {
    try {
        const response = await fetch('/api/users');

        // Check if the HTTP response status is 2xx
        if (!response.ok) {
            throw new Error(`Server error: ${response.status} ${response.statusText}`);
        }

        const users = await response.json();   // parse JSON array of user objects

        const list = document.getElementById('user-list');
        list.innerHTML = '';   // clear any previous content

        // Render each user's name as a <li> inside the <ul>
        users.forEach(user => {
            const li = document.createElement('li');
            li.textContent = user.name;
            list.appendChild(li);
        });

    } catch (error) {
        // Show error message in the <p id="error"> element
        const errorPara = document.getElementById('error');
        errorPara.textContent = `Failed to load users: ${error.message}`;
    }
}

// Call on page load
loadUsers();
