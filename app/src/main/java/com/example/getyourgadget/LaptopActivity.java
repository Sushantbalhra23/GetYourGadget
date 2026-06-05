package com.example.getyourgadget;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Spinner;
import android.widget.Toast;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import android.graphics.Color;
import android.content.Intent;
import android.content.ActivityNotFoundException;
import android.net.Uri;
import android.util.Log;
import android.widget.AdapterView;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class LaptopActivity extends AppCompatActivity {
    private static final String TAG = "LaptopActivity";
    private Spinner priceSpinner, brandSpinner, processorSpinner, ramSpinner, storageSpinner;
    private RadioGroup purposeRadioGroup;
    private RadioButton radioGaming, radioBusiness, radioMultimedia, radioDevelopment, radioCoding;
    private SeekBar gamingRating, businessRating, multimediaRating, developmentRating, codingRating;
    private TextView gamingRatingText, businessRatingText, multimediaRatingText, developmentRatingText, codingRatingText;
    private Button btnApplyFilter;
    private RadioButton lastCheckedRadioButton = null;
    private AppDatabase db;
    private AlertDialog currentDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_laptop);

            // Initialize Room database
            db = AppDatabase.getInstance(this);
            DatabaseInitializer.initializeDatabase(this);

            // Initialize views
            initializeViews();
            setupSpinners();
            setupSeekBars();
            setupRadioButtons();
            setupFilterButton();
        } catch (Exception e) {
            Log.e(TAG, "Error in onCreate", e);
            Toast.makeText(this, "An error occurred. Please try again.", Toast.LENGTH_LONG).show();
            finish();
        }
    }

    private void initializeViews() {
        try {
            priceSpinner = findViewById(R.id.priceSpinner);
            brandSpinner = findViewById(R.id.brandSpinner);
            processorSpinner = findViewById(R.id.processorSpinner);
            ramSpinner = findViewById(R.id.ramSpinner);
            storageSpinner = findViewById(R.id.storageSpinner);
            purposeRadioGroup = findViewById(R.id.purposeRadioGroup);
            radioGaming = findViewById(R.id.radioGaming);
            radioBusiness = findViewById(R.id.radioBusiness);
            radioMultimedia = findViewById(R.id.radioMultimedia);
            radioDevelopment = findViewById(R.id.radioDevelopment);
            radioCoding = findViewById(R.id.radioCoding);
            gamingRating = findViewById(R.id.gamingRating);
            businessRating = findViewById(R.id.businessRating);
            multimediaRating = findViewById(R.id.multimediaRating);
            developmentRating = findViewById(R.id.developmentRating);
            codingRating = findViewById(R.id.codingRating);
            gamingRatingText = findViewById(R.id.gamingRatingText);
            businessRatingText = findViewById(R.id.businessRatingText);
            multimediaRatingText = findViewById(R.id.multimediaRatingText);
            developmentRatingText = findViewById(R.id.developmentRatingText);
            codingRatingText = findViewById(R.id.codingRatingText);
            btnApplyFilter = findViewById(R.id.btnApplyFilter);

            // Verify all views are initialized
            if (priceSpinner == null || brandSpinner == null || processorSpinner == null || 
                ramSpinner == null || storageSpinner == null || purposeRadioGroup == null || 
                radioGaming == null || radioBusiness == null || radioMultimedia == null || 
                radioDevelopment == null || radioCoding == null || gamingRating == null || 
                businessRating == null || multimediaRating == null || developmentRating == null || 
                gamingRatingText == null || businessRatingText == null || multimediaRatingText == null || 
                developmentRatingText == null || codingRatingText == null || btnApplyFilter == null) {
                throw new IllegalStateException("One or more views failed to initialize");
            }
        } catch (Exception e) {
            Log.e(TAG, "Error initializing views", e);
            Toast.makeText(this, "Error initializing views. Please restart the app.", 
                Toast.LENGTH_LONG).show();
            finish();
        }
    }

    private void setupSpinners() {
        // Set up price range spinner
        String[] priceRanges = new String[]{
            getString(R.string.none_option),
            "Under ₹30,000",
            "₹30,000 - ₹40,000",
            "₹40,000 - ₹50,000",
            "₹50,000 - ₹60,000",
            "₹60,000 - ₹70,000",
            "₹70,000 - ₹80,000",
            "₹80,000 - ₹90,000",
            "₹90,000 - ₹1,00,000",
            "₹1,00,000 - ₹1,25,000",
            "₹1,25,000 - ₹1,50,000",
            "₹1,50,000 - ₹2,00,000",
            "₹2,00,000 - ₹2,50,000",
            "₹2,50,000 - ₹3,00,000",
            "Above ₹3,00,000"
        };
        setupSpinner(priceSpinner, priceRanges);

        // Set up brand spinner
        String[] brands = {
            "All",
            "Lenovo",
            "HP",
            "Dell",
            "Asus",
            "Acer",
            "Apple",
            "MSI",
            "Razer",
            "Alienware"
        };
        setupSpinner(brandSpinner, brands);

        // Set up processor spinner
        String[] processors = {
            "All",
            "Intel Core i3",
            "Intel Core i5",
            "Intel Core i7",
            "Intel Core i9",
            "AMD Ryzen 3",
            "AMD Ryzen 5",
            "AMD Ryzen 7",
            "AMD Ryzen 9",
            "Apple M1",
            "Apple M2",
            "Apple M3",
            "Apple M3 Pro",
            "Apple M3 Max"
        };
        setupSpinner(processorSpinner, processors);

        // Set up RAM spinner
        String[] ramOptions = {
            "All",
            "4GB",
            "8GB",
            "16GB",
            "32GB",
            "64GB",
            "96GB",
            "128GB"
        };
        setupSpinner(ramSpinner, ramOptions);

        // Set up storage spinner
        String[] storageOptions = {
            "All",
            "1TB",
            "512GB",
            "256GB",
            "128GB",
            "256GB SSD",
            "512GB SSD",
            "1TB SSD"
        };
        setupSpinner(storageSpinner, storageOptions);
    }

    private void setupSpinner(Spinner spinner, String[] items) {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
            this,
            R.layout.spinner_item,
            items
        );
        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item);
        spinner.setAdapter(adapter);
        
        // Set default selection to "All" (index 0)
        spinner.setSelection(0);
        
        // Add selection listener for debugging
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedItem = parent.getItemAtPosition(position).toString();
                Log.d("LaptopActivity", "Spinner " + spinner.getId() + " selected: " + selectedItem);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                Log.d("LaptopActivity", "Spinner " + spinner.getId() + " nothing selected");
            }
        });
    }

    private void setupSeekBars() {
        setupSeekBarListener(gamingRating, gamingRatingText);
        setupSeekBarListener(businessRating, businessRatingText);
        setupSeekBarListener(multimediaRating, multimediaRatingText);
        setupSeekBarListener(developmentRating, developmentRatingText);
        setupSeekBarListener(codingRating, codingRatingText);
    }

    private void setupSeekBarListener(SeekBar seekBar, TextView textView) {
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                textView.setText(String.valueOf(progress));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    private void setupRadioButtons() {
        setupRadioButtonDeselection(radioGaming);
        setupRadioButtonDeselection(radioBusiness);
        setupRadioButtonDeselection(radioMultimedia);
        setupRadioButtonDeselection(radioDevelopment);
        setupRadioButtonDeselection(radioCoding);
    }

    private void setupRadioButtonDeselection(RadioButton radioButton) {
        radioButton.setOnClickListener(v -> {
            if (lastCheckedRadioButton == radioButton) {
                radioButton.setChecked(false);
                lastCheckedRadioButton = null;
                purposeRadioGroup.clearCheck();
            } else {
                lastCheckedRadioButton = radioButton;
                radioButton.setChecked(true);
            }
        });
    }

    private void setupFilterButton() {
        if (btnApplyFilter == null) {
            Log.e(TAG, "Filter button is null");
            return;
        }

        btnApplyFilter.setOnClickListener(v -> {
            try {
                if (priceSpinner == null || brandSpinner == null || processorSpinner == null || 
                    ramSpinner == null || storageSpinner == null) {
                    throw new IllegalStateException("One or more spinners are null");
                }

                String selectedPrice = priceSpinner.getSelectedItem() != null ? 
                    priceSpinner.getSelectedItem().toString() : "";
                String selectedBrand = brandSpinner.getSelectedItem() != null ? 
                    brandSpinner.getSelectedItem().toString() : "";
                String selectedProcessor = processorSpinner.getSelectedItem() != null ? 
                    processorSpinner.getSelectedItem().toString() : "";
                String selectedRam = ramSpinner.getSelectedItem() != null ? 
                    ramSpinner.getSelectedItem().toString() : "";
                String selectedStorage = storageSpinner.getSelectedItem() != null ? 
                    storageSpinner.getSelectedItem().toString() : "";

                Log.d(TAG, "Button clicked with filters: price=" + selectedPrice + 
                    ", brand=" + selectedBrand + ", processor=" + selectedProcessor + 
                    ", ram=" + selectedRam + ", storage=" + selectedStorage);

                // Get selected purpose and rating
                String purpose = "";
                int rating = 0;

                if (radioGaming != null && radioGaming.isChecked()) {
                    purpose = "Gaming";
                    rating = gamingRating != null ? gamingRating.getProgress() : 0;
                } else if (radioBusiness != null && radioBusiness.isChecked()) {
                    purpose = "Business";
                    rating = businessRating != null ? businessRating.getProgress() : 0;
                } else if (radioMultimedia != null && radioMultimedia.isChecked()) {
                    purpose = "Multimedia";
                    rating = multimediaRating != null ? multimediaRating.getProgress() : 0;
                } else if (radioDevelopment != null && radioDevelopment.isChecked()) {
                    purpose = "Development";
                    rating = developmentRating != null ? developmentRating.getProgress() : 0;
                } else if (radioCoding != null && radioCoding.isChecked()) {
                    purpose = "Coding";
                    rating = codingRating != null ? codingRating.getProgress() : 0;
                }

                Log.d(TAG, "Purpose: " + purpose + ", Rating: " + rating);

                // Check if a purpose is selected
                if (purpose.isEmpty()) {
                    Toast.makeText(this, "Please select a purpose for your laptop", 
                        Toast.LENGTH_LONG).show();
                    return;
                }

                showRecommendation(selectedPrice, selectedBrand, selectedProcessor, 
                    selectedRam, selectedStorage, purpose, rating);
            } catch (Exception e) {
                Log.e(TAG, "Error in filter button click", e);
                Toast.makeText(this, "An error occurred. Please try again.", 
                    Toast.LENGTH_LONG).show();
            }
        });
    }

    private void showRecommendation(String price, String brand, String processor, String ram, String storage, String purpose, int rating) {
        new android.os.AsyncTask<Void, Void, java.util.List<Device>>() {
            @Override
            protected java.util.List<Device> doInBackground(Void... voids) {
                List<Device> allLaptops = db.deviceDao().getDevicesByType("laptop");
                if (allLaptops == null || allLaptops.isEmpty()) {
                    return new ArrayList<>();
                }
                List<DeviceScore> scoredDevices = new ArrayList<>();
                for (Device device : allLaptops) {
                    int score = 0;
                    StringBuilder explanation = new StringBuilder();
                    // Weighted scoring for each criterion
                    // Price (weighted)
                    if (!price.equals("All")) {
                        double devicePrice = device.getPrice();
                        if (price.contains("Under")) {
                            if (devicePrice < 30000) { score += 10; explanation.append("Price matches (Under 30k). "); }
                            else if (devicePrice < 40000) { score += 5; explanation.append("Price close to Under 30k. "); }
                        } else if (price.contains("₹30,000 - ₹40,000")) {
                            if (devicePrice >= 30000 && devicePrice <= 40000) { score += 10; explanation.append("Price matches (30k-40k). "); }
                            else if (devicePrice >= 25000 && devicePrice < 30000) { score += 5; explanation.append("Price close to 30k-40k. "); }
                        } else if (price.contains("₹40,000 - ₹50,000")) {
                            if (devicePrice >= 40000 && devicePrice <= 50000) { score += 10; explanation.append("Price matches (40k-50k). "); }
                            else if (devicePrice >= 30000 && devicePrice < 40000) { score += 5; explanation.append("Price close to 40k-50k. "); }
                        } else if (price.contains("₹50,000 - ₹60,000")) {
                            if (devicePrice >= 50000 && devicePrice <= 60000) { score += 10; explanation.append("Price matches (50k-60k). "); }
                            else if (devicePrice >= 40000 && devicePrice < 50000) { score += 5; explanation.append("Price close to 50k-60k. "); }
                        } else if (price.contains("₹60,000 - ₹70,000")) {
                            if (devicePrice >= 60000 && devicePrice <= 70000) { score += 10; explanation.append("Price matches (60k-70k). "); }
                            else if (devicePrice >= 50000 && devicePrice < 60000) { score += 5; explanation.append("Price close to 60k-70k. "); }
                        } else if (price.contains("₹70,000 - ₹80,000")) {
                            if (devicePrice >= 70000 && devicePrice <= 80000) { score += 10; explanation.append("Price matches (70k-80k). "); }
                            else if (devicePrice >= 60000 && devicePrice < 70000) { score += 5; explanation.append("Price close to 70k-80k. "); }
                        } else if (price.contains("₹80,000 - ₹90,000")) {
                            if (devicePrice >= 80000 && devicePrice <= 90000) { score += 10; explanation.append("Price matches (80k-90k). "); }
                            else if (devicePrice >= 70000 && devicePrice < 80000) { score += 5; explanation.append("Price close to 80k-90k. "); }
                        } else if (price.contains("₹90,000 - ₹1,00,000")) {
                            if (devicePrice >= 90000 && devicePrice <= 100000) { score += 10; explanation.append("Price matches (90k-100k). "); }
                            else if (devicePrice >= 80000 && devicePrice < 90000) { score += 5; explanation.append("Price close to 90k-100k. "); }
                        } else if (price.contains("₹1,00,000 - ₹1,25,000")) {
                            if (devicePrice >= 100000 && devicePrice <= 125000) { score += 10; explanation.append("Price matches (100k-125k). "); }
                            else if (devicePrice >= 90000 && devicePrice < 100000) { score += 5; explanation.append("Price close to 100k-125k. "); }
                        } else if (price.contains("₹1,25,000 - ₹1,50,000")) {
                            if (devicePrice >= 125000 && devicePrice <= 150000) { score += 10; explanation.append("Price matches (125k-150k). "); }
                            else if (devicePrice >= 110000 && devicePrice < 125000) { score += 5; explanation.append("Price close to 125k-150k. "); }
                        } else if (price.contains("₹1,50,000 - ₹2,00,000")) {
                            if (devicePrice >= 150000 && devicePrice <= 200000) { score += 10; explanation.append("Price matches (150k-200k). "); }
                            else if (devicePrice >= 130000 && devicePrice < 150000) { score += 5; explanation.append("Price close to 150k-200k. "); }
                        } else if (price.contains("₹2,00,000 - ₹2,50,000")) {
                            if (devicePrice >= 200000 && devicePrice <= 250000) { score += 10; explanation.append("Price matches (200k-250k). "); }
                            else if (devicePrice >= 180000 && devicePrice < 200000) { score += 5; explanation.append("Price close to 200k-250k. "); }
                        } else if (price.contains("₹2,50,000 - ₹3,00,000")) {
                            if (devicePrice >= 250000 && devicePrice <= 300000) { score += 10; explanation.append("Price matches (250k-300k). "); }
                            else if (devicePrice >= 230000 && devicePrice < 250000) { score += 5; explanation.append("Price close to 250k-300k. "); }
                        } else if (price.contains("Above")) {
                            if (devicePrice > 300000) { score += 10; explanation.append("Price matches (Above 300k). "); }
                        }
                    }
                    // Brand (weighted)
                    if (!brand.equals("All")) {
                        if (device.getBrand().equalsIgnoreCase(brand)) { score += 8; explanation.append("Brand matches. "); }
                        else if (device.getName().toLowerCase().contains(brand.toLowerCase())) { score += 4; explanation.append("Brand partially matches. "); }
                    }
                    // Processor (weighted)
                    if (!processor.equals("All")) {
                        if (device.getProcessor().equalsIgnoreCase(processor)) { score += 8; explanation.append("Processor matches. "); }
                        else if (device.getDescription().toLowerCase().contains(processor.toLowerCase())) { score += 4; explanation.append("Processor partially matches. "); }
                    }
                    // RAM (weighted, partial match)
                    if (!ram.equals("All")) {
                        String devRam = device.getRam();
                        if (devRam.equals(ram)) { score += 7; explanation.append("RAM matches. "); }
                        else if (!devRam.equals("Unknown") && devRam.contains("GB") && ram.contains("GB")) {
                            int devRamVal = 0;
                            int userRamVal = 0;
                            try {
                                devRamVal = Integer.parseInt(devRam.replace("GB", "").trim());
                                userRamVal = Integer.parseInt(ram.replace("GB", "").trim());
                            } catch (NumberFormatException e) {
                                devRamVal = 0;
                                userRamVal = 0;
                            }
                            if (devRamVal > userRamVal) { score += 4; explanation.append("Device RAM higher than selected. "); }
                            else if (devRamVal >= userRamVal - 4) { score += 2; explanation.append("Device RAM close to selected. "); }
                            else { score -= 3; explanation.append("Device RAM lower than selected. "); }
                        }
                    }
                    // Storage (weighted, partial match)
                    String desc = device.getDescription().toLowerCase();
                    if (desc.contains("1tb")) { score += 4; explanation.append("Has 1TB storage. "); }
                    else if (desc.contains("512gb")) { score += 2; explanation.append("Has 512GB storage. "); }
                    // Purpose-driven scoring (heavier weights)
                    int purposeScore = 0;
                    if (purpose.equalsIgnoreCase("gaming")) {
                        if (desc.contains("gaming") || desc.contains("rtx") || desc.contains("gpu") || desc.contains("graphics")) { purposeScore += 12; explanation.append("Gaming features. "); }
                        if (desc.contains("processor") || desc.contains("cpu")) { purposeScore += 6; explanation.append("Good processor. "); }
                        if (desc.contains("ram") || desc.contains("memory")) { purposeScore += 4; explanation.append("Good RAM. "); }
                        if (desc.contains("cooling")) { purposeScore += 2; explanation.append("Cooling system. "); }
                        if (desc.contains("integrated graphics")) { purposeScore -= 5; explanation.append("Weak GPU. "); }
                    } else if (purpose.equalsIgnoreCase("business")) {
                        if (desc.contains("i7") || desc.contains("ryzen 7") || desc.contains("m2")) { purposeScore += 7; explanation.append("Good CPU for business. "); }
                        if (desc.contains("keyboard") || desc.contains("typing")) { purposeScore += 5; explanation.append("Good keyboard. "); }
                        if (desc.contains("16gb ram")) { purposeScore += 3; explanation.append("Plenty of RAM. "); }
                        if (desc.contains("ssd")) { purposeScore += 2; explanation.append("Has SSD. "); }
                    } else if (purpose.equalsIgnoreCase("multimedia")) {
                        if (desc.contains("display") || desc.contains("color") || desc.contains("screen")) { purposeScore += 12; explanation.append("Color-accurate display. "); }
                        if (desc.contains("storage") || desc.contains("ssd")) { purposeScore += 6; explanation.append("Fast storage. "); }
                        if (desc.contains("processor") || desc.contains("cpu")) { purposeScore += 4; explanation.append("Good processor. "); }
                    } else if (purpose.equalsIgnoreCase("development")) {
                        if (desc.contains("i7") || desc.contains("ryzen 7") || desc.contains("m2")) { purposeScore += 7; explanation.append("Good CPU for development. "); }
                        if (desc.contains("keyboard") || desc.contains("typing")) { purposeScore += 5; explanation.append("Good keyboard. "); }
                        if (desc.contains("16gb ram")) { purposeScore += 3; explanation.append("Plenty of RAM. "); }
                        if (desc.contains("ssd")) { purposeScore += 2; explanation.append("Has SSD. "); }
                    }
                    score += purposeScore;
                    if (score > 0) {
                        DeviceScore ds = new DeviceScore(device, score);
                        ds.explanation = explanation.toString();
                        scoredDevices.add(ds);
                    }
                }
                Collections.sort(scoredDevices, (a, b) -> Integer.compare(b.score, a.score));
                List<Device> topDevices = new ArrayList<>();
                List<String> usedNames = new ArrayList<>();
                for (DeviceScore ds : scoredDevices) {
                    if (!usedNames.contains(ds.device.getName())) {
                        topDevices.add(ds.device);
                        usedNames.add(ds.device.getName());
                        if (topDevices.size() >= 3) break;
                    }
                }
                return topDevices;
            }

            @Override
            protected void onPostExecute(java.util.List<Device> results) {
                // Inflate custom dialog layout
                View dialogView = getLayoutInflater().inflate(R.layout.recommendation_dialog, null);
                // Get references to views
                TextView titleView = dialogView.findViewById(R.id.dialogTitle);
                TextView modelView = dialogView.findViewById(R.id.recommendedModel);
                TextView adviceView = dialogView.findViewById(R.id.ratingBasedAdvice);
                TextView preferencesView = dialogView.findViewById(R.id.preferencesText);
                TextView featuresView = dialogView.findViewById(R.id.featuresText);
                Button closeButton = dialogView.findViewById(R.id.btnClose);
                Button searchButton = dialogView.findViewById(R.id.btnSearch);
                // Set dialog title
                titleView.setText("Recommended Laptops");
                // Show only the top 3 matching devices and only laptops
                if (results != null && !results.isEmpty()) {
                    int count = 0;
                    StringBuilder names = new StringBuilder();
                    StringBuilder descriptions = new StringBuilder();
                    for (Device device : results) {
                        if (!"laptop".equalsIgnoreCase(device.getType())) continue;
                        names.append(device.getName()).append("\n");
                        descriptions.append(device.getDescription()).append("\n\n");
                        count++;
                        if (count >= 3) break;
                    }
                    if (count > 0) {
                        modelView.setText(names.toString().trim());
                        featuresView.setText(descriptions.toString().trim());
                    } else {
                        modelView.setText("No matching device found.");
                        featuresView.setText("");
                    }
                } else {
                    modelView.setText("No matching device found.");
                    featuresView.setText("");
                }

                // Build preferences text
                StringBuilder preferences = new StringBuilder();
                preferences.append("Purpose: ").append(purpose).append("\n");
                preferences.append("Price Range: ").append(price).append("\n");
                preferences.append("Brand: ").append(brand).append("\n");
                preferences.append("Processor: ").append(processor).append("\n");
                preferences.append("RAM: ").append(ram).append("\n");
                preferences.append("Storage: ").append(storage).append("\n");
                preferences.append("Priority Rating: ").append(rating).append("/10");

                // Determine price tier
                boolean isHighEnd = price.contains("High") || price.contains("Premium") || 
                                   price.contains("₹2,00,000") || price.contains("₹2,50,000") || 
                                   price.contains("Above ₹3,00,000");
                boolean isMidRange = price.contains("Mid") || 
                                   price.contains("₹1,00,000") || price.contains("₹1,25,000") || 
                                   price.contains("₹1,50,000");
                boolean isBudget = price.contains("Budget") || price.contains("Entry") || 
                                 price.contains("Under ₹30,000") || price.contains("₹30,000 - ₹40,000") || 
                                 price.contains("₹40,000 - ₹50,000") || price.contains("₹50,000 - ₹60,000") || 
                                 price.contains("₹60,000 - ₹70,000") || price.contains("₹70,000 - ₹80,000") || 
                                 price.contains("₹80,000 - ₹90,000") || price.contains("₹90,000 - ₹1,00,000");
                
                // If "All" is selected, default to mid-range
                if (price.equals("All")) {
                    isMidRange = true;
                    isHighEnd = false;
                    isBudget = false;
                }

                // Determine processor tier
                boolean isHighEndProcessor = processor.contains("Intel Core i9") || processor.contains("AMD Ryzen 9") || 
                                           processor.contains("Apple M3 Max") || processor.contains("Apple M3 Pro");
                boolean isMidRangeProcessor = processor.contains("Intel Core i7") || processor.contains("AMD Ryzen 7") || 
                                            processor.contains("Apple M3") || processor.contains("Apple M2 Pro");
                boolean isBudgetProcessor = processor.contains("Intel Core i5") || processor.contains("AMD Ryzen 5") || 
                                          processor.contains("Apple M2") || processor.contains("Apple M1");
                
                // If "All" is selected, default to mid-range
                if (processor.equals("All")) {
                    isMidRangeProcessor = true;
                    isHighEndProcessor = false;
                    isBudgetProcessor = false;
                }

                // Determine RAM tier
                boolean isHighEndRAM = ram.contains("32GB") || ram.contains("64GB") || ram.contains("96GB") || ram.contains("128GB");
                boolean isMidRangeRAM = ram.contains("16GB");
                boolean isBudgetRAM = ram.contains("8GB") || ram.contains("4GB");
                
                // If "All" is selected, default to mid-range
                if (ram.equals("All")) {
                    isMidRangeRAM = true;
                    isHighEndRAM = false;
                    isBudgetRAM = false;
                }

                // Determine storage tier
                boolean isHighEndStorage = storage.contains("1TB") || storage.contains("512GB SSD");
                boolean isMidRangeStorage = storage.contains("256GB") || storage.contains("256GB SSD");
                boolean isBudgetStorage = storage.contains("128GB") || storage.contains("128GB SSD");
                
                // If "All" is selected, default to mid-range
                if (storage.equals("All")) {
                    isMidRangeStorage = true;
                    isHighEndStorage = false;
                    isBudgetStorage = false;
                }

                // Calculate overall device tier based on all specifications
                int deviceTier = 0;
                
                // Count how many high-end specifications the user selected
                int highEndSpecs = 0;
                if (isHighEnd) highEndSpecs++;
                if (isHighEndProcessor) highEndSpecs++;
                if (isHighEndRAM) highEndSpecs++;
                if (isHighEndStorage) highEndSpecs++;
                
                // Count how many mid-range specifications the user selected
                int midRangeSpecs = 0;
                if (isMidRange) midRangeSpecs++;
                if (isMidRangeProcessor) midRangeSpecs++;
                if (isMidRangeRAM) midRangeSpecs++;
                if (isMidRangeStorage) midRangeSpecs++;
                
                // Determine device tier based on the majority of specifications
                if (highEndSpecs >= 3) {
                    deviceTier = 3; // High-end device
                } else if (highEndSpecs + midRangeSpecs >= 3) {
                    deviceTier = 2; // Mid-range device
                } else {
                    deviceTier = 1; // Budget device
                }
                
                // Log the calculated device tier for debugging
                Log.d("LaptopActivity", "Calculated device tier: " + deviceTier);
                Log.d("LaptopActivity", "High-end specs: " + highEndSpecs);
                Log.d("LaptopActivity", "Mid-range specs: " + midRangeSpecs);

                // Add rating-based advice
                String ratingBasedAdvice = "";
                if (deviceTier == 3) {
                    ratingBasedAdvice = "Based on your specifications, we recommend high-end laptops that match your requirements.";
                } else if (deviceTier == 2) {
                    ratingBasedAdvice = "Based on your specifications, we recommend mid-range laptops that balance performance and value.";
                } else {
                    ratingBasedAdvice = "Based on your specifications, we recommend budget-friendly laptops that meet your basic needs.";
                }

                // Add purpose-specific features
                StringBuilder features = new StringBuilder();
                if (purpose.equals("Gaming")) {
                    features.append("• Gaming optimizations\n");
                    features.append("• High refresh rate display\n");
                    features.append("• Advanced cooling system");
                } else if (purpose.equals("Business")) {
                    features.append("• Good keyboard\n");
                    features.append("• High resolution display\n");
                    features.append("• Efficient cooling");
                } else if (purpose.equals("Multimedia")) {
                    features.append("• Color-accurate display\n");
                    features.append("• Fast storage\n");
                    features.append("• Good thermal management");
                } else if (purpose.equals("Development")) {
                    features.append("• Good keyboard\n");
                    features.append("• High resolution display\n");
                    features.append("• Efficient cooling");
                }

                // Set the content
                adviceView.setText(ratingBasedAdvice);
                preferencesView.setText(preferences.toString());
                featuresView.setText(features.toString());

                // Create and show the dialog
                AlertDialog.Builder builder = new AlertDialog.Builder(LaptopActivity.this);
                builder.setView(dialogView);
                final AlertDialog dialog = builder.create();
                
                // Set dialog window properties for better scrolling
                dialog.setOnShowListener(dialogInterface -> {
                    if (dialog.getWindow() != null) {
                        dialog.getWindow().setLayout(
                            getResources().getDimensionPixelSize(R.dimen.dialog_width),
                            getResources().getDimensionPixelSize(R.dimen.dialog_height)
                        );
                    }
                });

                // Set button click listeners
                closeButton.setOnClickListener(v -> dialog.dismiss());

                // Store purpose in final variable for lambda
                final String finalPurpose = purpose;
                searchButton.setOnClickListener(v -> {
                    String searchQuery = modelView.getText().toString() + " " + finalPurpose.toLowerCase() + " review";
                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/search?q=" + Uri.encode(searchQuery)));
                    try {
                        startActivity(intent);
                    } catch (ActivityNotFoundException e) {
                        Toast.makeText(LaptopActivity.this, "No web browser found", Toast.LENGTH_SHORT).show();
                    }
                });

                // Before dialog.show(); in showRecommendation's onPostExecute:
                if (currentDialog != null && currentDialog.isShowing()) {
                    currentDialog.dismiss();
                }
                currentDialog = dialog;
                dialog.show();
            }
        }.execute();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (currentDialog != null && currentDialog.isShowing()) {
            currentDialog.dismiss();
            currentDialog = null;
        }
    }
} 