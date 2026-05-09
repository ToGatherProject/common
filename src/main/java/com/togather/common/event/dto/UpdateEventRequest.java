package com.togather.common.event.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateEventRequest {
    private Integer eventId;
    private String eventName;
    private String eventDesc;
    private String isSingleDayEvent;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private String eventLocation;
    private Integer eventTypeId;
    private String lastUpdatedBy;
}

