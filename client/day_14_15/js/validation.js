function login() {

    let username = document.getElementById("loginUsername").value.trim();
    let password = document.getElementById("loginPassword").value;

    // Validate username
    if (username === "") {
        if (typeof alert === "function") {
            alert("Username should not be empty");
        }
        return false;
    }

    // Validate password
    if (password.trim() === "") {
        if (typeof alert === "function") {
            alert("Password should not be empty");
        }
        return false;
    }

    console.log(`Login clicked. Username: ${username}, Password: ${password}`);

    return true;
}


function register() {

    let name = document.getElementById("registerName").value.trim();
    let email = document.getElementById("registerEmail").value.trim();
    let username = document.getElementById("registerUsername").value.trim();
    let password = document.getElementById("registerPassword").value;

    // Check empty fields
    if (name === "" || email === "" || username === "" || password.trim() === "") {
        if (typeof alert === "function") {
            alert("All fields are mandatory");
        }
        return false;
    }

    // Validate email format
    let emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

    if (!emailRegex.test(email)) {
        if (typeof alert === "function") {
            alert("Enter a valid email address");
        }
        return false;
    }

    // Validate username (no special characters)
    let usernameRegex = /^[a-zA-Z0-9]+$/;

    if (!usernameRegex.test(username)) {
        if (typeof alert === "function") {
            alert("Username should not contain special characters");
        }
        return false;
    }

    // Validate password
    let passwordRegex = /^(?=.*[A-Z])(?=.*[0-9]).{8,}$/;

    if (!passwordRegex.test(password)) {
        if (typeof alert === "function") {
            alert("Password must contain at least 8 characters, one capital letter and one number");
        }
        return false;
    }

    console.log(`Register clicked. Name: ${name}, Email: ${email}, Username: ${username}, Password: ${password}`);

    return true;
}

if (typeof module !== "undefined") {
    module.exports = { login, register };
}