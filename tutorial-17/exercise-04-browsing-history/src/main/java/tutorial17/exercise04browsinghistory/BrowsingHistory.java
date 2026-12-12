package main.java.tutorial17.exercise04browsinghistory;

import java.util.Iterator;
import java.util.LinkedList;

public class BrowsingHistory {

    // The only data structure instance used by this class.
    private LinkedList<Link> history;

    public BrowsingHistory() {

        history = new LinkedList<>();
    }

    // a) Add a URL to the browsing history.
    public void add(String url) {

        if (url == null) {
            throw new IllegalArgumentException("URL cannot be null.");
        }

        // Check whether the URL already exists.
        for (Link link : history) {

            if (link.url.equals(url)) {

                // Existing URL: increase its visit frequency.
                link.frequency++;

                // Update its last visited date.
                link.updateDate();

                return;
            }
        }

        // New URL: record its first visit.
        history.addLast(new Link(url, 1));
    }

    // b) Remove the latest URL visited.
    public void removeLast() {

        if (!history.isEmpty()) {

            history.removeLast();
        }
    }

    // c) Remove all browsing history from a specific date.
    public void removeLast(String date) {

        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null.");
        }

        Iterator<Link> iterator = history.iterator();

        while (iterator.hasNext()) {

            Link link = iterator.next();

            if (link.date.equals(date)) {

                iterator.remove();
            }
        }
    }

    // d) Return the total number of links.
    public int getNumberOfLinks() {

        return history.size();
    }

    // e) Find the URL with the highest visit frequency.
    public String search() {

        if (history.isEmpty()) {

            return null;
        }

        Link mostViewed = history.getFirst();

        for (Link link : history) {

            if (link.frequency > mostViewed.frequency) {

                mostViewed = link;
            }
        }

        return mostViewed.url;
    }

    // Display the browsing history.
    public void display() {

        if (history.isEmpty()) {

            System.out.println("Browsing history is empty.");
            return;
        }

        for (Link link : history) {

            System.out.println(link);
        }
    }
}