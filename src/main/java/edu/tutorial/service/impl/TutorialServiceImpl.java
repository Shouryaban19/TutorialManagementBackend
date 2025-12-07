package edu.tutorial.service.impl;

import edu.tutorial.entity.Tutorial;
import edu.tutorial.repository.TutorialRepository;
import edu.tutorial.service.TutorialService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class TutorialServiceImpl implements TutorialService {
    private final TutorialRepository tutorialRepository;

    @Override
    public List<Tutorial> getAllTutorials() {
        return tutorialRepository.findAll();
    }

    @Override
    public Tutorial getTutorialById(Integer id) {
        return tutorialRepository.findById(id).get();
    }

    @Override
    public Tutorial createTutorial(Tutorial tutorial) {
        return tutorialRepository.save(tutorial);
    }

    @Override
    public Tutorial updateTutorial(Integer id, Tutorial tutorial) {
        Tutorial temp = tutorialRepository.findById(id).get();
        temp.setTitle(tutorial.getTitle());
        temp.setPublished(tutorial.isPublished());
        temp.setDescription(tutorial.getDescription());
        return  tutorialRepository.save(temp);
    }

    @Override
    public String deleteTutorialByID(Integer id) {
        tutorialRepository.deleteById(id);
        return "Tutorial with ID: " + id + " has been deleted";
    }

    @Override
    public List<Tutorial> getTutorialByTitle(String title) {
        return tutorialRepository.findByTitle(title);
    }

    @Override
    public List<Tutorial> getTutorialByPublished(boolean published) {
        return tutorialRepository.findByPublished(published);
    }

    @Override
    public String deleteAllTutorials() {
        tutorialRepository.deleteAll();
        return "All Tutorial has been deleted";
    }
}
