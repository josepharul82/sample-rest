# sample-rest

Contract-first calculator API on Java 21 and Spring Boot. Each operation has its own service.

## HTTP API

All operations accept a JSON body with numeric `left` and `right` operands
and return a JSON body with a numeric `result`.

| Method and path | Calculation |
| --- | --- |
| `POST /operations/addition` | `left + right` |
| `POST /operations/subtraction` | `left - right` |
| `POST /operations/multiplication` | `left * right` |
| `POST /operations/division` | `left / right` |

For example, addition with `{"left":2,"right":3}` returns `{"result":5}`.
The API returns HTTP 400 for missing operands, invalid JSON, and division by
zero. Division uses DECIMAL128 precision (34 significant digits, half-even
rounding).

The Maven build generates interfaces and models from
`src/main/resources/openapi/calculator-api.yaml`.

## Build and test

```sh
mvn clean verify
mvn spring-boot:run
```

Open the JaCoCo report at `target/site/jacoco/index.html`. It covers
hand-written classes and excludes generated OpenAPI code. GitHub Actions
runs the same build and uploads the JAR and coverage report.

Swagger UI is at `http://localhost:8080/swagger-ui.html`.

## Bruno

Open the `bruno` folder as a collection and choose the **Local** environment.
With the API running, use **Run Collection** or run the following from the
repository root with the Bruno CLI installed.

```sh
cd bruno
bru run --env Local
```
