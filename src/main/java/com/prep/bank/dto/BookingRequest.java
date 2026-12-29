package com.prep.bank.dto;

import java.time.Instant;

public record BookingRequest(
        Long meetingRoomId,
        Instant startAt,
        Instant endAt,
        String timezone
) {}




