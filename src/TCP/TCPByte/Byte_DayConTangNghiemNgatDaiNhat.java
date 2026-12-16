package TCP;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Byte_DayConTangNghiemNgatDaiNhat {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2206);
        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        out.write("B23DCCN952;XGIm2Fc7".getBytes());
        out.flush();
        byte[] bf = new byte[1024];
        int br = in.read(bf);
        String[] data = (new String(bf, 0, br)).split(",");

        int[] a = Arrays.stream(data).mapToInt(Integer::parseInt).toArray();
        int[] dp = new int[a.length], x = dp; Arrays.fill(x, -1);
        int mx = 1;
        dp[0] = 1;
        for(int i = 1; i < a.length; ++i){
            dp[i] = 1;
            int m1 = dp[i-1];
            for(int j = 0; j < i; ++j){
                if(a[i] > a[j] && dp[j] > dp[i]-1){
                    dp[i] = Math.max(dp[j] + 1, dp[i]);
                    m1 = dp[j];
                    x[i] = j;
                    System.out.println(a[i] + " " + a[j] + " " + dp[i] + " " + dp[j]);
                }
            }
            mx = Math.max(dp[i], mx);
        }

        System.out.println(mx);
        List<Integer> a1 = new ArrayList<>();
        int endIndex = 0;
        for(int i = 0; i < a.length; ++i){
            if(dp[i] == mx){
                endIndex = i;
                break;
            }
        }
        while(endIndex != -1){
            a1.add(a[endIndex]);
            endIndex = x[endIndex];
        }

        a1 = a1.reversed();
        System.out.println(a1);
        String res = "";
        for(Integer t : a1){
            res += t + ",";
        }
        res = res.substring(0, res.length()-1) + ";" + a1.size();
        out.write(res.getBytes());
        out.close();
        in.close();
    }
}
