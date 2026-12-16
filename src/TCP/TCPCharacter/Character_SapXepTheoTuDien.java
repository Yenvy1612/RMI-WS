package TCP;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.Arrays;
import java.util.Comparator;

public class Character_SapXepTheoTuDien {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2208);
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        bw.write("B23DCCN952;CZMrJdmx"); bw.newLine(); bw.flush();
        String[] s = br.readLine().split("\\s+");

        Arrays.sort(s, new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                return o1.compareTo(o2);
            }
        });

        String res = "";
        for(String x : s){
            res += x +" ";
        }
        res =res.trim();

        System.out.println(res);
        bw.write(res);
        bw.newLine(); bw.flush(); bw.close(); br.close();
    }
}
