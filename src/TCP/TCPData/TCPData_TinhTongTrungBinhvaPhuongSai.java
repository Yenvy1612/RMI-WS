package TCP;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

public class TCPData_TinhTongTrungBinhvaPhuongSai {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2207);
        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
        DataInputStream dis = new DataInputStream(socket.getInputStream());

        dos.writeUTF("B23DCCN952;1pKJUCce"); dos.flush();
        int n = dis.readInt(), sum = 0;
        int[] a = new int[n];
        for(int i = 0; i < n; i++){
            a[i] = dis.readInt();
            System.out.println(a[i]);
        }
        
        float x = 0;
        for(int i = 0; i < n; ++i){
            sum = sum + (int) a[i];
        }
        x= (float) (sum * 1.0 )/ n ;
        float var = 0;
        for(int i = 0; i < n; ++i){
            var += Math.pow((double) x - a[i], 2);
        }

        var /= n;

        dos.writeInt(sum); dos.flush();
        dos.writeFloat(x); dos.flush();
        dos.writeFloat(var); dos.flush();
        dos.close();
        dis.close();
    }
}
