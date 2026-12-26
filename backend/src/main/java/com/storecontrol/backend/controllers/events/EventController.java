package com.storecontrol.backend.controllers.events;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import com.storecontrol.backend.models.events.request.CreateEventRequest;
import com.storecontrol.backend.models.events.request.UpdateEventRequest;
import com.storecontrol.backend.models.events.response.EventResponse;
import com.storecontrol.backend.models.events.response.EventSummaryAdminResponse;
import com.storecontrol.backend.models.events.response.EventSummaryResponse;
import com.storecontrol.backend.models.stands.products.response.UploadResponse;
import com.storecontrol.backend.services.events.EventService;

import java.io.IOException;
import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("events")
@RequiredArgsConstructor
public class EventController {

  private final EventService service;

  @PostMapping
  public ResponseEntity<EventResponse> createEvent(@RequestBody @Valid CreateEventRequest request) {
    var event = service.createEvent(request);

    URI location = ServletUriComponentsBuilder
        .fromCurrentRequest()
        .path("/{uuid}")
        .buildAndExpand(event.getUuid())
        .toUri();

    return ResponseEntity.created(location).body(new EventResponse(event));
  }

  @GetMapping("/{uuid}")
  public ResponseEntity<EventResponse> readEvent(@PathVariable @Valid UUID uuid) {
    var response = new EventResponse(service.takeEventByUuid(uuid));

    return ResponseEntity.ok(response);
  }

  @GetMapping
  public ResponseEntity<Page<EventSummaryResponse>> readEvents(Pageable pageable) {
    var events = service.pageEvents(pageable);

    var response = events.map(EventSummaryResponse::new);
    return ResponseEntity.ok(response);
  }

  @GetMapping("/page-admin")
  public ResponseEntity<Page<EventSummaryAdminResponse>> readEventsAdmin(Pageable pageable) {
    var events = service.pageEvents(pageable);

    var response = events.map(EventSummaryAdminResponse::new);
    return ResponseEntity.ok(response);
  }

  @GetMapping("/list")
  public ResponseEntity<List<EventSummaryResponse>> readListEvents() {
    var events = service.listEvents();

    var response = events.stream().map(EventSummaryResponse::new).toList();
    return ResponseEntity.ok(response);
  }

  @PutMapping
  public ResponseEntity<EventResponse> updateEvent(@RequestBody @Valid UpdateEventRequest request) {
    var response = new EventResponse(service.updateEvent(request));

    return ResponseEntity.ok(response);
  }

  @DeleteMapping("/{uuid}")
  public ResponseEntity<Void> deleteEvent(@PathVariable @Valid UUID uuid) {
    service.deleteEvent(uuid);

    return ResponseEntity.noContent().build();
  }

  @PostMapping("/upload-image/{uuid}")
  public ResponseEntity<UploadResponse> uploadImage(
    @RequestParam("image") MultipartFile image,
    @PathVariable UUID uuid
  ) throws IOException {
    return ResponseEntity.ok(new UploadResponse(service.uploadImage(image, uuid)));
  }
}
