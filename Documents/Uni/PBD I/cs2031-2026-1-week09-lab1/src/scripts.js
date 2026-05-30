import { axiosGet } from "./api.js";
const form = document.getElementById("form");
form.addEventListener("submit", (event) => {
    event.preventDefault();
    const firstName = document.getElementById("firstname").value.trim();
    const lastName = document.getElementById("lastname").value.trim();
    const email = document.getElementById("email").value.trim();
    const phone = document.getElementById("phone").value.trim();
    const age = Number(document.getElementById("age").value.trim());
    const description = document.getElementById("description").value.trim();
    const password = document.getElementById("password")
        .value;
    const repeatPassword = document.getElementById("repeatPassword").value;
    if (firstName.length <= 3) {
        console.log("El nombre debe tener mas de 3 caracreres");
    }
    const emailRegex = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;
    if (!emailRegex.test(email)) {
        console.log("Formato de email incorrecto");
    }
    const formData = {
        firstName,
        lastName,
        email,
        phone,
        age,
        description,
        password,
        repeatPassword,
    };
    console.log("Datos del Formulario", formData);
    let output = document.getElementById("output");
    if (!output) {
        output = document.createElement("div");
        output.id = "output";
        document.querySelector("main").appendChild(output);
    }
    output.innerHTML = `
    <h2>DatosRegistrados</h2>
    <p><strong>Nombre: </strong> ${formData.firstName} ${formData.lastName}</p>
    <p><strong>Email: </strong> ${formData.email}</p>
    <p><strong>Phone: </strong> ${formData.phone}</p>
    <p><strong>Age: </strong> ${formData.age}</p>
    <p><strong>Descripcion: </strong> ${formData.description}</p>
    `;
    axiosGet();
});
