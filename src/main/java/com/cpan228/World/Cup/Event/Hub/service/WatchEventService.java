package com.cpan228.World.Cup.Event.Hub.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;

@Service
public class WatchEventService {

    private final List<WatchEvent> watchEvents = new ArrayList<>();

    public List<WatchEvent> getAllEvents() {
        return watchEvents;
    }

    public void addEvent(WatchEvent watchEvent) {
        watchEvents.add(watchEvent);
    }
}
