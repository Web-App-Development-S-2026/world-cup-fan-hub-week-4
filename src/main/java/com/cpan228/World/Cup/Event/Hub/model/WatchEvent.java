package com.cpan228.World.Cup.Event.Hub.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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

    @NotBlank(message = "You should enter a title")
    private String title;

    @NotBlank(message = "You should enter a venue")
    private String venue;

    @NotNull(message = "You should enter an event time")
    @FutureOrPresent(message = "The date should be in the future")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime eventTime;

    @Min(1)
    @NotNull(message = "You should enter a capacity")
    private Integer capacity;

    @ManyToOne
    @JoinColumn(name = "match_id")
    private Match match;

}
