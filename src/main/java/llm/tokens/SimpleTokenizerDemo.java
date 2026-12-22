package llm.tokens;

import java.util.*;

/** Splits text into words and punctuation; production tokenizers use subwords. */
public class SimpleTokenizerDemo {
  public static void main(String[] args) {
    String text = "Hello, Java!";
    List<String> tokens = Arrays.asList(text.replaceAll("([,.!?])", " $1").trim().split("\\s+"));
    System.out.println(tokens);
  }
}
