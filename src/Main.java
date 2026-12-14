import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {
    public static void main() throws Exception {
        /*
         * Main class. First uses TextToArray to convert the raw .txt file into a regular array
         * of String objects. Then use ArticleCleanUp to remove stop words. Finally, use the
         * ArticleAnalysis class to find out how many words, how many unique words, and how
         * frequent words are.

         * This method supports user interactivity. It allows you to choose what file to analyze
         * by entering the file's name, and allows you to choose what statistics you would like
         * shown. It runs until quit by the user, so you can analyze multiple files in one program
         * execution.
         * */
        Scanner scanner = new Scanner(System.in);
        MenuReader menuReader = new MenuReader(scanner);
        ArticleProcessor articleProcessor = new ArticleProcessor();
        mainMenuLoop:
        while (true) {
            String articleSetCommand = menuReader.readChoice(
                    "\nChoose article set:\n" +
                            "1. Existing articles\n" +
                            "2. New articles",
                    "1", "2");
            if (articleSetCommand == null) {
                break;
            }
            Path articlesDirectory = Path.of("src",
                    articleSetCommand.equals("1") ? "articles" : "newarticles")
                    .toAbsolutePath().normalize();

            String menuCommand = menuReader.readChoice(
                    "\nMain menu:\n" +
                            "1. Statistics on 1 article\n" +
                            "2. Statistics on all articles",
                    "1", "2");
            if (menuCommand == null) {
                break;
            }
            if (menuCommand.equals("2")) {
                String allArticlesCommand = menuReader.readChoice(
                        "\nStatistics on all articles:\n" +
                                "1. Richest vocabulary\n" +
                                "2. Top ten words in each article\n" +
                                "3. Positive or negative articles\n" +
                                "4. All three statistics\n" +
                                "5. Return to main menu",
                        "1", "2", "3", "4", "5");
                if (allArticlesCommand == null) {
                    break;
                }
                switch (allArticlesCommand) {
                    case "1":
                        new RichestVocabulary().printRichestVocabulary(articlesDirectory);
                        break;
                    case "2":
                        new TopTenWords().printTopTenWordsForAllArticles(articlesDirectory);
                        break;
                    case "3":
                        new PositiveOrNegative().analyzeAllArticles(articlesDirectory);
                        break;
                    case "4":
                        new RichestVocabulary().printRichestVocabulary(articlesDirectory);
                        new TopTenWords().printTopTenWordsForAllArticles(articlesDirectory);
                        new PositiveOrNegative().analyzeAllArticles(articlesDirectory);
                        break;
                    case "5":
                        break;
                }
                continue;
            }

            articleLoop:
            while (true) {
                // Read the user-inputted file and use TextToArray + ArticleCleanUp
                // to prepare the article for analysis.
                System.out.println("Enter file_name of article (or 0 to return to main menu):");
                if (!scanner.hasNextLine()) {
                    break mainMenuLoop;
                }
                String fileName = scanner.nextLine().trim();
                if (fileName.equals("0")) {
                    continue mainMenuLoop;
                }
                if (fileName.isEmpty()) {
                    System.out.println("File name cannot be blank.");
                    continue articleLoop;
                }

                Path articlePath;
                try {
                    articlePath = articlesDirectory.resolve(fileName).normalize();
                } catch (InvalidPathException e) {
                    System.out.println("Invalid file name. Enter a file from " +
                            articlesDirectory + ".");
                    continue articleLoop;
                }
                if (!articlePath.startsWith(articlesDirectory) || !Files.isRegularFile(articlePath)) {
                    System.out.println("Article file not found. Enter a file from " +
                            articlesDirectory + ".");
                    continue articleLoop;
                }

                ArticleAnalysis articleAnalyzer;
                try {
                    articleAnalyzer = articleProcessor.prepareArticle(fileName, articlesDirectory);
                } catch (IOException e) {
                    System.out.println("Unable to read article file. Please enter another file name.");
                    continue articleLoop;
                }

                // Allow user choice in what statistics are calculated.
                samearticleloop:
                while (true) {
                    String statisticsCommand = menuReader.readChoice(
                            "\nEnter action for statistics:\n" +
                                    "1. Number of words\n" +
                                    "2. Number of unique words\n" +
                                    "3. Frequency of words\n" +
                                    "4. All of the above\n" +
                                    "5. Return to main menu",
                            "1", "2", "3", "4", "5");
                    if (statisticsCommand == null) {
                        break mainMenuLoop;
                    }

                    action_switch:
                    switch (statisticsCommand) {
                        case "1":
                            articleAnalyzer.calculate_statistics(1);
                            break action_switch;
                        case "2":
                            articleAnalyzer.calculate_statistics(2);
                            break action_switch;
                        case "3":
                            articleAnalyzer.calculate_statistics(3);
                            break action_switch;
                        case "4":
                            articleAnalyzer.calculate_statistics(4);
                            break action_switch;
                        case "5":
                            continue mainMenuLoop;
                    }

                    // Allow user to run more statistics on the same article or return to the
                    // previous menu and enter a new article.
                    // Or quit.
                    while (true) {
                        String nextCommand = menuReader.readChoice(
                                "\nEnter next action:\n" +
                                        "1. Another statistic on same article\n" +
                                        "2. To a different article\n" +
                                        "3. Return to main menu\n" +
                                        "4. Quit",
                                "1", "2", "3", "4");
                        if (nextCommand == null) {
                            break mainMenuLoop;
                        }

                        switch (nextCommand) {
                            case "1":
                                continue samearticleloop;
                            case "2":
                                continue articleLoop;
                            case "3":
                                continue mainMenuLoop;
                            case "4":
                                break mainMenuLoop;
                        }
                    }
                }
            }
        }
    }
}

