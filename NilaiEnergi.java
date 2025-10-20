import java.util.*;

public class NilaiEnergi {
    public static void main(String[] args) {
        int[][] grid = {
            {5, 3, 2, 1},
            {3, 2, 10, 2},
            {4, 3, 2, 20}
        };
        int n = grid.length;
        int m = grid[0].length;
        int[][] dp = new int[n][m];
        int[][] path = new int[n][m]; 

        dp[0][0] = grid[0][0];
        for (int i = 1; i < n; i++) {
            dp[i][0] = dp[i-1][0] + grid[i][0];
            path[i][0] = 0; 
        }
        for (int j = 1; j < m; j++) {
            dp[0][j] = dp[0][j-1] + grid[0][j];
            path[0][j] = 1; 
        }

        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                if (dp[i-1][j] > dp[i][j-1]) {
                    dp[i][j] = dp[i-1][j] + grid[i][j];
                    path[i][j] = 0; 
                } else {
                    dp[i][j] = dp[i][j-1] + grid[i][j];
                    path[i][j] = 1; 
                }
            }
        }

        List<int[]> jalur = new ArrayList<>();
        int x = n-1, y = m-1;
        while (x != 0 || y != 0) {
            jalur.add(new int[]{x, y});
            if (path[x][y] == 0) x--;
            else y--;
        }
        jalur.add(new int[]{0, 0});
        Collections.reverse(jalur);

        System.out.print("Jalur terbaik: ");
        for (int[] pos : jalur) {
            System.out.print("(" + pos[0] + ", " + pos[1] + ") ");
        }
        System.out.println();
        System.out.println("Total energi maksimal: " + dp[n-1][m-1]);
    }
}
