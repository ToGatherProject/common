package com.togather.common.event.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EventResponse {
    private Integer eventId;
    private String eventName;
    private String eventDesc;
    private String isSingleDayEvent;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private String eventLocation;
    private Integer eventTypeId;
    private String eventTypeName;
    private LocalDateTime createdAt;
    private String eventOwner;
    private String lastUpdatedBy;
    private LocalDateTime lastUpdatedAt;
}

