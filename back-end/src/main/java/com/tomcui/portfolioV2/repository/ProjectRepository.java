package com.tomcui.portfolioV2.repository;

import com.tomcui.portfolioV2.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Spring Data JPA automatically generates all standard CRUD queries.
 * Custom query: fetch all projects sorted by display_order ASC.
 */
@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findAllByOrderByDisplayOrderAsc();
}
