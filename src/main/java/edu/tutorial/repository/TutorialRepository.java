package edu.tutorial.repository;

import edu.tutorial.entity.Tutorial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface TutorialRepository extends JpaRepository<Tutorial,Integer> {
    public List<Tutorial> findByTitle(String title);
    public List<Tutorial> findByPublished(boolean published);
}
