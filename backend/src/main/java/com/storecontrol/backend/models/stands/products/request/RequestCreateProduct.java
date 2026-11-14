package com.storecontrol.backend.models.stands.products.request;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public record RequestCreateProduct(
    @NotBlank(message = "{request.validation.createProduct.productName.notBlank}")
    @Size(min = 3, message = "{request.validation.createProduct.productName.size}")
    @Pattern(regexp = "^[\\p{L}\\p{N} /:;,.!()?\\-]*$", message = "{request.validation.createProduct.productName.pattern}")
    String productName,

    @NotNull(message = "{request.validation.createProduct.productCode.notNull}")
    @Pattern(regexp = "^[\\p{L}\\p{N}-]*$", message = "{request.validation.createProduct.productCode.pattern}")
    String productCode,

    Set<UUID> tagsUuid,

    @Size(min= 3, max = 255, message = "{request.validation.createProduct.summary.size}")
    @Pattern(regexp = "^[\\p{L}\\p{N} /:;,.!()?\\-]*$", message = "{request.validation.createProduct.summary.pattern}")
    String summary,

    @Size(min = 30, message = "{request.validation.createProduct.description.size}")
    @Pattern(regexp = "^[\\p{L}\\p{N} /:;,.!()?\\-]*$", message = "{request.validation.createProduct.description.pattern}")
    String description,

    @NotNull(message = "{request.validation.createProduct.comboProducts.notNull}")
    List<RequestCreateProductCombo> includedProductsCombo,

    @NotNull(message = "{request.validation.createProduct.price.notNull}")
    @PositiveOrZero(message = "{request.validation.createProduct.price.positiveOrZero}")
    @Digits(integer = 5, fraction = 2, message = "{request.validation.createProduct.price.digits}")
    BigDecimal price,

    @PositiveOrZero(message = "{request.validation.createProduct.stock.positiveOrZero}")
    Integer stock,

    @NotNull(message = "{request.validation.createProduct.standUuid.notNull}")
    UUID standUuid
) {
}
