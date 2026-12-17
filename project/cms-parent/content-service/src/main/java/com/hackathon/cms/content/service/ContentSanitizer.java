
package com.hackathon.cms.content.service;

import org.jsoup.Jsoup;
import org.jsoup.safety.Safelist;
import org.springframework.stereotype.Component;

@Component
public class ContentSanitizer {

    private static final Safelist CONTENT_SAFELIST =
            Safelist.relaxed();

    public String sanitize(String html) {
        if (html == null) {
            return null;
        }

        return Jsoup.clean(html, CONTENT_SAFELIST);
    }
}
