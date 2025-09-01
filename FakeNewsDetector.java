import java.util.*;

class NewsSource {
    String url;
    boolean isTrusted;
    String author;
    String authorBackground;

    NewsSource(String url, boolean isTrusted, String author, String authorBackground) {
        this.url = url;
        this.isTrusted = isTrusted;
        this.author = author;
        this.authorBackground = authorBackground;
    }
}

public class FakeNewsDetector {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Sample database of sources (in real projects this will be API/database driven)
        List<NewsSource> sources = new ArrayList<>();
        sources.add(new NewsSource("https://www.bbc.com", true, "BBC Editorial", "Trusted international news organization"));
        sources.add(new NewsSource("https://www.reuters.com", true, "Reuters Staff", "Global news agency with strong credibility"));
        sources.add(new NewsSource("https://www.fake-news-example.com", false, "Unknown Author", "No verified background, often flagged for misinformation"));
        sources.add(new NewsSource("https://www.clickbait-news.com", false, "Anonymous Blogger", "Not transparent, history of misleading headlines"));

        System.out.println("===== Fake News Detector Prototype =====");
        System.out.print("Enter a news article link: ");
        String userLink = sc.nextLine();

        boolean found = false;
        for (NewsSource source : sources) {
            if (userLink.contains(source.url.replace("https://", "").replace("www.", ""))) {
                System.out.println("\n🔎 Checking Source: " + source.url);
                System.out.println("Author: " + source.author);
                System.out.println("Author Background: " + source.authorBackground);
                if (source.isTrusted) {
                    System.out.println("✅ This source is considered TRUSTED.");
                } else {
                    System.out.println("⚠ Warning: This source is flagged as UNRELIABLE.");
                }
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("\n❓ This source is not in our database.");
            System.out.println("Recommendation: Verify using fact-check websites like Snopes, AltNews, or FactCheck.org.");
        }

        sc.close();
    }
}