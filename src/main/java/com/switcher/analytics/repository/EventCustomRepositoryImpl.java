package com.switcher.analytics.repository;

import com.switcher.analytics.model.Event;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class EventCustomRepositoryImpl implements EventCustomRepository {

    private final MongoTemplate mongoTemplate;

    @Override
    public Page<Event> search(String projectId,
                              String eventType,
                              Instant startTime,
                              Instant endTime,
                              Pageable pageable) {

        Criteria criteria = Criteria.where("projectId").is(projectId);

        if (eventType != null) {
            criteria = criteria.and("eventType").is(eventType);
        }

        if (startTime != null && endTime != null) {
            criteria = criteria.and("timestamp").gte(startTime).lte(endTime);
        }

        Query query = new Query(criteria)
                .with(pageable);

        List<Event> events = mongoTemplate.find(query, Event.class);

        long count = mongoTemplate.count(Query.of(query).limit(-1).skip(-1), Event.class);

        return new PageImpl<>(events, pageable, count);
    }
}
