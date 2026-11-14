package com.storecontrol.backend.services.events.validation;

import java.util.Map;

import org.springframework.stereotype.Component;

import com.storecontrol.backend.config.language.MessageResolver;
import com.storecontrol.backend.infra.exceptions.InvalidDatabaseInsertionException;
import com.storecontrol.backend.repositories.events.EventRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class EventValidation {

  private final EventRepository repository;

  public void checkNameDuplication(String eventName) {
    if (repository.existsByEventName(eventName)) {
      throw new InvalidDatabaseInsertionException(
          MessageResolver.getInstance().getMessage("validation.event.checkName.nameDuplication.error"),
          MessageResolver.getInstance().getMessage("validation.event.checkName.nameDuplication.message"),
          Map.of(
              MessageResolver.getInstance().getMessage("validation.event.checkName.nameDuplication.field"),
              eventName
          )
      );
    }

  }
  public void checkSlugDuplication(String slug) {
    if (repository.existsBySlug(slug)) {
      throw new InvalidDatabaseInsertionException(
          MessageResolver.getInstance().getMessage("validation.event.slug.nameDuplication.error"),
          MessageResolver.getInstance().getMessage("validation.event.slug.nameDuplication.message"),
          Map.of(
              MessageResolver.getInstance().getMessage("validation.event.slug.nameDuplication.field"),
              slug
          )
      );
    }
  }
}
