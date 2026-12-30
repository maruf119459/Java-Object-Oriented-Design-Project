# Khadok: Object-Oriented Design Project

The object-oriented design of an online food ordering system, with its UML diagrams and the Spring Boot code that implements it.

## Diagrams

The diagrams are in the `Diagram` folder. Open them with [draw.io](https://app.diagrams.net).

| Diagram | File |
|---|---|
| Use case | `UseCaseDiagram.drawio` |
| Class | `ClassDiagram.drawio` |
| Activity | `ActivityDiagram.drawio` |

## Code

`Khadok-Online-Food-Ordering` is a Spring Boot application organised in layers:

| Package | Responsibility |
|---|---|
| `controller` | REST endpoints |
| `service` | Business rules, as interfaces with separate implementations |
| `repository` | Database access |
| `model` | Entities such as `User`, `Restaurant`, `Food`, `Cart` and `Order` |
| `request`, `response`, `dto` | Data sent and received |
| `config` | Security and JSON Web Tokens |

**Built with:** Java 17, Spring Boot 3, Spring Security, Spring Data JPA and MySQL

## Getting started

You need Java 17 and a MySQL database named `khadok_online_food_ordering`. Set these environment variables:

| Variable | Value |
|---|---|
| `DB_PASSWORD` | Your MySQL password |
| `DB_USERNAME` | Your MySQL user; the default is `root` |
| `STRIPE_API_KEY` | Your Stripe test key |
| `JWT_SECRET` | A random string of at least 32 characters |

Then run:

```bash
cd Khadok-Online-Food-Ordering
./mvnw spring-boot:run
```

The server runs at `http://localhost:5454`.

## Related repositories

- [Backend](https://github.com/maruf119459/khadok-online-food-ordering-backend)
- [Frontend](https://github.com/maruf119459/khadok-online-food-ordering-frontend)

## Author

**Md. Mohiuddin Maruf** · [GitHub](https://github.com/maruf119459)
