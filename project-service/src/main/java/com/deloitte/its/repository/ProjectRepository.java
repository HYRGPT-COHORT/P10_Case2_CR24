
package com.deloitte.its.repository;

import com.deloitte.its.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
/**
 * Represents ProjectRepository.
 */
public interface ProjectRepository extends JpaRepository<Project, Integer> {
    List<Project> findByProjectOwnerId(Integer projectOwnerId);
    boolean existsByProjectNameAndProjectOwnerId(String projectName, Integer projectOwnerId);
    
    Optional<Project> findByProjectName(String projectName);
}
