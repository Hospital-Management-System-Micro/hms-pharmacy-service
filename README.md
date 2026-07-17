# hms-pharmacy-service

Central Pharmacy and Inventory.

## Entity Relationship Diagram (Local Domain)

```mermaid
erDiagram
    DRUG ||--o{ INVENTORY_BATCH : stored_in
```

## Setup Instructions
1. Navigate to this directory.
2. Run `mvn clean install`.
3. Start via `mvn spring-boot:run` or docker-compose.
