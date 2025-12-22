package ru.mironov.scheduleservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import ru.mironov.scheduleservice.model.UserEvent;

import java.util.Arrays;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SchedulerService {

	private final RestTemplate restTemplate;

	@Value("${data.service.url}")
	private String dataServiceUrl;

	@Value("${report.service.url}")
	private String reportServiceUrl;

	@Scheduled(cron = "${app.scheduler.data.transfer.cron}")
	public void transferData() {
		try {
			log.info("------------Starting data transfer from data-service to report-service------------");

			// GET запрос к data-service (PostgreSQL)
			UserEvent[] eventsArray = restTemplate.getForObject(
					dataServiceUrl + "/events",
					UserEvent[].class
			);

			if (eventsArray == null || eventsArray.length == 0) {
				log.info("No events to transfer");
				return;
			}

			List<UserEvent> events = Arrays.asList(eventsArray);
			log.info("Retrieved {} events from data-service", events.size());

			// POST запрос к report-service (ClickHouse)
			restTemplate.postForObject(
					reportServiceUrl + "/events",
					events,
					Object.class
			);

			log.info("Successfully transferred {} events to report-service", events.size());

		} catch (Exception e) {
			log.error("Error during data transfer", e);
		}
	}
}