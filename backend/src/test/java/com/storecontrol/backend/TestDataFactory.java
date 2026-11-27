package com.storecontrol.backend;

import com.storecontrol.backend.models.customers.Card;
import com.storecontrol.backend.models.customers.Customer;
import com.storecontrol.backend.models.customers.request.RequestCard;
import com.storecontrol.backend.models.customers.request.RequestCustomerFinalization;
import com.storecontrol.backend.models.enumerate.PaymentType;
import com.storecontrol.backend.models.enumerate.TransactionType;
import com.storecontrol.backend.models.enumerate.UserRole;
import com.storecontrol.backend.models.enumerate.VoluntaryRole;
import com.storecontrol.backend.models.operations.finalization.Donation;
import com.storecontrol.backend.models.operations.finalization.Refund;
import com.storecontrol.backend.models.operations.purchases.Item;
import com.storecontrol.backend.models.operations.purchases.ItemId;
import com.storecontrol.backend.models.operations.purchases.Purchase;
import com.storecontrol.backend.models.operations.purchases.request.RequestCreateItem;
import com.storecontrol.backend.models.operations.purchases.request.RequestCreatePurchase;
import com.storecontrol.backend.models.operations.purchases.request.RequestUpdateItem;
import com.storecontrol.backend.models.operations.purchases.request.RequestUpdatePurchase;
import com.storecontrol.backend.models.operations.recharges.Recharge;
import com.storecontrol.backend.models.operations.recharges.request.RequestCreateRecharge;
import com.storecontrol.backend.models.operations.trades.Trade;
import com.storecontrol.backend.models.operations.trades.request.RequestCreateTrade;
import com.storecontrol.backend.models.operations.transactions.Transaction;
import com.storecontrol.backend.models.operations.transactions.request.RequestCreateTransaction;
import com.storecontrol.backend.models.registers.Register;
import com.storecontrol.backend.models.registers.request.RequestCreateRegister;
import com.storecontrol.backend.models.registers.request.RequestUpdateRegister;
import com.storecontrol.backend.models.stands.Association;
import com.storecontrol.backend.models.stands.Stand;
import com.storecontrol.backend.models.stands.products.Product;
import com.storecontrol.backend.models.stands.products.ProductCombo;
import com.storecontrol.backend.models.stands.products.Tag;
import com.storecontrol.backend.models.stands.products.request.*;
import com.storecontrol.backend.models.stands.request.RequestCreateAssociation;
import com.storecontrol.backend.models.stands.request.RequestCreateStand;
import com.storecontrol.backend.models.stands.request.RequestUpdateAssociation;
import com.storecontrol.backend.models.stands.request.RequestUpdateStand;
import com.storecontrol.backend.models.users.Function;
import com.storecontrol.backend.models.users.User;
import com.storecontrol.backend.models.users.Voluntary;
import com.storecontrol.backend.models.users.request.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

public class TestDataFactory {

  private static final UUID eventUuid = UUID.randomUUID();

  public static Customer createCustomerEntity(UUID uuid, Card card, boolean inUse) {
    return new Customer(
        uuid,
        eventUuid,
        card,
        LocalDateTime.now(),
        null,
        new ArrayList<>(),
        new ArrayList<>(),
        new ArrayList<>(),
        new ArrayList<>(),
        inUse,
        true
    );
  }

  public static RequestCustomerFinalization createRequestCustomerFinalization(Customer customer) {
    return new RequestCustomerFinalization(
        BigDecimal.TWO,
        BigDecimal.ONE,
        customer.getCard().getId(),
        UUID.randomUUID()
    );
  }

  public static Card createCardEntity(String cardId, boolean active) {
    return new Card(
        cardId,
        BigDecimal.ZERO,
        null,
        active
    );
  }

  public static RequestCard createRequestCard(String cardId) {
    return new RequestCard(
        cardId
    );
  }

  public static Donation createDonationEntity(UUID uuid, Customer customer) {
    UUID registerUUID = UUID.randomUUID();
    UUID voluntaryUUID = UUID.randomUUID();
    return new Donation(
        uuid,
        BigDecimal.TWO,
        LocalDateTime.now(),
        customer,
        registerUUID,
        createRegisterEntity(registerUUID),
        voluntaryUUID,
        createVoluntaryEntity(voluntaryUUID),
        true
    );
  }

  public static Purchase createPurchaseEntity(UUID uuid, Customer customer) {
    UUID voluntaryUUID = UUID.randomUUID();
    UUID standUUID = UUID.randomUUID();
    return new Purchase(
        uuid,
        false,
        LocalDateTime.now(),
        standUUID,
        null,
        customer,
        voluntaryUUID,
        createVoluntaryEntity(voluntaryUUID),
        false,
        true
    );
  }

  public static List<Item> createItemEntity(Purchase purchase) {
    UUID productUuid1 = UUID.randomUUID();
    UUID productUuid2 = UUID.randomUUID();
    return List.of(
        new Item(new ItemId(createProductEntity(productUuid1), purchase), productUuid1,
            2, 0, BigDecimal.TWO, BigDecimal.ZERO, true),
        new Item(new ItemId(createProductEntity(productUuid2), purchase), productUuid2,
            2, 0, BigDecimal.TWO, BigDecimal.ZERO, true));
  }

  public static RequestCreatePurchase createRequestCreatePurchase(Purchase purchase) {
    List<RequestCreateItem> requestCreateItems = List.of(
        new RequestCreateItem(
            purchase.getItems().get(0).getItemId().getProduct().getUuid(),
            purchase.getItems().get(0).getQuantity(),
            purchase.getItems().get(0).getDelivered(),
            purchase.getItems().get(0).getUnitPrice(),
            purchase.getItems().get(0).getDiscount()
        ),
        new RequestCreateItem(
            purchase.getItems().get(1).getItemId().getProduct().getUuid(),
            purchase.getItems().get(1).getQuantity(),
            purchase.getItems().get(1).getDelivered(),
            purchase.getItems().get(1).getUnitPrice(),
            purchase.getItems().get(1).getDiscount()
        )
    );
    return new RequestCreatePurchase(
        purchase.getStandUuid(),
        requestCreateItems,
        purchase.getCustomer().getCard().getId()
    );
  }

  public static RequestUpdatePurchase createRequestUpdatePurchase(UUID uuid, Purchase purchase) {
    List<RequestUpdateItem> requestUpdateItems = List.of(
        new RequestUpdateItem(
            purchase.getItems().get(0).getItemId().getProduct().getUuid(),
            purchase.getItems().get(0).getDelivered()
            ),
        new RequestUpdateItem(
            purchase.getItems().get(1).getItemId().getProduct().getUuid(),
            purchase.getItems().get(1).getDelivered()
            )
    );
    return new RequestUpdatePurchase(
        uuid,
        purchase.getCustomer().getCard().getId(),
        requestUpdateItems
    );
  }

  public static Recharge createRechargeEntity(UUID uuid, Customer customer, boolean isCash) {
    PaymentType[] paymentTypes = PaymentType.values();
    int randomIndex = new Random().nextInt(paymentTypes.length);
    UUID registerUUID = UUID.randomUUID();
    UUID voluntaryUUID = UUID.randomUUID();
    return new Recharge(
        uuid,
        BigDecimal.TEN,
        isCash ? PaymentType.CASH : paymentTypes[randomIndex],
        LocalDateTime.now(),
        customer,
        registerUUID,
        createRegisterEntity(registerUUID),
        voluntaryUUID,
        createVoluntaryEntity(voluntaryUUID),
        true
    );
  }

  public static RequestCreateRecharge createRequestCreateRecharge(Recharge recharge) {
    return new RequestCreateRecharge(
        recharge.getRechargeValue(),
        recharge.getPaymentTypeEnum().toString().toLowerCase(),
        recharge.getCustomer().getCard().getId(),
        recharge.getRegister().getUuid()
    );
  }

  public static Refund createRefundEntity(UUID uuid, Customer customer) {
    UUID registerUUID = UUID.randomUUID();
    UUID voluntaryUUID = UUID.randomUUID();
    return new Refund(
        uuid,
        BigDecimal.TWO,
        LocalDateTime.now(),
        customer,
        registerUUID,
        createRegisterEntity(registerUUID),
        voluntaryUUID,
        createVoluntaryEntity(voluntaryUUID),
        true
    );
  }

  public static RequestCreateTrade createRequestCreateTrade(Recharge recharge, Purchase purchase, Card card) {
    List<RequestCreateItem> requestCreateItems = new ArrayList<>();
    for (Item item : purchase.getItems()) {
      requestCreateItems.add(new RequestCreateItem(
          item.getItemId().getProduct().getUuid(),
          item.getQuantity(),
          item.getDelivered(),
          item.getUnitPrice(),
          item.getDiscount()
      ));
    }
    return new RequestCreateTrade(
        recharge.getRechargeValue(),
        recharge.getPaymentTypeEnum().toString(),
        card.getId(),
        purchase.getStandUuid(),
        requestCreateItems
    );
  }

  public static Trade createTradeEntity(UUID uuid, UUID rechargeUuid, UUID purchaseUuid) {
    return new Trade(
        uuid,
        rechargeUuid,
        purchaseUuid,
        LocalDateTime.now(),
        true
    );
  }

  public static Transaction createTransactionEntity(UUID uuid, boolean isEntry) {
    UUID registerUUID = UUID.randomUUID();
    UUID voluntaryUUID = UUID.randomUUID();
    return new Transaction(
        uuid,
        BigDecimal.valueOf(50),
        isEntry ? TransactionType.ENTRY : TransactionType.EXIT,
        LocalDateTime.now(),
        registerUUID,
        createRegisterEntity(registerUUID),
        voluntaryUUID,
        createVoluntaryEntity(voluntaryUUID),
        true
    );
  }

  public static RequestCreateTransaction createRequestCreateTransaction(Transaction transaction) {
    return new RequestCreateTransaction(
        transaction.getAmount(),
        transaction.getTransactionTypeEnum().toString().toLowerCase(),
        transaction.getRegister().getUuid()
    );
  }

  public static Register createRegisterEntity(UUID uuid) {
    return new Register(
        uuid,
        eventUuid,
        nameOnlyLettersSpaceAndNumbers(),
        null,
        true
    );
  }

  public static RequestCreateRegister createRequestCreateRegister(Register register) {
    return new RequestCreateRegister(
        register.getFunctionName(),
        null
    );
  }

  public static RequestUpdateRegister createRequestUpdateRegister(UUID uuid) {
    return new RequestUpdateRegister(
        uuid,
        nameOnlyLettersSpaceAndNumbers()
    );
  }

  public static Association createAssociationEntity(UUID uuid) {
    return new Association(
        uuid,
        eventUuid,
        nameOnlyLetters(),
        nameOnlyLettersAndSpace(),
        nameOnlyLettersAndNumbers(),
        new ArrayList<>(),
        true
    );
  }

  public static RequestCreateAssociation createRequestCreateAssociation(Association association) {
    return new RequestCreateAssociation(
        eventUuid,
        association.getAssociationName(),
        association.getPrincipalName(),
        association.getAssociationKey()
    );
  }

  public static RequestUpdateAssociation createRequestUpdateAssociation(UUID uuid) {
    return new RequestUpdateAssociation(
        uuid,
        nameOnlyLetters(),
        nameOnlyLettersAndSpace(),
        nameOnlyLettersAndNumbers()
    );
  }

  public static Product createProductEntity(UUID uuid) {
    Stand stand = createStandEntity(UUID.randomUUID());
    return new Product(
        uuid,
        nameOnlyLettersSpaceAndNumbers(),
        nameOnlyLettersAndNumbers(),
        nameOnlyLettersSpaceAndNumbers(),
        textOnlyLettersSpaceAndNumbers(),
        false,
        new ArrayList<>(),
        new ArrayList<>(),
        BigDecimal.TEN,
        BigDecimal.ZERO,
        1000,
        new ArrayList<>(),
        null,
        stand.getUuid(),
        stand,
        new ArrayList<>(),
        true
    );
  }

  public static RequestCreateProduct createRequestCreateProduct(Product product) {
    List<RequestCreateProductCombo> requestCreateItems = new ArrayList<>();
    for (ProductCombo productCombo : product.getComboProducts()) {
      requestCreateItems.add(
          new RequestCreateProductCombo(
              productCombo.getProductIncludedUuid(),
              productCombo.getQuantity()
          ));
    }
    return new RequestCreateProduct(
        product.getProductName(),
        product.getProductCode(),
        null,
        product.getSummary(),
        product.getDescription(),
        requestCreateItems,
        product.getPrice(),
        product.getStock(),
        product.getStandUuid()
    );
  }

  public static RequestUpdateProduct createRequestUpdateProduct(UUID uuid, UUID standUuid) {
    return new RequestUpdateProduct(
        uuid,
        nameOnlyLettersSpaceAndNumbers(),
        nameOnlyLettersAndNumbers(),
        null,
        nameOnlyLettersSpaceAndNumbers(),
        textOnlyLettersSpaceAndNumbers(),
        new ArrayList<>(),
        BigDecimal.TEN,
        BigDecimal.TWO,
        1000,
        standUuid
    );
  }

  public static Stand createStandEntity(UUID uuid) {
    return new Stand(
        uuid,
        eventUuid,
        nameOnlyLettersSpaceAndNumbers(),
        null,
        true,
        createAssociationEntity(UUID.randomUUID()),
        new ArrayList<>()
    );
  }

  public static RequestCreateStand createRequestCreateStand(Stand stand) {
    return new RequestCreateStand(
        stand.getFunctionName(),
        stand.getAssociation().getUuid()
    );
  }

  public static RequestUpdateStand createRequestUpdateStand(UUID uuid, UUID associationUuid) {
    return new RequestUpdateStand(
        uuid,
        nameOnlyLettersSpaceAndNumbers(),
        associationUuid
    );
  }

  public static Tag createTagEntity(UUID uuid) {
    return new Tag(
        uuid,
        nameOnlyLettersAndNumbers(),
        null,
        null
    );
  }

  public static RequestCreateTag createRequestCreateTag(Tag tag) {
    return new RequestCreateTag(
        tag.getTagName(),
        tag.getColor()
    );
  }

  public static RequestUpdateTag createRequestUpdateTag(UUID uuid) {
    return new RequestUpdateTag(
        uuid,
        nameOnlyLettersAndNumbers(),
        null
    );
  }

  public static Function createFunctionEntity(UUID uuid) {
    return new Function(
        uuid,
        eventUuid,
        nameOnlyLettersSpaceAndNumbers(),
        null,
        true
    ) {
    };
  }

  public static User createUserEntity(UUID uuid) {
    return new User(
        uuid,
        nameOnlyLettersAndNumbers(),
        nameOnlyLettersAndNumbers(),
        nameOnlyLettersAndSpace(),
        UserRole.ROLE_USER,
        true
    );
  }

  public static Voluntary createVoluntaryEntity(UUID uuid) {
    return new Voluntary(
        uuid,
        new User(nameOnlyLettersAndNumbers(), nameOnlyLettersAndNumbers(), nameOnlyLettersAndSpace()),
        null,
        eventUuid,
        UUID.randomUUID(),
        null,
        null,
        null,
        null,
        VoluntaryRole.ROLE_VOLUNTARY,
        true
    );
  }

  public static SignupUserRequest createRequestSignupVoluntary(User user) {
    return new SignupUserRequest(
        user.getUsername(),
        user.getPassword(),
        user.getFullname(),
        nameOnlyLettersAndNumbers()
    );
  }

  public static LoginUserRequest createRequestLoginVoluntary(User user) {
    return new LoginUserRequest(
        user.getUsername(),
        user.getPassword()
    );
  }

  public static UpdateUserRequest createRequestUpdateVoluntary(UUID uuid) {
    return new UpdateUserRequest(
        uuid,
        nameOnlyLettersAndNumbers(),
        nameOnlyLettersAndNumbers(),
        nameOnlyLettersAndSpace()
    );
  }

  public static UpdateVoluntaryFunctionRequest createRequestUpdateVoluntaryFunction(UUID uuid, UUID functionUuid) {
    return new UpdateVoluntaryFunctionRequest(
        uuid,
        functionUuid
    );
  }

  public static VoluntaryRoleRequest createRequestUpdateVoluntaryRole(UUID uuid, String voluntaryRole) {
    return new VoluntaryRoleRequest(
        uuid,
        voluntaryRole
    );
  }

  private static int generateRandomLength(int min, int max) {
    return random.nextInt(max - min + 1) + min;
  }

  private static String nameOnlyLetters() {
    String character = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    int length = generateRandomLength(4, 13);
    return generateRandomName(length, character);
  }

  private static String nameOnlyLettersAndSpace() {
    String character = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ ";
    int length = generateRandomLength(6, 30);
    return generateRandomName(length, character);
  }

  private static String textOnlyLettersSpaceAndNumbers() {
    String character = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ 0123456789";
    int length = generateRandomLength(35, 100);
    return generateRandomName(length, character);
  }

  private static String nameOnlyLettersSpaceAndNumbers() {
    String character = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ 0123456789";
    int length = generateRandomLength(6, 25);
    return generateRandomName(length, character);
  }

  private static String nameOnlyLettersAndNumbers() {
    String character = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    int length = generateRandomLength(8, 25);
    return generateRandomName(length, character);
  }

  private static final Random random = new Random();

  private static String generateRandomName(int length, String characterAllowed) {
    StringBuilder name = new StringBuilder();

    for (int i = 0; i < length; i++) {
      int index = random.nextInt(characterAllowed.length());
      name.append(characterAllowed.charAt(index));
    }
    return name.toString();
  }
}
