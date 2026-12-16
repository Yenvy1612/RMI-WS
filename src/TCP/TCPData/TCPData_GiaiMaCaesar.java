package TCP;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

public class TCPData_GiaiMaCaesar {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("127.0.0.1", 2207);
        DataInputStream dis = new DataInputStream(socket.getInputStream());
        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

        dos.writeUTF("B23DCCN952;doW5fnkq"); dos.flush();
        String s = dis.readUTF();
        int k = dis.readInt();

        StringBuilder res = new StringBuilder();
        for(int i = 0; i < s.length(); ++i){
            char c = s.charAt(i);
            if(Character.isLetter(c)){
                if(Character.isLowerCase(c)){
                    char tmp =(char) (((int) 26 +  c - 'a' - k%26) % 26 + 'a');
                    res.append(tmp);
                }
                else{
                    char tmp = (char)(( 26 + c - 'A' - k%26) % 26 + 'A');
                    res.append(tmp);
                }
                continue;
            }
            res.append(c);
        }

        dos.writeUTF(res.toString()); dos.flush();
        dos.close();
        dis.close();
    }
}
