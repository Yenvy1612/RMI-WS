package TCP;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Byte_Tinh_tong_cac_so_nguyen_trong_day {
    static boolean isprime(int n){
        if(n < 2) return false;
        for(int i = 2; i * i <= n; ++i){
            if(n%i == 0) return false;
        }
        return true;
    }
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2206);
        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        String code = "B23DCCN952;htKatHFO";
        out.write(code.getBytes());
        out.flush();

        byte[] buffer = new byte[1024];
        int bytesRead = in.read(buffer);

        String data = new String(buffer, 0, bytesRead);

        List<Integer> a = new ArrayList<>();
        String[] a1 = data.split(",");
        int s = 0;
        for(String x:a1){
            int c = Integer.parseInt(x);
            if(isprime(c)) s += c;
        }
        String res = String.format("%d", s);

        out.write(res.getBytes());
        out.close();
        in.close();
    }
}
