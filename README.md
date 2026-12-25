# DoorSlot

**Your parcel. Your time. Your doorstep.**

DoorSlot is a society-focused parcel receiving and scheduled doorstep-delivery platform. It helps residents schedule parcel handovers while society administrators and delivery personnel manage custody, assignments and delivery status.

## Architecture

- **Frontend:** React + TypeScript + Vite, deployed on Vercel
- **Backend:** Java 21 + Spring Boot + Maven, deployed on Render
- **Database:** PostgreSQL
- **CI:** GitHub Actions
- **Local development:** Docker Compose

## Repository layout

- `backend/` Spring Boot REST API
- `frontend/` React application
- `.github/workflows/` automated build and test pipelines
- `docker-compose.yml` local PostgreSQL
- `docs/production-readiness.md` release and operations checklist

## Local development

### Requirements

- Java 21
- Maven 3.9+
- Node.js 22+
- Docker Desktop or Docker Engine with Compose

### Start PostgreSQL

```bash
docker compose up -d db
```

### Run the backend

```bash
cd backend
mvn spring-boot:run
```

The health endpoint is available at `http://localhost:8080/api/v1/health`.

### Run the frontend

```bash
cd frontend
npm install
npm run dev
```

The Vite development server runs at `http://localhost:5173`.

## Quality gates

Pull requests run backend tests, frontend type checks, frontend tests, production builds and a dependency vulnerability audit. The initial suite is deliberately small; feature-specific unit, integration, authorization, smoke and regression tests are added with each workflow.

## Important

DoorSlot is a scheduling and custody-management tool. It does not claim partnerships with courier companies unless an integration is formally established. Demo data and simulated notifications must be clearly identified as such.

Never commit secrets. Copy `backend/.env.example` and `frontend/.env.example` for local configuration. Use deployment-provider secret stores for staging and production.
