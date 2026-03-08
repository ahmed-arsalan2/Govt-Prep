package com.example.learningsession1.models;

/**
 * SubjectModel
 *
 * Immutable data model that represents one exam subject.
 *
 * Fields:
 *   name         - Full subject name, e.g. "Indian Polity"
 *   description  - Short description shown on the list card
 *   abbreviation - Two-letter badge text, e.g. "IP"
 *   color        - Hex colour string for the badge, e.g. "#6A1B9A"
 */
public class SubjectModel {

    private final String name;
    private final String description;
    private final String abbreviation;
    private final String color;

    public SubjectModel(String name, String description,
                        String abbreviation, String color) {
        this.name         = name;
        this.description  = description;
        this.abbreviation = abbreviation;
        this.color        = color;
    }

    public String getName()         { return name; }
    public String getDescription()  { return description; }
    public String getAbbreviation() { return abbreviation; }
    public String getColor()        { return color; }
}