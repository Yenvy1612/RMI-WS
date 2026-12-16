package TCP;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Arrays;

public class Byte_KhoangCachNhoNhat {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2206);
        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        out.write("B23DCCN952;TbzkNfL3".getBytes());
        out.flush();

        byte[] bf = new byte[1024];
        int br = in.read(bf);
        String[] dt = (new String(bf, 0, br)).split(",");

        int[] a = Arrays.stream(dt).mapToInt(Integer::parseInt).toArray();
        int mn = 999, x = -1, y = -1;

        for(int i = 1; i < a.length; ++i){
            for(int j = 0; j < i; ++j){
                if(Math.abs(a[i] - a[j]) < mn){
                    mn = Math.abs(a[i] - a[j]);
                    x = Math.min(a[i], a[j]);
                    y = Math.max(a[i], a[j]);
                }
            }
        }

        String res = mn + "," + x +"," + y;
        out.write(res.getBytes());
        out.close(); in.close();
    }
}
