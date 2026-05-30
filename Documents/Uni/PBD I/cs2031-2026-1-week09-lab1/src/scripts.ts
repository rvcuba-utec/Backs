import { axiosGet, axiosPost, axiosPut, axiosDelete } from "./api.js";

interface StudentForm {
  firstName: string;
  lastName: string;
  age: number;
  email: string;
  phone: string;
  description: string;
  password: string;
  repeatPassword: string;
}

const form = document.getElementById("form") as HTMLFormElement;

form.addEventListener("submit", (event: SubmitEvent) => {
  event.preventDefault();
  const firstName = (
    document.getElementById("firstname") as HTMLInputElement
  ).value.trim();

  const lastName = (
    document.getElementById("lastname") as HTMLInputElement
  ).value.trim();

  const email = (
    document.getElementById("email") as HTMLInputElement
  ).value.trim();

  const phone = (
    document.getElementById("phone") as HTMLInputElement
  ).value.trim();

  const age = Number(
    (document.getElementById("age") as HTMLInputElement).value.trim(),
  );

  const description = (
    document.getElementById("description") as HTMLInputElement
  ).value.trim();

  const password = (document.getElementById("password") as HTMLInputElement)
    .value;

  const repeatPassword = (
    document.getElementById("repeatPassword") as HTMLInputElement
  ).value;

  if (firstName.length <= 3) {
    console.log("El nombre debe tener mas de 3 caracreres");
  }
  const emailRegex = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;

  if (!emailRegex.test(email)) {
    console.log("Formato de email incorrecto");
  }

  const formData: StudentForm = {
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
    document.querySelector("main")!.appendChild(output);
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
