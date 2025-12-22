package ru.mironov.reportservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import ru.mironov.report.api.DefaultApi;
import ru.mironov.report.model.UserEvent;
import ru.mironov.reportservice.service.UserEventService;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserEventController implements DefaultApi {

	private final UserEventService userEventService;

	@Override
	public ResponseEntity<Object> eventsPost(List<UserEvent> userEvent) {
		userEventService.saveEvents(userEvent);
		return ResponseEntity.status(HttpStatus.CREATED).body(new Object());
	}
}

