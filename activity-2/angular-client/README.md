# angular-client

Angular 22 front-end of Activity 2: products, customers, bills (with details) and a chat with the AI agent.

All calls go to `/api/...` on the dev server, which forwards them to the gateway on `localhost:8888`
(`proxy.conf.json`), so no CORS configuration is needed and it works the same in Codespaces.

```bash
npm install
npm start          # ng serve on http://localhost:4200
```

The gateway and the services must be running (see `../README.md`).
