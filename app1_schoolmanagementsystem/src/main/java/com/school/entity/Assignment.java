package com.school.entity;

import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Assignment {

    @Id
    @NotNull(message = "Assignment ID is required")
    private Integer assignmentId;

    @NotBlank(message = "Title is required")
    @Size(max = 100, message = "Title must be at most 100 characters")
    private String title;

    @NotBlank(message = "Description is required")
    @Size(max = 500, message = "Description must be at most 500 characters")
    private String description;

    @NotNull(message = "Schedule time is required")
    @FutureOrPresent(message = "Schedule time must be in the present or future")
    private LocalDateTime schedule;

    @NotNull(message = "Conclude time is required")
    @FutureOrPresent(message = "Conclude time must be in the present or future")
    private LocalDateTime conclude;

    @NotBlank(message = "Document URL is required")
    private String documentUrl;

    @ManyToOne
    @JoinColumn(name = "section_id")
    @NotNull(message = "Section must be provided")
    private Section section;

    @ManyToOne
    @JoinColumn(name = "subject_id")
    @NotNull(message = "Subject must be provided")
    private Subject subject;

    @OneToMany(mappedBy = "assignment")
    @JsonIgnore
    private Set<AssignmentSubmission> submisisons = new LinkedHashSet<>();
}
