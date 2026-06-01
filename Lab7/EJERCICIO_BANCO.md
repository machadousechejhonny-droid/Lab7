# Ejercicio 1 — Banco en línea (créditos con GraphQL)

## Diseño de la API

| Operación | Tipo | Descripción |
|-----------|------|-------------|
| `registerClient` | Mutation | Registra un cliente del banco |
| `grantCredit` | Mutation | Otorga un crédito de una categoría al cliente |
| `creditById` | Query | Consulta el estado y datos de un crédito por ID |
| `creditsByCategory` | Query | Lista todos los créditos de una categoría |
| `allCredits` | Query | Lista todos los créditos |
| `clientById` | Query | Consulta un cliente por ID |

### Categorías de crédito (`CreditCategory`)

- `PERSONAL` — consumo / personal
- `MORTGAGE` — hipotecario
- `VEHICLE` — vehículo
- `BUSINESS` — empresarial

### Estados (`CreditStatus`)

`PENDING`, `APPROVED`, `ACTIVE`, `PAID`, `DEFAULTED` (al otorgar queda en `ACTIVE`).

## Documentación SDL

El esquema completo está en `src/main/resources/graphql/schema.graphqls`.

## Cómo ejecutar

### Local (requiere MySQL en `localhost:3306`)

```bash
cd Lab7
.\mvnw.cmd spring-boot:run
```

### Docker (MySQL + app + Prometheus + Grafana)

```bash
cd Lab7
docker-compose build
docker-compose up
```

- GraphiQL: http://localhost:8088/graphiql
- GraphQL endpoint: http://localhost:8088/graphql
- Actuator: http://localhost:8088/actuator
- Prometheus: http://localhost:9090
- Grafana: http://localhost:3000 (admin / admin)

## Pruebas (GraphiQL, Postman o similar)

POST `http://localhost:8088/graphql`  
Header: `Content-Type: application/json`

### 1. Registrar cliente

```graphql
mutation {
  registerClient(
    fullName: "Ana García"
    documentId: "1234567890"
    email: "ana@correo.com"
  ) {
    id
    fullName
    documentId
  }
}
```

### 2. Otorgar créditos (distintas categorías)

```graphql
mutation {
  personal: grantCredit(
    clientId: "1"
    category: PERSONAL
    amount: 5000000
    interestRate: 1.2
    termMonths: 24
  ) {
    id
    category
    status
    amount
  }
  vehicle: grantCredit(
    clientId: "1"
    category: VEHICLE
    amount: 45000000
    interestRate: 0.9
    termMonths: 60
  ) {
    id
    category
    status
  }
}
```

### 3. Consultar estado de un crédito

```graphql
query {
  creditById(id: "1") {
    id
    category
    status
    amount
    interestRate
    termMonths
    grantedAt
    client {
      fullName
      documentId
    }
  }
}
```

### 4. Listar créditos por categoría

```graphql
query {
  creditsByCategory(category: PERSONAL) {
    id
    category
    status
    amount
    client {
      fullName
    }
  }
}
```

### 5. Listar todos los créditos

```graphql
query {
  allCredits {
    id
    category
    status
    amount
    client {
      fullName
    }
  }
}
```
