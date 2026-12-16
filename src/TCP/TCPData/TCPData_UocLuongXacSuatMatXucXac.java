package TCP;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

public class TCPData_UocLuongXacSuatMatXucXac {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2207);
        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
        DataInputStream dis = new DataInputStream(socket.getInputStream());

        dos.writeUTF("B23DCCN952;PpWEQ6F0"); dos.flush();
        int n = dis.readInt();
        int[] a = new int[7];
        for(int i = 0; i < n; ++i){
            int x = dis.readInt();
            a[x] ++;
        }

        for(int i = 1; i <= 6; ++i){
            dos.writeFloat((float) (a[i] * 1.0)/n);
            dos.flush();
        }

        dos.close(); dis.close();
    }
}
