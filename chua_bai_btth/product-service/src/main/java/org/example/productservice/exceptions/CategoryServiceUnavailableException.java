package org.example.productservice.exceptions;

public class CategoryServiceUnavailableException extends RuntimeException {

    public CategoryServiceUnavailableException(Throwable cause) {
        super("Unable to verify the category with category-service", cause);
    }
}
