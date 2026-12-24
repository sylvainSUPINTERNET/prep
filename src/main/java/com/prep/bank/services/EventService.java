package com.prep.bank.services;

import com.prep.bank.entities.Account;
import com.prep.bank.entities.Action;
import com.prep.bank.entities.Event;
import com.prep.bank.entities.Status;
import com.prep.bank.repositories.EventRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class EventService implements IEventService {

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @Override
    public void logEvent(BigDecimal amount, Action action, UUID eventId, Account account, Status status) {
        Event event = new Event();
        event.setStatus(status);
        event.setAccount(account);
        event.setEventId(eventId);
        event.setAction(action);
        event.setAmount(amount);
        eventRepository.save(event);
    }

}
