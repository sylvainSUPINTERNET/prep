package com.prep.bank.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        name = "meeting_rooms",
        indexes = {
                @Index(
                        name = "idx_rooms_search",
                        columnList = "building_name, floor_number, is_active, capacity"
                )
        },
        check = {
                @CheckConstraint(
                        name = "chk_rooms_capacity",
                        constraint = "capacity > 0"
                ),
                @CheckConstraint(
                        name = "chk_rooms_timezone",
                        constraint = "TRIM(timezone) <> ''"
                ),
                @CheckConstraint(
                        name = "chk_rooms_building_name",
                        constraint = "TRIM(building_name <> ''"
                ),
                @CheckConstraint(
                        name = "chk_rooms_floor_number",
                        constraint = "floor_number >= 0"
                ),
                @CheckConstraint(
                        name = "chk_rooms_date_interval",
                        constraint = "start_at < end_at"
                )
        }
)
@Getter
@Setter
public class MeetingRoom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "building_name", nullable = false)
    private String buildingName;

    @Column(name = "floor_number", nullable = false)
    private int floorNumber;

    @Column(nullable = false)
    private int capacity;

    @Column(nullable = false, length = 64)
    private String timezone;

    @OneToMany(mappedBy = "meetingRoom", fetch = FetchType.LAZY)
    private List<Booking> bookings = new ArrayList<>();

    @CreationTimestamp
    @Column(name = "created_at", updatable = false, nullable = false)
    private Instant createdAt;

    @Column(name = "is_active", nullable = false)
    private boolean is_active = true;
}
