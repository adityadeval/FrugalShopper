# Frugal Shopper: Unit Price Comparison (Android)

***Frugal Shopper*** is an Android app in Java for the grocery store: the user enters the price and the weight of up to three products, and the app names the best buy by unit price.

- **Course:** CSCI 6060 Mobile Software Development, University of Georgia (UGA), Spring 2024 (Project 1), part of my M.S. in Computer Science
- **Stack:** Java, Android SDK 34 (minSdk 24)
- **Team:** individual project

## Features

- **Input:** a price and a weight in pounds, ounces or both for each of products A, B and C.
- **Calculation:** each weight is converted to ounces (1 pound is 16 ounces), the price is divided by the weight, and the unit price is rounded up to the next cent.
- **Result:** the best buy is shown on the screen together with the unit price of every product; a tie names both products.
- **Input checks:** a price without a weight, or text in a number field, produces a clear message; a weight of zero is left out of the comparison instead of crashing the app; a product can be left empty.

Example: 1 lb 2 oz for $5.99 is $0.34 per ounce, and 10 oz for $3.49 is $0.35 per ounce, so the first product is the better buy.

## Screenshots

<table>
  <tr>
    <td align="center"><img src="docs/screenshots/01-input.png" width="220" alt="Prices and weights of three products"><br><sub>Prices and weights of three products</sub></td>
    <td align="center"><img src="docs/screenshots/02-best-buy.png" width="220" alt="Best buy with every unit price"><br><sub>Best buy with every unit price</sub></td>
    <td align="center"><img src="docs/screenshots/03-tie.png" width="220" alt="A tie names both products"><br><sub>A tie names both products</sub></td>
    <td align="center"><img src="docs/screenshots/04-missing-weight.png" width="220" alt="A price without a weight is refused"><br><sub>A price without a weight is refused</sub></td>
  </tr>
</table>

## Architecture

- One activity; the screen is built from nested LinearLayouts, one row per product.
- The button's click listener reads the nine fields, validates them, computes the three unit prices and picks the lowest one that is not empty.
- Number parsing sits in a `try` block, so invalid text shows "Invalid input" for that product.

## Run it

1. Open the project in Android Studio (built with Hedgehog, Android Gradle Plugin 8.2.1).
2. Run it on an emulator or a phone with API 24 or newer.

## Key takeaways

- First Android app in Java: activities, layouts, view ids and click listeners.
- Most of the code is input validation: empty fields, zero weights and text in a number field each need their own case.
