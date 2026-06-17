package com.cpan228.World.Cup.Event.Hub.model;

import java.time.LocalDateTime;

public class WatchEvent {

    private String title;
    private String venue;
    private LocalDateTime dateTime;
    private int capacity;
    private Match match;

    public WatchEvent() {
    }

    public WatchEvent(String title, String venue, LocalDateTime dateTime, int capacity, Match match) {
        this.title = title;
        this.venue = venue;
        this.dateTime = dateTime;
        this.capacity = capacity;
        this.match = match;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public Match getMatch() {
        return match;
    }

    public void setMatch(Match match) {
        this.match = match;
    }
}
