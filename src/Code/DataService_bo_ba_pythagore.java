package Code;

import RMI.DataService;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.ArrayList;
import java.util.List;

public class DataService_bo_ba_python {
    public static void main(String[] args) throws Exception{
        String studentCode = "B23DCCN952", qCode = "local-rmi-data-pythagorean";

        Registry rg = LocateRegistry.getRegistry("127.0.0.1", 1099);
        DataService sv = (DataService) rg.lookup("RMIDataService");

        int n = (int) sv.requestData(studentCode, qCode);

        List<List<Integer>> ans = new ArrayList<>();
        for(int a = 1; a < n - 1; ++a){
            for(int b = a + 1; b < n; ++b){
                int sum = a * a + b * b;
                int c = (int) Math.sqrt(sum);

                if(c < n && c * c == sum){
                    List<Integer> list = new ArrayList<>();
                    list.add(a);
                    list.add(b);
                    list.add(c);
                    ans.add(list);
                }
            }
        }

        sv.submitData(studentCode, qCode, ans);
    }
}
