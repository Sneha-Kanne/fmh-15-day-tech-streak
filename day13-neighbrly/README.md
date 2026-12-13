# Neighbrly

**Live deployment:** https://neighbrly.onrender.com/

Neighbrly is a web application for submitting and viewing neighbourhood issue reports.

## Features

- Submit issues with a title, description, category, location, and photo.
- All form fields, including the photo, are required.
- Supports JPG, PNG, and WEBP photos up to 3 MB.
- View community reports and their details.
- Search reports by title, location, or category.
- Filter reports by status.
- View total, in-progress, and resolved report counts.
- Switch between light and dark themes. Theme preference is saved in browser local storage.

New reports are saved with the status **Reported**.

## Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- HTML, CSS, JavaScript
- Maven
- Docker
- Render

## API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/issues` | Retrieve all issues |
| POST | `/api/issues` | Create an issue |
| DELETE | `/api/issues/{id}` | Delete an issue by ID |

## Run Locally

Requirements: Java 17 and PostgreSQL.

Create a PostgreSQL database named `neighbrly`, then run:

```bash
./mvnw spring-boot:run
```

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Database connection environment variables:

- `SPRING_DATASOURCE_URL`
- `SPRING_DATASOURCE_USERNAME`
- `SPRING_DATASOURCE_PASSWORD`

The application uses the `PORT` environment variable when provided, otherwise port `8080`.

## Deployment

Deployed on Render using Docker and PostgreSQL.

**Live URL:** https://neighbrly.onrender.com/