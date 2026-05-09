package com.haraka.app.entity;

import com.haraka.app.state.SeatType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "seats")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Seat extends BaseEntity {

    private String seatNumber;
    private boolean isAvailable = true;

    @Column(name = "seat_row", nullable = false)
    private int row;
    @Column(name = "seat_col", nullable = false)
    private int col;

    @Enumerated(EnumType.STRING)
    private SeatType seatType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bus_id", nullable = false)
    private Bus bus;

}
