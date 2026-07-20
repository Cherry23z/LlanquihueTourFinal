![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)

# 🧠 Evaluación Final Transversal – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto

- **Nombre completo:** Gustavo Ignacio Valencia Muñoz
- **Sección:** Desarrollo Orientado a Objetos I
- **Carrera:** Analista Programador
- **Sede:** Sede Online

---

## 📘 Descripción general del sistema

Este proyecto corresponde a la Evaluación Final Transversal de la asignatura *Desarrollo Orientado a Objetos I*.

El sistema fue desarrollado en Java y permite administrar una agencia de turismo llamada **Llanquihue Tour final ** mediante un menú por consola.

Durante el desarrollo se aplicaron los principales conceptos de Programación Orientada a Objetos, como encapsulamiento, herencia, composición, interfaces, excepciones personalizadas y el uso de colecciones dinámicas (`ArrayList`), además de una estructura organizada por paquetes para facilitar el mantenimiento del código.

---

## 🧱 Estructura general del proyecto

```text
📁 src/
├── app/
│   └── Main.java
│
├── model/
│   ├── Persona.java
│   ├── Cliente.java
│   ├── GuiaTuristico.java
│   ├── Proveedor.java
│   ├── Direccion.java
│   ├── Tour.java
│   └── Reserva.java
│
├── service/
│   ├── AgenciaService.java
│   └── LectorArchivos.java
│
├── interfaces/
│   └── Registrable.java
│
├── exceptions/
│   └── RutInvalidoException.java
│
└── utils/
    └── ValidadorRut.java

📁 data/
├── clientes.txt
├── guias.txt
├── proveedores.txt
└── tours.txt
```

---

## ⚙️ Funcionalidades principales

- Registro de clientes.
- Registro de guías turísticos.
- Registro de proveedores.
- Registro de tours.
- Registro de reservas.
- Visualización de clientes registrados.
- Visualización de tours registrados.
- Visualización de reservas registradas.
- Visualización de objetos mediante la interfaz `Registrable`.
- Lectura de información desde archivos de texto.
- Gestión de información utilizando `ArrayList`.

---

## 💡 Conceptos de Programación Orientada a Objetos aplicados

- Encapsulamiento.
- Herencia.
- Composición.
- Polimorfismo.
- Interfaces.
- Excepciones personalizadas.
- Colecciones (`ArrayList`).
- Organización del proyecto mediante paquetes.

---

## ⚙️ Instrucciones para clonar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

```bash
git clone https://github.com/Cherry23z/LlanquihueTourFinal.git
```

2. Abre el proyecto en IntelliJ IDEA.

3. Ejecuta el archivo `Main.java` ubicado en el paquete `app`.

4. Utiliza el menú del sistema para registrar clientes, guías, proveedores, tours y reservas.

---

**Repositorio GitHub:** https://github.com/Cherry23z/LlanquihueTourFinal

**Fecha de entrega:** 19 de Julio 2026

---

© Duoc UC | Escuela de Informática y Telecomunicaciones