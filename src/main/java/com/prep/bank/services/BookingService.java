package com.prep.bank.services;

import com.prep.bank.dto.BookingRequest;
import com.prep.bank.entities.Booking;
import com.prep.bank.entities.MeetingRoom;
import com.prep.bank.entities.User;
import com.prep.bank.repositories.BookingRepository;
import com.prep.bank.repositories.MeetingRoomRepository;
import com.prep.bank.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final MeetingRoomRepository meetingRoomRepository;
    private final UserRepository userRepository;

    @Transactional
    public Booking createBooking(
            BookingRequest request,
            Long authenticatedUserId) {

        User user = userRepository.findByIdAndLock(authenticatedUserId);
        if ( user == null ) {
            throw new RuntimeException("User not found");
        }
        MeetingRoom meetingRoom = meetingRoomRepository.findById(request.meetingRoomId()).orElseThrow();


        if ( !meetingRoom.is_active() ) {
            throw new RuntimeException("Meeting room has been activated");

        }

        return null;
    }
}