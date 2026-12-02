import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int[] r = new int[N];
        int answer = 1;

        for(int i = 0; i < N; i++) {
            r[i] = Integer.parseInt(br.readLine());
        }
        Arrays.sort(r);

        for(int i = 0; i < N; i ++) {
            if(r[i] <= answer - 1) break;
            answer += 1;
        }

        System.out.println(answer);
        
    }
}