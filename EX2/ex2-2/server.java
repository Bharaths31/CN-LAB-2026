import java.io.*; 
import java.net.*; 
public class FileServer { 
 public static void main(String[] args) { 
 final int PORT = 5000; 
 final String REPO = "server_repository"; // folder to save files 
 File folder = new File(REPO); 
 if (!folder.exists()) folder.mkdirs(); // Create repo folder if not exists 
 try (ServerSocket serverSocket = new ServerSocket(PORT)) { 
 System.out.println("Server is running on port " + PORT); 
 while (true) { 
 Socket socket = serverSocket.accept(); 
 System.out.println("Client connected."); 
 BufferedReader in = new BufferedReader( 
 new InputStreamReader(socket.getInputStream())); 
 PrintWriter out = new PrintWriter(socket.getOutputStream(), true); 
 DataInputStream dataIn = new DataInputStream(socket.getInputStream()); 
 DataOutputStream dataOut = new DataOutputStream(socket.getOutputStream()); 
 out.println("Do you want to upload or download? (upload/download): "); 
 String choice = in.readLine(); 
 if ("upload".equalsIgnoreCase(choice)) { 
 out.println("Enter filename to upload:"); 
 String filename = in.readLine(); 
 FileOutputStream fos = new FileOutputStream(REPO + "/" + filename); 
 long fileSize = dataIn.readLong(); 
 byte[] buffer = new byte[4096]; 
 int read; 
 long totalRead = 0; 
 while ((read = dataIn.read(buffer, 0, Math.min(buffer.length, (int)(fileSize -
totalRead)))) > 0) { 
 totalRead += read; 
 fos.write(buffer, 0, read); 
 if (totalRead >= fileSize) break; 
 } 
 fos.close(); 
 System.out.println("File '" + filename + "' uploaded successfully."); 
 out.println("Upload successful."); 
 } else if ("download".equalsIgnoreCase(choice)) { 
 out.println("Enter filename to download:"); 
 String filename = in.readLine(); 
 File file = new File(REPO + "/" + filename); 
 if (file.exists()) { 
 out.println("FOUND"); 
 FileInputStream fis = new FileInputStream(file); 
 long fileSize = file.length(); 
 dataOut.writeLong(fileSize); 
 byte[] buffer = new byte[4096]; 
 int read; 
 while ((read = fis.read(buffer)) > 0) { 
 dataOut.write(buffer, 0, read); 
 } 
 fis.close(); 
 System.out.println("File '" + filename + "' sent to client."); 
 } else { 
 out.println("NOT_FOUND"); 
 System.out.println("File '" + filename + "' not found."); 
 } 
 } else { 
 out.println("Invalid choice."); 
 } 
 socket.close(); 
 System.out.println("Client disconnected."); 
 } 
 } catch (IOException e) { 
 e.printStackTrace(); 
 } 
 } 
}