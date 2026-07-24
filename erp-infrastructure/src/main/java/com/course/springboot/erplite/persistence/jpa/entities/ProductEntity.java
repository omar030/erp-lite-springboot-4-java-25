package com.course.springboot.erplite.persistence.jpa.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        name = "products",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_products_sku",
                        columnNames = "sku")
        }
)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductEntity  extends BaseEntity {

    /* @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, columnDefinition = "uuid", updatable = false)
    private UUID id; */

    @NotBlank
    @Size(max = 50)
    @Column(nullable = false, length = 50)
    private String sku;

    @NotBlank
    @Size(max = 200)
    @Column(nullable = false, length = 200)
    private String name;

    private String description;

    @NotNull
    @PositiveOrZero
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal price;

    @NotNull
    @PositiveOrZero
    @Column(nullable = false)
    private Integer stock;

    @Size(max = 100)
    @Column(name = "category_id", length = 100)
    private String categoryId;

    @Size(max = 500)
    @Column(name = "image_url", length = 500)
    private String imageUrl;

    @NotNull
    @Column(nullable = false)
    private Boolean active;

    /* @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt; */

    @OneToMany(mappedBy = "product")
    private List<OrderProductEntity> orderProducts = new ArrayList<>();

    @PrePersist
    void prePersist(){
        Instant now = Instant.now();

        if (getCreatedAt() == null) {
            setCreatedAt(now);
        }

        if (getUpdatedAt() == null) {
            setUpdatedAt(now);
        }

        if (stock == null) {
            stock = 0;
        }

        if (!active) {
            active = true;
        }
    }

    @PreUpdate
    void preUpdate(){
        setUpdatedAt(Instant.now());
    }
}
