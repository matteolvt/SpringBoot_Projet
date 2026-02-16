package com.learn.demoauth.Controllers;

import com.learn.demoauth.Entities.Tag;
import com.learn.demoauth.Payload.Response.MessageResponse;
import com.learn.demoauth.Repositories.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/tags")
public class TagController {

    @Autowired
    TagRepository tagRepository;

    @GetMapping
    public List<Tag> getAllTags() {
        return tagRepository.findAll();
    }

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<?> createTag(@RequestBody Tag tag) {
        if (tagRepository.findByName(tag.getName()).isPresent()) {
            return ResponseEntity.badRequest().body(new MessageResponse("Error: Tag already exists!"));
        }
        return ResponseEntity.ok(tagRepository.save(tag));
    }

    @PutMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<?> updateTag(@PathVariable Long id, @RequestBody Tag tagRequest) {
        Tag tag = tagRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Error: Tag not found."));

        tag.setName(tagRequest.getName());
        tagRepository.save(tag);

        return ResponseEntity.ok(new MessageResponse("Tag updated successfully!"));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<?> deleteTag(@PathVariable Long id) {
        if (!tagRepository.existsById(id)) {
            return ResponseEntity.badRequest().body(new MessageResponse("Error: Tag not found."));
        }

        tagRepository.deleteById(id);

        return ResponseEntity.ok(new MessageResponse("Tag deleted successfully!"));
    }
}