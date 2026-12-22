package llm.tools;

import java.util.*;

public class FunctionCallingDemo {
  static String getWeather(String city) {
    return city + ": 24 C, sunny (demo)";
  }

  public static void main(String[] args) {
    Map<String, String> call = Map.of("name", "getWeather", "city", "Bengaluru");
    System.out.println("Tool call: " + call);
    System.out.println("Tool result: " + getWeather(call.get("city")));
  }
}
