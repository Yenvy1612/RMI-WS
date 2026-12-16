package TCP;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

public class TCPData_TongHieuTich {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2207);
        DataInputStream dis = new DataInputStream(socket.getInputStream());
        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

        dos.writeUTF("B23DCCN952;1T6hNnZ"); dos.flush();
        int a = dis.readInt(), b = dis.readInt();

        dos.writeInt(a + b); dos.flush();
        dos.writeInt(a - b); dos.flush();
        dos.writeInt(a * b); dos.flush();
        dos.close();dis.close();
    }
}
