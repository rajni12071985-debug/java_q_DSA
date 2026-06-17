/*
==================== BIT MANIPULATION NOTES ====================

1. Binary Basics
   - MSB (Most Significant Bit) = Leftmost bit
   - LSB (Least Significant Bit) = Rightmost bit

2. NOT Operator (~)
   - Har bit ko flip karta hai
     0 -> 1
     1 -> 0
   - Formula:
       ~n = -(n + 1)

   Examples:
       ~5 = -6
       ~0 = -1
       ~1 = -2

3. Left Shift (<<)
   - Bits ko left shift karta hai.
   - Right side me 0 fill hota hai.
   - Formula:
       a << b = a * (2^b)

   Examples:
       5 << 1 = 10
       5 << 2 = 20
       1 << n = 2^n

4. Right Shift (>>)
   - Bits ko right shift karta hai.
   - Positive integers ke liye:
       a >> b = a / (2^b)

   Examples:
       20 >> 2 = 5
       40 >> 3 = 5

5. Common Bit Tricks
   - Check i-th bit:
       (n & (1 << i))

   - Set i-th bit:
       n | (1 << i)

   - Clear i-th bit:
       n & ~(1 << i)

   - Toggle i-th bit:
       n ^ (1 << i)

6. Important Properties
   - Even number:
       (n & 1) == 0

   - Odd number:
       (n & 1) == 1

   - Power of 2:
       n > 0 && (n & (n - 1)) == 0

   - Remove last set bit:
       n & (n - 1)

   - Get last set bit:
       n & (-n)

===============================================================
*/
