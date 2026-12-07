
import java.io.*;
import java.net.*;
import java.util.*;

public class Client {
    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost", 9002);

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Enter matrix order: ");
        int n = sc.nextInt();

        int[][] a = new int[n][n];

        // Generate random matrix
        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {
                a[i][j] = rand.nextInt(50) + 1;
            }
        }

        // Randomly select matrix type
        int type = rand.nextInt(4);

        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {

                if(type == 0 && i > j)
                    a[i][j] = 0;

                else if(type == 1 && i < j)
                    a[i][j] = 0;

                else if(type == 2 && i != j)
                    a[i][j] = 0;
            }
        }

        // Display matrix
        System.out.println("Generated Matrix:");

        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }

        // Send matrix to server
        ObjectOutputStream out =
            new ObjectOutputStream(socket.getOutputStream());

        out.writeInt(n);
        out.writeObject(a);
        out.flush();

        // Receive result
        DataInputStream in =
            new DataInputStream(socket.getInputStream());

        String result = in.readUTF();

        System.out.println("Matrix Type: " + result);

        socket.close();
        sc.close();
    }
}
