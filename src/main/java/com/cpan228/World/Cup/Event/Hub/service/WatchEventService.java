package com.cpan228.World.Cup.Event.Hub.service;


import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import com.cpan228.World.Cup.Event.Hub.repository.WatchEventRepository;
import org.springframework.stereotype.Service;


@Service
public class WatchEventService {


    private final WatchEventRepository watchEventRepository;


    public WatchEventService(WatchEventRepository watchEventRepository) {

        this.watchEventRepository = watchEventRepository;

    }


    public Iterable<WatchEvent> getWatchEvents() {

        return watchEventRepository.findAll();

    }

    public void addWatchEvent(WatchEvent event) {

        watchEventRepository.save(event);
    }
}