class Solution:
    def countPaths(self, grid: List[List[int]]) -> int:

        def dfs(grid, r, c, visit):
            ROWS = len(grid)
            COLS = len(grid[0])

            # base case
            if (min(r, c) < 0 or
                r == ROWS or c == COLS or
                (r, c) in visit or grid[r][c] == 1):
                return 0
            if r == ROWS - 1 and c == COLS - 1:
                return 1

            visit.add((r, c))

            # recursive case
            count = 0

            # up
            count += dfs(grid, r - 1, c, visit)
            # down
            count += dfs(grid, r + 1, c, visit)
            # left
            count += dfs(grid, r, c - 1, visit)
            # right
            count += dfs(grid, r, c + 1, visit)

            visit.remove((r, c))
            return count
        
        return dfs(grid, 0, 0, set())
