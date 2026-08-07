# Configuration Layer

## Purpose

The Configuration Layer serves as the centralized source of truth for AtlasQE. It provides framework components with configuration values through a unified abstraction, allowing the framework to remain independent of configuration sources while supporting future scalability, maintainability, and extensibility.

Rather than allowing individual components to read configuration directly, all configuration access is centralized through this layer. This approach promotes consistency, reduces coupling, and enables AtlasQE to evolve its configuration sources without impacting framework components.

---

## Responsibilities

- Serve as the centralized source of configuration for the AtlasQE framework.
- Provide a consistent mechanism for framework components to retrieve configuration values.
- Decouple framework components from configuration sources and implementation details.
- Support multiple execution environments through a unified configuration model.
- Enable future integration with additional configuration providers such as environment variables, secret managers, and cloud configuration services.
- Ensure configuration remains maintainable, scalable, and consistent across the framework.

---

## Configuration Domains

The Configuration Layer organizes framework settings into logical domains rather than maintaining all configuration in a single location. Each domain represents a specific area of responsibility and can evolve independently as the framework grows.

Current and planned configuration domains include:

- **Framework Settings** – Global framework behavior and execution defaults.
- **Environment Settings** – Environment-specific values such as development, QA, UAT, and production.
- **Browser Settings** – Browser type, execution mode, timeouts, and browser-specific options.
- **API Settings** – Base URLs, request timeouts, headers, and API-related configuration.
- **Database Settings** – Database connection and validation configuration.
- **Reporting Settings** – Reporting preferences, output locations, and report behavior.
- **Runtime Settings** – Execution-specific settings supplied during runtime.
- **Security Settings (Future)** – References to secret providers and secure configuration sources.
- **AI Settings (Future)** – Configuration for future AI-assisted engineering capabilities.

---

## Layer Interaction

All framework components obtain configuration exclusively through the Configuration Layer rather than accessing configuration sources directly.

This architectural approach ensures that framework components remain independent of configuration implementation details. Whether configuration values originate from a properties file, environment variables, cloud configuration services, or secret management systems, consuming components interact only with the Configuration Layer.

This separation enables AtlasQE to evolve its configuration mechanisms without requiring changes to Browser, API, Database, Reporting, or future framework layers.

---

## Architecture Diagram

```mermaid
graph TD

A["Framework Components"]

A --> B["Configuration Layer"]

B --> C["Framework Settings"]
B --> D["Environment Settings"]
B --> E["Browser Settings"]
B --> F["API Settings"]
B --> G["Database Settings"]
B --> H["Reporting Settings"]
B --> I["Runtime Settings"]
B --> J["Security Settings (Future)"]
B --> K["AI Settings (Future)"]

B --> L["Configuration Providers"]

L --> M["Properties File"]
L --> N["Environment Variables"]
L --> O["Secret Manager (Future)"]
L --> P["Cloud Configuration (Future)"]
```

---

## Future Evolution

The Configuration Layer is designed to evolve incrementally as AtlasQE grows while maintaining a stable interface for framework components.

### Phase 1
- Centralized configuration using a properties file.

### Phase 2
- Support for multiple execution environments.

### Phase 3
- Runtime configuration overrides.

### Phase 4
- Integration with secure secret providers.

### Phase 5
- Cloud-native configuration sources.

### Phase 6
- AI-assisted dynamic configuration and intelligent runtime adaptation.

Throughout this evolution, framework components will continue to interact only with the Configuration Layer, ensuring that changes to configuration sources do not impact consuming components.