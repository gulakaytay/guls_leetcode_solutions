class Solution:
    def reverse(self, x: int) -> int:
        INT_MAX = 2**31 - 1          # 2147483647
        sign = -1 if x < 0 else 1
        x = abs(x)
        limit_digit = 7 if sign == 1 else 8   # pozitifte son basamak 7, negatifte 8

        rev = 0
        while x:
            d = x % 10
            x //= 10
            if rev > INT_MAX // 10 or (rev == INT_MAX // 10 and d > limit_digit):
                return 0
            rev = rev * 10 + d

        return sign * rev
        