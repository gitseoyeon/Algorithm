import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer str = new StringTokenizer(br.readLine());
        int U = Integer.parseInt(str.nextToken());
        int N = Integer.parseInt(str.nextToken());

        int[] priceCnt = new int[U + 1];
        String[] firstName = new String[U + 1];
        
        for(int i = 0; i < N; i++) {
            str = new StringTokenizer(br.readLine());
            String name = str.nextToken();
            int price = Integer.parseInt(str.nextToken());

            if(priceCnt[price] == 0) firstName[price] = name;
            priceCnt[price] += 1;
        }

        int pick = 0;
        for(int i = 1; i <= U; i++) {
            if(priceCnt[i] == 0) continue;
            if(pick == 0 || priceCnt[i] < priceCnt[pick]) pick = i;
        }

        System.out.println(firstName[pick] + " " + pick);
 

    }
}