package ru.mironov.reportservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import ru.mironov.report.model.UserEvent;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserEventService {

	private final JdbcTemplate jdbcTemplate;

	public void saveEvents(List<UserEvent> events) {
		if (events == null || events.isEmpty()) {
			return;
		}

		String sql = "INSERT INTO analytics.user_events (event_date, event_time, id, event_type) VALUES (?, ?, ?, ?)";

		jdbcTemplate.batchUpdate(sql, events, events.size(),
				(ps, event) -> {
					OffsetDateTime eventTime = event.getEventTime();
					LocalDate eventDate = eventTime != null ? eventTime.toLocalDate() : LocalDate.now();
					LocalDateTime eventDateTime = eventTime != null ? eventTime.toLocalDateTime() : LocalDateTime.now();

					ps.setObject(1, eventDate);
					ps.setObject(2, eventDateTime);
					ps.setLong(3, generateId());
					ps.setString(4, event.getEventType());
				});
	}

	private long generateId() {
		return System.currentTimeMillis();
	}
}

