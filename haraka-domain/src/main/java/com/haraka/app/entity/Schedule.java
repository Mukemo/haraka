package com.haraka.app.entity;

import com.haraka.app.state.DayOfWeek;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;

@Entity
@Table(name = "schedules")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Schedule extends BaseEntity {

    private LocalTime departureTime;
    private LocalTime arrivalTime;

    @Enumerated(EnumType.STRING)
    private DayOfWeek dayOfWeek;

}
