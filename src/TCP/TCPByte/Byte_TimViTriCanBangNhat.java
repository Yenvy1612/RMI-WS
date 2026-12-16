package TCP;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Arrays;
import java.util.List;

public class Byte_TimViTriCanBangNhat {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2206);
        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        out.write("B23DCCN952;zmNHK0Y7".getBytes());
        out.flush();

        byte[] buffer = new byte[1024];
        int bR = in.read(buffer);
        String[] data =( new String(buffer, 0, bR)).split(",");

        List<Integer> a1 = Arrays.stream(data)
                .map(Integer::parseInt)
                .toList();
        int l = a1.size();
        int[] dp = new int[a1.size()];
        dp[0] = a1.get(0);
        for(int i = 1; i <l; ++ i){
            dp[i] += a1.get(i) + dp[i-1];
        }

        int mn = 9999, tp = 0, tt = 0, dl, vt = 0;
        for(int i = 1; i <l-1; ++i){
            int tt1 = dp[i-1], tp1 = dp[l-1] -dp[i];
            dl = (int) Math.abs(tp1 - tt1);
            if(dl < mn){
                tt = tt1; tp = tp1;
                vt = i;
                mn = dl;
            }
        }
        dl = Math.abs(tp - tt);

        String res = vt+","+tt+","+tp+","+dl;
        out.write(res.getBytes());
        out.close();
        in.close();
    }
}
