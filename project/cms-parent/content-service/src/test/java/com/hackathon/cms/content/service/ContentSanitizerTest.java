
package com.hackathon.cms.content.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContentSanitizerTest {

    private final ContentSanitizer sanitizer =
            new ContentSanitizer();

    @Test
    void preservesSafeRichTextFormatting() {

        String html = "<h2>Welcome</h2><p><strong>Hello</strong> <em>World</em></p>";

        String result = sanitizer.sanitize(html);

        assertTrue(result.contains("<h2>Welcome</h2>"));
        assertTrue(result.contains("<strong>Hello</strong>"));
        assertTrue(result.contains("<em>World</em>"));
    }

    @Test
    void removesScriptTags() {

        String html = "<p>Hello</p><script>alert('XSS')</script>";

        String result = sanitizer.sanitize(html);

        assertTrue(result.contains("<p>Hello</p>"));
        assertFalse(result.contains("<script>"));
        assertFalse(result.contains("alert"));
    }

    @Test
    void removesUnsafeEventHandlers() {

        String html = "<p onclick=\"alert('XSS')\">Hello</p>";

        String result = sanitizer.sanitize(html);

        assertTrue(result.contains("<p>Hello</p>"));
        assertFalse(result.contains("onclick"));
    }

    @Test
    void removesJavascriptLinks() {

        String html = "<a href=\"javascript:alert('XSS')\">Click</a>";

        String result = sanitizer.sanitize(html);

        assertFalse(result.contains("javascript:"));
        assertTrue(result.contains("Click"));
    }
}
