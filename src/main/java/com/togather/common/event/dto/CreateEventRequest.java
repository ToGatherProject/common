package com.togather.common.event.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CreateEventRequest {
    private String eventOwner;
    private Integer eventTypeId;
    private String eventLocation;
    private LocalDateTime endDate;
    private LocalDateTime startDate;
    private String isSingleDayEvent;
    private String eventDesc;
    private String eventName;
}



