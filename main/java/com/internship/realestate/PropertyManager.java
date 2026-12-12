package com.internship.realestate;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Holds listings in an ArrayList and provides the application's property operations.
 */
public class PropertyManager {
    private final List<Property> properties = new ArrayList<>();
    private int nextId = 1;

    public PropertyManager() {
        addProperty("Family Home", "Coimbatore", "RS Puram", 8500000, PropertyType.HOUSE, 3, true);
        addProperty("City Apartment", "Chennai", "Anna Nagar", 6200000, PropertyType.APARTMENT, 2, true);
        addProperty("Green Villa", "Coimbatore", "Saravanampatti", 12500000, PropertyType.VILLA, 4, true);
        addProperty("Open Plot", "Madurai", "KK Nagar", 3200000, PropertyType.LAND, 0, false);
    }

    public Property addProperty(String title, String city, String address, double price,
                                PropertyType type, int bedrooms, boolean available) {
        Property property = new Property(nextId++, title.trim(), city.trim(), address.trim(),
                price, type, bedrooms, available);
        properties.add(property);
        return property;
    }

    public List<Property> getAllProperties() {
        return List.copyOf(properties);
    }

    public Optional<Property> findById(int id) {
        return properties.stream().filter(p -> p.id() == id).findFirst();
    }

    public boolean deleteProperty(int id) {
        return properties.removeIf(p -> p.id() == id);
    }

    /**
     * Replaces the old immutable record with a newly-created record.
     */
    public boolean updateProperty(int id, String title, String city, String address,
                                  double price, PropertyType type, int bedrooms, boolean available) {
        for (int i = 0; i < properties.size(); i++) {
            if (properties.get(i).id() == id) {
                properties.set(i, new Property(id, title.trim(), city.trim(), address.trim(),
                        price, type, bedrooms, available));
                return true;
            }
        }
        return false;
    }

    public List<Property> filterByPrice(double minimum, double maximum) {
        if (minimum < 0 || maximum < minimum) {
            throw new IllegalArgumentException("Enter a valid price range.");
        }
        return properties.stream()
                .filter(p -> p.price() >= minimum && p.price() <= maximum)
                .collect(Collectors.toList());
    }

    public List<Property> filterByCity(String city) {
        if (city == null || city.isBlank()) throw new IllegalArgumentException("City is required.");
        return properties.stream()
                .filter(p -> p.city().equalsIgnoreCase(city.trim()))
                .collect(Collectors.toList());
    }

    public List<Property> sortByPrice(boolean ascending) {
        Comparator<Property> comparator = Comparator.comparingDouble(Property::price);
        if (!ascending) comparator = comparator.reversed();
        return properties.stream().sorted(comparator).toList();
    }

    public int getPropertyCount() {
        return properties.size();
    }

    public double getAveragePrice() {
        return properties.stream().mapToDouble(Property::price).average().orElse(0.0);
    }
}
