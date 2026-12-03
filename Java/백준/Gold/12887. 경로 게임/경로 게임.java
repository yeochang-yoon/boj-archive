
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {

    private static int m;
    private static boolean[][] grid;
    private static int[][] dp;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());
        m = Integer.parseInt(st.nextToken());

        grid = new boolean[2][m];
        dp = new int[m][3];

        for (int i = 0; i < 2; i++) {
            String s = br.readLine();
            for (int j = 0; j < m; j++) {
                if (s.charAt(j) == '.') {
                    grid[i][j] = true;
                }
            }
        }

        for (int i = 0; i < m; i++) {
            Arrays.fill(dp[i], -1);
        }

        System.out.println(func(0, 0));

    }

    private static int func(int col, int state) {

        if (col == m) {
            return 0;
        }

        if (dp[col][state] != -1) {
            return dp[col][state];
        }

        int result = func(col + 1, 0);

        for (int row = 0; row < 2; row++) {

            if (!grid[row][col]) {
                continue;
            }

            if (!grid[(row + 1) % 2][col]) {
                continue;
            }

            if (col > 0) {

                if (!grid[(row + 1) % 2][col - 1]) {
                    continue;
                }

                if (state == (row + 1) % 2 + 1) {
                    continue;
                }
            }

            if (col < m - 1) {

                if (!grid[(row + 1) % 2][col + 1]) {
                    continue;
                }
            }

            result = Math.max(result, 1 + func(col + 1, row + 1));
        }

        dp[col][state] = result;

        return result;
    }
}
