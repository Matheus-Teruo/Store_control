package com.storecontrol.backend.services.stands.validation;

import com.storecontrol.backend.config.language.MessageResolver;
import com.storecontrol.backend.infra.exceptions.InvalidDatabaseInsertionException;
import com.storecontrol.backend.models.stands.products.Product;
import com.storecontrol.backend.models.stands.products.request.RequestCreateProductCombo;
import com.storecontrol.backend.models.stands.products.request.RequestUpdateProduct;
import com.storecontrol.backend.models.volunteers.Voluntary;
import com.storecontrol.backend.repositories.stands.ProductRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ProductValidation {

  private final ProductRepository repository;

  public void checkNameDuplication(String productName) {
    if (repository.existsByProductName(productName)) {
      throw new InvalidDatabaseInsertionException(
          MessageResolver.getInstance().getMessage("validation.product.checkName.nameDuplication.error"),
          MessageResolver.getInstance().getMessage("validation.product.checkName.nameDuplication.message"),
          Map.of(
              MessageResolver.getInstance().getMessage("validation.product.checkName.nameDuplication.field"),
              productName
          )
      );
    }
  }

  public void checkCodeDuplication(String productCode) {
    if (repository.existsByProductCode(productCode)) {
      throw new InvalidDatabaseInsertionException(
          MessageResolver.getInstance().getMessage("validation.product.checkCode.nameDuplication.error"),
          MessageResolver.getInstance().getMessage("validation.product.checkCode.nameDuplication.message"),
          Map.of(
              MessageResolver.getInstance().getMessage("validation.product.checkCode.nameDuplication.field"),
              productCode
          )
      );
    }
  }

  public void checkProductBelongsManagerStand(UUID standUuid, Voluntary manager) {
    if (manager.getVoluntaryRole().isNotAdmin()) {
      if (!manager.getFunction().getUuid().equals(standUuid)) {
        throw new InvalidDatabaseInsertionException(
            MessageResolver.getInstance().getMessage("validation.product.checkManageFunction.invalidStand.error"),
            MessageResolver.getInstance().getMessage("validation.product.checkManageFunction.invalidStand.message"),
            Map.of(
                MessageResolver.getInstance().getMessage("validation.product.checkManageFunction.invalidStand.field"),
                manager.getUuid().toString()
            )
        );
      }
    }
  }

  public void checkProductIncludedOnComboBelongsStand(List<RequestCreateProductCombo> includedProductsCombo, Map<UUID, Product> productMap) {
    for (RequestCreateProductCombo productIncluded : includedProductsCombo) {
      UUID uuid = productIncluded.productIncludedUuid();

      if (!productMap.containsKey(uuid)) {
        throw new InvalidDatabaseInsertionException(
            MessageResolver.getInstance().getMessage("validation.product.checkCombo.invalidProductStand.error"),
            MessageResolver.getInstance().getMessage("validation.product.checkCombo.invalidProductStand.message"),
            Map.of(
                MessageResolver.getInstance().getMessage("validation.product.checkCombo.invalidProductStand.field"),
                uuid.toString()
            )
        );
      }
    }
  }

  public void checkProductIncludedOnComboIsNotACombo(List<RequestCreateProductCombo> includedProductsCombo, Map<UUID, Product> productMap) {
    for (RequestCreateProductCombo productIncluded : includedProductsCombo) {
      UUID uuid = productIncluded.productIncludedUuid();

      if (productMap.get(uuid).isCombo()) {
        throw new InvalidDatabaseInsertionException(
            MessageResolver.getInstance().getMessage("validation.product.checkCombo.invalidProductCombo.error"),
            MessageResolver.getInstance().getMessage("validation.product.checkCombo.invalidProductCombo.message"),
            Map.of(
                MessageResolver.getInstance().getMessage("validation.product.checkCombo.invalidProductCombo.field"),
                uuid.toString()
            )
        );
      }
    }
  }

  public void checkComboIsNotIncludedInOtherCombo(RequestUpdateProduct requestUpdateProduct) {
    if (!requestUpdateProduct.includedProductsCombo().isEmpty() &&
          repository.existsByIncludedProductUuid(requestUpdateProduct.uuid())) {
      throw new InvalidDatabaseInsertionException(
          MessageResolver.getInstance().getMessage("validation.product.checkProduct.invalidProductCombo.error"),
          MessageResolver.getInstance().getMessage("validation.product.checkProduct.invalidProductCombo.message"),
          Map.of(
              MessageResolver.getInstance().getMessage("validation.product.checkProduct.invalidProductCombo.field"),
              requestUpdateProduct.uuid().toString()
          )
      );
    }
  }
}
