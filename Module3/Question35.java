import java.io.*;
import java.net.*;

public class Question35Server {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(1234);
        System.out.println("Server started. Waiting for client...");

        Socket socket = serverSocket.accept();
        System.out.println("Client connected.");

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        String msg;
        while ((msg = in.readLine()) != null) {
            System.out.println("Client: " + msg);
            out.println("Server received: " + msg);
        }

        socket.close();
        serverSocket.close();
    }
}
//
//import java.io.*;
//        import java.net.*;
//
//public class Question35Client {
//    public static void main(String[] args) throws IOException {
//        Socket socket = new Socket("localhost", 1234);
//
//        BufferedReader console = new BufferedReader(new InputStreamReader(System.in));
//        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
//        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
//
//        String msg;
//        while ((msg = console.readLine()) != null) {
//            out.println(msg);
//            System.out.println("Server: " + in.readLine());
//        }
//
//        socket.close();
//    }
//}

