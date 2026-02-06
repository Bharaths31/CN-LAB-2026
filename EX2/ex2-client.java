import java.io.*; 
import java.net.*; 
import java.util.Scanner; 
public class EchoClient { 
 public static void main(String[] args) { 
 final String SERVER = "localhost"; 
 final int PORT = 12345; 
 try (Socket socket = new Socket(SERVER, PORT)) { 
 System.out.println("Connected to server."); 
 BufferedReader in = new BufferedReader( 
 new InputStreamReader(socket.getInputStream())); 
 PrintWriter out = new PrintWriter(socket.getOutputStream(), true); 
 Scanner scanner = new Scanner(System.in); 
 String input; 
 while (true) { 
 System.out.print("You: "); 
 input = scanner.nextLine(); 
 out.println(input); // Send to server 
 if (input.equalsIgnoreCase("bye")) { 
 System.out.println("Connection closed."); 
 break; 
 } 
 String response = in.readLine(); // Receive echo 
 System.out.println("Server: " + response); 
 } 
 socket.close(); 
 } catch (IOException e) { 
 System.out.println("Client error: " + e.getMessage()); 
 } 
 } 
}