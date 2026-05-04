# 🧠 ResumeIQ

AI-powered resume analysis using Spring Boot, React, MySQL and Google Gemini (Free API).

## Project Structure

```
ResumeIQ/
├── ResumeIQ_Backend/       → Spring Boot application
└── ResumeIQ_Frontend/      → React + Vite application
```

## Quick Start

### Step 1 — Get Free Gemini API Key
1. Go to https://aistudio.google.com
2. Sign in with Google account
3. Click "Get API Key" → "Create API key"
4. Copy the key (starts with AIza...)

### Step 2 — Setup MySQL Database
Run this in MySQL Workbench or terminal:
```sql
CREATE DATABASE resumeiq CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### Step 3 — Configure Backend
Open ResumeIQ_Backend/src/main/resources/application.properties:
- Comment out the H2 lines
- Uncomment the MySQL lines
- Set your MySQL username, password
- Set your Gemini API key

### Step 4 — Run Backend
```bash
cd ResumeIQ_Backend

# Mac/Linux
export GEMINI_API_KEY=AIza-your-key-here
./mvnw spring-boot:run

# Windows
set GEMINI_API_KEY=AIza-your-key-here
mvnw.cmd spring-boot:run
```
Backend runs at: http://localhost:8080

### Step 5 — Run Frontend
```bash
cd ResumeIQ_Frontend
npm install
npm run dev
```
Frontend runs at: http://localhost:5173

## API Endpoints

| Method | Endpoint               | Auth | Description         |
|--------|------------------------|------|---------------------|
| POST   | /api/auth/register     | No   | Register new user   |
| POST   | /api/auth/login        | No   | Login, get JWT      |
| POST   | /api/resumes/analyze   | Yes  | Upload & analyze    |
| GET    | /api/resumes/history   | Yes  | Past analyses       |
| GET    | /api/job-roles         | Yes  | List job roles      |
| POST   | /api/job-roles         | Yes  | Create job role     |

## Tech Stack

| Layer    | Technology                  |
|----------|-----------------------------|
| Backend  | Java 17, Spring Boot 3.2    |
| Frontend | React 18, Vite, Recharts    |
| Database | MySQL 8                     |
| AI       | Google Gemini 1.5 Flash (Free) |
| Auth     | JWT (Spring Security)       |
| Parsing  | Apache PDFBox, Apache POI   |
