
package com.hackathon.cms.content.service;

import com.hackathon.cms.content.dto.CreateTagRequest;
import com.hackathon.cms.content.dto.UpdateTagRequest;
import com.hackathon.cms.content.entity.Tag;
import com.hackathon.cms.content.repository.TagRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.cache.annotation.CacheEvict;
import java.util.List;

@Service
public class TagService {

    private final TagRepository tagRepository;

    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    @Transactional
    public Tag createTag(CreateTagRequest request) {

        String tagName = request.tagName().trim();

        if (tagRepository.existsByTagName(tagName)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Tag already exists: " + tagName
            );
        }

        Tag tag = new Tag(tagName);

        return tagRepository.save(tag);
    }

    @Transactional(readOnly = true)
    public List<Tag> getAllTags() {
        return tagRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Tag getTagById(Long tagId) {

        return tagRepository.findById(tagId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Tag not found with ID: " + tagId
                ));
    }

    @Transactional
    public Tag updateTag(Long tagId, UpdateTagRequest request) {

        Tag tag = getTagById(tagId);

        String tagName = request.tagName().trim();

        if (tagRepository.existsByTagNameAndTagIdNot(tagName, tagId)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Another tag already uses this name: " + tagName
            );
        }

        tag.setTagName(tagName);

        return tagRepository.save(tag);
    }
    @CacheEvict(value = "publishedPostsByTag", allEntries = true)
    @Transactional
    public void deleteTag(Long tagId) {

        Tag tag = getTagById(tagId);

        tagRepository.delete(tag);
    }
}
