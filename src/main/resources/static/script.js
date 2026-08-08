const API_URL = "/tasks";
let searchTimeout;

window.onload = function () {
    loadTasks();
};

async function loadTasks() {

    const response = await fetch(API_URL);
    const tasks = await response.json();

    displayTasks(tasks);
}


function displayTasks(tasks) {

    const taskList = document.getElementById("taskList");

    taskList.innerHTML = "";

    let completed = 0;

    if (tasks.length === 0) {

        taskList.innerHTML = `
            <p class="no-tasks">No tasks found.</p>
        `;

    }

    tasks.forEach(task => {

        if (task.completed) {
            completed++;
        }

        taskList.innerHTML += `
        <div class="task">

            <h4>${task.title}</h4>

            <p>${task.description}</p>

            <p>
                ${task.completed ? "✅ Completed" : "🟡 Pending"}
            </p>

            <div class="actions">

                <button class="completeBtn"
                        onclick="completeTask('${task._id}')">
                    ✔ Complete
                </button>

                <button class="editBtn"
                        onclick="editTask('${task._id}',
                                          '${task.title}',
                                          '${task.description}')">
                    ✏ Edit
                </button>

                <button class="deleteBtn"
                        onclick="deleteTask('${task._id}')">
                    🗑 Delete
                </button>

            </div>

        </div>
        `;
    });

    document.getElementById("totalTasks").innerText = tasks.length;
    document.getElementById("completedTasks").innerText = completed;
    document.getElementById("pendingTasks").innerText =
        tasks.length - completed;
}


async function addTask() {

    const title = document.getElementById("title").value;
    const description = document.getElementById("description").value;

    if (title.trim() === "") {
        alert("Enter task title");
        return;
    }

    await fetch(API_URL, {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify({

            title: title,
            description: description,
            completed: false

        })

    });

    document.getElementById("title").value = "";
    document.getElementById("description").value = "";

    loadTasks();
}


async function deleteTask(id) {

    await fetch("/tasks/" + id, {
        method: "DELETE"
    });

    loadTasks();
}


async function completeTask(id) {

    await fetch("/tasks/" + id, {
        method: "PUT"
    });

    loadTasks();
}


async function editTask(id, oldTitle, oldDescription) {

    const title = prompt("Edit Title", oldTitle);

    if (title === null) {
        return;
    }

    const description = prompt(
        "Edit Description",
        oldDescription
    );

    if (description === null) {
        return;
    }

    await fetch("/tasks/edit/" + id, {

        method: "PUT",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify({
            title: title,
            description: description
        })

    });

    loadTasks();
}


async function searchTasks() {

    clearTimeout(searchTimeout);

    searchTimeout = setTimeout(async () => {

        const keyword =
            document.getElementById("searchInput").value.trim();

        if (keyword === "") {
            loadTasks();
            return;
        }

        const response = await fetch(
            "/tasks/search?query=" +
            encodeURIComponent(keyword)
        );

        const tasks = await response.json();

        displayTasks(tasks);

    }, 300);
}