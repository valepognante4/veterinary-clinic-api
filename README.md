🐾 Sistema de Gestión de Clínica Veterinaria
Este proyecto es una REST API desarrollada con Java y Spring Boot para la gestión integral de una clínica veterinaria. Permite administrar la relación entre dueños y sus mascotas de manera profesional y escalable.

🚀 Despliegue en la Nube
La aplicación se encuentra desplegada y disponible para pruebas:

API URL: https://veterinary-clinic-api-production.up.railway.app

Base de Datos: MySQL alojada en Railway.

🐳 Docker & DevOps
Para asegurar que la aplicación funcione en cualquier entorno, el proyecto utiliza:

Contenerización: Se emplea Docker para empaquetar la aplicación junto con sus dependencias.

CI/CD: Despliegue continuo mediante la conexión directa entre GitHub y Railway.

Nixpacks: Configuración de un entorno de construcción optimizado con un Root Directory específico (/clinica_veterinaria).

🛠️ Tecnologías Utilizadas
Java 17 & Spring Boot 4.0.5.

Spring Data JPA para persistencia de datos.

MySQL como motor de base de datos relacional.

Postman para validación y pruebas de Endpoints.

📋 Endpoints Principales
Podés interactuar con la API usando las siguientes rutas:

👤 Gestión de Dueños
GET /duenio/traer: Lista todos los dueños registrados.

POST /duenio/crear: Registra un nuevo dueño enviando un JSON en el body.

🐶 Gestión de Mascotas
GET /mascotas/traer: Obtiene el listado completo de mascotas registrados.

POST /mascotas/crear: Guarda una nueva mascota en la base de datos.

GET /mascotas/traer-caniches: Filtra y devuelve solo las mascotas de raza Caniche.

📝 Ejemplo de Uso (Postman)
Para crear una mascota, enviá un POST a /mascotas/crear con el siguiente formato JSON:

JSON
{
    "nombre": "Firulais",
    "especie": "Perro",
    "raza": "Caniche",
    "color": "Blanco",
    "id_duenio": 2
}
👤 Autora
Valentina Pognante
