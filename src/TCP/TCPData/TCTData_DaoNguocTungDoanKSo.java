package TCP;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TCTData_DaoNguocTungDoanKSo {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2207);
        DataInputStream dis = new DataInputStream(socket.getInputStream());
        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

        dos.writeUTF("B23DCCN952;dCNDHojG"); dos.flush();

        int k = dis.readInt();
        String[] s = dis.readUTF().split(",");

        List<String> l = Arrays.asList(s);
        List<String> ans = new ArrayList<>();
        for(int i = 0; i < l.size(); i += k) {
            List<String> tmp = l.subList(i, Math.min(l.size(), i + k));
            System.out.println(tmp);
            ans.addAll(tmp.reversed());
        }

        System.out.println(ans);
        String res = "";
        for(String x: ans){
            res += x +",";
        }

        dos.writeUTF(res.substring(0, res.length()-1)); dos.flush();
        dos.close(); dis.close();
    }
}
