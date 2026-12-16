package TCP;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

public class TCPData_Chuyen10sangHe2vaHe16 {
    public static void main(String[] args) throws Exception{

        Socket socket = new Socket("127.0.0.1", 2207);
        DataInputStream dis = new DataInputStream(socket.getInputStream());
        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

        dos.writeUTF("B23DCCN952;UsLuWWET"); dos.flush();
        int n = dis.readInt();
        String res = Integer.toBinaryString(n) + ";" + Integer.toHexString(n).toUpperCase();

        dos.writeUTF(res);; dos.flush();
        dis.close();

    }
}
