package com.cpan228.World.Cup.Event.Hub.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "WATCH_EVENTS")
public class WatchEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required.")
    private String title;

    @NotBlank(message = "Venue is required.")
    private String venue;
    
    @NotNull(message = "Date and time are required.")
    @FutureOrPresent(message = "Date must be in the present or future.")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime eventTime;
    
    @NotNull(message = "Capacity is required.")
    @Min(value = 1, message = "Capacity must be minimum of 1.")
    private Integer capacity;

    @ManyToOne
    @JoinColumn(name = "match_id")
    private Match match;

}
