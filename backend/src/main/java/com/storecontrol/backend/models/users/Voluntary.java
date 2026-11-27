package com.storecontrol.backend.models.users;

import com.storecontrol.backend.models.enumerate.VoluntaryRole;
import com.storecontrol.backend.models.operations.finalization.Donation;
import com.storecontrol.backend.models.operations.recharges.Recharge;
import com.storecontrol.backend.models.users.request.VoluntaryRoleRequest;
import com.storecontrol.backend.models.operations.finalization.Refund;
import com.storecontrol.backend.models.operations.purchases.Purchase;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "volunteers")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Voluntary {

  @Id @GeneratedValue(generator = "UUID")
  private UUID uuid;

  @ManyToOne @JoinColumn(name = "user_uuid")
  private User user;

  @ManyToOne @JoinColumn(name = "function_uuid")
  private Function function;

  @Column(name = "event_uuid", nullable = false)
  private UUID eventUuid;

  @Column(name = "related_association_uuid", updatable = false)
  private UUID associationUuid;

  @OneToMany(mappedBy = "voluntary")
  private List<Purchase> purchases;

  @OneToMany(mappedBy = "voluntary")
  private List<Recharge> recharges;

  @OneToMany(mappedBy = "voluntary")
  private List<Donation> donations;

  @OneToMany(mappedBy = "voluntary")
  private List<Refund> refunds;

  @Column(name = "voluntary_role", nullable = false)
  @Enumerated(EnumType.STRING)
  private VoluntaryRole voluntaryRole;

  @Column(nullable = false)
  private Boolean valid;


  public Voluntary(User user, UUID associationUuid) {
    this.user = user;
    this.associationUuid = associationUuid;
    this.voluntaryRole = VoluntaryRole.ROLE_VOLUNTARY;
    this.valid = true;
  }

  public Voluntary(User user) {
    this.user = user;
    this.voluntaryRole = VoluntaryRole.ROLE_ADMIN;
    this.valid = true;
  }

  public void updateFunction(Function function){
    this.function = function;
  }

  public void updateRole(VoluntaryRoleRequest request) {
    this.voluntaryRole = VoluntaryRole.fromString(request.voluntaryRole());
  }

  public void deleteVoluntary() {
    this.valid = false;
  }
}
