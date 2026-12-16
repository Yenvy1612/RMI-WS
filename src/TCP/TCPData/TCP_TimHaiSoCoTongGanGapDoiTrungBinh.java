package TCP;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class TCP_TimHaiSoCoTongGanGapDoiTrungBinh {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2206);
        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        String code = "B23DCCC952;TL9Pol9D";
        out.write(code.getBytes());
        out.flush();

        byte[] buffer = new byte[1024];
        int bR = in.read(buffer);
        String data = new String(buffer, 0, bR);

        String[] a = data.split(",");

        List<Double> a1 = new ArrayList<>();
        double mean = 0;
        for(String x : a){
            a1.add(Double.parseDouble(x));
            mean += Double.parseDouble(x);
        }
        mean /= a.length;

        int x = 0, y = 0;
        double mn = mean;
        Arrays.sort(a);
        Collections.sort(a1);

        System.out.println(a[2]);
        System.out.println(a1);
        for(int i = 0; i < a.length; ++i){
            for(int j = i + 1; j < a.length; ++j){
                double z = a1.get(i), t = a1.get(j);
                if(Math.abs(z + t - 2 * mean) <= mn){
                    mn = Math.abs(z + t - 2 * mean);
                    x = (int) z; y = (int) t;
                    System.out.println(mn + " " + mean);
                }
            }
        }
        String res = x + "," + y;
        out.write(res.getBytes());
        out.close();
        in.close();
    }
}
