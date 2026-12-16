package TCP;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.util.Arrays;

public class TCPData_DemDiemDoiChieuVaTongDoBienThien {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2207);

        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());

        out.writeUTF("B23DCCN952;oNGj55wV"); out.flush();
        String[] s = in.readUTF().split(",");

        int[] k = Arrays.stream(s).mapToInt(Integer::parseInt).toArray();
        int l = k.length;
        int cnt = 0, sum = 0;
        for(int i = 1; i < l-1; ++i){
            if(k[i] > k[i-1] && k[i] > k[i+1]){
                cnt++; sum += Math.abs(k[i+1] - k[i]) + Math.abs(k[i] - k[i-1]);
            }
            else if(k[i] < k[i-1] && k[i] < k[i+1]){
                cnt++; sum += Math.abs(k[i+1] - k[i]) + Math.abs(k[i] - k[i-1]);;
            }
        }
        int tmp =0;
        for(int i = 1; i < l; ++i){
            tmp += Math.abs(k[i] - k[i-1]);
        }
        out.writeInt(cnt); out.flush(); out.writeInt(tmp); out.flush();
        out.close(); in.close();
    }
}
