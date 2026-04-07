# modemo

Spring Boot 4 + Spring Modulith + Gradle 9.4.1 + Java 25.

## Build & Run

```bash
./gradlew build       # compile + test
./gradlew test        # run tests
./gradlew bootRun     # run application
./gradlew jasyptEncrypt -Pinput=<value> -Ppassword=<password>   # encrypt a value
./gradlew jasyptDecrypt -Pinput=<value> -Ppassword=<password>   # decrypt a value
```

Or via mise:

```bash
mise run enc "<value>" "<password>"   # encrypt
mise run dec "<encrypted>" "<password>"  # decrypt
```

## Secrets

`fnox.toml` holds age-encrypted secrets. Run `fnox sync` to decrypt into environment variables. The app expects `my.secret` (see `ModemoApplication.java:12`).

## Tech Stack

- Spring Boot 4.0.5 + spring-modulith-starter-core 2.0.5
- Jasypt 4.0.4 (PBEWITHHMACSHA512ANDAES_256 + RandomIvGenerator)
- Web layer: spring-boot-starter-webmvc (not webflux)
