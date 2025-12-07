package edu.tutorial.service;

import edu.tutorial.entity.Tutorial;

import java.util.List;

public interface TutorialService {
    public List<Tutorial> getAllTutorials();
    public Tutorial getTutorialById(Integer id);
    public Tutorial createTutorial(Tutorial tutorial);
    public Tutorial updateTutorial(Integer id, Tutorial tutorial);
    public String deleteTutorialByID(Integer id);
    public List<Tutorial>  getTutorialByTitle(String title);
    public List<Tutorial> getTutorialByPublished(boolean published);
    public String deleteAllTutorials();
}
