package TCP;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

public class Character_DaoNguocTungTuRoiNenRLE {

    static String nenrle(String s){
        StringBuilder res = new StringBuilder();
        int cnt = 1;
        for(int i = 1; i < s.length(); ++i){
            char c = s.charAt(i), p = s.charAt(i-1);
            if(c == p){
                cnt ++;
            }
            else{
                if(cnt >= 2){
                    res.append(p).append(cnt);
                }
                else res.append(p);
                cnt = 1;
            }
        }
        if(cnt >= 2){
            res.append(s.charAt(s.length()-1)).append(cnt);
        }
        else res.append(s.charAt(s.length()-1));
        return res.toString();
    }
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2208);
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        bw.write("B23DCCN952;ji3fQD3Q"); bw.newLine(); bw.flush();

        String s = br.readLine();
        String[] a = s.trim().split("\\s+");
        String res = "";
        for(String x : a){
            StringBuilder tmp = new StringBuilder(x);
            res += nenrle(tmp.reverse().toString()) + " ";
        }

        res = res.trim();
        bw.write(res); bw.newLine(); bw.flush(); bw.close(); br.close();
    }
}
