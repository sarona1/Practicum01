import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;

    public class PersonGenerator {

        static void main(String[] args) {

            Scanner in = new Scanner(System.in);
            ArrayList<String> people = new ArrayList<>();

            boolean done = false;

            String ID = "";
            String firstName = "";
            String lastName = "";
            String title = "";
            int YOB = 0;
            String record = "";
            String fileName = "";

            do {
                ID = SafeInput.getNonZeroLenString(in, "Enter the ID (6 digits)");
                firstName = SafeInput.getNonZeroLenString(in, "Enter the First Name");
                lastName = SafeInput.getNonZeroLenString(in, "Enter the Last Name");
                title = SafeInput.getNonZeroLenString(in, "Enter the Title (Mr., Mrs., Ms., Dr., etc.)");
                YOB = SafeInput.getInt(in, "Enter the Year of Birth");
                record = ID + ", " + firstName + ", " + lastName + ", " + title + ", " + YOB;

                people.add(record);


                done = SafeInput.getYNConfirm(in, "Are you done?");

            } while (!done);


            fileName = SafeInput.getNonZeroLenString(in, "Enter the name of the file to save ");


            File workingDirectory = new File(System.getProperty("user.dir"));
            Path file = Paths.get(workingDirectory.getPath() + "\\src\\" + fileName);

            try {
                OutputStream out = new BufferedOutputStream(Files.newOutputStream(file, CREATE));
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(out));

                for(String p : people) {
                    writer.write(p, 0, p.length());
                    writer.newLine();
                }
                writer.close();
                System.out.println("Data file written!");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }


