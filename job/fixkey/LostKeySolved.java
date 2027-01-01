import java.util.*;
public class LostKeySolved { public static void main(String[] a) { Map<List<String>, Integer> prices = new HashMap<>(); List<String> key = new ArrayList<>(List.of("bell")); prices.put(key, 12); key.add("red"); System.out.println(prices.get(key)); key.remove("red"); System.out.println(prices.get(key)); } }
