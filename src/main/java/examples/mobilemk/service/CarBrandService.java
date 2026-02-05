package examples.mobilemk.service;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CarBrandService {

    private final Map<String, List<String>> brandModels;

    public CarBrandService() {
        this.brandModels = new LinkedHashMap<>();
        initializeBrandModels();
    }

    private void initializeBrandModels() {
        // Toyota
        brandModels.put("Toyota", Arrays.asList(
                "Camry", "Corolla", "RAV4", "Highlander", "Prius", "Avalon", 
                "4Runner", "Land Cruiser", "Sequoia", "Tacoma", "Tundra", "Sienna"
        ));

        // Honda
        brandModels.put("Honda", Arrays.asList(
                "Accord", "Civic", "CR-V", "Pilot", "Odyssey", "Ridgeline",
                "Passport", "HR-V", "Fit", "Insight", "Clarity"
        ));

        // BMW
        brandModels.put("BMW", Arrays.asList(
                "3 Series", "5 Series", "7 Series", "X1", "X3", "X5", "X7",
                "2 Series", "4 Series", "6 Series", "8 Series", "Z4", "iX", "i4"
        ));

        // Mercedes-Benz
        brandModels.put("Mercedes-Benz", Arrays.asList(
                "A-Class", "B-Class", "C-Class", "E-Class", "S-Class", "GLA", "GLB",
                "GLC", "GLE", "GLS", "G-Class", "CLA", "CLS", "SL", "AMG GT"
        ));

        // Audi
        brandModels.put("Audi", Arrays.asList(
                "A3", "A4", "A5", "A6", "A7", "A8", "Q3", "Q5", "Q7", "Q8",
                "e-tron", "TT", "R8", "S3", "S4", "S5", "RS6", "RS7"
        ));

        // Ford
        brandModels.put("Ford", Arrays.asList(
                "F-150", "F-250", "F-350", "Mustang", "Explorer", "Escape",
                "Edge", "Expedition", "Ranger", "Bronco", "Focus", "Fusion"
        ));

        // Chevrolet
        brandModels.put("Chevrolet", Arrays.asList(
                "Silverado", "Tahoe", "Suburban", "Equinox", "Traverse", "Blazer",
                "Trailblazer", "Malibu", "Camaro", "Corvette", "Cruze", "Bolt"
        ));

        // Volkswagen
        brandModels.put("Volkswagen", Arrays.asList(
                "Jetta", "Passat", "Atlas", "Tiguan", "Arteon", "Golf", "GTI",
                "ID.4", "Touareg", "Beetle", "Polo"
        ));

        // Nissan
        brandModels.put("Nissan", Arrays.asList(
                "Altima", "Sentra", "Maxima", "Rogue", "Pathfinder", "Armada",
                "Frontier", "Titan", "Murano", "Kicks", "Leaf", "GT-R"
        ));

        // Hyundai
        brandModels.put("Hyundai", Arrays.asList(
                "Elantra", "Sonata", "Tucson", "Santa Fe", "Palisade", "Kona",
                "Venue", "Ioniq", "Genesis", "Veloster"
        ));

        // Kia
        brandModels.put("Kia", Arrays.asList(
                "Forte", "Optima", "Sorento", "Telluride", "Sportage", "Seltos",
                "Soul", "Rio", "Stinger", "EV6"
        ));

        // Mazda
        brandModels.put("Mazda", Arrays.asList(
                "Mazda3", "Mazda6", "CX-3", "CX-5", "CX-9", "CX-30", "MX-5 Miata"
        ));

        // Subaru
        brandModels.put("Subaru", Arrays.asList(
                "Impreza", "Legacy", "Outback", "Forester", "Ascent", "Crosstrek", "BRZ"
        ));

        // Lexus
        brandModels.put("Lexus", Arrays.asList(
                "ES", "IS", "GS", "LS", "NX", "RX", "GX", "LX", "UX", "LC", "RC"
        ));

        // Acura
        brandModels.put("Acura", Arrays.asList(
                "ILX", "TLX", "RLX", "RDX", "MDX", "NSX", "Integra"
        ));

        // Infiniti
        brandModels.put("Infiniti", Arrays.asList(
                "Q50", "Q60", "Q70", "QX50", "QX60", "QX80"
        ));

        // Volvo
        brandModels.put("Volvo", Arrays.asList(
                "S60", "S90", "V60", "V90", "XC40", "XC60", "XC90"
        ));

        // Porsche
        brandModels.put("Porsche", Arrays.asList(
                "911", "718 Boxster", "718 Cayman", "Panamera", "Cayenne", "Macan", "Taycan"
        ));

        // Jeep
        brandModels.put("Jeep", Arrays.asList(
                "Wrangler", "Grand Cherokee", "Cherokee", "Compass", "Renegade", "Gladiator", "Wagoneer"
        ));

        // Dodge
        brandModels.put("Dodge", Arrays.asList(
                "Charger", "Challenger", "Durango", "Journey", "Grand Caravan", "Ram 1500"
        ));

        // Tesla
        brandModels.put("Tesla", Arrays.asList(
                "Model S", "Model 3", "Model X", "Model Y", "Cybertruck", "Roadster"
        ));

        // Land Rover
        brandModels.put("Land Rover", Arrays.asList(
                "Range Rover", "Range Rover Sport", "Range Rover Evoque", "Range Rover Velar",
                "Discovery", "Defender"
        ));

        // Jaguar
        brandModels.put("Jaguar", Arrays.asList(
                "XE", "XF", "XJ", "F-Pace", "E-Pace", "I-Pace", "F-Type"
        ));

        // Mini
        brandModels.put("Mini", Arrays.asList(
                "Cooper", "Clubman", "Countryman", "Convertible"
        ));

        // Alfa Romeo
        brandModels.put("Alfa Romeo", Arrays.asList(
                "Giulia", "Stelvio", "Tonale"
        ));

        // Genesis
        brandModels.put("Genesis", Arrays.asList(
                "G70", "G80", "G90", "GV70", "GV80"
        ));

        // Cadillac
        brandModels.put("Cadillac", Arrays.asList(
                "CT4", "CT5", "CT6", "XT4", "XT5", "XT6", "Escalade", "Lyriq"
        ));

        // Lincoln
        brandModels.put("Lincoln", Arrays.asList(
                "Corsair", "Nautilus", "Aviator", "Navigator"
        ));

        // Buick
        brandModels.put("Buick", Arrays.asList(
                "Encore", "Envision", "Enclave", "Regal", "LaCrosse"
        ));

        // GMC
        brandModels.put("GMC", Arrays.asList(
                "Sierra", "Yukon", "Acadia", "Terrain", "Canyon"
        ));

        // Ram
        brandModels.put("Ram", Arrays.asList(
                "1500", "2500", "3500", "ProMaster", "ProMaster City"
        ));
    }

    public List<String> getAllBrands() {
        return new ArrayList<>(brandModels.keySet());
    }

    public List<String> getModelsByBrand(String brand) {
        return brandModels.getOrDefault(brand, Collections.emptyList());
    }

    public Map<String, List<String>> getAllBrandModels() {
        return Collections.unmodifiableMap(brandModels);
    }
}
