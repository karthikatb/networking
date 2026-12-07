
import java.net.*;
import java.util.Date;

public class TimeServer {
    public static void main(String[] args) throws Exception {

        DatagramSocket server = new DatagramSocket(5000);
        System.out.println("Time Server Started...");

        while (true) {
            byte[] buffer = new byte[100];

            DatagramPacket request =
                new DatagramPacket(buffer, buffer.length);

            server.receive(request);

            new Thread(() -> {
                try {
                    String time = new Date().toString();
                    byte[] data = time.getBytes();

                    DatagramPacket response = new DatagramPacket(
                        data, data.length,
                        request.getAddress(), request.getPort()
                    );

                    server.send(response);

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }).start();
        }
    }
}
