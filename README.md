# 🛒 E-Commerce Application

[![Java Version](https://img.shields.io/badge/Java-21-orange)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring--Boot-4.0-green)](https://spring.io/projects/spring-boot)
[![MongoDB](https://img.shields.io/badge/Database-MongoDB-47A248?logo=mongodb&logoColor=white)](https://www.mongodb.com/)

The backend of a small online shop, built with **Spring Boot** and **MongoDB**. It is a REST API for products, carts, orders and mock payments. There is no website or app in this repository, so you use it with a tool like curl or Postman.

---

## 🚀 Key Features

* **Products:** add, list, read, replace and delete products. A product has a name, a description, a price and a stock count.
* **Cart:** every user has a cart. Adding the same product again raises its quantity. The API refuses products that don't exist and requests for more pieces than are in stock.
* **Orders:** turn a whole cart into an order. The API checks the stock again, takes the items out of stock, saves the price of each item, adds up the total and empties the cart.
* **Order history:** read one order, or all orders of a user.
* **Payments:** start a payment for an order. A webhook then reports the result and the order becomes `PAID` or `FAILED`.

---

## 🛠 Tech Stack

### Backend
* **Core:** Java 21
* **Framework:** Spring Boot 4.0.1 (Web, Data MongoDB, Security)
* **Architecture:** RESTful Web Services

### Database & Storage
* **Primary Database:** MongoDB (NoSQL)

### Tools & DevOps
* **Build Tool:** Maven (the wrapper is included)
* **Version Control:** Git

---

## ⚙️ Setup

You need Java 21 and a MongoDB database.

The app reads its database address from the `MONGODB_URI` environment variable. Without it the app stops with "The connection string is invalid". Never put the address in `application.properties`, because it contains a password.

```bash
chmod +x mvnw     # Linux and macOS, only once
export MONGODB_URI="mongodb+srv://<user>:<password>@<your-cluster>/"     # PowerShell: $env:MONGODB_URI = "..."
./mvnw spring-boot:run                                                   # PowerShell: .\mvnw.cmd spring-boot:run
```

The API runs on `http://localhost:8080` and uses the database `ecommerce`. At startup it prints whether it could reach MongoDB.

---

## Calling the API

The project has no security settings of its own yet, so Spring Security's defaults protect every path:

* The user name is `user`. Spring prints a new password in the console at every start, after "Using generated security password".
* Requests that change something (`POST`, `PUT`, `DELETE`) also need a session and its CSRF token. Without them they are refused, even with the right password.

In a Bash shell:

```bash
PASSWORD="<password from the console>"

# read
curl -u "user:$PASSWORD" http://localhost:8080/api/products

# change something: open a session, take the token from the login page, then send both
TOKEN=$(curl -s -c cookies.txt http://localhost:8080/login | sed -n 's/.*name="_csrf"[^>]*value="\([^"]*\)".*/\1/p')

curl -u "user:$PASSWORD" -b cookies.txt -H "X-CSRF-TOKEN: $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"name":"Pen","description":"Blue pen","price":10,"stock":5}' \
  http://localhost:8080/api/products
```

### Endpoints

| Method | Path | Request body | Answer |
|--------|------|--------------|--------|
| POST | `/api/products` | `name`, `description`, `price`, `stock` | `201` with the product |
| GET | `/api/products` | | `200` with all products |
| GET | `/api/products/{id}` | | `200`, or `404` |
| PUT | `/api/products/{id}` | the whole product, because fields you leave out are emptied | `200` with the product |
| DELETE | `/api/products/{id}` | | `204` |
| POST | `/api/cart/add` | `userId`, `productId`, `quantity` | `201` with the cart item, or `400` |
| GET | `/api/cart/{userId}` | | `200` with the cart items |
| DELETE | `/api/cart/{userId}/clear` | | `200` |
| POST | `/api/orders` | `userId` | `201` with the order, or `400` if the cart is empty or the stock is too low |
| GET | `/api/orders/{orderId}` | | `200`, or `404` |
| GET | `/api/orders/user/{userId}` | | `200` with the user's orders |
| POST | `/api/payments/create` | `orderId`, `amount` | `201` with the payment, or `400` if the order doesn't exist or isn't `CREATED` |
| POST | `/api/webhooks/payment` | `orderId`, `status` | `200`, or `500` if the order has no payment |

Cart, order, payment and webhook errors come with a JSON field `error` that says what went wrong.

### From cart to paid order

1. Add products with `POST /api/cart/add`.
2. `POST /api/orders` creates the order with the status `CREATED`.
3. `POST /api/payments/create` saves a payment with the status `PENDING`. It also tells a mock payment service at `http://localhost:8081/payments/create`. That service is not part of this repository. If it isn't running, the payment is still saved.
4. The payment service answers through `POST /api/webhooks/payment`. The status `SUCCESS` sets the order to `PAID`. Any other status sets it to `FAILED`.

---

## Tests

```bash
./mvnw test
```

There is one test. It checks that the app starts. It needs no variable and no database. Without a MongoDB on `localhost:27017` it takes about half a minute, because the app waits for the database first.

---

## Known Limits

* There are no user accounts. The whole app shares one login, and a `userId` is any text the caller sends. So everyone with the login can read and change every cart.
* A payment service can't call the webhook yet, because the webhook needs the login and the CSRF token too. The webhook also doesn't check who sent the message.
* An order is not saved in one transaction. If the second product is out of stock, the order fails, but the stock of the first product stays reduced.
* The API doesn't check that a quantity is above zero, or that a payment matches the order total.
* You can empty a cart, but you can't change or remove a single item.
* There is no search, no categories, no images and no paging.

---

## 📂 Project Structure

```text
ecommerce
├── src/main/java/com/project/ecommerce
│   ├── controller     # Endpoints for products, cart, orders and payments
│   ├── webhook        # Endpoint for the payment result
│   ├── service        # Rules for products, cart, orders and payments
│   ├── repository     # Access to MongoDB
│   ├── model          # Stored documents
│   ├── dto            # Request bodies
│   ├── client         # Client for the mock payment service, not used yet
│   └── config         # Database check at startup, HTTP client
├── src/main/resources # Configuration (application.properties)
├── src/test           # Start test
├── mvnw, mvnw.cmd     # Maven wrapper
├── pom.xml            # Maven dependencies
└── README.md
```
