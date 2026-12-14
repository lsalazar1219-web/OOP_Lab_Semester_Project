import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;

public class ArticleProcessor {
    public ArticleAnalysis prepareArticle(String fileName, Path articlesDirectory)
            throws IOException {
        String[] articleArray =
                new TextToArray().convertTextToArray(fileName, articlesDirectory);
        ArrayList<String> articleWords =
                new ArticleCleanUp(articleArray).clean_article();
        return new ArticleAnalysis(articleWords);
    }
}
