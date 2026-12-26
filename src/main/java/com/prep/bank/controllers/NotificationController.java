package com.prep.bank.controllers;

import com.prep.bank.commands.NotificationCommand;
import com.prep.bank.commands.NotificationChannel;
import com.prep.bank.facades.NotificationFacade;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notifications")
public class NotificationController {
    private final NotificationFacade notificationFacade;

    public NotificationController(NotificationFacade notificationFacade) {
        this.notificationFacade = notificationFacade;
    }

    @PostMapping
    public ResponseEntity<Void> sendNotification(@RequestBody NotificationCommand command) {
        notificationFacade.send(command);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/test")
    public ResponseEntity<Void> testNotification(
            @RequestParam NotificationChannel channel,
            @RequestParam String destination,
            @RequestParam String message
    ) {
        notificationFacade.send(new NotificationCommand(channel, destination, message));
        return ResponseEntity.noContent().build();
    }
}
