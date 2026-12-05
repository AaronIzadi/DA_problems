/*There are n plants in a row, each with a type t_i. We pick one starting plant, and in each step we select the maximal contiguous same-type group containing it and change that whole group to any type we like.
The problem is to find the minimum number of steps needed to make all plants the same type.*/
package homework_2;

import java.io.*;
import java.util.*;

public class botanicalGarden {
    public static void main(String[] args) throws IOException {
        StreamTokenizer st = new StreamTokenizer(new BufferedInputStream(System.in));
        st.nextToken();
        int n = (int) st.nval;

        int[] a = new int[n];
        int m = 0;
        for (int i = 0; i < n; i++) {
            st.nextToken();
            int x = (int) st.nval;
            if (m == 0 || a[m - 1] != x) {
                a[m++] = x;
            }
        }

        // dp[i][j] = longest palindromic subsequence in a[i..j]
        // rolling over i from m-1 down to 0
        int[] prev = new int[m]; // dp[i+1][*]
        int[] cur = new int[m];  // dp[i][*]

        for (int i = m - 1; i >= 0; i--) {
            Arrays.fill(cur, 0);
            cur[i] = 1;
            for (int j = i + 1; j < m; j++) {
                if (a[i] == a[j]) {
                    cur[j] = prev[j - 1] + 2;
                } else {
                    cur[j] = Math.max(prev[j], cur[j - 1]);
                }
            }
            int[] tmp = prev;
            prev = cur;
            cur = tmp;
        }

        int L = prev[m - 1];
        System.out.println((m - 1) - L / 2);
    }
}