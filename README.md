# BackEnd
A backend service for **QuickShip** a proyect done for school.

## Overview
Serves REST APIs for envios management, estados de envio, asignacion de este y procesado.
Exposes endpoints for consumption by frontend or other services

## Technologies & Tools
- Java
- Spring Framework (Spring Boot)
- Postgresql
- Hibernate
- Lombok

## How to Run the App

### Prerequisites

- Java JDK 11 or higher installed
- PostgreSQL database up and running
- Maven or Gradle installed (depending on the build tool used by the project)
- Properly configured environment variables for database connection:
  - `DB_HOST`
  - `DB_PORT`
  - `DB_NAME`
  - `DB_USER`
  - `DB_PASSWORD`

### Steps to Run

1. **Clone the repository**
```bash
   git clone https://github.com/alvaro-ronco/backEnd.git
```

2. **Run the project**
    - Using an IDE run the *QuickShipApplication.java* file located at *src/main/java/com/daw/quickShip*. 
    - Build the application and execute the *.java* file that will be generated.
    - Build the application using Docker.

3. **Access the application**
By default, the Spring Boot app runs on port 8080. Open your browser and go to:

```text
http://localhost:8080
```

## Api Docummentation.
When running the app, you can access *http://localhost:8080/swagger-ui/index.html* to see the documentation related to the project.