package RMI.Code;

import RMI.CharacterService;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CharacterService_Ceasar {
    public static void main(String[] args) throws Exception{
        String studentCode = "B23DCCN952", qCode = "local-rmi-character-caesar";

        Registry rg = LocateRegistry.getRegistry("127.0.0.1", 1099);
        CharacterService sv = (CharacterService) rg.lookup("RMICharacterService");

        String data = sv.requestCharacter(studentCode, qCode);
        int r = data.length()%7;
        StringBuilder ans = new StringBuilder();

        for (char c : data.toCharArray()){
            char d = c;
            if('A' <= c && c <= 'Z'){
                d = (char) ('A' + (c - 'A' - r + 26) % 26);
            }
            if('a' <= c && c <= 'z'){
                d = (char) ('a' + (c - 'a' - r + 26) % 26);
            }
            ans.append(String.valueOf(d));
        }

        sv.submitCharacter(studentCode, qCode, ans.toString());
    }
}
