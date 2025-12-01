import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;



public class readingFile {
    public static void main(String[] args) {

        // Getting filepath from the user
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            
            // Get the current working directory
            String cwd = System.getProperty("user.dir");
        
            String filename = br.readLine();
            
            String filePath = cwd + "\\" + filename;

            File file = new File(filePath);

            if(file.exists() && file.isFile()) {
                System.out.println("File exists: " + filePath);
            } else {
                System.out.println("File not found: " + filePath);
            }

        } catch (Exception e) {
            System.out.println("Error occured: " + e.getMessage());   
        }

        
    }
}
