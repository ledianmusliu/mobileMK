package examples.mobilemk.service;

import examples.mobilemk.dto.CarDto;
import examples.mobilemk.entity.Car;
import examples.mobilemk.entity.CarImage;
import examples.mobilemk.entity.User;
import examples.mobilemk.mapper.CarMapper;
import examples.mobilemk.repository.CarRepository;
import examples.mobilemk.repository.CarImageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class CarService {

    private final CarRepository carRepository;
    private final CarImageRepository carImageRepository;
    private final CarMapper carMapper;

    public Car createCar(CarDto carDto, User owner) {
        Car car = carMapper.toEntity(carDto);
        car.setOwner(owner);
        return carRepository.save(car);
    }

    public Car createCarWithImages(CarDto carDto, User owner, List<String> imagePaths) {
        Car car = createCar(carDto, owner);
        
        // Save images
        if (imagePaths != null && imagePaths.size() > 10) {
            throw new IllegalArgumentException("You can upload up to 10 images.");
        }
        if (imagePaths != null && !imagePaths.isEmpty()) {
            for (String imagePath : imagePaths) {
                CarImage image = CarImage.builder()
                        .imageUrl(imagePath)
                        .car(car)
                        .build();
                car.addImage(image);
                carImageRepository.save(image);
            }
        }
        
        return car;
    }

    public Car updateCar(Long id, CarDto carDto) {
        Optional<Car> carOptional = carRepository.findById(id);
        if (carOptional.isPresent()) {
            Car car = carOptional.get();
            car.setBrand(carDto.getBrand());
            car.setModel(carDto.getModel());
            car.setYear(carDto.getYear());
            car.setPrice(carDto.getPrice());
            car.setMileage(carDto.getMileage());
            car.setFuelType(carDto.getFuelType());
            car.setTransmission(carDto.getTransmission());
            car.setDescription(carDto.getDescription());
            return carRepository.save(car);
        }
        throw new RuntimeException("Car not found with id: " + id);
    }

    public void deleteCar(Long id) {
        carRepository.deleteById(id);
    }

    public Optional<Car> getCarById(Long id) {
        return carRepository.findById(id);
    }

    public CarDto getCarDtoById(Long id) {
        return carRepository.findById(id)
                .map(car -> {
                    // Ensure images are loaded
                    car.getImages().size(); // Trigger lazy loading
                    return carMapper.toDto(car);
                })
                .orElse(null);
    }

    public Page<CarDto> getAllCars(Pageable pageable) {
        return carRepository.findAll(pageable)
                .map(car -> {
                    // Initialize images collection
                    car.getImages().size();
                    return carMapper.toDto(car);
                });
    }

    public Page<CarDto> getCarsByOwner(User owner, Pageable pageable) {
        return carRepository.findByOwner(owner, pageable)
                .map(car -> {
                    // Initialize images collection
                    car.getImages().size();
                    return carMapper.toDto(car);
                });
    }

    public Page<CarDto> searchByBrand(String brand, Pageable pageable) {
        return carRepository.findByBrand("%" + brand + "%", pageable)
                .map(car -> {
                    car.getImages().size();
                    return carMapper.toDto(car);
                });
    }

    public Page<CarDto> searchByPriceRange(Double minPrice, Double maxPrice, Pageable pageable) {
        return carRepository.findByPriceRange(minPrice, maxPrice, pageable)
                .map(car -> {
                    car.getImages().size();
                    return carMapper.toDto(car);
                });
    }

    public Page<CarDto> searchByYearRange(Integer minYear, Integer maxYear, Pageable pageable) {
        return carRepository.findByYearRange(minYear, maxYear, pageable)
                .map(car -> {
                    car.getImages().size();
                    return carMapper.toDto(car);
                });
    }

    public Page<CarDto> searchByFuelType(String fuelType, Pageable pageable) {
        return carRepository.findByFuelType(fuelType, pageable)
                .map(car -> {
                    car.getImages().size();
                    return carMapper.toDto(car);
                });
    }

    public Page<CarDto> searchByKeyword(String keyword, Pageable pageable) {
        return carRepository.searchByKeyword("%" + keyword + "%", pageable)
                .map(car -> {
                    car.getImages().size();
                    return carMapper.toDto(car);
                });
    }

    public Page<CarDto> searchByCriteria(String brand, Double minPrice, Double maxPrice, Integer minYear, Pageable pageable) {
        return carRepository.findByCriteria("%" + brand + "%", minPrice, maxPrice, minYear, pageable)
                .map(car -> {
                    car.getImages().size();
                    return carMapper.toDto(car);
                });
    }

    public void addCarImage(Long carId, String imageUrl) {
        Optional<Car> car = carRepository.findById(carId);
        if (car.isPresent()) {
            CarImage image = CarImage.builder()
                    .imageUrl(imageUrl)
                    .car(car.get())
                    .build();
            carImageRepository.save(image);
        } else {
            throw new RuntimeException("Car not found with id: " + carId);
        }
    }

    public void removeCarImage(Long imageId) {
        carImageRepository.deleteById(imageId);
    }

    public List<String> getCarImages(Long carId) {
        return carImageRepository.findByCarId(carId)
                .stream()
                .map(CarImage::getImageUrl)
                .collect(Collectors.toList());
    }

    public long getCarCount() {
        return carRepository.count();
    }

    public long getCarCountByOwner(User owner) {
        return carRepository.countByOwner(owner);
    }

    public boolean isCarOwner(Long carId, User user) {
        Optional<Car> car = carRepository.findById(carId);
        return car.isPresent() && car.get().getOwner().getId().equals(user.getId());
    }
}
