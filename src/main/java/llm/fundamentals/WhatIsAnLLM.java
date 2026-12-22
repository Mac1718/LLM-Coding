package llm.fundamentals;

/** A tiny analogy: an LLM predicts a likely next token from context. */
public class WhatIsAnLLM {
  public static void main(String[] args) {
    String[] context = {"Java", "is", "a"};
    System.out.println(String.join(" ", context) + " ... (next-token prediction)");
  }
}
