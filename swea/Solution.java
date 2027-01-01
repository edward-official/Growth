import java.io.*;
import java.util.StringTokenizer;

public class Solution {

    private static int doTc(int[] arr1, int[] arr2) {
        int rv = 0;

        int[] a1 = arr1;
        int[] a2 = arr2;

        if (arr1.length > arr2.length) {
            a1 = arr2;
            a2 = arr1;
        }

        int n1 = a1.length;
        int n2 = a2.length;

        for (int offset = 0; offset <= n2 - n1; offset++) {
            int tmp = 0;

            for (int idx = 0; idx < n1; idx++) {
                tmp += a1[idx] * a2[idx + offset];
            }

            rv = Math.max(rv, tmp);
        }

        return rv;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer tokenizer;
        StringBuilder builder = new StringBuilder();

        int N_TC = Integer.parseInt(reader.readLine());

        for (int tc = 0; tc < N_TC; tc++) {
            tokenizer = new StringTokenizer(reader.readLine());

            int n1 = Integer.parseInt(tokenizer.nextToken());
            int n2 = Integer.parseInt(tokenizer.nextToken());

            int[] arr1 = new int[n1];
            int[] arr2 = new int[n2];

            tokenizer = new StringTokenizer(reader.readLine());
            for (int idx = 0; idx < n1; idx++) {
                arr1[idx] = Integer.parseInt(tokenizer.nextToken());
            }

            tokenizer = new StringTokenizer(reader.readLine());
            for (int idx = 0; idx < n2; idx++) {
                arr2[idx] = Integer.parseInt(tokenizer.nextToken());
            }

            builder.append("#" + (tc + 1) + " " + doTc(arr1, arr2)).append("\n");
        }

        writer.write(builder.toString());
        writer.flush();
    }
}