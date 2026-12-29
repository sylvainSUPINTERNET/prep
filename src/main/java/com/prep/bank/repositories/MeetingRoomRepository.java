package com.prep.bank.repositories;

import com.prep.bank.entities.MeetingRoom;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface MeetingRoomRepository extends CrudRepository<MeetingRoom, Long>
{
}
