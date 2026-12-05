# Helicopter Maintenance — Frontend (Milestone 1)

Angular 10 front end for the helicopter maintenance (MRO) system.
It talks to the backend at `/api` (see `proxy.conf.json` for local dev,
`nginx.conf` for Docker).

## Screens

- **Unit Items** (`/`) — searchable list of helicopters; click a row for detail.
- **Unit Item Detail** (`/unit-items/:id`) — summary card, assembly tree,
  maintenance programs, and Log Book / Historical tabs.
- **Defects** (`/defects`) — defect list plus a Recurring Defects section.
- **Work Orders** (`/work-orders`) — work order list.

## Run locally (development)

Requires Node 14 and npm (Angular 10 does not support newer Node versions).

```bash
npm install
npm start
```

Then open http://localhost:4200. API calls to `/api` are proxied to
http://localhost:8080, where the backend is expected to run.

## Build

```bash
npm run build
```

Output goes to `dist/heli-maintenance`.

## Run with Docker

```bash
docker build -t heli-maintenance-frontend .
docker run -p 80:80 heli-maintenance-frontend
```

The nginx container serves the built app and proxies `/api` to the
`backend` service on port 8080 (run it on the same Docker network as the
backend, e.g. via docker-compose with a service named `backend`).
