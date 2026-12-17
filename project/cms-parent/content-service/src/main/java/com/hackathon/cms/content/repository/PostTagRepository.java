
package com.hackathon.cms.content.repository;

import com.hackathon.cms.content.entity.PostTag;
import com.hackathon.cms.content.entity.PostTagId;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostTagRepository
        extends JpaRepository<PostTag, PostTagId> {

    List<PostTag> findByPostId(Long postId);

    boolean existsByPostIdAndTagId(Long postId, Long tagId);

    void deleteByPostIdAndTagId(Long postId, Long tagId);

    void deleteByPostId(Long postId);
}
