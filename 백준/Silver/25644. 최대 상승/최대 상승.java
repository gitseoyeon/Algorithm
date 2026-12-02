import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        StringTokenizer str = new StringTokenizer(br.readLine());
        int buy = Integer.parseInt(str.nextToken());
        int profit = 0;
        for(int i = 1; i < N; i++) {
           int price = Integer.parseInt(str.nextToken());
           profit = Math.max(profit, price - buy);
           buy = Math.min(price, buy);
        }
        System.out.println(profit);

    }
}
