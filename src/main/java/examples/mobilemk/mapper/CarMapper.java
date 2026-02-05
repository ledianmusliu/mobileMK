package examples.mobilemk.mapper;

import examples.mobilemk.dto.CarDto;
import examples.mobilemk.entity.Car;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class CarMapper {

    public CarDto toDto(Car car) {
        if (car == null) {
            return null;
        }

        return CarDto.builder()
                .id(car.getId())
                .brand(car.getBrand())
                .model(car.getModel())
                .year(car.getYear())
                .price(car.getPrice())
                .mileage(car.getMileage())
                .fuelType(car.getFuelType())
                .transmission(car.getTransmission())
                .description(car.getDescription())
                .thumbnailUrl(car.getThumbnailUrl())
                .createdAt(car.getCreatedAt())
                .ownerUsername(car.getOwner() != null ? car.getOwner().getUsername() : null)
                .ownerId(car.getOwner() != null ? car.getOwner().getId() : null)
                .imageUrls(car.getImages() != null ?
                        car.getImages().stream()
                                .map(img -> img.getImageUrl())
                                .collect(Collectors.toSet())
                        : null)
                .build();
    }

    public Car toEntity(CarDto dto) {
        if (dto == null) {
            return null;
        }

        return Car.builder()
                .id(dto.getId())
                .brand(dto.getBrand())
                .model(dto.getModel())
                .year(dto.getYear())
                .price(dto.getPrice())
                .mileage(dto.getMileage())
                .fuelType(dto.getFuelType())
                .transmission(dto.getTransmission())
                .description(dto.getDescription())
                .thumbnailUrl(dto.getThumbnailUrl())
                .createdAt(dto.getCreatedAt())
                .build();
    }
}
