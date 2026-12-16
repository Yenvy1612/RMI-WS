package TCP;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

public class Character_TachKyTuChuSoVaKyTuDacBiet {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2208);
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        bw.write("B23DCCN952;uQWRjN4f"); bw.newLine();bw.flush();

        String s = br.readLine();
        String a = "", b = "";
        for(int i = 0; i < s.length(); ++i){
            char c = s.charAt(i);
            if(Character.isLetter(c) || Character.isDigit(c)){
                a = a + c;
            }
            else b += c;
        }

        bw.write(a ); bw.newLine(); bw.flush();
        bw.write(b); bw.newLine();bw.flush();bw.close();
        br.close();
    }
}
