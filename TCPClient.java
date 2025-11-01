import java.io.*; 
import java.net.*; 
public class TCPClient { 
public static void main(String[] args) { 
String serverAddress = "127.0.0.1"; // localhost 
int port = 5000; 
try (Socket socket = new Socket(serverAddress, port); 
BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream())); 
PrintWriter out = new PrintWriter(socket.getOutputStream(), true); 
BufferedReader console = new BufferedReader(new InputStreamReader(System.in))) { 
String input; 
System.out.println("Connected to server. Type 'exit' to quit."); 
while (true) { 
System.out.print("Enter a string: "); 
input = console.readLine(); 
if (input.equalsIgnoreCase("exit")) { 
System.out.println("Closing connection..."); 
break; 
} 
out.println(input); // Send string to server 
String response = in.readLine(); // Receive reversed string 
System.out.println("Reversed string from server: " + response); 
} 
} catch (IOException e) { 
System.out.println("Client error: " + e.getMessage()); 
} 
} 
} 
