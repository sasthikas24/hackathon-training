
package com.hackathon.cms.content.controller;

import com.hackathon.cms.content.dto.CreateTagRequest;
import com.hackathon.cms.content.dto.TagResponse;
import com.hackathon.cms.content.dto.UpdateTagRequest;
import com.hackathon.cms.content.entity.Tag;
import com.hackathon.cms.content.service.TagService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tags")
public class TagController {

    private final TagService tagService;

    public TagController(TagService tagService) {
        this.tagService = tagService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TagResponse createTag(
            @Valid @RequestBody CreateTagRequest request) {

        Tag tag = tagService.createTag(request);

        return TagResponse.from(tag);
    }

    @GetMapping
    public List<TagResponse> getAllTags() {

        return tagService.getAllTags()
                .stream()
                .map(TagResponse::from)
                .toList();
    }

    @GetMapping("/{tagId}")
    public TagResponse getTagById(
            @PathVariable Long tagId) {

        return TagResponse.from(
                tagService.getTagById(tagId)
        );
    }

    @PutMapping("/{tagId}")
    public TagResponse updateTag(
            @PathVariable Long tagId,
            @Valid @RequestBody UpdateTagRequest request) {

        return TagResponse.from(
                tagService.updateTag(tagId, request)
        );
    }

    @DeleteMapping("/{tagId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTag(@PathVariable Long tagId) {

        tagService.deleteTag(tagId);
    }
}
