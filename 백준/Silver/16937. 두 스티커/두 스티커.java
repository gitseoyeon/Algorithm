import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int H, W;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer str = new StringTokenizer(br.readLine());
        H = Integer.parseInt(str.nextToken());
        W = Integer.parseInt(str.nextToken());
        int N = Integer.parseInt(br.readLine());
        int[][] paper = new int[N][2];
        for(int i = 0; i < N; i++) {
            str = new StringTokenizer(br.readLine());
            paper[i][0] = Integer.parseInt(str.nextToken());
            paper[i][1] = Integer.parseInt(str.nextToken());
        }

        int max = 0;

        for (int i = 0; i < N; i++) {
            for (int j = i + 1; j < N; j++) {
                int r1 = paper[i][0], c1 = paper[i][1];
                int r2 = paper[j][0], c2 = paper[j][1];

                if (isAttach(r1, c1, r2, c2)) {
                    max = Math.max(max, r1 * c1 + r2 * c2);
                }
            }
        }

        System.out.println(max);


    }    

    private static boolean isAttach(int r1, int c1, int r2, int c2) {
        if(r1 + r2 <= H && Math.max(c1, c2) <= W) return true;
        if(Math.max(r1, r2) <= H && c1 + c2 <= W) return true;

        if(c1 + r2 <= H && Math.max(r1, c2) <= W) return  true;
        if(Math.max(c1, r2) <= H && r1+ c2 <= W) return true;

        if(r1 + c2 <= H && Math.max(c1, r2) <= W) return true;
        if(Math.max(r1, c2) <= H && c1 + r2 <= W) return true;

        if(c1 + c2 <= H && Math.max(r1, r2) <= W) return true;
        if(Math.max(c1, c2) <= H && r1 + r2 <= W) return true;


        return false;
    }
}
