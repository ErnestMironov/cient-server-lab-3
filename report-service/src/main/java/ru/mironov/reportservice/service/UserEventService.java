package ru.mironov.reportservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import ru.mironov.report.model.UserEvent;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserEventService {

	private final JdbcTemplate jdbcTemplate;

	public void saveEvents(List<UserEvent> events) {
		if (events == null || events.isEmpty()) {
			return;
		}

		String sql = "INSERT INTO analytics.user_events (event_date, event_time, id, event_type) VALUES (?, ?, ?, ?)";

		try {
			jdbcTemplate.batchUpdate(sql, events, events.size(),
					(ps, event) -> {
						OffsetDateTime eventTime = event.getEventTime();
						LocalDate eventDate = eventTime != null ? eventTime.toLocalDate() : LocalDate.now();
						LocalDateTime eventDateTime = eventTime != null 
								? eventTime.toLocalDateTime().truncatedTo(ChronoUnit.SECONDS)
								: LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS);

						ps.setObject(1, eventDate);
						ps.setObject(2, eventDateTime);
						ps.setLong(3, event.getId() != null ? event.getId() : generateId());
						ps.setString(4, event.getEventType());
					});
		} catch (Exception e) {
			log.error("Error saving events to ClickHouse", e);
			throw e;
		}
	}

	private long generateId() {
		return System.currentTimeMillis();
	}
}

