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

## 2. Constraints and Infeasible Combinations

**Infeasible combination:** customerType = NEW with
totalOrdersInLastYear ≥ 10.

**Justification:** a NEW customer cannot logically have
10 or more orders in the last year. The specification
requires DiscountCalculator to reject this combination
by throwing IllegalArgumentException.

**Effect on the pair-wise model:** the pair (NEW, ≥ 10)
is excluded from the pair-wise table, because no valid
test row can contain it. It is tested separately in a
focused test that expects IllegalArgumentException.

**Invalid blocks tested separately:** customerType = null
and totalOrdersInLastYear < 0 are invalid inputs. They are
not part of the pair-wise table; each one has its own
focused test that expects IllegalArgumentException.