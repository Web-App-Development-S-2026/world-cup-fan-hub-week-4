package com.cpan228.World.Cup.Event.Hub.service;

import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import com.cpan228.World.Cup.Event.Hub.repository.WatchEventRepository;

import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class WatchEventService {

    private List<WatchEvent> events;

    private WatchEventRepository repo;

    public WatchEventService(WatchEventRepository repo) {
        this.repo = repo;
    }

    public WatchEvent getWatchEventById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public List<WatchEvent> getWatchEvents() {
        return repo.findAll();
    }

    public void addWatchEvent(WatchEvent event) {
        repo.save(event);
    }
}
