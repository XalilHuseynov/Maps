package ClassTask4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        List<String> wordList = new ArrayList<>();
        wordList.add("Alma");
        wordList.add("Armud");
        wordList.add("Banan");
        wordList.add("Ananas");
        wordList.add("Avokado");
        wordList.add("Bal");
        System.out.println(wordList);

        Map<Character,List<String>> wordMap = new HashMap<>();

        for(String word :wordList){
            if(wordMap.containsKey(word.charAt(0))){

               List<String> existingList = wordMap.get(word.charAt(0));
               existingList.add(word);

            }else{
                ArrayList<String > newList= new ArrayList<>();
                newList.add(word);
                wordMap.put(word.charAt(0),newList);
            }
        }

        System.out.println(wordMap);





    }
}
