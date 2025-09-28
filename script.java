const taskInput = document.getElementById("taskInput");
const addTaskBtn = document.getElementById("addTaskBtn");
const taskList = document.getElementById("taskList");
const progressBar = document.getElementById("progressBar");
const progressText = document.getElementById("progressText");

// Load tasks from local storage
let tasks = JSON.parse(localStorage.getItem("tasks")) || [];

function renderTasks() {
  taskList.innerHTML = "";
  tasks.forEach((task, index) => {
    const li = document.createElement("li");
    li.className = task.completed ? "completed" : "";
    
    li.innerHTML = `
      <span>${task.text}</span>
      <div>
        <button class="edit" onclick="editTask(${index})">Edit</button>
        <button onclick="toggleTask(${index})">${task.completed ? "Undo" : "Done"}</button>
        <button class="delete" onclick="deleteTask(${index})">Delete</button>
      </div>
    `;
    taskList.appendChild(li);
  });

  updateProgress();
  localStorage.setItem("tasks", JSON.stringify(tasks));
}

function addTask() {
  const text = taskInput.value.trim();
  if (text === "") return;

  tasks.push({ text, completed: false });
  taskInput.value = "";
  renderTasks();
}

function editTask(index) {
  const newText = prompt("Edit task:", tasks[index].text);
  if (newText !== null && newText.trim() !== "") {
    tasks[index].text = newText.trim();
    renderTasks();
  }
}

function toggleTask(index) {
  tasks[index].completed = !tasks[index].completed;
  renderTasks();
}

function deleteTask(index) {
  tasks.splice(index, 1);
  renderTasks();
}

function updateProgress() {
  if (tasks.length === 0) {
    progressBar.style.width = "0%";
    progressText.textContent = "0% completed";
    return;
  }

  const completedTasks = tasks.filter(task => task.completed).length;
  const percentage = Math.round((completedTasks / tasks.length) * 100);
  progressBar.style.width = percentage + "%";
  progressText.textContent = `${percentage}% completed`;
}

addTaskBtn.addEventListener("click", addTask);
window.addEventListener("load", renderTasks);
