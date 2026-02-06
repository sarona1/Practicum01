import javax.swing.JFileChooser;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class ProductReader {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        File workingDirectory = new File(System.getProperty("user.dir"));
        chooser.setCurrentDirectory(workingDirectory);

        try {
            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                Path file = chooser.getSelectedFile().toPath();
                InputStream in = new BufferedInputStream(Files.newInputStream(file));
                BufferedReader reader = new BufferedReader(new InputStreamReader(in));


                System.out.printf("%-8s %-15s %-30s %-10s\n", "ID#", "Name", "Description", "Cost");
                System.out.println("================================================================================");

                String line;
                while ((line = reader.readLine()) != null) {
                    String[] f = line.split(", ");
                    System.out.printf("%-8s %-15s %-30s %-10s\n", f[0], f[1], f[2], f[3]);
                }
                reader.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}