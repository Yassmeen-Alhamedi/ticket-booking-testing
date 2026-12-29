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

**Boundaries:** the order-count blocks meet at two
boundaries: -1 | 0 (invalid vs. 0–9) and 9 | 10
(0–9 vs. ≥ 10). The tests use the values on both sides
of each boundary: -1 for the invalid case, and 0, 9,
and 10 in the pair-wise table.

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

## 3. Pair-wise Test Table

Only valid blocks are used. The infeasible pair (NEW, ≥ 10)
is excluded.

| Row | customerType | Orders block (value) | Newsletter | Expected discount |
|---|---|---|---|---|
| 1 | NEW | 0–9 (0) | true | 7% (5 + 2) |
| 2 | NEW | 0–9 (9) | false | 5% (5) |
| 3 | REGULAR | 0–9 (5) | true | 10% (5 + 2 + 3) |
| 4 | REGULAR | ≥ 10 (10) | false | 13% (5 + 3 + 5) |
| 5 | PREMIUM | ≥ 10 (10) | true | 15% (5 + 2 + 5 + 5 = 17, capped at 15) |
| 6 | PREMIUM | 0–9 (3) | false | 10% (5 + 5) |

## 4. Coverage Justification

**Feasible pairs covered (15 in total):**

| Pair type | Pairs | Covered by rows |
|---|---|---|
| customerType × orders | (NEW, 0–9) | 1, 2 |
| | (REGULAR, 0–9) | 3 |
| | (REGULAR, ≥ 10) | 4 |
| | (PREMIUM, ≥ 10) | 5 |
| | (PREMIUM, 0–9) | 6 |
| customerType × newsletter | (NEW, true), (NEW, false) | 1, 2 |
| | (REGULAR, true), (REGULAR, false) | 3, 4 |
| | (PREMIUM, true), (PREMIUM, false) | 5, 6 |
| orders × newsletter | (0–9, true) | 1, 3 |
| | (0–9, false) | 2, 6 |
| | (≥ 10, true) | 5 |
| | (≥ 10, false) | 4 |

**Excluded:** (NEW, ≥ 10) is infeasible (see Section 2).

**Why 6 rows is the minimum:** customerType has 3 blocks and
newsletter has 2, so covering all customerType × newsletter
pairs alone needs at least 3 × 2 = 6 rows.

**No redundant rows:** each row is the only row that covers
one of the customerType × newsletter pairs, so removing any
row would leave a pair uncovered.

**Compared with exhaustive testing:** all feasible combinations
would need 3 × 2 × 2 − 2 = 10 rows. The pair-wise set reduces
this to 6 rows while still covering every feasible pair.

## 5. Limitations of Pair-wise Testing

**Only 2-way interactions are guaranteed.** Pair-wise coverage
ensures every pair of blocks appears together, but not every
combination of three blocks. A fault that only appears when
three values combine can be missed.

**Example from this model:** the 15% cap is only reached when
PREMIUM, ≥ 10 orders, and newsletter = true appear together
(5 + 5 + 5 + 2 = 17). This is a 3-way combination. Our table
happens to include it in row 5, but another valid pair-wise
table might not. That is why the cap also needs its own
focused test.

**One value per block.** Each row uses one representative value
from each block. A fault at another value inside the same block
may be missed. We reduced this risk by choosing boundary values
(0, 9, and 10), where the loyalty bonus changes.

**The model must be correct.** Pair-wise testing only covers the
blocks we defined. If a block or constraint is missing or wrong,
the generated tests will not detect faults related to it.

**Invalid inputs are not covered.** The pair-wise table only
contains valid blocks, so null customerType, negative order
counts, and the infeasible (NEW, ≥ 10) case need separate
focused tests.