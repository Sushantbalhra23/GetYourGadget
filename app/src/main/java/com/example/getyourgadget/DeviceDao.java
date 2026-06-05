package com.example.getyourgadget;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface DeviceDao {
    @Query("SELECT * FROM devices")
    List<Device> getAllDevices();

    @Query("SELECT * FROM devices WHERE type = :deviceType")
    List<Device> getDevicesByType(String deviceType);

    @Insert
    void insertDevice(Device device);

    @Insert
    void insertAllDevices(List<Device> devices);

    @Query("SELECT * FROM devices WHERE " +
           "(:deviceType IS NULL OR LOWER(type) = LOWER(:deviceType)) AND " +
           "(:brand IS NULL OR LOWER(name) LIKE '%' || LOWER(:brand) || '%' OR LOWER(description) LIKE '%' || LOWER(:brand) || '%') AND " +
           "(:processor IS NULL OR LOWER(description) LIKE '%' || LOWER(:processor) || '%') AND " +
           "(:ram IS NULL OR LOWER(description) LIKE '%' || LOWER(:ram) || '%') AND " +
           "(:gpu IS NULL OR LOWER(description) LIKE '%' || LOWER(:gpu) || '%') AND " +
           "(:price IS NULL OR LOWER(description) LIKE '%' || LOWER(:price) || '%')")
    List<Device> getFilteredDevicesForLaptop(String deviceType, String brand, String processor, String ram, String gpu, String price);

    @Query("SELECT * FROM devices WHERE " +
           "(:deviceType IS NULL OR LOWER(type) = LOWER(:deviceType)) AND " +
           "(:brand IS NULL OR LOWER(name) LIKE '%' || LOWER(:brand) || '%' OR LOWER(description) LIKE '%' || LOWER(:brand) || '%') AND " +
           "(:processor IS NULL OR LOWER(description) LIKE '%' || LOWER(:processor) || '%') AND " +
           "(:ram IS NULL OR LOWER(description) LIKE '%' || LOWER(:ram) || '%') AND " +
           "(:storage IS NULL OR LOWER(description) LIKE '%' || LOWER(:storage) || '%') AND " +
           "(:price IS NULL OR LOWER(description) LIKE '%' || LOWER(:price) || '%')")
    List<Device> getFilteredDevicesForMobile(String deviceType, String brand, String processor, String ram, String storage, String price);
} 