package TCP;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class TCPObject_ChuanHoaDiaChiGiaoHang {

    static String vietHoaDau(String s){
        if(s.length() <= 1) return s.toUpperCase();
        return s.substring(0, 1).toUpperCase() + s.substring(1, s.length()).toLowerCase();
    }

    static String loaiBoKyTuDacBiet(String s){
        String ans = "";

        for(int i = 0; i < s.length(); ++i){

            char c = s.charAt(i);
            if(Character.isLetter(c) || Character.isDigit(c)) ans += c;
            System.out.println(ans);
        }

        return ans;
    }

    static String chuanHoaAddr(String s){
        System.out.println("Addr : " + s );
        String[] tmp = s.split("\\s+");
        String res = "";

        for(String x : tmp){
            res += vietHoaDau(loaiBoKyTuDacBiet(x)) + " ";
        }

        return res.substring(0, res.length()-1);
    }

    static String chuSoVaGachNgang(String s){
        String ans = "";
        System.out.println(s);
        for(int i = 0; i < s.length(); ++i){
            char c = s.charAt(i);
            System.out.println(c);
            if(Character.isDigit(c) || c == '-') ans += c;
        }
        return ans;
    }

    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2209);

        ObjectInputStream ois  = new ObjectInputStream(socket.getInputStream());
        ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());


        oos.writeObject("B23DCCN952;AjecapMw");
        Address addr = (Address) ois.readObject();
        System.out.println(chuanHoaAddr(addr.getAddressLine()));
        addr.setAddressLine(chuanHoaAddr(addr.getAddressLine()));
        System.out.println(addr.getAddressLine());
        addr.setPostalCode(chuSoVaGachNgang(addr.getPostalCode()));
        oos.writeObject(addr); oos.flush();
    }
}
