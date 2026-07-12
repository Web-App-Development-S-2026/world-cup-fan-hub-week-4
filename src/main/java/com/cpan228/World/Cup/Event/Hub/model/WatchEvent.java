package com.cpan228.World.Cup.Event.Hub.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Entity
@Table(name = "WATCH_EVENTS")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class WatchEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Event title cannot be blank")
    private String title;

    @NotBlank(message = "Venue cannot be blank")
    private String venue;

    @NotNull(message = "Event date & time cannot be null")
    @FutureOrPresent(message = "Event date & time must be in the present or future")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime eventTime;

    @NotNull(message = "Capacity cannot be null")
    @Min(value = 1, message = "Capacity must be a minimum of 1")
    private Integer capacity;

    @ManyToOne
    @JoinColumn(name = "match_id")
    private Match match;
}
