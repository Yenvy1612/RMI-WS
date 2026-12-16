package TCP;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Character_PhanLoaiTuTheoDoDai {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2208);
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        bw.write("B23DCCN952;C1234567"); bw.newLine(); bw.flush();
        String[] s = br.readLine().split("\\s+");

        List<String> a = new ArrayList<>(), b = new ArrayList<>(), c = new ArrayList<>();
        for (String x : s){
            if(x.length() < 4){
                a.add(x);
            }
            else if(x.length() <= 7) b.add(x);
            else c.add(x);
        }

        bw.write(a.toString() +"," + b.toString() +"," + c.toString()); bw.close(); br.close();
    }
}
