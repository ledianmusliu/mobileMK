package examples.mobilemk.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "cars")
@Data
@EqualsAndHashCode(exclude = {"images", "owner"})
@ToString(exclude = {"images", "owner"})
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Brand cannot be blank")
    @Column(nullable = false)
    private String brand;

    @NotBlank(message = "Model cannot be blank")
    @Column(nullable = false)
    private String model;

    @NotNull(message = "Year cannot be null")
    @Min(value = 1990, message = "Year must be between 1990 and 2025")
    @Max(value = 2025, message = "Year must be between 1990 and 2025")
    // 'year' is a reserved keyword in some SQL dialects (including H2), so use a custom column name
    @Column(name = "car_year", nullable = false)
    private Integer year;

    @NotNull(message = "Price cannot be null")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    @Column(nullable = false)
    private Double price;

    @NotNull(message = "Mileage cannot be null")
    @Min(value = 0, message = "Mileage cannot be negative")
    @Column(nullable = false)
    private Integer mileage;

    @NotBlank(message = "Fuel type cannot be blank")
    @Column(nullable = false)
    private String fuelType;

    @NotBlank(message = "Transmission cannot be blank")
    @Column(nullable = false)
    private String transmission;

    @NotBlank(message = "Description cannot be blank")
    @Size(min = 10, max = 1000, message = "Description must be between 10 and 1000 characters")
    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "thumbnail_url", columnDefinition = "TEXT")
    private String thumbnailUrl;

    @Column(name = "created_at", nullable = false, updatable = false)
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    @OneToMany(mappedBy = "car", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private Set<CarImage> images = new HashSet<>();

    // Helper methods
    public void addImage(CarImage image) {
        images.add(image);
        image.setCar(this);
    }

    public void removeImage(CarImage image) {
        images.remove(image);
        image.setCar(null);
    }

    @PrePersist
    private void ensureCreatedAt() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }
}
