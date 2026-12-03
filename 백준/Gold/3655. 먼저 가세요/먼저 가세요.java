import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < T; i++) {
            int n = Integer.parseInt(br.readLine());
            String[] wait = br.readLine().split("");
            HashMap<String, Integer> hm = setHashMap(wait);
            HashMap<String, Integer> cnt = setCntHashMap(wait);

            List<String> order = new ArrayList<>(hm.keySet());
            order.sort((a, b) -> hm.get(a) - hm.get(b));

            long save = 0;
            int lastPos = -1;
            for(String s : order) {
                int c = cnt.get(s);
                lastPos += c;
                save += 5 * (hm.get(s) - lastPos) * c;
            }

            sb.append(save).append('\n');
        }
        System.out.println(sb);
    }

    private static HashMap<String, Integer> setHashMap(String[] str) {
        HashMap<String, Integer> hm = new HashMap<>();
        for(int i = 0; i < str.length; i++) {
            hm.put(str[i], i);
        }
        return hm; 
    }

    private static HashMap<String, Integer> setCntHashMap(String[] str) {
        HashMap<String, Integer> cnt = new HashMap<>();
        for(int i = 0; i < str.length; i++) {
            cnt.put(str[i], cnt.getOrDefault(str[i], 0) + 1);
        }

        return cnt;
    }
}
