package llm.legacy;

import java.util.HashMap;
import java.util.Map;

public class SimpleTokenizer {

    public static void main(String[] args) {

        Map<String, Integer> vocabulary=new HashMap<>();
        vocabulary.put("Java",0);
        vocabulary.put("is",1);
        vocabulary.put("simple",3);

        String text="Java is simple";
        String[] tokens=text.split(" ");

        for(String token:tokens)
        {
            Integer tokenid=vocabulary.get(token);
            System.out.println("Token: "+token+" --->Token ID: "+tokenid);
        }

    }
}
