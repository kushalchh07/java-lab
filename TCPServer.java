import java.io.*; 
import java.net.*; 
public class TCPServer { 
public static void main(String[] args) { 
int port = 5000; 
try (ServerSocket serverSocket = new ServerSocket(port)) { 
System.out.println("Server started on port " + port); 
while (true) { 
Socket clientSocket = serverSocket.accept(); 
System.out.println("Client connected: " + clientSocket.getInetAddress()); 
// Handle each client in a new thread 
new ClientHandler(clientSocket).start(); 
} 
} catch (IOException e) { 
System.out.println("Server error: " + e.getMessage()); 
} 
} 
} 
class ClientHandler extends Thread { 
private Socket clientSocket; 
ClientHandler(Socket socket) { 
this.clientSocket = socket; 
} 
@Override 
public void run() { 
try ( 
BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream())); 
PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true) 
) { 
String input = in.readLine(); 
System.out.println("Received from client: " + input); 
// Reverse the string and send back 
String reversed = new StringBuilder(input).reverse().toString(); 
out.println(reversed); 
} catch (IOException e) { 
System.out.println("Client error: " + e.getMessage()); 
} finally { 
try { 
clientSocket.close(); 
} catch (IOException e) { 
System.out.println("Error closing client socket: " + e.getMessage()); 
} 
} 
} 
} 
