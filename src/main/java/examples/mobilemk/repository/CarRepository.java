package examples.mobilemk.repository;

import examples.mobilemk.entity.Car;
import examples.mobilemk.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {

    Page<Car> findAll(Pageable pageable);

    Page<Car> findByOwner(User owner, Pageable pageable);

    @Query("SELECT c FROM Car c WHERE c.brand ILIKE :brand")
    Page<Car> findByBrand(@Param("brand") String brand, Pageable pageable);

    @Query("SELECT c FROM Car c WHERE c.price >= :minPrice AND c.price <= :maxPrice")
    Page<Car> findByPriceRange(@Param("minPrice") Double minPrice, @Param("maxPrice") Double maxPrice, Pageable pageable);

    @Query("SELECT c FROM Car c WHERE c.year >= :minYear AND c.year <= :maxYear")
    Page<Car> findByYearRange(@Param("minYear") Integer minYear, @Param("maxYear") Integer maxYear, Pageable pageable);

    @Query("SELECT c FROM Car c WHERE c.fuelType = :fuelType")
    Page<Car> findByFuelType(@Param("fuelType") String fuelType, Pageable pageable);

    @Query("SELECT c FROM Car c WHERE (c.brand ILIKE :search OR c.model ILIKE :search OR c.description ILIKE :search)")
    Page<Car> searchByKeyword(@Param("search") String search, Pageable pageable);

    @Query("SELECT c FROM Car c WHERE c.brand ILIKE :brand AND c.price >= :minPrice AND c.price <= :maxPrice AND c.year >= :minYear")
    Page<Car> findByCriteria(
            @Param("brand") String brand,
            @Param("minPrice") Double minPrice,
            @Param("maxPrice") Double maxPrice,
            @Param("minYear") Integer minYear,
            Pageable pageable
    );

    long countByOwner(User owner);
}
