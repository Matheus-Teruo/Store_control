package com.storecontrol.backend.services.events;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.storecontrol.backend.config.language.MessageResolver;
import com.storecontrol.backend.infra.exceptions.InvalidDatabaseQueryException;
import com.storecontrol.backend.models.events.Event;
import com.storecontrol.backend.models.events.request.CreateEventRequest;
import com.storecontrol.backend.models.events.request.UpdateEventRequest;
import com.storecontrol.backend.models.stands.products.Product;
import com.storecontrol.backend.repositories.events.EventRepository;
import com.storecontrol.backend.services.events.validation.EventValidation;
import com.storecontrol.backend.services.stands.StorageService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor 
public class EventService {
  private final EventValidation validation;
  private final EventRepository repository;
  private final StorageService storageService;

  @Transactional
  public Event createEvent(CreateEventRequest request) {
    validation.checkNameDuplication(request.eventName());
    validation.checkSlugDuplication(request.slug());

    var event = new Event(request);
    repository.save(event);

    return event;
  }

  public Event takeEventByUuid(UUID uuid) {
    return repository.findByUuidValidTrue(uuid)
        .orElseThrow(EntityNotFoundException::new);
  }

  public Event safeTakeEventByUuid(UUID uuid) {
    return repository.findByUuidValidTrue(uuid)
        .orElseThrow(() -> new InvalidDatabaseQueryException(
            MessageResolver.getInstance().getMessage("service.exception.event.get.validation.error"),
            MessageResolver.getInstance().getMessage("service.exception.event.get.validation.message"),
            uuid.toString())
        );
  }

  public Event safeTakeEventByUuid(String slug) {
    return repository.findBySlugValidTrue(slug)
        .orElseThrow(() -> new InvalidDatabaseQueryException(
            MessageResolver.getInstance().getMessage("service.exception.event.getBySlug.validation.error"),
            MessageResolver.getInstance().getMessage("service.exception.event.getBySlug.validation.message"),
            slug)
        );
  }

  public Page<Event> pageEvents(Pageable pageable) {
    return repository.findAllValidTruePage(pageable);
  }

  public List<Event> listEvents() {
    return repository.findAllValidTrue();
  }

  @Transactional
  public Event updateEvent(UpdateEventRequest request) {
    validation.checkNameDuplication(request.eventName());
    validation.checkSlugDuplication(request.slug());
    var event = safeTakeEventByUuid(request.uuid());

    event.update(request);

    return event;
  }

  @Transactional
  public void deleteEvent(UUID uuid) {
    var event = safeTakeEventByUuid(uuid);

    event.delete();
  }

  @Transactional
  public String uploadImage(MultipartFile file, UUID eventUuid) {
    Event event = safeTakeEventByUuid(eventUuid);

    String existingImage = event.getBannerImg();
    if (existingImage != null) {
        storageService.deleteFile(existingImage);
    }

    String key = storageService.uploadImageFile(file, eventUuid, "event-image");

    event.setBannerImg(key);

    return key;
  }
}
