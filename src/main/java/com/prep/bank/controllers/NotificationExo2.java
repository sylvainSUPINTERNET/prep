package com.prep.bank.controllers;

import com.prep.bank.dto.Exo2Payload;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class NotificationExo2 {



    @PostMapping("/notifications/exo2")
    public final ResponseEntity<?> sendNotification(Exo2Payload payload) {


        return new ResponseEntity<>(HttpStatus.OK);
    }

}
