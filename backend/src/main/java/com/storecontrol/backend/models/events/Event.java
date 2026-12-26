package com.storecontrol.backend.models.events;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

import com.storecontrol.backend.models.enumerate.EventStatus;
import com.storecontrol.backend.models.enumerate.EventTypeEnum;
import com.storecontrol.backend.models.events.request.CreateEventRequest;
import com.storecontrol.backend.models.events.request.UpdateEventRequest;
import com.storecontrol.backend.utils.RandomString;

@Entity
@Table(name = "events")
@Getter
@NoArgsConstructor
@AllArgsConstructor 
public class Event {
    @Id @GeneratedValue(generator = "UUID")
    private UUID uuid;

    @Column(name = "event_name", nullable = false, unique = true)
    private String eventName;

    @Column(nullable = false, unique = true)
    private String slug;

    @Setter
    @Column(name = "banner_img", columnDefinition = "TEXT")
    private String bannerImg;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "event_type", nullable = false, length = 100)
    private EventTypeEnum eventType;

    private String location;

    @Column(name = "start_date")
    private LocalDateTime startDate;

    @Column(name = "end_date")
    private LocalDateTime endDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EventStatus status = EventStatus.PLANNING;

    @Column(nullable = false)
    private Boolean valid;

    public Event(CreateEventRequest request){
        this.eventName = request.eventName();
        this.slug = request.slug();
        this.description = request.description();
        this.eventType = EventTypeEnum.fromString(request.eventType());
        this.location = request.location();
        this.startDate = request.startDate();
        this.endDate = request.endDate();
        this.status = EventStatus.PLANNING;
        this.valid = true;
    }

    public void update(UpdateEventRequest request){
        if (request.eventName() != null) {
            this.eventName = request.eventName();
        }
        if (request.slug() != null) {
            this.slug = request.slug();
        }
        if (request.description() != null) {
            this.description = request.description();
        }
        if (request.eventType() != null) {
            this.eventType = EventTypeEnum.fromString(request.eventType());
        }
        if (request.location() != null) {
            this.slug = request.location();
        }
        if (request.startDate() != null) {
            this.startDate = request.startDate();
        }
        if (request.endDate() != null) {
            this.endDate = request.endDate();
        }
        if (request.status() != null) {
            this.status = EventStatus.fromString(request.status());
        }
    }

    public void delete() {
        this.eventName = this.eventName + "_deleted_" + RandomString.length3();
        this.valid = false;
    }
}
