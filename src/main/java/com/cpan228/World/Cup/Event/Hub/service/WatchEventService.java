package com.cpan228.World.Cup.Event.Hub.service;

import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import com.cpan228.World.Cup.Event.Hub.repository.WatchEventRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class WatchEventService {

    private final WatchEventRepository repository;

    public WatchEventService(WatchEventRepository repository) {
        this.repository = repository;
    }

    public List<WatchEvent> getWatchEvents() {
        return repository.findAll();
    }

    public void addWatchEvent(WatchEvent event) {
        repository.save(event);
    }
}
