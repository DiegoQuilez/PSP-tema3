import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPClient;

import java.io.*;
import java.util.Scanner;

public class ClienteFTP {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FTPClient ftp = new FTPClient();

        try {
            System.out.print("Servidor: ");
            String server = sc.nextLine();
            System.out.print("Usuario: ");
            String user = sc.nextLine();
            System.out.print("Contraseña: ");
            String pass = sc.nextLine();

            ftp.connect(server);
            System.out.println(ftp.getReplyString());

            if (!ftp.login(user, pass)) {
                System.out.println("Error de autenticación");
                return;
            }

            ftp.enterLocalPassiveMode();
            ftp.setFileType(FTP.BINARY_FILE_TYPE);

            // Listar archivos
            System.out.println("Contenido del directorio:");
            for (var file : ftp.listFiles()) {
                System.out.println(file.getName());
            }

            // Descargar archivo
            System.out.print("Archivo a descargar: ");
            String remoto = sc.nextLine();
            FileOutputStream fos = new FileOutputStream(remoto);
            ftp.retrieveFile(remoto, fos);
            fos.close();

            // Subir archivo
            System.out.print("Archivo a subir: ");
            String local = sc.nextLine();
            FileInputStream fis = new FileInputStream(local);
            ftp.storeFile(local, fis);
            fis.close();

            ftp.logout();
            ftp.disconnect();
            System.out.println("Operación finalizada");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
