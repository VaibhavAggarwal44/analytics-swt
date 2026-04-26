package com.switcher.analytics.repository;

import com.switcher.analytics.model.Event;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EventRepository extends MongoRepository<Event, String>, EventCustomRepository {
}
