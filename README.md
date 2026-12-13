cd /workspaces/linux-toolkit

cat > README.md <<'EOF'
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

Neighbrly is a web application for submitting and viewing neighbourhood issue reports.

### Features

- Submit issues with a title, description, category, location, and photo.
- View submitted community reports.
- Search reports by title, location, or category.
- Filter reports by status.
- View report counts.
- Switch between light and dark themes.

New reports are saved with the status **Reported**.

### Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- HTML, CSS, JavaScript
- Maven
- Docker
- Render

### API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/issues` | Retrieve all issues |
| POST | `/api/issues` | Create an issue |
| DELETE | `/api/issues/{id}` | Delete an issue by ID |

Project folder: `day13-neighbrly`

## Repository Structure

Each day's work is organized in its own folder. Project-specific instructions and details are documented in the respective folder's README.

## Progress

Completed and documented work: Days 1-13.
EOF

