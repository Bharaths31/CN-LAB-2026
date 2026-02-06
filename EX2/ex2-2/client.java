import java.io.*; 
import java.net.*; 
import java.util.Scanner; 
public class FileClient { 
 public static void main(String[] args) { 
 final String SERVER = "localhost"; 
 final int PORT = 5000; 
 try (Socket socket = new Socket(SERVER, PORT)) { 
 System.out.println("Connected to server."); 
 BufferedReader in = new BufferedReader( 
 new InputStreamReader(socket.getInputStream())); 
 PrintWriter out = new PrintWriter(socket.getOutputStream(), true); 
 DataInputStream dataIn = new DataInputStream(socket.getInputStream()); 
 DataOutputStream dataOut = new DataOutputStream(socket.getOutputStream()); 
 Scanner scanner = new Scanner(System.in); 
 System.out.println(in.readLine()); // upload/download prompt 
 String choice = scanner.nextLine(); 
 out.println(choice); 
 if ("upload".equalsIgnoreCase(choice)) { 
 System.out.println(in.readLine()); // Enter filename 
 String filename = scanner.nextLine(); 
 out.println(filename); 
 File file = new File(filename); 
 if (!file.exists()) { 
 System.out.println("File does not exist."); 
 return; 
 } 
 FileInputStream fis = new FileInputStream(file); 
 long fileSize = file.length(); 
 dataOut.writeLong(fileSize); 
 byte[] buffer = new byte[4096]; 
 int read; 
 while ((read = fis.read(buffer)) > 0) { 
 dataOut.write(buffer, 0, read); 
 } 
 fis.close(); 
 System.out.println(in.readLine()); // upload success message 
 } else if ("download".equalsIgnoreCase(choice)) { 
 System.out.println(in.readLine()); // Enter filename 
 String filename = scanner.nextLine(); 
 out.println(filename); 
 String response = in.readLine(); 
 if ("FOUND".equalsIgnoreCase(response)) { 
 FileOutputStream fos = new FileOutputStream("downloaded_" + filename); 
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
 System.out.println("File downloaded as 'downloaded_" + filename + "'"); 
 } else { 
 System.out.println("File not found on server."); 
 } 
 } else { 
 System.out.println(in.readLine()); // Invalid choice 
 } 
 socket.close(); 
 } catch (IOException e) { 
 e.printStackTrace(); 
 } 
 } 
}