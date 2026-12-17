
package com.hackathon.cms.content.controller;

import com.hackathon.cms.content.dto.AssignTagsRequest;
import com.hackathon.cms.content.entity.Tag;
import com.hackathon.cms.content.service.PostTagService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts/{postId}/tags")
public class PostTagController {

    private final PostTagService postTagService;

    public PostTagController(PostTagService postTagService) {
        this.postTagService = postTagService;
    }

    @GetMapping
    public List<Tag> getTags(@PathVariable Long postId) {
        return postTagService.getTagsByPostId(postId);
    }

    @PutMapping
    public List<Tag> assignTags(
            @PathVariable Long postId,
            @Valid @RequestBody AssignTagsRequest request) {

        return postTagService.assignTags(postId, request);
    }

    @PostMapping("/{tagId}")
    @ResponseStatus(HttpStatus.CREATED)
    public String addTag(
            @PathVariable Long postId,
            @PathVariable Long tagId) {

        postTagService.addTag(postId, tagId);

        return "Tag assigned successfully";
    }

    @DeleteMapping("/{tagId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeTag(
            @PathVariable Long postId,
            @PathVariable Long tagId) {

        postTagService.removeTag(postId, tagId);
    }
}
