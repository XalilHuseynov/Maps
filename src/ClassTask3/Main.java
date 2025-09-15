package ClassTask3;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        String sentence = "mən proqramlaşdırma proqramlaşdırma mən öyrənirəm çünki mən çünki proqramlaşdırma çox mən maraqlıdır ";
        String []allWords =sentence.split(" ");
        HashMap <String,Integer> wordsSet = new HashMap<>();

        for(String a : allWords){
            if(!wordsSet.containsKey(a)){
                wordsSet.put(a,1);
            }else{
                wordsSet.put(a,(wordsSet.get(a))+1);
            }
        }

        for(Map.Entry<String, Integer> entry : wordsSet.entrySet()){
            String word = entry.getKey();
            Integer count  = entry.getValue();
            System.out.println(word+ " - "+count );
        }


    }
}
