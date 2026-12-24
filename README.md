# Common Exceptions Library

[![Validation](https://img.shields.io/github/actions/workflow/status/kso-fabric/lib-common-exceptions/validate.yml?event=pull_request&label=validation&style=flat&logo=githubactions&logoColor=white)](https://github.com/kso-fabric/lib-common-exceptions/actions/workflows/validate.yml) [![Release](https://img.shields.io/github/actions/workflow/status/kso-fabric/lib-common-exceptions/release.yml?branch=main&label=release&style=flat&logo=githubactions&logoColor=white)](https://github.com/kso-fabric/lib-common-exceptions/actions/workflows/release.yml) [![Release version](https://img.shields.io/github/v/tag/kso-fabric/lib-common-exceptions?sort=semver&filter=v%2A.%2A.%2A&label=version&color=b91c1c&style=flat)](https://github.com/kso-fabric/lib-common-exceptions/tags) ![Java: 25](https://img.shields.io/badge/Java-25-b45309?style=flat) ![Spring Boot: 4.1.1](https://img.shields.io/badge/Spring%20Boot-4.1.1-43853d?style=flat&logo=springboot&logoColor=white) ![Build: Maven](https://img.shields.io/badge/Build-Maven-b91c1c?style=flat&logo=apachemaven&logoColor=white)

Shared runtime exceptions and a Spring Boot starter for standardized REST error responses.

## Installation

```xml
<!-- Spring Boot starter (includes core) -->
<dependency>
    <groupId>cz.kso.fabric.common</groupId>
    <artifactId>exceptions-spring-boot-starter</artifactId>
</dependency>
```

```xml
<!-- Exceptions only -->
<dependency>
    <groupId>cz.kso.fabric.common</groupId>
    <artifactId>exceptions-core</artifactId>
</dependency>
```

Choose the appropriate dependency and specify its version directly or through Maven dependency management.

## Exceptions

All Fabric exceptions extend `FabricRuntimeException`, a common abstract runtime exception with support for formatted messages and causes.

| Exception | HTTP status |
| --- | --- |
| `BadRequestException` | 400 Bad Request |
| `NotFoundException` | 404 Not Found |
| `ConflictException` | 409 Conflict |
| `UnsupportedMediaTypeException` | 415 Unsupported Media Type |
| `ChecksumMismatchException` | 422 Unprocessable Content |
| `InsufficientStorageException` | 507 Insufficient Storage |
| `ServiceUnavailableException` | 503 Service Unavailable |

## Framework exception mapping

| Exception | HTTP status |
| --- | --- |
| `ConstraintViolationException` | 400 Bad Request |
| `MethodArgumentNotValidException` | 400 Bad Request |
| `DataIntegrityViolationException` (SQLSTATE `23505` — unique violation) | 409 Conflict |
| `DataIntegrityViolationException` (SQLSTATE `23503` — foreign key violation) | 409 Conflict |
| Other `DataIntegrityViolationException` | 500 Internal Server Error |

- Validation responses include a descriptive detail.
- Database errors return generic messages without exposing internal SQL. Unexpected integrity violations are logged.

## Usage

```java
throw new NotFoundException("Coin", id);
throw new BadRequestException("Invalid range: %s", field);
throw new ServiceUnavailableException("Storage request failed", cause);
```

The starter automatically registers `GlobalExceptionHandler` in servlet web applications and returns `ProblemDetail` responses (`application/problem+json`).

## Configuration

No additional configuration is required.

## Requirements

- Java 25
- Spring Boot 4.1.1 (starter)
- No external dependencies (core)

## Documentation

[Common Exceptions](https://github.com/kso-fabric/docs/tree/main/libraries/java/common-exceptions)

