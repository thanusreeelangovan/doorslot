# DoorSlot production-readiness checklist

This is the release checklist. A checked item must be backed by a working implementation and a test or provider configuration, not just a code stub.

## In the initial scaffold
- [x] GitHub Actions CI workflow for backend and frontend
- [x] Java 21 / Spring Boot backend skeleton
- [x] React / TypeScript frontend skeleton
- [x] Backend API health endpoint
- [x] Default-deny API authorization rule (health endpoints are public)
- [x] Initial backend MVC/security tests
- [x] Initial frontend smoke/regression component test
- [x] PostgreSQL local development service
- [x] Environment variable templates; no credentials committed
- [x] Initial dependency vulnerability audit step in CI
- [ ] Verify the first CI run and fix any failures
- [x] Define initial society, apartment, user, parcel, slot, booking and custody-event entities
- [x] Add Flyway-managed PostgreSQL schema and tenant-consistency constraints
- [x] Add repository layer and pessimistic locking query for delivery-slot reservation
- [x] Implement transactional delivery booking service with resident/apartment ownership checks
- [x] Add unit tests for slot capacity and delivery booking rules

## Before public beta
- [ ] Replace temporary HTTP Basic authentication with JWT-based authentication and refresh-token rotation
- [ ] Add unit, integration, API smoke and regression test suites for business workflows
- [ ] Add endpoint authorization matrix tests for every role and tenant boundary
- [ ] Add rate limiting and abuse protection
- [ ] Add email verification and password reset flows
- [ ] Add account deletion and data export/deletion workflow
- [ ] Add database migrations and constraints
- [ ] Test slot-capacity concurrency and transaction rollback
- [ ] Add parcel custody audit trail and OTP handover verification
- [ ] Add meaningful 404, 500, empty, loading and offline states
- [ ] Accessibility review and keyboard/screen-reader testing
- [ ] Responsive testing on mobile, tablet and desktop
- [ ] Slow-network and offline testing
- [ ] Add privacy policy, terms and appropriate cookie consent
- [ ] Add sitemap, robots.txt, canonical metadata and structured data after domain selection
- [ ] Add Open Graph image and favicon
- [ ] Add email sender domain authentication (SPF, DKIM, DMARC) if sending domain email

## Before production
- [ ] Provision separate staging and production environments
- [ ] Configure custom domain and verify SSL
- [ ] Configure secrets in deployment provider, rotate any exposed credentials
- [ ] Configure structured logs, error tracking and performance monitoring
- [ ] Configure uptime checks, alert routing and incident ownership
- [ ] Configure analytics with privacy controls and retention limits
- [ ] Configure database backups and complete a documented restore drill
- [ ] Configure spend limits / billing alerts where provider supports them
- [ ] Define rollback procedure and verify a rollback in staging
- [ ] Run dependency and container image audits
- [ ] Run production smoke tests after deployment
- [ ] Run cross-browser/device and throttled-network tests

## Not applicable to the current product
DoorSlot does not currently call an LLM or other model API. Prompt-injection evaluations, token/context overflow handling and model-provider fallback are therefore not applicable. Revisit only if an AI feature is intentionally added.

## Deployment target
- Frontend: Vercel
- Backend: Render
- Database: managed PostgreSQL
- CI: GitHub Actions

Provider-specific monitoring, backup, restore, billing and rollback configuration cannot be marked complete until the actual hosting accounts and environments are connected.
