package ru.mironov.reportservice.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import ru.mironov.report.api.DefaultApi;
import ru.mironov.report.model.UserEvent;
import ru.mironov.reportservice.service.UserEventService;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequiredArgsConstructor
public class UserEventController implements DefaultApi {

	private final UserEventService userEventService;

	@Override
	public ResponseEntity<Object> eventsPost(List<UserEvent> userEvent) {
		try {
			userEventService.saveEvents(userEvent);
			Map<String, Object> response = Collections.emptyMap();
			return ResponseEntity.status(HttpStatus.CREATED).body(response);
		} catch (Exception e) {
			log.error("Error in eventsPost", e);
			throw e;
		}
	}
}

