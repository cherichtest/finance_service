package org.tech.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.tech.dto.request.CreateTicketRequest;
import org.tech.service.TicketService;

import java.util.Map;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    @PostMapping
    public ResponseEntity<?> submitTicket(@Valid @RequestBody CreateTicketRequest request) {
        ticketService.createTicket(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message", "Обращение успешно отправлено"));
    }
}