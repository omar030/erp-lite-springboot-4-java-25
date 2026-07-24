package com.course.springboot.erplite.persistence.jpa.entities;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.data.annotation.CreatedBy;

import com.course.springboot.erplite.persistence.jpa.enums.OrderStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "orders",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_orders_order_number",
                        columnNames = "order_number")
        }
)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderEntity  extends BaseEntity {

    /* @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, columnDefinition = "uuid", updatable = false)
    private UUID id; */

    @NotBlank
    @Size(max = 50)
    @Column(name = "order_number", nullable = false, length = 50, unique = true)
    private String orderNumber;

    @NotNull
    @Column(name = "customer_id", nullable = false)
    private Long customerId;

    @NotBlank
    @Size(max = 200)
    @Column(name = "customer_name", nullable = false, length = 200)
    private String customerName;

    @NotBlank
    @Size(max = 100)
    @CreatedBy
    @Column(name = "created_by", nullable = false, length = 100)
    private String createdBy;


    @NotNull
    @Column(name = "order_date", nullable = false)
    private Instant orderDate;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private OrderStatus status;

    @NotNull
    @PositiveOrZero
    @Column(
            name = "total_amount",
            nullable = false,
            precision = 15,
            scale = 2
    )
    private BigDecimal totalAmount;

    @NotBlank
    @Size(min = 3, max = 3)
    @Column(nullable = false, length = 3)
    private String currency;

    /* @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt; */

    @OneToMany(
            mappedBy = "order",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @Builder.Default
    private List<OrderProductEntity> items = new ArrayList<>();

    @PrePersist
    void prePersist(){
        Instant now = Instant.now();

        if (orderDate == null) {
            orderDate = now;
        }

        if (getCreatedAt() == null) {
            setCreatedAt(now);
        }

        if (getUpdatedAt() == null) {
            setUpdatedAt(now);
        }

        if (status == null) {
            status = OrderStatus.PENDING;
        }

        if (currency == null) {
            currency = "EUR";
        }
    }

    @PreUpdate
    void preUpdate(){
        setUpdatedAt(Instant.now());
    }

    //Helpers para manejar la asociacion
    public void addItem(OrderProductEntity item) {
        items.add(item);
        item.setOrder(this);
    }

    public void removeItem(OrderProductEntity item) {
        items.remove(item);
        item.setOrder(null);
    }

    private void calculateTotal() {

        totalAmount = items.stream()
                .map(OrderProductEntity::getSubtotal)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

    }
}
