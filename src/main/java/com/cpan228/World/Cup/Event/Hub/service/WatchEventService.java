package com.cpan228.World.Cup.Event.Hub.service;

import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import org.springframework.stereotype.Service;
import com.cpan228.World.Cup.Event.Hub.repository.WatchEventRepository;

import java.util.List;


@Service
public class WatchEventService {

    private final WatchEventRepository watchEventRepository;

    public WatchEventService(WatchEventRepository watchEventRepository) {
        this.watchEventRepository = watchEventRepository;
    }
    public List<WatchEvent> getWatchEvents() {
        return watchEventRepository.findAll();
    }

    public WatchEvent addWatchEvent(WatchEvent event) {
        return watchEventRepository.save(event);
    }
}
