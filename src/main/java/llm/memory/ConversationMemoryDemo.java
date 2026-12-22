package llm.memory;

import java.util.*;

public class ConversationMemoryDemo {
  public static void main(String[] args) {
    Deque<String> history = new ArrayDeque<>();
    history.add("User: My name is Ana");
    history.add("Assistant: Nice to meet you, Ana");
    System.out.println(history);
    System.out.println("Keep only recent messages to control context size.");
  }
}
