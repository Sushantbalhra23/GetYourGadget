package com.example.getyourgadget;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.Ignore;

@Entity(tableName = "devices")
public class Device {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String name;
    private String type;
    private double price;
    private String description;
    private String imageUrl;

    // Default constructor required by Room
    public Device() {
    }
    
    @Ignore
    public Device(String name, String type, double price, String description, String imageUrl) {
        this.name = name;
        this.type = type;
        this.price = price;
        this.description = description;
        this.imageUrl = imageUrl;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    
    // Additional getters for recommendation system
    public String getBrand() {
        // Extract brand from name (first word)
        String[] parts = name.split(" ");
        return parts[0];
    }
    
    public String getProcessor() {
        // Extract processor from description
        if (description.contains("A17 Pro")) return "Apple A17 Pro";
        if (description.contains("A16 Bionic")) return "Apple A16 Bionic";
        if (description.contains("A15 Bionic")) return "Apple A15 Bionic";
        if (description.contains("Snapdragon 8 Gen 3")) return "Snapdragon 8 Gen 3";
        if (description.contains("Snapdragon 8 Gen 2")) return "Snapdragon 8 Gen 2";
        if (description.contains("Snapdragon 8+ Gen 1")) return "Snapdragon 8+ Gen 1";
        if (description.contains("Snapdragon 8 Gen 1")) return "Snapdragon 8 Gen 1";
        if (description.contains("Dimensity 9300")) return "Dimensity 9300";
        if (description.contains("Dimensity 9200+")) return "Dimensity 9200+";
        if (description.contains("Dimensity 9200")) return "Dimensity 9200";
        if (description.contains("Tensor G3")) return "Tensor G3";
        if (description.contains("Tensor G2")) return "Tensor G2";
        if (description.contains("Exynos 2400")) return "Exynos 2400";
        if (description.contains("Snapdragon 7")) return "Snapdragon 7";
        if (description.contains("Dimensity 8")) return "Dimensity 8";
        return "Unknown";
    }
    
    public String getRam() {
        // Extract RAM from description
        if (description.contains("16GB RAM")) return "16GB";
        if (description.contains("12GB RAM")) return "12GB";
        if (description.contains("8GB RAM")) return "8GB";
        if (description.contains("6GB RAM")) return "6GB";
        if (description.contains("4GB RAM")) return "4GB";
        return "Unknown";
    }
    
    public String getStorage() {
        // Extract storage from description
        if (description.contains("1TB")) return "1TB";
        if (description.contains("512GB")) return "512GB";
        if (description.contains("256GB")) return "256GB";
        if (description.contains("128GB")) return "128GB";
        if (description.contains("64GB")) return "64GB";
        return "Unknown";
    }
    
    public String getGpu() {
        // Extract GPU from description
        if (description.contains("RTX 4090")) return "NVIDIA RTX 4090";
        if (description.contains("RTX 4080")) return "NVIDIA RTX 4080";
        if (description.contains("RTX 4070")) return "NVIDIA RTX 4070";
        if (description.contains("RTX 4060")) return "NVIDIA RTX 4060";
        if (description.contains("RTX 4050")) return "NVIDIA RTX 4050";
        if (description.contains("RTX 3080")) return "NVIDIA RTX 3080";
        if (description.contains("RTX 3070")) return "NVIDIA RTX 3070";
        if (description.contains("RTX 3060")) return "NVIDIA RTX 3060";
        if (description.contains("RTX 3050")) return "NVIDIA RTX 3050";
        if (description.contains("RX 7900 XT")) return "AMD RX 7900 XT";
        if (description.contains("RX 7800 XT")) return "AMD RX 7800 XT";
        if (description.contains("RX 7700 XT")) return "AMD RX 7700 XT";
        if (description.contains("RX 7600")) return "AMD RX 7600";
        if (description.contains("Apple M1") || description.contains("Apple M2") || description.contains("Apple M3")) {
            return "Apple M1/M2/M3 GPU";
        }
        if (description.contains("Intel Iris")) return "Intel Iris";
        if (description.contains("Integrated Graphics")) return "Integrated Graphics";
        return "Unknown";
    }
} 