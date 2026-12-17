
package com.hackathon.cms.content.dto;

import com.hackathon.cms.content.entity.Tag;

public record TagResponse(
        Long tagId,
        String tagName
) {

    public static TagResponse from(Tag tag) {
        return new TagResponse(
                tag.getTagId(),
                tag.getTagName()
        );
    }
}
