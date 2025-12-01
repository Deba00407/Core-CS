import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;
import java.io.FileReader;

public class fileHandling {
    public static void main(String[] args) throws Exception {
        File file = new File("hello.txt");

        Scanner sc = new Scanner(System.in);

        String content = "";
        FileWriter writer = null;

        content = sc.nextLine();
        sc.close();

        // Writing to a file
        try {
            writer = new FileWriter(file);
            if (content.equals("")) {
                throw new Exception("Content received was empty");
            }
            writer.write(content);
            System.out.println("File written successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            try {
                writer.close();
            } catch (Exception e) {
                System.out.println("Error while closing file writer: " + e.getMessage());
            }
        }

        System.out.println();

        // // Reading from a file
        // BufferedReader br = null;
        // try {
        //     br = new BufferedReader(new FileReader(file));
        //     String line, readContentString = "";
        //     while ((line = br.readLine()) != null) {
        //         readContentString += line;
        //     }

        //     if (!readContentString.equals(null)) {
        //         System.out.println("Content read: " + readContentString);
        //     } else {
        //         throw new Exception("Read string was empty");
        //     }
        // } catch (Exception e) {
        //     System.out.println("Error while reading file: " + e.getMessage());
        // } finally {
        //     if (br != null) {
        //         try {
        //             br.close();
        //         } catch (Exception e) {
        //             System.out.println("Error closing file reader: " + e.getMessage());
        //         }
        //     }
        // }


        // Try with resources -> automatically closes resources after try block is executed
        try (BufferedReader br = new BufferedReader(new FileReader(file))){
            String line, readContentString = "";
            while ((line = br.readLine()) != null) {
                readContentString += line;
            }

            if (!readContentString.equals(null)) {
                System.out.println("Content read: " + readContentString);
            } else {
                throw new Exception("Read string was empty");
            }
        } catch (Exception e) {
            System.out.println("Error while reading file: " + e.getMessage());
        }
    }
}
