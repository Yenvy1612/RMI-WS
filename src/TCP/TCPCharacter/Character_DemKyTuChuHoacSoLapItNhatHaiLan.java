package TCP;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Character_DemKyTuChuHoacSoLapItNhatHaiLan {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2208);
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter bw  = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        bw.write("B23DCCN952;CVkVQheX"); bw.newLine();bw.flush();
        String s = br.readLine();
        Map<Character, Integer> mp = new LinkedHashMap<>();
        for(int i = 0; i <s.length(); ++i){
            char c = s.charAt(i);
            if(Character.isLetter(c) || Character.isDigit(c)){
            mp.put(c, mp.getOrDefault(c, 0) + 1);}
        }

        String res = "";
        for(Map.Entry<Character, Integer> entry:mp.entrySet()){
            if(entry.getValue() > 1){ res += entry.getKey() + ":" + entry.getValue() +",";}
            else continue;
        }


        bw.write(res);bw.newLine(); bw.flush(); bw.close();
        br.close();
    }
}
