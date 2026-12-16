package TCP;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

public class TCPData_daoNguocToanBoChuoi {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2207);
        DataInputStream dis = new DataInputStream(socket.getInputStream());
        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

        dos.writeUTF("B23DCN952;BdxyEqh"); dos.flush();
        StringBuilder sb = new StringBuilder(dis.readUTF());

        dos.writeUTF(sb.reverse().toString()); dos.flush();
        dis.close();
    }
}
