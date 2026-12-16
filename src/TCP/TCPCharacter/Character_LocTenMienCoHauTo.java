package TCP;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Character_LocTenMienCoHauTo {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2208);
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        bw.write("B23DCCN952;m1NkVqY"); bw.newLine(); bw.flush();
        String[] s = br.readLine().split(",\\s+");

        List<String> ans = new ArrayList<>();
        for(String x : s){
            if(x.endsWith(".edu")){
                ans.add(x);
            }
        }
        String res = "";
        for(String x : ans){
            res = res + x +", ";
        }
        res = res.substring(0, res.length() - 2);

        bw.write(res); bw.close(); br.close();
    }
}
