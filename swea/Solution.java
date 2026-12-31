import java.io.*;
import java.util.StringTokenizer;

public class Solution {

    private static int doCrossWay(int[][] board, int n, int m, int r, int c) {
        int rv = -board[r][c];

        int openingR = Math.max(r - m + 1, 0);
        int closingR = Math.min(r + m - 1, n - 1);

        for (int rIdx = openingR; rIdx <= closingR; rIdx++) {
            rv += board[rIdx][c];
        }

        int openingC = Math.max(c - m + 1, 0);
        int closingC = Math.min(c + m - 1, n - 1);

        for (int cIdx = openingC; cIdx <= closingC; cIdx++) {
            rv += board[r][cIdx];
        }

        return rv;
    }

    private static boolean isGood(int n, int r, int c) {
        if (r < 0 || r >= n) return false;
        if (c < 0 || c >= n) return false;
        return true;
    }

    private static int doDiagWay(int[][] board, int n, int m, int r, int c) {
        int rv = board[r][c];

        for (int distance = 1; distance < m; distance++) {
            if (isGood(n, r + distance, c + distance)) rv += board[r + distance][c + distance];
            if (isGood(n, r + distance, c - distance)) rv += board[r + distance][c - distance];
            if (isGood(n, r - distance, c + distance)) rv += board[r - distance][c + distance];
            if (isGood(n, r - distance, c - distance)) rv += board[r - distance][c - distance];
        }

        return rv;
    }

    private static int doTc(int[][] board, int n, int m) {
        int rv = 0;

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                rv = Math.max(rv, doCrossWay(board, n, m, r, c));
                rv = Math.max(rv, doDiagWay(board, n, m, r, c));
            }
        }

        return rv;
    }

    public static void main(String[] args) throws IOException {

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer tokenizer = new StringTokenizer(reader.readLine());
        StringBuilder builder = new StringBuilder();

        int N_TC = Integer.parseInt(tokenizer.nextToken());

        for (int tc = 0; tc < N_TC; tc++) {
            tokenizer = new StringTokenizer(reader.readLine());

            int n = Integer.parseInt(tokenizer.nextToken());
            int m = Integer.parseInt(tokenizer.nextToken());

            int[][] board = new int[n][n];

            for (int r = 0; r < n; r++) {
                tokenizer = new StringTokenizer(reader.readLine());

                for (int c = 0; c < n; c++) {
                    board[r][c] = Integer.parseInt(tokenizer.nextToken());
                }
            }

            builder.append("#" + (tc + 1) + " " + doTc(board, n, m)).append("\n");
        }

        writer.write(builder.toString());
        writer.flush();
    }
}