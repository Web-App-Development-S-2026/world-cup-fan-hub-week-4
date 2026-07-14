package com.cpan228.World.Cup.Event.Hub.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;

@Repository
public interface WatchEventRepository extends CrudRepository<WatchEvent, Long> {

    @Override
    public List<WatchEvent> findAll();
}
