package com.school.entity;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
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
public class ClassSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer classScheduleId;

    @NotNull(message = "Schedule time is required")
    @FutureOrPresent(message = "Schedule must be in the present or future")
    private LocalDateTime schedule;

    @NotNull(message = "Conclude time is required")
    @FutureOrPresent(message = "Conclude must be in the present or future")
    private LocalDateTime conclude;

    @NotBlank(message = "Link is required")
    @Size(max = 300, message = "Link must be at most 300 characters")
    private String link;

    @NotBlank(message = "Topic is required")
    @Size(max = 200, message = "Topic must be at most 200 characters")
    private String topic;

    @NotNull(message = "Class mode is required")
    @Enumerated(EnumType.STRING)
    private ClassMode mode;

    @NotNull(message = "Schedule status is required")
    @Enumerated(EnumType.STRING)
    private ScheduleStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "section_id")
    @NotNull(message = "Section must be provided")
    private Section section;
    
    
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "subject_id")
    @NotNull(message = "Subject must be provided")
    private Subject subject;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
