package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;
    private Double amount;

    private String category;

    private LocalDate date;

    @ManyToOne
    @JoinColumn(name = "group_id")   // foreign key in expense table
    @JsonIgnoreProperties({"expenses", "members"}) // prevent circular JSON
    private Group group;  // link to group

    @ManyToOne
    @JoinColumn(name = "paid_by_id") // foreign key for user
    @JsonIgnoreProperties({"password"}) // don’t send password
    private User paidBy;

    @ElementCollection  // store participants as simple list of strings
    private List<String> participants;

    // Constructors
    public Expense() {}

    public Expense(String description, Double amount, String category, LocalDate date,
                   Group group, User paidBy, List<String> participants) {
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.group = group;
        this.paidBy = paidBy;
        this.participants = participants;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public Double getAmount() {
        return amount;
    }
    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }

    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Group getGroup() {
        return group;
    }
    public void setGroup(Group group) {
        this.group = group;
    }

    public User getPaidBy() {
        return paidBy;
    }
    public void setPaidBy(User paidBy) {
        this.paidBy = paidBy;
    }

    public List<String> getParticipants() {
        return participants;
    }
    public void setParticipants(List<String> participants) {
        this.participants = participants;
    }
}
