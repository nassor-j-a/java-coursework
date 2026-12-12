package main.java.tutorial17.exercise04browsinghistory;

public class Main {

    public static void main(String[] args) {

        BrowsingHistory browser = new BrowsingHistory();

        // Add URLs.
        browser.add("google.com");
        browser.add("youtube.com");
        browser.add("github.com");
        browser.add("google.com");
        browser.add("youtube.com");
        browser.add("google.com");

        System.out.println("INITIAL BROWSING HISTORY");
        browser.display();

        // Search for the most viewed URL.
        System.out.println("\nMost viewed URL: " + browser.search());

        // Get the number of links.
        System.out.println("Number of links: "
                + browser.getNumberOfLinks());

        // Remove the latest URL.
        browser.removeLast();

        System.out.println("\nAFTER REMOVING LAST URL");
        browser.display();

        System.out.println("Number of links: "
                + browser.getNumberOfLinks());

        // Remove all links visited today.
        String today = new java.text.SimpleDateFormat("yyyy-MM-dd")
                .format(new java.util.Date());

        browser.removeLast(today);

        System.out.println("\nAFTER REMOVING TODAY'S HISTORY");
        browser.display();

        System.out.println("Number of links: "
                + browser.getNumberOfLinks());

        System.out.println("Most viewed URL: " + browser.search());
    }
}