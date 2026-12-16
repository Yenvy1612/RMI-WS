package TCP;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

public class Character_LoaiBoNguyenAmKiTuThuong {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2208);
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        bw.write("B23DCCN952;x8c45mq"); bw.newLine(); bw.flush();
        String s = br.readLine(), a = "aieou";

        for(int i = 0; i < s.length(); ++i){
            char c = s.charAt(i);
            if(a.contains(c +"")){
                s = s.substring(0, i) + s.substring(i+1, s.length());
                --i;
            }

        }

        bw.write(s); bw.newLine(); bw.flush(); bw.close(); br.close();
    }
}
