import java.io.*;
import java.util.StringTokenizer;

public class Solution {

    private static String doTc(int[][] board, int width) {
        StringBuilder builder = new StringBuilder();

        for (int offset = 0; offset < width; offset++) {
            for (int idx = 0; idx < width; idx++) {
                builder.append(board[width - 1 - idx][offset]);
            }
            builder.append(" ");

            for (int idx = 0; idx < width; idx++) {
                builder.append(board[width - 1 - offset][width - 1 - idx]);
            }
            builder.append(" ");

            for (int idx = 0; idx < width; idx++) {
                builder.append(board[idx][width - 1 - offset]);
            }
            builder.append("\n");
        }

        return builder.toString();
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer tokenizer;
        StringBuilder builder = new StringBuilder();

        int N_TC = Integer.parseInt(reader.readLine());

        for (int tc = 0; tc < N_TC; tc++) {
            int width = Integer.parseInt(reader.readLine());

            int board[][] = new int[width][width];
            for (int r = 0; r < width; r++) {
                tokenizer = new StringTokenizer(reader.readLine());

                for (int c = 0; c < width; c++) {
                    board[r][c] = Integer.parseInt(tokenizer.nextToken());
                }
            }

            builder.append("#" + (tc + 1)).append("\n");
            builder.append(doTc(board, width));
        }

        writer.write(builder.toString());
        writer.flush();
    }
}