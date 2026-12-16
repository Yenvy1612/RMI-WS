package TCP;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Character_TimTuChuaItNhatHaiNguyenAm {
    static boolean soNALonHon1(String a){
        int cnt = 0;
        for(int i = 0; i < a.length(); ++i){
            if("aieou".contains(a.charAt(i) + "")) cnt ++;
            if(cnt >= 2) return true;
        }

        return false;
    }
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2208);
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        bw.write("B23DCCN952;B6543210"); bw.newLine(); bw.flush();
        String[] s = br.readLine().split("\\s+");
        List<String> res = new ArrayList<>();

        for(String x : s){
            if(soNALonHon1(x)) res.add(x);
        }

        String r = res.toString();
        r = r.substring(1, r.length()-1);

        bw.write(r); bw.close();br.close();
    }
}
