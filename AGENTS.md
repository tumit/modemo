# modemo

## Development Guidelines
- Follow Functional Core + Imperative Shell architecture
- Keep domain logic pure and testable
- Keep infrastructure replaceable
- Keep orchestration explicit and readable
- Enable strong unit test coverage
- Follow Spring Boot production best practices

## Tech Stack

- Spring Boot 4.0.5 + spring-modulith-starter-core 2.0.5
- Jasypt 4.0.4 (PBEWITHHMACSHA512ANDAES_256 + RandomIvGenerator)
- Web layer: spring-boot-starter-webmvc (not webflux)
