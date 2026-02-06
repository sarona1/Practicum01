import javax.swing.JFileChooser;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
public class PersonReader {
    public static void main(String[] args) {

        JFileChooser chooser = new JFileChooser();
        File workingDirectory = new File(System.getProperty("user.dir"));
        chooser.setCurrentDirectory(workingDirectory);

        try {

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                File selectedFile = chooser.getSelectedFile();
                Path file = selectedFile.toPath();


                InputStream in = new BufferedInputStream(Files.newInputStream(file));
                BufferedReader reader = new BufferedReader(new InputStreamReader(in));


                System.out.printf("%-8s %-15s %-15s %-6s %-4s\n", "ID#", "Firstname", "Lastname", "Title", "YOB");
                System.out.println("================================================================");

                String line;
                while ((line = reader.readLine()) != null) {

                    String[] fields = line.split(", ");

                    String id = fields[0];
                    String firstName = fields[1];
                    String lastName = fields[2];
                    String title = fields[3];
                    String yob = fields[4];


                    System.out.printf("%-8s %-15s %-15s %-6s %-4s\n", id, firstName, lastName, title, yob);
                }
                reader.close();
            } else {
                System.out.println("No file selected. Program terminating.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
