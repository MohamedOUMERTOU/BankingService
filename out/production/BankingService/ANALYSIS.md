
# Technical Analysis

## Time Complexity
- deposit(): O(1)
- withdraw(): O(1)
- printStatement(): O(n log n) due to sorting

## Space Complexity
- O(n) where n is the number of transactions

## Edge Cases Handled
1. Negative amounts
2. Null dates
3. Insufficient funds
4. Empty account
5. Zero amounts

## Possible Improvements
1. Add transaction ID for tracking
2. Implement transaction reversal
3. Add account holder information
4. Support for multiple currencies
5. Transaction history pagination