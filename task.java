import java.util.*;

public class task {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) {
            return;
        }
        int n = sc.nextInt();

        int[] d = new int[n];
        for (int i = 0; i < n; i++) {
            d[i] = sc.nextInt();
        }

        Arrays.sort(d);

        int done = 0;
        for (int i = 0; i < n; i++) {
            int finishTime = done + 1;
            if (finishTime <= d[i]) {
                done++;
            }
        }

        System.out.println(done);
    }
}