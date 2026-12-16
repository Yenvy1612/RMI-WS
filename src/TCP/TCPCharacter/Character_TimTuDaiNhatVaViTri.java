package TCP;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.Arrays;

public class Character_TimTuDaiNhatVaViTri {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2208);
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        bw.write("B23DCCN952;oKOoB5Fc"); bw.newLine(); bw.flush();
        String[] s = br.readLine().split("\\s+");
        int mx = 0, pos = -1; String ans = "";

        for(int i = 0; i < s.length; ++i){
            mx = Math.max(mx, s[i].length());
        }

        for(int i = 0; i < s.length; ++i){
            if(s[i].length() == mx){
                pos = 0;
                for(int j = 0; j < i; ++j){
                    pos += s[j].length() + 1;
                }
                ans = s[i];
                break;
            }
        }

        bw.write(ans); bw.newLine(); bw.flush();
        bw.write(pos +""); bw.newLine(); bw.flush();
        bw.close(); br.close();
    }
}
