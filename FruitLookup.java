// A simple program that fetches fruit information from the FruityVice API
// and prints the name, ID, family, sugar and carbohydrate values.
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;

public class FruitLookup {

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Please enter a fruit name.");
            System.out.println("Example: java FruitLookup banana");
            System.out.println("JSON:    java FruitLookup banana --json");
            return;
        }

        String fruitName = args[0].toLowerCase();
        boolean outputJson = (args.length > 1 && args[1].equalsIgnoreCase("--json"));

        try {

            // Get the fruit data from the API using our helper method
            String json = fetchFruitJson(fruitName);

            if (outputJson) {
                System.out.println(json);
                return;
            }

            String name = getValue(json, "\"name\":\"", "\"");
            String id = getValue(json, "\"id\":", ",");
            String family = getValue(json, "\"family\":\"", "\"");
            String sugar = getValue(json, "\"sugar\":", ",");
            String carbs = getValue(json, "\"carbohydrates\":", ",");

            System.out.println("Name: " + name);
            System.out.println("ID: " + id.trim());
            System.out.println("Family: " + family);
            System.out.println("Sugar (g): " + sugar.trim());
            System.out.println("Carbohydrates (g): " + carbs.trim());

        } catch (Exception e) {
            System.out.println("Error fetching fruit data. Check fruit name or service.");
        }
    }

    // This method connects to the FruityVice API and returns the fruit data as JSON
    public static String fetchFruitJson(String fruitName) throws Exception {

        String urlString = "https://www.fruityvice.com/api/fruit/" + fruitName;

        URL url = new URL(urlString);
        BufferedReader reader = new BufferedReader(new InputStreamReader(url.openStream()));

        StringBuilder sb = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }

        reader.close();

        return sb.toString();
    }

    // Simple method to pull specific values from the JSON response
    private static String getValue(String text, String start, String end) {

        int startIndex = text.indexOf(start);

        if (startIndex == -1) return "";

        startIndex += start.length();

        int endIndex = text.indexOf(end, startIndex);

        if (endIndex == -1) return "";

        return text.substring(startIndex, endIndex);
    }
}