import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.Scanner;

public class DataInput {

    public static void main(String[] args) {

        try {
            OutputStream os = new FileOutputStream("/Users/ayuna/Documents/datainput.txt", true);

            Scanner s = new Scanner(System.in);
            String data;

            while (true) {

                System.out.print("Masukkan kalimat (ketik 'exit' untuk keluar) : ");
                data = s.nextLine();

                // Jika user mengetik "exit", maka program berhenti
                if (data.equalsIgnoreCase("exit")) {
                    break;
                }

                os.write((data + "\n").getBytes());

                // Memastikan data langsung tersimpan ke file
                os.flush();

                System.out.println("Pengiriman data berhasil");
            }

            // Menutup file setelah selesai
            os.close();
            System.out.println("Program selesai");

        } catch (Exception e) {
            System.err.println("Pengiriman data tidak berhasil");
        }
    }
}
