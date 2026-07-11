package com.cpan228.World.Cup.Event.Hub.service;

import lombok.Getter;
import com.cpan228.World.Cup.Event.Hub.repository.WatchEventRepository;
import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Getter
public class WatchEventService {

    private WatchEventRepository watchEventRepo;

    public WatchEventService(WatchEventRepository watchEventRepo) {
        this.watchEventRepo = watchEventRepo;
    }

    public List<WatchEvent> getWatchEvents() {
        return watchEventRepo.findAll();
    }

    public void addWatchEvent(WatchEvent watchEvent) {
        watchEventRepo.save(watchEvent);
    }
}
