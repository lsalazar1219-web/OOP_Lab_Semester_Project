import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TextToArray {

    public String[] convertTextToArray(String file_name) throws IOException {
        return convertTextToArray(file_name, Path.of("src", "articles"));
    }

    public String[] convertTextToArray(String file_name, Path articlesDirectory) throws IOException {
        /*
         * This class converts the original text file of an article into a String[] array.
         * Then it returns the array for use by other classes.
         */
        //Read the entire file content into a single String.
        String fileContent = Files.readString(articlesDirectory.resolve(file_name));
        if (fileContent.isBlank()) {
            return new String[0];
        }

        //Split the string by any whitespace sequence into an array.
        String[] articleWords = fileContent.trim().split(("[\\s.,!?;:\"]+"));

        return articleWords;
    }
}