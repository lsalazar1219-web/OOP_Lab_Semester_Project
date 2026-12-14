import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;

public class TopTenWords {
    public void printTopTenWordsForAllArticles() throws IOException {
        printTopTenWordsForAllArticles(Path.of("src", "articles"));
    }

    public void printTopTenWordsForAllArticles(Path articlesDirectory) throws IOException {
        File[] articleFiles = articlesDirectory.toFile().listFiles(file ->
                file.isFile()
                        && file.getName().endsWith(".txt")
                        && !file.getName().equalsIgnoreCase("stopwords.txt"));

        if (articleFiles == null) {
            throw new IOException("Unable to read article files from " + articlesDirectory + ".");
        }

        TextToArray textToArray = new TextToArray();
        for (File articleFile : articleFiles) {
            String[] articleWords = textToArray.convertTextToArray(
                    articleFile.getName(), articlesDirectory);
            ArrayList<String> cleanedWords = new ArticleCleanUp(articleWords).clean_article();
            new ArticleAnalysis(cleanedWords).printTopTenWords(articleFile.getName());
        }
    }
}
