package TCP;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static java.util.Arrays.stream;

public class Byte_SinhDayCollatz {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2206);
        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        out.write("B23DCCN952;BDF0CKv5".getBytes());
        out.flush();

        byte[] buffer = new byte[1024];
        int bR = in.read(buffer);
        int n = Integer.parseInt(new String(buffer, 0, bR));
        List<Integer> a = new ArrayList<>();
        while(n > 1){
            a.add(n);
            if(n % 2 == 1) n = n * 3 + 1;
            else n /= 2;
        }
        a.add(1);
        String res = "";
        for(int i : a){
            res = res + i + " ";
        }
        res = res.trim();
        res +="; " + a.size();
        out.write(res.getBytes());
        out.close();
        in.close();
    }
}
