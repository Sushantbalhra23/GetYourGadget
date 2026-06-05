package com.example.getyourgadget;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import android.util.Log;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DatabaseInitializer {
    private static final String TAG = "DatabaseInitializer";

    public static void initializeDatabase(Context context) {
        if (context == null) {
            Log.e(TAG, "Context is null in initializeDatabase");
            return;
        }

        ExecutorService executor = Executors.newSingleThreadExecutor();
        executor.execute(() -> {
                try {
                    AppDatabase db = AppDatabase.getInstance(context);
                    DeviceDao deviceDao = db.deviceDao();

                    // Check if database is empty
                    if (deviceDao.getAllDevices().isEmpty()) {
                        List<Device> devices = new ArrayList<>();
                        
                        // Add sample laptops
                        devices.add(new Device("MacBook Pro", "laptop", 107399, "Apple MacBook Pro with M1 chip, 16GB RAM, 512GB SSD, Apple M1", "macbook_pro.jpg"));
                        devices.add(new Device("Dell XPS 13", "laptop", 82999, "Dell XPS 13 with Intel Core i7, 16GB RAM, 512GB SSD, Intel Iris Xe", "dell_xps.jpg"));
                        devices.add(new Device("Lenovo ThinkPad X1 Carbon", "laptop", 74699, "Lenovo ThinkPad X1 Carbon, Intel Core i5, 8GB RAM, 256GB SSD, Integrated Graphics", "thinkpad.jpg"));
                        devices.add(new Device("HP Pavilion 15", "laptop", 62249, "HP Pavilion 15, AMD Ryzen 5, 8GB RAM, 512GB SSD, Integrated Graphics", "hp_pavilion.jpg"));
                        devices.add(new Device("Asus ZenBook Pro", "laptop", 99599, "ASUS ZenBook Pro, Intel Core i9, 32GB RAM, 1TB SSD, NVIDIA RTX 3050", "asus_zenbook.jpg"));
                        devices.add(new Device("Acer Swift X", "laptop", 74699, "Acer Swift X, AMD Ryzen 7, 16GB RAM, 512GB SSD, NVIDIA RTX 3050", "acer_swift.jpg"));
                        devices.add(new Device("MSI Stealth 15M", "laptop", 116819, "MSI Stealth 15M, Intel Core i7, 16GB RAM, 1TB SSD, NVIDIA RTX 3060", "msi_stealth.jpg"));
                        devices.add(new Device("Razer Blade 15", "laptop", 165999, "Razer Blade 15, Intel Core i9, 32GB RAM, 1TB SSD, NVIDIA RTX 3080", "razer_blade.jpg"));
                        devices.add(new Device("Apple MacBook Air M2", "laptop", 91299, "Apple MacBook Air with M2 chip, 8GB RAM, 256GB SSD, Apple M2", "macbook_air_m2.jpg"));
                        devices.add(new Device("Alienware x17", "laptop", 207149, "Alienware x17, Intel Core i9, 64GB RAM, 2TB SSD, NVIDIA RTX 4090", "alienware_x17.jpg"));
                        // Add more laptops
                        devices.add(new Device("HP Spectre x360 16", "laptop", 132799, "HP Spectre x360 16, Intel Core i7, 16GB RAM, 1TB SSD, Intel Iris Xe", "hp_spectre.jpg"));
                        devices.add(new Device("Dell Inspiron 15", "laptop", 58099, "Dell Inspiron 15, Intel Core i5, 8GB RAM, 512GB SSD, Integrated Graphics", "dell_inspiron.jpg"));
                        devices.add(new Device("Acer Predator Helios 300", "laptop", 124499, "Acer Predator Helios 300, Intel Core i7, 16GB RAM, 1TB SSD, NVIDIA RTX 3070", "acer_predator.jpg"));
                        devices.add(new Device("Asus ROG Zephyrus G14", "laptop", 149339, "ASUS ROG Zephyrus G14, AMD Ryzen 9, 32GB RAM, 1TB SSD, NVIDIA RTX 4060", "asus_rog.jpg"));
                        devices.add(new Device("Lenovo Legion 5", "laptop", 107399, "Lenovo Legion 5, AMD Ryzen 7, 16GB RAM, 512GB SSD, NVIDIA RTX 3060", "lenovo_legion.jpg"));
                        devices.add(new Device("Apple MacBook Pro M3", "laptop", 182299, "Apple MacBook Pro with M3 chip, 32GB RAM, 1TB SSD, Apple M3", "macbook_pro_m3.jpg"));
                        devices.add(new Device("MSI Creator Z16", "laptop", 199899, "MSI Creator Z16, Intel Core i9, 64GB RAM, 2TB SSD, NVIDIA RTX 3080", "msi_creator.jpg"));
                        devices.add(new Device("Razer Book 13", "laptop", 107399, "Razer Book 13, Intel Core i7, 16GB RAM, 512GB SSD, Intel Iris Xe", "razer_book.jpg"));
                        devices.add(new Device("Alienware m15 R7", "laptop", 157669, "Alienware m15 R7, AMD Ryzen 9, 32GB RAM, 1TB SSD, NVIDIA RTX 3070 Ti", "alienware_m15.jpg"));
                        devices.add(new Device("HP Omen 17", "laptop", 174299, "HP Omen 17, Intel Core i9, 32GB RAM, 2TB SSD, NVIDIA RTX 4080", "hp_omen.jpg"));

                        // Add more laptops
                        devices.add(new Device("Acer Aspire 5", "laptop", 42999, "Acer Aspire 5, Intel Core i3, 8GB RAM, 512GB SSD, Integrated Graphics", "acer_aspire5.jpg"));
                        devices.add(new Device("HP Envy 13", "laptop", 68999, "HP Envy 13, Intel Core i5, 16GB RAM, 512GB SSD, Intel Iris Xe", "hp_envy13.jpg"));
                        devices.add(new Device("Dell G15", "laptop", 89999, "Dell G15, AMD Ryzen 7, 16GB RAM, 512GB SSD, NVIDIA RTX 3050", "dell_g15.jpg"));
                        devices.add(new Device("Asus VivoBook 15", "laptop", 37999, "Asus VivoBook 15, Intel Core i3, 8GB RAM, 256GB SSD, Integrated Graphics", "asus_vivobook15.jpg"));
                        devices.add(new Device("Lenovo IdeaPad Slim 5", "laptop", 59999, "Lenovo IdeaPad Slim 5, AMD Ryzen 5, 16GB RAM, 512GB SSD, Integrated Graphics", "lenovo_ideapad5.jpg"));
                        devices.add(new Device("MSI GF63 Thin", "laptop", 74999, "MSI GF63 Thin, Intel Core i5, 8GB RAM, 512GB SSD, NVIDIA GTX 1650", "msi_gf63.jpg"));
                        devices.add(new Device("Apple MacBook Air M1", "laptop", 84999, "Apple MacBook Air with M1 chip, 8GB RAM, 256GB SSD, Apple M1", "macbook_air_m1.jpg"));
                        devices.add(new Device("Razer Blade Stealth 13", "laptop", 119999, "Razer Blade Stealth 13, Intel Core i7, 16GB RAM, 512GB SSD, NVIDIA GTX 1650 Ti", "razer_stealth13.jpg"));
                        devices.add(new Device("Asus TUF Gaming F15", "laptop", 104999, "Asus TUF Gaming F15, Intel Core i7, 16GB RAM, 1TB SSD, NVIDIA RTX 3060", "asus_tuf_f15.jpg"));
                        devices.add(new Device("HP Victus 16", "laptop", 89999, "HP Victus 16, AMD Ryzen 5, 16GB RAM, 512GB SSD, NVIDIA RTX 3050", "hp_victus16.jpg"));

                        // Add sample phones
                        devices.add(new Device("iPhone 13", "phone", 66399, "Apple iPhone 13 with A15 Bionic, 4GB RAM, 128GB, Apple A15 Bionic", "iphone13.jpg"));
                        devices.add(new Device("Samsung Galaxy S21", "phone", 58099, "Samsung Galaxy S21 with Snapdragon 888, 8GB RAM, 128GB, Snapdragon 888", "galaxy_s21.jpg"));
                        devices.add(new Device("Google Pixel 6", "phone", 49799, "Google Pixel 6 with Google Tensor, 8GB RAM, 128GB, Google Tensor", "pixel6.jpg"));
                        devices.add(new Device("OnePlus 11R", "phone", 45649, "OnePlus 11R, Snapdragon 8+ Gen 1, 8GB RAM, 256GB, Snapdragon 8+ Gen 1", "oneplus_11r.jpg"));
                        devices.add(new Device("Xiaomi Mi 12", "phone", 41499, "Xiaomi Mi 12, Snapdragon 8 Gen 1, 8GB RAM, 256GB, Snapdragon 8 Gen 1", "xiaomi_mi12.jpg"));
                        devices.add(new Device("Realme GT Neo 3", "phone", 33199, "Realme GT Neo 3, Dimensity 8100, 8GB RAM, 128GB, Dimensity 8100", "realme_gt_neo3.jpg"));
                        devices.add(new Device("Vivo X80", "phone", 49799, "Vivo X80, Dimensity 9000, 12GB RAM, 256GB, Dimensity 9000", "vivo_x80.jpg"));
                        devices.add(new Device("OPPO Reno8", "phone", 37349, "OPPO Reno8, Dimensity 1300, 8GB RAM, 128GB, Dimensity 1300", "oppo_reno8.jpg"));
                        devices.add(new Device("Nothing Phone 2", "phone", 49799, "Nothing Phone 2, Snapdragon 8+ Gen 1, 12GB RAM, 256GB, Snapdragon 8+ Gen 1", "nothing_phone2.jpg"));
                        devices.add(new Device("iQOO 9", "phone", 45649, "iQOO 9, Snapdragon 888+, 12GB RAM, 256GB, Snapdragon 888+", "iqoo_9.jpg"));
                        devices.add(new Device("POCO X6", "phone", 24899, "POCO X6, Snapdragon 7s Gen 2, 8GB RAM, 128GB, Snapdragon 7s Gen 2", "poco_x6.jpg"));
                        devices.add(new Device("Redmi Note 13", "phone", 20749, "Redmi Note 13, Dimensity 6080, 6GB RAM, 128GB, Dimensity 6080", "redmi_note13.jpg"));

                        // Add more phones
                        devices.add(new Device("Samsung Galaxy S24 Ultra", "phone", 99599, "Samsung Galaxy S24 Ultra, Snapdragon 8 Gen 3, 12GB RAM, 512GB, Snapdragon 8 Gen 3", "galaxy_s24_ultra.jpg"));
                        devices.add(new Device("iPhone 15 Pro Max", "phone", 107399, "Apple iPhone 15 Pro Max, A17 Pro, 8GB RAM, 1TB, Apple A17 Pro", "iphone15promax.jpg"));
                        devices.add(new Device("OnePlus 12", "phone", 74699, "OnePlus 12, Snapdragon 8 Gen 3, 16GB RAM, 512GB, Snapdragon 8 Gen 3", "oneplus_12.jpg"));
                        devices.add(new Device("Google Pixel 8 Pro", "phone", 82999, "Google Pixel 8 Pro, Tensor G3, 12GB RAM, 256GB, Tensor G3", "pixel8pro.jpg"));
                        devices.add(new Device("Xiaomi 13 Pro", "phone", 66399, "Xiaomi 13 Pro, Snapdragon 8 Gen 2, 12GB RAM, 512GB, Snapdragon 8 Gen 2", "xiaomi_13pro.jpg"));
                        devices.add(new Device("Realme 12 Pro+", "phone", 49799, "Realme 12 Pro+, Snapdragon 7s Gen 2, 8GB RAM, 256GB, Snapdragon 7s Gen 2", "realme_12proplus.jpg"));
                        devices.add(new Device("Vivo V29 Pro", "phone", 41499, "Vivo V29 Pro, Dimensity 8200, 12GB RAM, 256GB, Dimensity 8200", "vivo_v29pro.jpg"));
                        devices.add(new Device("OPPO Find X6 Pro", "phone", 91299, "OPPO Find X6 Pro, Snapdragon 8 Gen 2, 16GB RAM, 512GB, Snapdragon 8 Gen 2", "oppo_findx6pro.jpg"));
                        devices.add(new Device("Nothing Phone 1", "phone", 33199, "Nothing Phone 1, Snapdragon 778G+, 8GB RAM, 128GB, Snapdragon 778G+", "nothing_phone1.jpg"));
                        devices.add(new Device("iQOO 12", "phone", 66399, "iQOO 12, Snapdragon 8 Gen 3, 16GB RAM, 512GB, Snapdragon 8 Gen 3", "iqoo_12.jpg"));
                        devices.add(new Device("POCO F5 Pro", "phone", 41499, "POCO F5 Pro, Snapdragon 8+ Gen 1, 12GB RAM, 256GB, Snapdragon 8+ Gen 1", "poco_f5pro.jpg"));
                        devices.add(new Device("Redmi K60 Ultra", "phone", 49799, "Redmi K60 Ultra, Dimensity 9200+, 16GB RAM, 512GB, Dimensity 9200+", "redmi_k60ultra.jpg"));

                        // Add more phones
                        devices.add(new Device("Samsung Galaxy A54", "phone", 38999, "Samsung Galaxy A54, Exynos 1380, 8GB RAM, 128GB, Exynos 1380", "galaxy_a54.jpg"));
                        devices.add(new Device("Realme Narzo 60 Pro", "phone", 23999, "Realme Narzo 60 Pro, Dimensity 7050, 8GB RAM, 128GB, Dimensity 7050", "realme_narzo60pro.jpg"));
                        devices.add(new Device("Vivo Y100", "phone", 21999, "Vivo Y100, Dimensity 900, 8GB RAM, 128GB, Dimensity 900", "vivo_y100.jpg"));
                        devices.add(new Device("OPPO A78", "phone", 17999, "OPPO A78, Snapdragon 680, 8GB RAM, 128GB, Snapdragon 680", "oppo_a78.jpg"));
                        devices.add(new Device("iQOO Z7 Pro", "phone", 23999, "iQOO Z7 Pro, Dimensity 7200, 8GB RAM, 128GB, Dimensity 7200", "iqoo_z7pro.jpg"));
                        devices.add(new Device("POCO M6 Pro", "phone", 13999, "POCO M6 Pro, Snapdragon 4 Gen 2, 6GB RAM, 128GB, Snapdragon 4 Gen 2", "poco_m6pro.jpg"));
                        devices.add(new Device("Redmi 12", "phone", 11999, "Redmi 12, Helio G88, 4GB RAM, 64GB, Helio G88", "redmi_12.jpg"));
                        devices.add(new Device("OnePlus Nord CE 3 Lite", "phone", 21999, "OnePlus Nord CE 3 Lite, Snapdragon 695, 8GB RAM, 128GB, Snapdragon 695", "oneplus_nordce3lite.jpg"));
                        devices.add(new Device("Google Pixel 7a", "phone", 43999, "Google Pixel 7a, Tensor G2, 8GB RAM, 128GB, Tensor G2", "pixel7a.jpg"));
                        devices.add(new Device("Nothing Phone 2a", "phone", 27999, "Nothing Phone 2a, Dimensity 7200 Pro, 8GB RAM, 128GB, Dimensity 7200 Pro", "nothing_phone2a.jpg"));

                        // Add recent popular laptops (2024-2025)
                        devices.add(new Device("Apple MacBook Air M1 (2024)", "laptop", 59990, "Apple MacBook Air with M1 chip, 13.3-inch Retina Display, 8GB RAM, 256GB SSD, macOS, Space Grey", "macbook_air_m1_2024.jpg"));
                        devices.add(new Device("HP Laptop 15s Ryzen 3 5300U (2024)", "laptop", 31490, "HP Laptop 15s, AMD Ryzen 3 5300U, 15.6-inch FHD, 8GB RAM, 512GB SSD, Windows 11, Silver", "hp_15s_ryzen3_2024.jpg"));
                        devices.add(new Device("Samsung Galaxy Book3 i5 13th Gen (2024)", "laptop", 61990, "Samsung Galaxy Book3, Intel Core i5-1335U, 15.6-inch FHD, 8GB RAM, 512GB SSD, Windows 11, Silver", "galaxy_book3_2024.jpg"));
                        devices.add(new Device("Lenovo IdeaPad Slim 3 i7 13th Gen (2024)", "laptop", 63990, "Lenovo IdeaPad Slim 3, Intel Core i7-13620H, 15-inch FHD IPS, 16GB RAM, 512GB SSD, Windows 11", "ideapad_slim3_2024.jpg"));
                        devices.add(new Device("ASUS Vivobook Go 14 (2024)", "laptop", 24900, "ASUS Vivobook Go 14, Intel Celeron N4500, 14-inch FHD, 8GB RAM, 256GB SSD, Windows 11", "vivobook_go14_2024.jpg"));
                        devices.add(new Device("Acer Aspire Lite i3 12th Gen (2024)", "laptop", 30990, "Acer Aspire Lite, Intel Core i3-1215U, 15.6-inch FHD, 8GB RAM, 512GB SSD, Windows 11", "aspire_lite_2024.jpg"));
                        devices.add(new Device("Dell Vostro 15 i5 12th Gen (2024)", "laptop", 43990, "Dell Vostro 15, Intel Core i5-1235U, 15.6-inch FHD, 8GB RAM, 512GB SSD, Windows 11", "vostro_15_2024.jpg"));
                        devices.add(new Device("MSI GF63 Thin i5 11th Gen (2024)", "laptop", 47976, "MSI GF63 Thin, Intel Core i5-11260H, 15.7-inch FHD 144Hz, 8GB RAM, 512GB SSD, GTX 1650, Windows 11", "msi_gf63_2024.jpg"));
                        devices.add(new Device("Acer One 14 Ryzen 3 (2024)", "laptop", 23919, "Acer One 14, AMD Ryzen 3 3250U, 14-inch HD, 8GB RAM, 256GB SSD, Windows 11", "acer_one14_2024.jpg"));
                        // Add recent popular smartphones (2024-2025)
                        devices.add(new Device("Samsung Galaxy S25 Ultra", "phone", 99999, "Samsung Galaxy S25 Ultra, Snapdragon 8 Elite, 12GB RAM, 512GB, AI Camera, 2025", "galaxy_s25_ultra.jpg"));
                        devices.add(new Device("Apple iPhone 16 Pro", "phone", 131999, "Apple iPhone 16 Pro, A18 Pro chip, 8GB RAM, 256GB, Desert Titanium, 2025", "iphone16pro.jpg"));
                        devices.add(new Device("OnePlus 12", "phone", 69999, "OnePlus 12, Snapdragon 8 Gen 3, 16GB RAM, 512GB, 2024", "oneplus_12_2024.jpg"));
                        devices.add(new Device("Google Pixel 9 Pro Fold", "phone", 119999, "Google Pixel 9 Pro Fold, Google Tensor G4, 12GB RAM, 512GB, Foldable, 2025", "pixel9pro_fold.jpg"));
                        devices.add(new Device("Samsung Galaxy A35 5G", "phone", 29999, "Samsung Galaxy A35 5G, Exynos 1380, 8GB RAM, 128GB, AMOLED, 2025", "galaxy_a35_5g.jpg"));
                        devices.add(new Device("Apple iPhone 15", "phone", 79999, "Apple iPhone 15, A16 Bionic, 6GB RAM, 128GB, Black, 2024", "iphone15.jpg"));
                        devices.add(new Device("Google Pixel 8", "phone", 59999, "Google Pixel 8, Tensor G3, 8GB RAM, 128GB, Rose, 2024", "pixel8.jpg"));
                        devices.add(new Device("Motorola Edge 60 Pro", "phone", 36999, "Motorola Edge 60 Pro, Snapdragon 7 Gen 3, 12GB RAM, 256GB, 2025", "edge60pro.jpg"));
                        devices.add(new Device("Xiaomi Redmi Note 13 Pro+", "phone", 31999, "Xiaomi Redmi Note 13 Pro+, Dimensity 7200 Ultra, 12GB RAM, 256GB, 2024", "redmi_note13proplus.jpg"));
                        devices.add(new Device("Realme 14T", "phone", 17999, "Realme 14T, Dimensity 6100+, 8GB RAM, 128GB, 2025", "realme_14t.jpg"));

                        // Add special phones for Multimedia and Business purposes
                        devices.add(new Device("Sony Xperia Multimedia", "phone", 49999, "Sony Xperia with high-quality display, good speakers, long battery life, audio, screen, multimedia features", "xperia_multimedia.jpg"));
                        devices.add(new Device("Samsung Galaxy Business", "phone", 59999, "Samsung Galaxy with security features, productivity tools, reliable performance, business, business features", "galaxy_business.jpg"));

                        // Insert all devices
                        for (Device device : devices) {
                            try {
                                deviceDao.insertDevice(device);
                            } catch (Exception e) {
                                Log.e(TAG, "Error inserting device: " + device.getName(), e);
                            }
                        }
                    }
                } catch (Exception e) {
                    Log.e(TAG, "Error initializing database", e);
                }
            });
        executor.shutdown();
    }
} 