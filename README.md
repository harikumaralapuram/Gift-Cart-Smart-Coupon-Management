# Gift Cart – Smart Coupon Management for Online Shopping (Java)

A menu-driven Java console application demonstrating a shopping cart and coupon validation.

## Features
- View sample products
- Add products and quantities to a cart
- View cart and subtotal
- View available coupons
- Validate coupon minimum-cart requirements
- Calculate discounts and final payable amount
- Checkout and clear the cart

## Technologies
Java (JDK 17 or later recommended), OOP, ArrayList, and Map collections.

## Project structure
```text
Gift-Cart-Smart-Coupon-Management/
├── src/
│   ├── Main.java
│   ├── Product.java
│   ├── CartItem.java
│   ├── Coupon.java
│   └── ShoppingCart.java
├── data/
│   ├── products.txt
│   └── coupons.txt
├── docs/
│   └── sample-output.txt
└── README.md
```

## Run the project
Open a terminal in the project folder.

Windows:
```powershell
javac -d out src\*.java
java -cp out Main
```

macOS/Linux:
```bash
javac -d out src/*.java
java -cp out Main
```

Check Java installation with `java -version` and `javac -version`.

## Sample coupons
| Code | Discount | Minimum cart value |
|---|---:|---:|
| GIFT10 | 10% | Rs. 500 |
| SAVE20 | 20% | Rs. 1,000 |
| WELCOME5 | 5% | Rs. 0 |

## Demonstration
Run the application, view products, add an item, view the cart, apply an eligible coupon, and checkout. Capture screenshots of the actual terminal output and upload them in a `screenshots/` folder. The text in `docs/sample-output.txt` is illustrative.

## Scope and limitations
This is an academic console prototype. Product and coupon catalogues are sample data; the program does not connect to a real shopping website, payment gateway, inventory service, or online database.
