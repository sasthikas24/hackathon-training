
package com.hcl.library.model;

public record Book(
        Long id,
        String title,
        String author,
        boolean available
) {
}
