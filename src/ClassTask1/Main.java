package ClassTask1;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        HashMap<String, String> sozler = new HashMap<>();
        sozler.put("alma","apple");
        sozler.put("salam","hello");
        sozler.put("dil","language");
        sozler.put("yaxsi","good");
        sozler.put("pis","bad");

        System.out.print("Soz daxil et : ");
        String userWord= input.nextLine();

        Set<Map.Entry<String, String>> entries = sozler.entrySet();

        System.out.println();
        if(!sozler.containsKey(userWord)){
            System.out.println("Soz tapilmadi ");
        }else{
            System.out.println("Sozun tercumesi "+sozler.get(userWord) );
        }


        System.out.println("\nSozler : ");
        for(Map.Entry<String,String> entry : sozler.entrySet()  ){
            String aze = entry.getKey();
            String eng = entry.getValue();
            System.out.println(aze + " - "+eng);
        }




    }
}
