package TCP;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class Byte_TinhTongDanhSach {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2206);
        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        out.write("B23DCCN952;PUh9Ki1".getBytes());
        out.flush();

        byte[] bf = new byte[1024];
        int br = in.read(bf);
        String[] s = (new String(bf, 0, br)).split("\\|");
        int sum = 0;
        for(String x:s){
            sum += (int) Integer.parseInt(x);
        }

        out.write((sum +"").getBytes());
        out.close(); in.close();
    }
}
