package TCP;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Arrays;
import java.util.List;

public class Byte_TimPhanTuLonThuHai {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2206);
        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        out.write("B23DCCN952;4XNRzWzl".getBytes()); out.flush();
        byte[] bf = new byte[1024];
        int br = in.read(bf);
        String[] s = (new String(bf, 0, br)).split(",");
        int[] a = Arrays.stream(s).mapToInt(Integer::parseInt).toArray();
        int mx = Arrays.stream(a).max().getAsInt();
        int x = -1, y = -1;
        for(int i = 0; i < a.length; ++i){
            if(a[i] > y && a[i] < mx){
                y = a[i]; x = i;
            }
        }
        String res = y + "," + x;
        out.write(res.getBytes());
        out.close(); in.close();
    }
}
