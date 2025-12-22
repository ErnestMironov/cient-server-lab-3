package ru.mironov.scheduleservice.model;

import java.time.OffsetDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserEvent {

	@JsonProperty("id")
	private Long id;

	@JsonProperty("eventType")
	private String eventType;

	@JsonProperty("eventTime")
	private OffsetDateTime eventTime;
}