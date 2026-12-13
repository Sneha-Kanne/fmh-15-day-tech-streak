# Neighbrly

**Live application:** https://neighbrly.onrender.com/

Neighbrly is a neighbourhood issue reporting web application built to help residents submit local problems and browse community reports.

## Features

- Submit a report with a title, description, category, location, and photo.
- All report fields, including the photo, are required.
- Accepts JPG, PNG, and WEBP photos up to 3 MB.
- View community-submitted reports and their details.
- Search reports by title, location, or category.
- Filter reports by status: Reported, In Progress, and Resolved.
- View total, in-progress, and resolved report counts.
- Switch between light and dark themes, with the selected theme saved in browser local storage.

Newly submitted reports are saved with the status **Reported**.

## Tech Stack

- Backend: Java 17, Spring Boot, Spring Data JPA
- Database: PostgreSQL
- Frontend: HTML, CSS, JavaScript
- Build: Maven
- Deployment: Docker and Render

## API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/issues` | Retrieve all issue reports |
| POST | `/api/issues` | Submit a new issue report |
| DELETE | `/api/issues/{id}` | Delete an issue report by ID |

## Run Locally

Requirements: Java 17 and PostgreSQL.

1. Create a PostgreSQL database named `neighbrly`.
2. Configure these environment variables:

   - `SPRING_DATASOURCE_URL`
   - `SPRING_DATASOURCE_USERNAME`
   - `SPRING_DATASOURCE_PASSWORD`

3. Start the application.

macOS/Linux:

```bash
./mvnw spring-boot:run