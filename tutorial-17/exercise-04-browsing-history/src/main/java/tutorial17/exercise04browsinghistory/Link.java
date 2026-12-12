package main.java.tutorial17.exercise04browsinghistory;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Link {

    String url;
    String date;
    int frequency;

    public Link(String url) {

        this.url = url;
        this.frequency = 0;

        updateDate();
    }

    public Link(String url, int frequency) {

        this(url);
        this.frequency = frequency;
    }

    // Updates the date to the current date.
    public void updateDate() {

        Calendar cal = Calendar.getInstance();

        Date calDate = cal.getTime();

        SimpleDateFormat format =
                new SimpleDateFormat("yyyy-MM-dd");

        date = format.format(calDate);
    }

    @Override
    public String toString() {

        return url + " " + date + " frequency " + frequency;
    }
}