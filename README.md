# Spring Boot Multi-Module Microservices with Shared Library (`mini-ecommerce`)

A multi-module Maven reference project demonstrating how to extract shared contracts, pagination models, HTTP client configuration, and global exception handling into a reusable Spring Boot auto-configuration library (`common-lib`) across multiple microservices without duplicating code.

---

## Architecture & Module Overview

```text
mini-ecommerce/
├── pom.xml                  # Parent POM coordinating build order & versions
├── common-lib/              # Plain JAR library (Spring Boot Auto-Configuration)
├── order-service/           # Order management & orchestration (Port 8081)
├── inventory-service/       # Product stock & reservation (Port 8082)
└── notification-service/    # Order confirmation dispatch (Port 8083)