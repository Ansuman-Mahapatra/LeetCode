class Solution:
    def stoneGameII(self, piles: List[int]) -> int:
        n = len(piles)

        # Suffix sum
        suffix = [0] * (n + 1)

        for i in range(n - 1, -1, -1):
            suffix[i] = suffix[i + 1] + piles[i]

        # dp[i][M] = maximum stones current player can get
        dp = [[0] * (n + 1) for _ in range(n)]

        def solve(i, M):
            # No piles remaining
            if i >= n:
                return 0

            # Can take all remaining piles
            if 2 * M >= n - i:
                return suffix[i]

            # Already calculated
            if dp[i][M] != 0:
                return dp[i][M]

            best = 0

            # Try taking X piles
            for X in range(1, 2 * M + 1):
                if i + X > n:
                    break

                newM = max(M, X)

                # Opponent's best result
                opponent = solve(i + X, newM)

                # Current player gets the remaining stones
                current = suffix[i] - opponent

                best = max(best, current)

            dp[i][M] = best
            return best

        return solve(0, 1)