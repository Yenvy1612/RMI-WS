package TCP;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Arrays;

public class Byte_DayConTongChiaHetCho3 {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 806);
        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        out.write("B23DCCN952;E56FAB67".getBytes());
        out.flush();
        byte[] bf = new byte[1024];
        int br = in.read(bf);
        String[] s = (new String(bf, 0, br)).split(",");
        int[] a = Arrays.stream(s).mapToInt(Integer::parseInt).toArray();

        int[] dp = new int[a.length];
        dp[0] = a[0];
        for(int i = 1; i < a.length; ++i){
            dp[i] = a[i] + dp[i-1];
        }

        int mx = 0, x = -1, y = -1;
        for(int i = 0; i < a.length; ++i){
            for(int j = i + 1; j < a.length; ++j){
                int sum = dp[j] - dp[i] + a[i];
                if(sum % 3 == 0 && j - i + 1 > mx){
                    mx = Math.max(j - i + 1, mx);
                    x = i;
                    y = j;
                }
            }
        }
        out.write((x +"," + y).getBytes());
        out.close(); in.close();
    }
}
