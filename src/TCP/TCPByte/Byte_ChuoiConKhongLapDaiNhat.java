package TCP;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class Byte_ChuoiConKhongLapDaiNhat {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2206);
        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        out.write("B23DCCN952;HyHAk4P5".getBytes());
        out.flush();

        byte[] bf = new byte[1024];
        int br = in.read(bf);
        String data = new String(bf, 0, br);

        int l = data.length();
        String res = "";
        for(int i = 0; i < l ; ++i){
            String tmp = String.valueOf(data.charAt(i));
            for(int j = i + 1; j < l; ++j){
                if (!tmp.contains(data.charAt(j) + "")) {
                    tmp += data.charAt(j);
                }
                else{
                    break;
                }
            }

            if(tmp.length() > res.length()){
                res = tmp;
            }
        }
        res += ";" + res.length();
        out.write(res.getBytes());
        out.close();
        in.close();
    }
}
