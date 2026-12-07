 

import java.net.*;

public class TimeClient {
    public static void main(String[] args) throws Exception {

        DatagramSocket client = new DatagramSocket();

        byte[] data = "TIME".getBytes();

        InetAddress address =
            InetAddress.getByName("localhost");

        DatagramPacket request =
            new DatagramPacket(data, data.length, address, 5000);

        client.send(request);

        byte[] buffer = new byte[100];

        DatagramPacket response =
            new DatagramPacket(buffer, buffer.length);

        client.receive(response);

        String time = new String(
            response.getData(), 0, response.getLength()
        );

        System.out.println("Server Time: " + time);

        client.close();
    }
}
