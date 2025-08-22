package com.mansi.elearn.course;

import jakarta.persistence.*;

@Entity
public class Lecture {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String type;      // FILE or YOUTUBE
    private String urlOrPath; // file path or YouTube URL

    @ManyToOne
    private Course course;

    public Lecture() {}
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getUrlOrPath() { return urlOrPath; }
    public void setUrlOrPath(String urlOrPath) { this.urlOrPath = urlOrPath; }
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
}
