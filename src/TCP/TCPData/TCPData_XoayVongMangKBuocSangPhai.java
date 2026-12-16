package TCP;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.util.Arrays;
import java.util.List;

public class TCPData_XoayVongMangKBuocSangPhai {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2207);
        DataInputStream dis = new DataInputStream(socket.getInputStream());
        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

        dos.writeUTF("B23DCCN952;C6D7E8F9"); dos.flush();
        int k = dis.readInt();
        String[] s = dis.readUTF().split(",");
        String res = "";
        k = k%s.length;

        for(int i = s.length - k; i < s.length; ++i){
            res += s[i] + ",";
        }

        for(int i = 0; i < s.length - k; ++i){
            res += s[i] + ",";
        }

        res = res.substring(0, res.length()-1);

        dos.writeUTF(res); dos.flush(); dis.close();dos.close();
    }
}
