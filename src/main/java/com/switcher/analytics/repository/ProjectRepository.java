package com.switcher.analytics.repository;

import com.switcher.analytics.model.Project;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface ProjectRepository extends MongoRepository<Project, String> {

    List<Project> findByUserId(String userId);

    Optional<Project> findByIdAndUserId(String id, String userId);

    Optional<Project> findByApiKey(String apiKey);
}
