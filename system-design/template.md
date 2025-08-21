# System Design Template

## 1. Requirements
- Functional:
- Non-functional:
    - Availability target:
    - Latency SLO:
    - Scale (RPS / TPS):

## 2. High-level architecture
- Clients → API Gateway → Services → Datastores → Async pipelines
- Draw a diagram (PlantUML / text) and list trade-offs.

## 3. Data model
- Entities, relationships, partition keys, indexes.

## 4. Components
- Service boundaries, contracts, rate limits, backpressure.

## 5. Scaling & reliability
- Sharding, caching, idempotency, retries with jitter, DLQs, circuit breakers.

## 6. Observability
- Metrics, logs, traces; SLI/SLO; dashboards & alerts.

## 7. Risks & next steps
- Bottlenecks, failure modes, phased rollouts.