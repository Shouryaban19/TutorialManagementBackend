package edu.tutorial.controller;

import edu.tutorial.entity.Tutorial;
import edu.tutorial.service.TutorialService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tutorials")
@AllArgsConstructor
public class TutorialController {
    //@Autowired
    private final TutorialService tutorialService;

    //http://localhost:8240/api/tutorials
    @GetMapping
    public List<Tutorial> findAll(){
        return tutorialService.getAllTutorials();
    }

    //http://localhost:8240/api/tutorials/{id}
    @GetMapping("{id}")
    public ResponseEntity<Tutorial> findTutorialById(@PathVariable Integer id){
        return ResponseEntity.ok(tutorialService.getTutorialById(id));
    }

    //http://localhost:8240/api/tutorials
    @PostMapping
    public ResponseEntity<Tutorial> createNewTutorial(@RequestBody Tutorial tutorial){
        return new ResponseEntity<>(tutorialService.createTutorial(tutorial), HttpStatus.CREATED);
    }

    //http://localhost:8240/api/tutorials/{id}
    @PutMapping("{id}")
    public ResponseEntity<Tutorial> updateATutorial(@PathVariable Integer id, @RequestBody Tutorial tutorial){
        return ResponseEntity.ok(tutorialService.updateTutorial(id, tutorial));
    }

    //http://localhost:8240/api/tutorials/{id}
    @DeleteMapping("{id}")
    public ResponseEntity<String> removeTutorialById(@PathVariable Integer id){
        return ResponseEntity.ok(tutorialService.deleteTutorialByID(id));
    }

    //http://localhost:8240/api/tutorials/search/{title}
    @GetMapping("/search/{title}")
    public ResponseEntity<List<Tutorial>> findTutorialByTitle(@PathVariable String title){
        return ResponseEntity.ok(tutorialService.getTutorialByTitle(title));
    }

    //http://localhost:8240/api/tutorials/check/{published}
    @GetMapping("/check/{published}")
    public ResponseEntity<List<Tutorial>> findTutorialByPublished(@PathVariable boolean published){
        return ResponseEntity.ok(tutorialService.getTutorialByPublished(published));
    }

    //http://localhost:8240/api/tutorials
    @DeleteMapping
    public ResponseEntity<String> removeAllTutorials(){
        return ResponseEntity.ok(tutorialService.deleteAllTutorials());
    }
    
}
