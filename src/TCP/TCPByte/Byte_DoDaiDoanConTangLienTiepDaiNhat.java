package TCP;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Arrays;

public class Byte_DoDaiDoanConTangLienTiepDaiNhat {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 806);
        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        out.write("B23DCCN952;76B68B3B".getBytes());
        out.flush();
        byte[] bf = new byte[1024];
        int br = in.read(bf);
        String[] s = (new String(bf, 0, br)).split(",");
        int[] a = Arrays.stream(s).mapToInt(Integer::parseInt).toArray();
        int ans = 1;
        for(int i = 0; i < a.length; ++i){
            int tmp = a[i];
            for(int j = i + 1; j < a.length; ++j){
                if(a[j] >= tmp){
                    tmp = a[j];
                }
                else{
                    ans = Math.max(ans, j-i); break;
                }
            }
        }

        out.write(("" + ans).getBytes());
        out.close();in.close();
    }
}
