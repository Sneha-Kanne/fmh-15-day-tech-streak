# Future Makers Hub - 15-Day Tech Streak

This repository contains my work and projects completed as part of the Future Makers Hub 15-Day Tech Streak.

## Daily Activities

| Day | Activity | Folder |
|---|---|---|
| 1 | Git and GitHub | `day1-git-github` |
| 2 | Linux and Bash Toolkit | `day2-git-practice` |
| 3 | Prompt Engineering | `day3-prompt-toolkit` |
| 4 | AI Coding Tools | `day4-ai-tools` |
| 5 | Java Basics | `day5-java-basics` |
| 6 | SQL and Databases | `day6-sql-project` |
| 7 | REST APIs | `day7-api-explorer` |
| 8 | Spring Boot REST API | `day8-spring-boot` |
| 9 | Spring Boot with Database | `day9-spring-database` |
| 10 | Testing and CI/CD | `day10-testing-cicd` |
| 11 | Docker and Cloud Deployment | `day11-docker-deployment` |
| 12 | Plan with AI - Neighbrly Project Plan | `day12-neighbrly-project-plan` |
| 13 | Neighbrly - Civic Issue Reporting Application | `day13-neighbrly` |

## Day 11 - Live Deployment

**Application:** FMH Task Manager

- Base URL: https://fmh-taskmanager.onrender.com
- API Endpoint: https://fmh-taskmanager.onrender.com/api/tasks

## Day 12 - Project Planning

**Project:** Neighbrly

Created an AI-assisted project plan covering the problem, proposed features, technology stack, development roadmap, and the role of AI in planning.

Folder: `day12-neighbrly-project-plan`

## Day 13 - Neighbrly

**Live Application:** https://neighbrly.onrender.com/

Neighbrly is a neighbourhood issue reporting web application. Residents can submit local issues with photos and browse reports from the community.

### Features

- Submit reports with a title, description, category, location, and required photo.
- Accept JPG, PNG, and WEBP images up to 3 MB.
- Browse and search community reports.
- Filter reports by Reported, In Progress, and Resolved status.
- View total, in-progress, and resolved report counts.
- Switch between light and dark themes, with the preference saved in the browser.

New reports are saved with the status **Reported**.

### Tech Stack

- Java 17 and Spring Boot
- Spring Data JPA and PostgreSQL
- HTML, CSS, and JavaScript
- Maven and Docker
- Render deployment

### API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/issues` | Retrieve all issue reports |
| POST | `/api/issues` | Submit a new issue report |
| DELETE | `/api/issues/{id}` | Delete an issue report by ID |

Project folder: `day13-neighbrly`

For setup instructions and project details, see the [Day 13 README](day13-neighbrly/README.md).

## Repository Structure

Each day's work is organized in its own folder. Project-specific instructions and details are documented in the respective folder's README.

## Progress

Completed and documented work: Days 1-13.
