package com.neighbrly.controller;

import com.neighbrly.model.Issue;
import com.neighbrly.repository.IssueRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/issues")
@CrossOrigin
public class IssueController {

    private final IssueRepository repository;

    public IssueController(IssueRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Issue createIssue(@RequestBody Issue issue) {
        issue.setStatus("Reported");
        return repository.save(issue);
    }

    @GetMapping
    public List<Issue> getAllIssues() {
        return repository.findAll();
    }

    @DeleteMapping("/{id}")
    public void deleteIssue(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
