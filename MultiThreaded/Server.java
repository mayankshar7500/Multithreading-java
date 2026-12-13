
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.function.Consumer;

public class Server{

    public Consumer <Socket> getConsumer(){
        return (clientSocket)->{
            try {
                PrintWriter toSocket = new PrintWriter(clientSocket.getOutputStream(), true);
                toSocket.println("Hello from Server, You are connected from this IP :  " + clientSocket.getInetAddress());
            } catch (Exception e) {
                e.printStackTrace();
            }
        };
    }
    public static void main(String args[]){
        int port = 8010;
        Server server = new Server();

        try {
            ServerSocket serversocket = new ServerSocket(port);
            serversocket.setSoTimeout(10000);
            System.out.println("Server is listening on port : " + port);
            while(true){
                Socket clientSocket = serversocket.accept();
                Thread thread = new Thread(()->{
                    server.getConsumer().accept(clientSocket);
                });
                thread.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
}
}