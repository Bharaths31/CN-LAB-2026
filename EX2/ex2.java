import java.io.*; 
import java.net.*; 
public class ex2 { 
 public static void main(String[] args) { 
 final int PORT = 12345; 
 try (ServerSocket serverSocket = new ServerSocket(PORT)) { 
 System.out.println("Server started. Waiting for client..."); 
 Socket clientSocket = serverSocket.accept(); 
 System.out.println("Client connected: " + clientSocket.getInetAddress()); 

 BufferedReader in = new BufferedReader( 
 new InputStreamReader(clientSocket.getInputStream())); 
 PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true); 
 String message; 
 while ((message = in.readLine()) != null) { 
 System.out.println("Received from client: " + message); 
 out.println(message); // Echo back 
 if (message.equalsIgnoreCase("bye")) { 
 System.out.println(" 'bye' received. Closing connection."); 
 break; 
 } 
 } 
 clientSocket.close(); 
 System.out.println("Connection closed."); 
 } catch (IOException e) { 
 System.out.println(" Server error: " + e.getMessage()); 
 } 
 } 
} 