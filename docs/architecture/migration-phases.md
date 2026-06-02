# Migration phases (strangler fig)

1. **Facade / API gateway** — route traffic to new service boundaries without moving data yet.
2. **Contract-first** — extract OpenAPI/proto; publish consumer contracts before code moves.
3. **Extract implementations** — move packages per bounded context; keep shared DB until outbox/events exist.
4. **Data decomposition** — split schemas with dual-write or outbox; retire shared tables last.
