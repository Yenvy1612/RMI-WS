package TCP;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class Byte_TinhLuyThua {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2206);
        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        out.write("B23DCCN952;Yi0enkF".getBytes()); out.flush();
        byte[] bf = new byte[1024];
        int br = in.read(bf);
        String[] parts = (new String(bf, 0, br)).split("\\|");
        int x = Integer.parseInt(parts[0]), y = Integer.parseInt(parts[1]);
        System.out.println(x +" " + y);
        int s = x;
        while(--y > 0){
            s = s* x;
        }
        out.write((s+ "").getBytes()); out.close(); in.close();
    }
}
