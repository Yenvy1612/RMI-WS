package TCP;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

public class TCPData_ChuyenSoNguyenSangHe8va16 {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2207);
        DataInputStream dis = new DataInputStream(socket.getInputStream());
        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

        dos.writeUTF("B23DCCN952;0LTGyX4p"); dos.flush();
        int n = dis.readInt();

        String ans = String.format("%o", n) + ";" + String.format("%x", n);
        dos.writeUTF(ans); dos.flush(); dos.close(); dis.close();
    }
}
