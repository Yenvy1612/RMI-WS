package TCP;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

public class Character_DaoNguocTungTuVaGiuNguyenThuTu {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2208);
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        bw.write("B23DCCN952;A9876543"); bw.newLine();bw.flush();
        String[] s = br.readLine().split("\\s+");

        String res = "";
        for(String x : s){
            StringBuilder tmp = new StringBuilder(x);
            res += tmp.reverse().toString() +" ";
        }
        res = res.trim();

        bw.write(res); bw.close(); br.close();
    }
}
