package TCP;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

public class Character_HieuKiTuGiuaHaiChuoi {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2208);
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        bw.write("B23DCCN952;vYbP7vOA"); bw.newLine(); bw.flush();
        String s1 = br.readLine();
        String s2 = br.readLine();

        for(int i = 0; i <s2.length(); ++i){
            char c = s2.charAt(i);
            if(s1.contains(c +"")){
                s1 = s1.replace(c, ' ');
            }
        }
        String[] s = s1.split("\\s+");
        String res = "";
        for(String x : s){
            res += x;
        }
        bw.write(res); bw.newLine();bw.flush();
        bw.close();br.close();
    }
}
