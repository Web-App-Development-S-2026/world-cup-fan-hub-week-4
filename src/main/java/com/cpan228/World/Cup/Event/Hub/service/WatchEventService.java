package com.cpan228.World.Cup.Event.Hub.service;

import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import com.cpan228.World.Cup.Event.Hub.repository.WatchEventRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WatchEventService {

    private WatchEventRepository eventRepo;

    public WatchEventService(WatchEventRepository eventRepo) {
        this.eventRepo = eventRepo;
    }

    public List<WatchEvent> getWatchEvents() {
        return eventRepo.findAll();
    }

    public void addWatchEvent(WatchEvent event) {
        eventRepo.save(event);
    }
}
