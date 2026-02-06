import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;
import static java.nio.file.StandardOpenOption.CREATE;

public class ProductWriter {
    public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    ArrayList<String> products = new ArrayList<>();
    boolean done = false;


    do {
        String ID = SafeInput.getNonZeroLenString(in, "Enter Product ID ");
        String name = SafeInput.getNonZeroLenString(in, "Enter Product Name");
        String description = SafeInput.getNonZeroLenString(in, "Enter Product Description");
        double cost = SafeInput.getDouble(in, "Enter Product Cost");


        String record = ID + ", " + name + ", " + description + ", " + cost;
        products.add(record);

        done = SafeInput.getYNConfirm(in, "Are you finished adding products?");
    } while (!done);


    String fileName = "ProductTestData.txt";
    File workingDirectory = new File(System.getProperty("user.dir"));
    Path file = Paths.get(workingDirectory.getPath() + "\\src\\" + fileName);

    try {
        OutputStream out = new BufferedOutputStream(Files.newOutputStream(file, CREATE));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(out));

        for(String p : products) {
            writer.write(p, 0, p.length());
            writer.newLine();
        }
        writer.close();
        System.out.println("Product file created successfully!");
    } catch (IOException e) {
        e.printStackTrace();
    }
}
}

