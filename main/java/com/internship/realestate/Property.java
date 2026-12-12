package com.internship.realestate;

/**
 * Immutable data carrier for one real-estate listing.
 * Records automatically provide a constructor, accessors, equals, hashCode and toString.
 */
public record Property(
        int id,
        String title,
        String city,
        String address,
        double price,
        PropertyType type,
        int bedrooms,
        boolean available
) {
    public Property {
        if (id <= 0) throw new IllegalArgumentException("ID must be positive.");
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Title is required.");
        if (city == null || city.isBlank()) throw new IllegalArgumentException("City is required.");
        if (address == null || address.isBlank()) throw new IllegalArgumentException("Address is required.");
        if (!Double.isFinite(price) || price <= 0) throw new IllegalArgumentException("Price must be greater than zero.");
        if (type == null) throw new IllegalArgumentException("Property type is required.");
        if (bedrooms < 0) throw new IllegalArgumentException("Bedrooms cannot be negative.");
    }
}
