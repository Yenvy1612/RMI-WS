package TCP;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Byte_SapXepChanLe {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2206);
        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        out.write("B23DCCN952;rMdCliDV".getBytes());
        out.flush();

        byte[] bf = new byte[2048];
        int br = in.read(bf);
        String[] s = (new String(bf, 0, br)).split(",");

        int[] a = Arrays.stream(s).mapToInt(Integer::parseInt).toArray();
        List<Integer> chan = new ArrayList<>(), le = new ArrayList<>();
        for(int i = 0; i < a.length; ++i){
            if(a[i]%2 == 0){
                chan.add(a[i]);
            }
            else  le.add(a[i]);
        }
        Collections.sort(chan);
        Collections.sort(le);
        String res = chan.toString() +";" + le.toString();
        out.write(res.getBytes());
        out.close(); in.close();
    }
}
