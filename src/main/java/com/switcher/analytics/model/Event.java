package com.switcher.analytics.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.CompoundIndexes;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.Map;

@Document(collection = "events")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@CompoundIndexes({
        @CompoundIndex(name = "project_timestamp_idx", def = "{'projectId': 1, 'timestamp': -1}"),
        @CompoundIndex(name = "project_eventType_idx", def = "{'projectId': 1, 'eventType': 1}")
})
public class Event {

    @Id
    private String id;

    private String projectId;

    private String eventType;

    private Instant timestamp;

    private Map<String, Object> payload;
}
