package TCP;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

public class TCPData_TinhUCLNBCNN_TongTich {
    static int ucln(int a, int b){
        if(b == 0) return a;
        return ucln(b, a%b);
    }

    static int bcnn(int a, int b){
        return (int) a*b / ucln(a,b);
    }
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2207);

        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
        DataInputStream dis = new DataInputStream(socket.getInputStream());

        dos.writeUTF("B23DCCN952;nkBwM6AE"); dos.flush();

        int a = dis.readInt(), b = dis.readInt();
        int ucln = ucln(a, b), bcnn = a * b / ucln;
        dos.writeInt(ucln); dos.flush();
        dos.writeInt(bcnn); dos.flush();

        dos.writeInt(a + b); dos.flush();
        dos.writeInt(a * b); dos.flush();
        dos.close(); dis.close();
    }
}
