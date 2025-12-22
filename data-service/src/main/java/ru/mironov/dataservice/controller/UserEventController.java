package ru.mironov.dataservice.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import ru.mironov.data.api.DefaultApi;
import ru.mironov.dataservice.data.UserEventRepository;

@RestController
@RequiredArgsConstructor
public class UserEventController implements DefaultApi {

    private final UserEventRepository userEventRepository;

    @Override
    public ResponseEntity<List<ru.mironov.data.model.UserEvent>> eventsGet() {
        List<ru.mironov.data.model.UserEvent> events = userEventRepository.findAll().stream()
                .map(entity -> {
                    ru.mironov.data.model.UserEvent dto = new ru.mironov.data.model.UserEvent();
                    dto.setId(entity.getId());
                    dto.setEventType(entity.getEventType());
                    dto.setEventTime(entity.getEventTime());
                    return dto;
                })
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(events);
    }
}

