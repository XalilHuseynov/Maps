package ClassTask2;

import java.util.HashMap;

public class Main {
    public static void main(String[] args) {

        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("alim",81);
        scores.put("qasim",45);
        scores.put("roya",79);
        scores.put("ayhun",93);
        scores.put("ayxan",62);

        int averageScore=0;
        for(int score : scores.values()){
            averageScore+= score;
        }
        averageScore/=scores.size();
        System.out.println("Orta bal : "+averageScore);




    }
}
