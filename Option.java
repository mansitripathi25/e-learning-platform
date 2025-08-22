// quiz/Option.java
package com.mansi.elearn.quiz;

import jakarta.persistence.*;

@Entity
@Table(name = "q_option")
public class Option {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String text;

    @ManyToOne
    private Question question;

    public Option() {}
    public Long getId() { return id; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public Question getQuestion() { return question; }
    public void setQuestion(Question question) { this.question = question; }
}