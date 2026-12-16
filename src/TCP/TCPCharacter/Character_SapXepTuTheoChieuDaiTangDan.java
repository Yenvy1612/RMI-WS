package TCP;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Character_SapXepTuTheoChieuDaiTangDan {

    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2208);
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        bw.write("B23DCCN952;we3kcWxZ"); bw.newLine();bw.flush();
        String s = br.readLine();

        List<String> a = Arrays.asList(s.trim().split("\\s+"));
        a.sort(new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                return o1.length() - o2.length();
            }
        });

        StringBuilder res = new StringBuilder();

        for(int i = 0; i < a.size()-1; ++i){
            res.append(a.get(i) + ", ");
        }
        res.append(a.get(a.size()-1));
        bw.write(res.toString()); bw.newLine(); bw.flush(); bw.close();
        br.close();
    }
}
