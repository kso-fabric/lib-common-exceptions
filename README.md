# Common Exceptions Library

Contains shared runtime exceptions and a Spring Boot starter for standardized REST error responses.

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

| Exception | HTTP status |
| --- | --- |
| `BadRequestException` | 400 Bad Request |
| `NotFoundException` | 404 Not Found |
| `ConflictException` | 409 Conflict |
| `ChecksumMismatchException` | 422 Unprocessable Content |
| `InsufficientStorageException` | 507 Insufficient Storage |

The starter also maps `ConstraintViolationException` to HTTP 400.

## Usage

```java
throw new NotFoundException("Coin", id);
```

The starter automatically registers `GlobalExceptionHandler` in servlet web applications and returns `ProblemDetail` responses.

## Configuration

No additional configuration is required.

## Requirements

- Java 25
- Spring Boot 4.1.1 (starter)
- No external dependencies (core)

## Documentation

[Common Exceptions](https://github.com/kso-fabric/docs/tree/main/libraries/java/common-exceptions)
