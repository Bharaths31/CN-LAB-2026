import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.io.IOException;

public class ex1 {
    public static void main(String[] args) {
        String urlString = "https://www.bbc.com";
        StringBuilder content = new StringBuilder();

        try {
            URL url = new URL(urlString);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            // 1. SET REQUEST METHOD
            connection.setRequestMethod("GET");

            // 2. ADD USER-AGENT (Crucial for avoiding 403 Forbidden errors)
            connection.setRequestProperty("User-Agent", "Mozilla/5.0"); 

            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);

            // 3. CHECK RESPONSE CODE BEFORE READING
            int status = connection.getResponseCode();
            if (status != 200) {
                System.out.println("Error: Server returned status code " + status);
                return;
            }

            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line);
            }
            reader.close();

            // 4. FIX: Removed the colon from "Result:"
            String result = content.toString(); 

            if (result.length() > 500) {
                System.out.println("First 500 characters of the webpage:");
                System.out.println(result.substring(0, 500));
            } else {
                System.out.println("Webpage content is less than 500 characters:");
                System.out.println(result);
            }

        } catch (MalformedURLException e) {
            System.out.println("Error: Invalid URL format.");
        } catch (IOException e) {
            System.out.println("Error: Unable to connect. Check internet connection or URL.");
            e.printStackTrace(); // Helpful to see the actual error details
        }
    }
}