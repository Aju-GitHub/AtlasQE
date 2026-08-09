# API Automation Architecture

## Overview

AtlasQE provides REST API automation capabilities using Java and Rest Assured.

The API automation layer is intentionally lightweight at this stage. It provides the reusable foundation required for API validation and end-to-end API workflows without introducing unnecessary framework complexity.

## Technology Stack

- Java 21
- Maven
- JUnit 5
- Rest Assured
- Git / GitHub

## Architecture

```text
API Tests
    |
    +-----------------------------+
    |                             |
FakeStoreApiTest          RestfulBookerApiTest
    |                             |
    +-------------+---------------+
                  |
              ApiClient
                  |
              ApiConfig
                  |
        External REST APIs