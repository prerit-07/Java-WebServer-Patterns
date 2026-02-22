
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public void run() throws IOException{
        int port = 8010;

        ServerSocket  socket = new ServerSocket(port);
            // This waits 10 seconds for a connection before throwing a SocketTimeoutException
            socket.setSoTimeout(10000);
            System.out.println("Server started on port " + port);

        while (true){
            System.out.println("server is listening on port " + port);
            Socket acceptedConnection = socket.accept();
            System.out.println("Connection accepted from client " + acceptedConnection.getRemoteSocketAddress());
            PrintWriter toClient = new PrintWriter(acceptedConnection.getOutputStream());
            BufferedReader fromClient = new BufferedReader(new InputStreamReader(acceptedConnection.getInputStream()));
            toClient.println("Hello from the server");
            toClient.close();
            fromClient.close();
            acceptedConnection.close();
        }
    }

    public static void main(String[] args) {
        Server server = new Server();
        try {
            server.run();
        }catch (Exception ex){
            ex.printStackTrace();
        }
    }
}
