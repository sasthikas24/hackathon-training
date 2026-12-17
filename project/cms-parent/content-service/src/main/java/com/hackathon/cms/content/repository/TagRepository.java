
package com.hackathon.cms.content.repository;

import com.hackathon.cms.content.entity.Tag;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TagRepository extends JpaRepository<Tag, Long> {

    boolean existsByTagName(String tagName);

    boolean existsByTagNameAndTagIdNot(String tagName, Long tagId);
}
