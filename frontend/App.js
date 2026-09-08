// The base URL of your running Spring Boot app.
// const, because this value never changes once the page loads.
const API_URL = "http://localhost:8080/cars";

// Grab references to the HTML elements we'll need to update.
// These are NOT copies of the data — they're live references to
// the actual elements sitting in index.html.
const carListEl = document.getElementById("car-list");
const statusEl = document.getElementById("status");
const refreshBtn = document.getElementById("refresh-btn");

// This function fetches all cars from the API and displays them.
// "async" means this function can use "await" inside it to pause
// and wait for something slow (like a network request) without
// freezing the whole page while it waits.
async function loadCars() {
    statusEl.textContent = "Loading...";
    statusEl.classList.remove("error");

    try {
        // fetch() sends an HTTP request. By default, fetch() sends a GET
        // request — same idea as your browser hitting a URL, just done
        // from JavaScript instead of typing into the address bar.
        const response = await fetch(API_URL);

        // fetch() does NOT throw an error for a bad status code (404, 500).
        // It only throws if the network request itself fails entirely
        // (e.g. server isn't running). So we check response.ok ourselves.
        if (!response.ok) {
            throw new Error(`Server responded with status ${response.status}`);
        }

        // The response body arrives as raw text/JSON. .json() reads it
        // and parses it into an actual JavaScript array/object —
        // conceptually the same deserialization step Jackson does in Java,
        // just happening on the browser side instead.
        const cars = await response.json();

        renderCars(cars);
        statusEl.textContent = `Loaded ${cars.length} car(s).`;
    } catch (error) {
        // If anything above failed — network issue, bad status, bad JSON —
        // we land here instead of crashing the page.
        statusEl.textContent = `Failed to load cars: ${error.message}`;
        statusEl.classList.add("error");
        console.error(error);
    }
}

// Takes the array of car objects and builds HTML to display them.
function renderCars(cars) {
    // Clear whatever was there before, so we don't just keep appending
    // duplicates every time this runs.
    carListEl.innerHTML = "";

    if (cars.length === 0) {
        carListEl.innerHTML = `<p class="empty">No cars in the fleet yet.</p>`;
        return;
    }

    // .forEach runs the given function once for every car in the array —
    // conceptually the same as your Java for-each loop:
    // for (Car car : fleet) { ... }
    cars.forEach((car) => {
        const card = document.createElement("div");
        card.className = "car-card";

        // Template literals (the backtick string below) let you embed
        // variables directly inside a string using ${...} — this is
        // roughly equivalent to Java's "Make: " + car.getMake(), just
        // with cleaner syntax for mixing text and variables.
        card.innerHTML = `
      <div class="car-main">
        <span class="car-name">${car.make} ${car.model} (${car.yearMade})</span>
        <span class="car-meta">${car.numSeats} seats · Fuel ${car.fuelLevel}%</span>
      </div>
      <span class="car-stat">${car.tripCounter} trips</span>
    `;

        carListEl.appendChild(card);
    });
}
//referencing the 5 inputs created
const addCarForm = document.getElementById("add-car-form");
addCarForm.addEventListener("submit", async (event) => {
    event.preventDefault(); //stops form from reloading page automatically
    const inputValues = {
        make: addMake.value,
        model: addModel.value,
        yearMade: Number(addYear.value),
        fuelLevel: Number(addFuelLevel.value),
        numSeats: Number(addNumSeats.value)
    };
    try {
        const response = await fetch(API_URL, {
            method: "POST",
            headers: {
                "Content-Type": "application/json" //parse in json
            },
            body: JSON.stringify(inputValues)
        });
        if (!response.ok) {
            throw new Error(`Server responded with status ${response.status}`);
        }
        statusEl.textContent = "Car added successfully";
        statusEl.classList.remove("error");
        loadCars();
        addCarForm.reset();

    } catch(error) {
        statusEl.textContent = `Failed to submit cars ${error.message}`;
        statusEl.classList.add("error");
        console.error(error);
    }
})



const addMake = document.getElementById("make");
const addModel = document.getElementById("model");
const addYear = document.getElementById("yearMade");
const addFuelLevel = document.getElementById("fuelLevel");
const addNumSeats = document.getElementById("numSeats");

// Wire up the refresh button to re-run loadCars() when clicked.
refreshBtn.addEventListener("click", loadCars);

// Run once automatically when the page first loads.
loadCars();