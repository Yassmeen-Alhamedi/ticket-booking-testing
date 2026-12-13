# ISP Model for DiscountCalculator

## 1. Characteristics and Blocks

| Characteristic | Blocks | Valid? |
|---|---|---|
| C1: customerType | NEW, REGULAR, PREMIUM | valid |
| | null | invalid |
| C2: totalOrdersInLastYear | < 0 | invalid |
| | 0–9 | valid |
| | ≥ 10 | valid |
| C3: subscribedToNewsletter | true, false | valid |

**Disjoint:** each value belongs to exactly one block
(e.g. 9 is only in 0–9, and 10 is only in ≥ 10).

**Complete:** every possible input belongs to some block.
Any integer is negative, 0–9, or ≥ 10, and customerType
is one of the three values or null.

**Why split orders at 10:** the 5% loyalty bonus starts
at 10 orders, so this boundary changes the result.