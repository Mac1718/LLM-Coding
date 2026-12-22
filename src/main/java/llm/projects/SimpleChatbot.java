package llm.projects;

import java.util.*;

public class SimpleChatbot {
  public static void main(String[] args) {
    Scanner s = new Scanner(System.in);
    System.out.println("Offline chatbot (type exit):");
    while (true) {
      System.out.print("You: ");
      String input = s.nextLine();
      if (input.equalsIgnoreCase("exit")) break;
      System.out.println("Bot: You said: " + input + ". Connect an API for generated replies.");
    }
  }
}
