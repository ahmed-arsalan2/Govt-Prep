package com.example.learningsession1.models;

/**
 * NoteModel
 *
 * Mutable data model representing a single user study note.
 *
 * Fields:
 *   id        - Unique identifier (timestamp string)
 *   title     - Note title (required)
 *   content   - Body text of the note
 *   timestamp - Human-readable creation/update timestamp
 *   category  - Subject/topic category label
 */
public class NoteModel {

    private String id;
    private String title;
    private String content;
    private String timestamp;
    private String category;

    public NoteModel(String id, String title, String content,
                     String timestamp, String category) {
        this.id        = id;
        this.title     = title;
        this.content   = content;
        this.timestamp = timestamp;
        this.category  = category;
    }

    // ── Getters ───────────────────────────────────────────────────────────────
    public String getId()        { return id; }
    public String getTitle()     { return title; }
    public String getContent()   { return content; }
    public String getTimestamp() { return timestamp; }
    public String getCategory()  { return category; }

    // ── Setters (mutable for edit operations) ─────────────────────────────────
    public void setTitle(String title)         { this.title     = title; }
    public void setContent(String content)     { this.content   = content; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
    public void setCategory(String category)   { this.category  = category; }
}