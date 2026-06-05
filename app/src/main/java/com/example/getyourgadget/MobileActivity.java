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
import com.google.android.material.snackbar.Snackbar;
import android.util.Log;
import android.widget.AdapterView;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class MobileActivity extends AppCompatActivity {
    private static final String TAG = "MobileActivity";
    private Spinner priceSpinner, brandSpinner, processorSpinner, ramSpinner, storageSpinner;
    private RadioGroup purposeRadioGroup;
    private RadioButton radioGaming, radioPhotography, radioMultimedia, radioBusiness;
    private SeekBar gamingRating, photographyRating, multimediaRating, businessRating;
    private TextView gamingRatingText, photographyRatingText, multimediaRatingText, businessRatingText;
    private Button btnApplyFilter;
    private RadioButton lastCheckedRadioButton = null;
    private AppDatabase db;
    private AlertDialog currentDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_mobile);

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
            radioPhotography = findViewById(R.id.radioPhotography);
            radioMultimedia = findViewById(R.id.radioMultimedia);
            radioBusiness = findViewById(R.id.radioBusiness);
            gamingRating = findViewById(R.id.gamingRating);
            photographyRating = findViewById(R.id.photographyRating);
            multimediaRating = findViewById(R.id.multimediaRating);
            businessRating = findViewById(R.id.businessRating);
            gamingRatingText = findViewById(R.id.gamingRatingText);
            photographyRatingText = findViewById(R.id.photographyRatingText);
            multimediaRatingText = findViewById(R.id.multimediaRatingText);
            businessRatingText = findViewById(R.id.businessRatingText);
            btnApplyFilter = findViewById(R.id.btnApplyFilter);

            // Verify all views are initialized
            if (priceSpinner == null || brandSpinner == null || processorSpinner == null || 
                ramSpinner == null || storageSpinner == null || purposeRadioGroup == null || 
                radioGaming == null || radioPhotography == null || radioMultimedia == null || 
                radioBusiness == null || gamingRating == null || photographyRating == null || 
                multimediaRating == null || businessRating == null || gamingRatingText == null || 
                photographyRatingText == null || multimediaRatingText == null || 
                businessRatingText == null || btnApplyFilter == null) {
                throw new IllegalStateException("One or more views failed to initialize");
            }
        } catch (Exception e) {
            Log.e(TAG, "Error initializing views", e);
            Toast.makeText(this, "Error initializing views. Please restart the app.", Toast.LENGTH_LONG).show();
            finish();
        }
    }

    private void setupSpinners() {
        // Set up price range spinner
        String[] priceRanges = new String[]{
            getString(R.string.none_option),
            "Under ₹10,000",
            "₹10,000 - ₹15,000",
            "₹15,000 - ₹20,000",
            "₹20,000 - ₹25,000",
            "₹25,000 - ₹30,000",
            "₹30,000 - ₹40,000",
            "₹40,000 - ₹50,000",
            "₹50,000 - ₹60,000",
            "₹60,000 - ₹70,000",
            "₹70,000 - ₹80,000",
            "₹80,000 - ₹1,00,000",
            "₹1,00,000 - ₹1,50,000",
            "Above ₹1,50,000"
        };
        setupSpinner(priceSpinner, priceRanges);

        // Set up brand spinner
        String[] brands = {
            "All",
            "Apple",
            "Samsung",
            "Google",
            "OnePlus",
            "Xiaomi",
            "Realme",
            "Vivo",
            "OPPO",
            "Nothing",
            "iQOO"
        };
        setupSpinner(brandSpinner, brands);

        // Set up processor spinner
        String[] processors = {
            "All",
            "Apple A17 Pro",
            "Apple A16 Bionic",
            "Apple A15 Bionic",
            "Snapdragon 8 Gen 3",
            "Snapdragon 8 Gen 2",
            "Snapdragon 8+ Gen 1",
            "Snapdragon 8 Gen 1",
            "Dimensity 9300",
            "Dimensity 9200+",
            "Dimensity 9200",
            "Tensor G3",
            "Tensor G2",
            "Exynos 2400"
        };
        setupSpinner(processorSpinner, processors);

        // Set up RAM spinner
        String[] ramOptions = {
            "All",
            "4GB",
            "6GB",
            "8GB",
            "12GB",
            "16GB"
        };
        setupSpinner(ramSpinner, ramOptions);

        // Set up storage spinner
        String[] storageOptions = {
            "All",
            "64GB",
            "128GB",
            "256GB",
            "512GB",
            "1TB"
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
                Log.d("MobileActivity", "Spinner " + spinner.getId() + " selected: " + selectedItem);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                Log.d("MobileActivity", "Spinner " + spinner.getId() + " nothing selected");
            }
        });
    }

    private void setupSeekBars() {
        setupSeekBarListener(gamingRating, gamingRatingText);
        setupSeekBarListener(photographyRating, photographyRatingText);
        setupSeekBarListener(multimediaRating, multimediaRatingText);
        setupSeekBarListener(businessRating, businessRatingText);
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
        setupRadioButtonDeselection(radioPhotography);
        setupRadioButtonDeselection(radioMultimedia);
        setupRadioButtonDeselection(radioBusiness);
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
                } else if (radioPhotography != null && radioPhotography.isChecked()) {
                    purpose = "Photography";
                    rating = photographyRating != null ? photographyRating.getProgress() : 0;
                } else if (radioMultimedia != null && radioMultimedia.isChecked()) {
                    purpose = "Multimedia";
                    rating = multimediaRating != null ? multimediaRating.getProgress() : 0;
                } else if (radioBusiness != null && radioBusiness.isChecked()) {
                    purpose = "Business";
                    rating = businessRating != null ? businessRating.getProgress() : 0;
                }

                Log.d(TAG, "Purpose: " + purpose + ", Rating: " + rating);

                // Check if a purpose is selected
                if (purpose.isEmpty()) {
                    Toast.makeText(this, "Please select a purpose for your mobile phone", 
                        Toast.LENGTH_LONG).show();
                    return;
                }

                // Extra null check for ratings
                if ((purpose.equals("Multimedia") && multimediaRating == null) ||
                    (purpose.equals("Business") && businessRating == null) ||
                    (purpose.equals("Gaming") && gamingRating == null) ||
                    (purpose.equals("Photography") && photographyRating == null)) {
                    Toast.makeText(this, "Error: Rating bar not found for selected purpose.", Toast.LENGTH_LONG).show();
                    Log.e(TAG, "Rating bar is null for purpose: " + purpose);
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
        Log.d("DEBUG", "showRecommendation called with: price=" + price + ", brand=" + brand + ", processor=" + processor + ", ram=" + ram + ", storage=" + storage + ", purpose=" + purpose + ", rating=" + rating);
        new android.os.AsyncTask<Void, Void, java.util.List<Device>>() {
            @Override
            protected java.util.List<Device> doInBackground(Void... voids) {
                List<Device> allPhones = null;
                try {
                    allPhones = db.deviceDao().getDevicesByType("phone");
                } catch (Exception e) {
                    Log.e(TAG, "Error fetching devices from DB", e);
                }
                if (allPhones == null || allPhones.isEmpty()) {
                    return new ArrayList<>();
                }
                List<DeviceScore> scoredDevices = new ArrayList<>();
                for (Device device : allPhones) {
                    int score = 0;
                    StringBuilder explanation = new StringBuilder();
                    // Weighted scoring for each criterion
                    // Price (weighted)
                    if (!price.equals("All")) {
                        double devicePrice = device.getPrice();
                        if (price.contains("Under")) {
                            if (devicePrice < 10000) { score += 10; explanation.append("Price matches (Under 10k). "); }
                            else if (devicePrice < 15000) { score += 5; explanation.append("Price close to Under 10k. "); }
                        } else if (price.contains("₹10,000 - ₹15,000")) {
                            if (devicePrice >= 10000 && devicePrice <= 15000) { score += 10; explanation.append("Price matches (10k-15k). "); }
                            else if (devicePrice >= 8000 && devicePrice < 10000) { score += 5; explanation.append("Price close to 10k-15k. "); }
                        } else if (price.contains("₹15,000 - ₹20,000")) {
                            if (devicePrice >= 15000 && devicePrice <= 20000) { score += 10; explanation.append("Price matches (15k-20k). "); }
                            else if (devicePrice >= 13000 && devicePrice < 15000) { score += 5; explanation.append("Price close to 15k-20k. "); }
                        } else if (price.contains("₹20,000 - ₹25,000")) {
                            if (devicePrice >= 20000 && devicePrice <= 25000) { score += 10; explanation.append("Price matches (20k-25k). "); }
                            else if (devicePrice >= 18000 && devicePrice < 20000) { score += 5; explanation.append("Price close to 20k-25k. "); }
                        } else if (price.contains("₹25,000 - ₹30,000")) {
                            if (devicePrice >= 25000 && devicePrice <= 30000) { score += 10; explanation.append("Price matches (25k-30k). "); }
                            else if (devicePrice >= 23000 && devicePrice < 25000) { score += 5; explanation.append("Price close to 25k-30k. "); }
                        } else if (price.contains("₹30,000 - ₹40,000")) {
                            if (devicePrice >= 30000 && devicePrice <= 40000) { score += 10; explanation.append("Price matches (30k-40k). "); }
                            else if (devicePrice >= 28000 && devicePrice < 30000) { score += 5; explanation.append("Price close to 30k-40k. "); }
                        } else if (price.contains("₹40,000 - ₹50,000")) {
                            if (devicePrice >= 40000 && devicePrice <= 50000) { score += 10; explanation.append("Price matches (40k-50k). "); }
                            else if (devicePrice >= 38000 && devicePrice < 40000) { score += 5; explanation.append("Price close to 40k-50k. "); }
                        } else if (price.contains("₹50,000 - ₹60,000")) {
                            if (devicePrice >= 50000 && devicePrice <= 60000) { score += 10; explanation.append("Price matches (50k-60k). "); }
                            else if (devicePrice >= 48000 && devicePrice < 50000) { score += 5; explanation.append("Price close to 50k-60k. "); }
                        } else if (price.contains("₹60,000 - ₹70,000")) {
                            if (devicePrice >= 60000 && devicePrice <= 70000) { score += 10; explanation.append("Price matches (60k-70k). "); }
                            else if (devicePrice >= 58000 && devicePrice < 60000) { score += 5; explanation.append("Price close to 60k-70k. "); }
                        } else if (price.contains("₹70,000 - ₹80,000")) {
                            if (devicePrice >= 70000 && devicePrice <= 80000) { score += 10; explanation.append("Price matches (70k-80k). "); }
                            else if (devicePrice >= 68000 && devicePrice < 70000) { score += 5; explanation.append("Price close to 70k-80k. "); }
                        } else if (price.contains("₹80,000 - ₹1,00,000")) {
                            if (devicePrice >= 80000 && devicePrice <= 100000) { score += 10; explanation.append("Price matches (80k-100k). "); }
                            else if (devicePrice >= 78000 && devicePrice < 80000) { score += 5; explanation.append("Price close to 80k-100k. "); }
                        } else if (price.contains("₹1,00,000 - ₹1,50,000")) {
                            if (devicePrice >= 100000 && devicePrice <= 150000) { score += 10; explanation.append("Price matches (100k-150k). "); }
                            else if (devicePrice >= 98000 && devicePrice < 100000) { score += 5; explanation.append("Price close to 100k-150k. "); }
                        } else if (price.contains("Above")) {
                            if (devicePrice > 150000) { score += 10; explanation.append("Price matches (Above 150k). "); }
                            else if (devicePrice >= 148000 && devicePrice < 150000) { score += 5; explanation.append("Price close to Above 150k. "); }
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
                                // Skip scoring if parsing fails
                                devRamVal = 0;
                                userRamVal = 0;
                            }
                            if (devRamVal > userRamVal) { score += 4; explanation.append("Device RAM higher than selected. "); }
                            else if (devRamVal >= userRamVal - 2) { score += 2; explanation.append("Device RAM close to selected. "); }
                            else { score -= 3; explanation.append("Device RAM lower than selected. "); }
                        }
                    }
                    // Storage (weighted, partial match)
                    if (!storage.equals("All")) {
                        String devStorage = device.getStorage();
                        if (devStorage.equals(storage)) { score += 7; explanation.append("Storage matches. "); }
                        else if (!devStorage.equals("Unknown") && devStorage.contains("GB") && storage.contains("GB")) {
                            int devStorageVal = 0;
                            int userStorageVal = 0;
                            try {
                                devStorageVal = Integer.parseInt(devStorage.replace("GB", "").replace("TB", "000").trim());
                                userStorageVal = Integer.parseInt(storage.replace("GB", "").replace("TB", "000").trim());
                            } catch (NumberFormatException e) {
                                // Skip scoring if parsing fails
                                devStorageVal = 0;
                                userStorageVal = 0;
                            }
                            if (devStorageVal > userStorageVal) { score += 4; explanation.append("Device storage higher than selected. "); }
                            else if (devStorageVal >= userStorageVal - 64) { score += 2; explanation.append("Device storage close to selected. "); }
                            else { score -= 3; explanation.append("Device storage lower than selected. "); }
                        }
                    }
                    // Purpose-driven scoring (heavier weights)
                    int purposeScore = 0;
                    String desc = device.getDescription().toLowerCase();
                    if (purpose.equalsIgnoreCase("gaming")) {
                        if (desc.contains("gaming") || desc.contains("high refresh") || desc.contains("gpu") || desc.contains("graphics")) { purposeScore += 12; explanation.append("Gaming features. "); }
                        if (desc.contains("processor") || desc.contains("cpu")) { purposeScore += 6; explanation.append("Good processor. "); }
                        if (desc.contains("ram") || desc.contains("memory")) { purposeScore += 4; explanation.append("Good RAM. "); }
                        if (desc.contains("cooling")) { purposeScore += 2; explanation.append("Cooling system. "); }
                        if (desc.contains("integrated graphics")) { purposeScore -= 5; explanation.append("Weak GPU. "); }
                    } else if (purpose.equalsIgnoreCase("photography")) {
                        if (desc.contains("camera") || desc.contains("photo") || desc.contains("lens") || desc.contains("megapixel")) { purposeScore += 12; explanation.append("Camera features. "); }
                        if (desc.contains("storage") || desc.contains("memory")) { purposeScore += 6; explanation.append("Good storage. "); }
                        if (desc.contains("display") || desc.contains("screen")) { purposeScore += 4; explanation.append("Good display. "); }
                    } else if (purpose.equalsIgnoreCase("multimedia")) {
                        if (desc.contains("display") || desc.contains("screen") || desc.contains("audio") || desc.contains("speaker")) { purposeScore += 12; explanation.append("Multimedia features. "); }
                        if (desc.contains("storage") || desc.contains("memory")) { purposeScore += 6; explanation.append("Good storage. "); }
                        if (desc.contains("battery") || desc.contains("life")) { purposeScore += 4; explanation.append("Good battery. "); }
                    } else if (purpose.equalsIgnoreCase("business")) {
                        if (desc.contains("security") || desc.contains("business") || desc.contains("productivity")) { purposeScore += 12; explanation.append("Business features. "); }
                        if (desc.contains("processor") || desc.contains("cpu")) { purposeScore += 6; explanation.append("Good processor. "); }
                        if (desc.contains("battery") || desc.contains("life")) { purposeScore += 4; explanation.append("Good battery. "); }
                    }
                    score += purposeScore;
                    // Only add devices with a score > 0
                    if (score > 0) {
                        DeviceScore ds = new DeviceScore(device, score);
                        ds.explanation = explanation.toString();
                        scoredDevices.add(ds);
                    }
                }
                // Sort by score (highest first)
                Collections.sort(scoredDevices, (a, b) -> Integer.compare(b.score, a.score));
                // Filter out duplicate models (by name)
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
                Log.d("DEBUG", "onPostExecute results count: " + (results == null ? 0 : results.size()));
                if (results == null) results = new ArrayList<>();
                // Always show dialog, even if no results
                View dialogView = getLayoutInflater().inflate(R.layout.recommendation_dialog, null);
                TextView titleView = dialogView.findViewById(R.id.dialogTitle);
                TextView modelView = dialogView.findViewById(R.id.recommendedModel);
                TextView adviceView = dialogView.findViewById(R.id.ratingBasedAdvice);
                TextView preferencesView = dialogView.findViewById(R.id.preferencesText);
                TextView featuresView = dialogView.findViewById(R.id.featuresText);
                Button closeButton = dialogView.findViewById(R.id.btnClose);
                Button searchButton = dialogView.findViewById(R.id.btnSearch);
                titleView.setText("Recommended Phones");
                if (!results.isEmpty()) {
                    int count = 0;
                    StringBuilder names = new StringBuilder();
                    StringBuilder descriptions = new StringBuilder();
                    for (Device device : results) {
                        if (!"phone".equalsIgnoreCase(device.getType())) continue;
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
                                   price.contains("₹1,00,000") || price.contains("Above");
                boolean isMidRange = price.contains("Mid") || 
                                   price.contains("₹50,000") || price.contains("₹60,000") || 
                                   price.contains("₹70,000") || price.contains("₹80,000");
                boolean isBudget = price.contains("Budget") || price.contains("Entry") || 
                                 price.contains("₹10,000") || price.contains("₹15,000") || 
                                 price.contains("₹20,000") || price.contains("₹25,000") || 
                                 price.contains("₹30,000") || price.contains("₹40,000");
                
                // If "All" is selected, default to mid-range
                if (price.equals("All")) {
                    isMidRange = true;
                    isHighEnd = false;
                    isBudget = false;
                }

                // Determine processor tier
                boolean isHighEndProcessor = processor.contains("Snapdragon 8 Gen 3") || processor.contains("Snapdragon 8 Gen 2") || 
                                           processor.contains("Dimensity 9300") || processor.contains("Dimensity 9200+") || 
                                           processor.contains("Apple A17 Pro") || processor.contains("Apple A16 Bionic");
                boolean isMidRangeProcessor = processor.contains("Snapdragon 8+ Gen 1") || processor.contains("Snapdragon 8 Gen 1") || 
                                            processor.contains("Dimensity 9200") || processor.contains("Tensor G3") || 
                                            processor.contains("Apple A15 Bionic");
                boolean isBudgetProcessor = processor.contains("Snapdragon 7") || processor.contains("Dimensity 8") || 
                                          processor.contains("Tensor G2") || processor.contains("Exynos 2400");
                
                // If "All" is selected, default to mid-range
                if (processor.equals("All")) {
                    isMidRangeProcessor = true;
                    isHighEndProcessor = false;
                    isBudgetProcessor = false;
                }

                // Determine RAM tier
                boolean isHighEndRAM = ram.contains("12GB") || ram.contains("16GB");
                boolean isMidRangeRAM = ram.contains("8GB");
                boolean isBudgetRAM = ram.contains("4GB") || ram.contains("6GB");
                
                // If "All" is selected, default to mid-range
                if (ram.equals("All")) {
                    isMidRangeRAM = true;
                    isHighEndRAM = false;
                    isBudgetRAM = false;
                }

                // Determine storage tier
                boolean isHighEndStorage = storage.contains("512GB") || storage.contains("1TB");
                boolean isMidRangeStorage = storage.contains("256GB");
                boolean isBudgetStorage = storage.contains("128GB") || storage.contains("64GB");
                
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
                Log.d("MobileActivity", "Calculated device tier: " + deviceTier);
                Log.d("MobileActivity", "High-end specs: " + highEndSpecs);
                Log.d("MobileActivity", "Mid-range specs: " + midRangeSpecs);

                // Add rating-based advice
                String ratingBasedAdvice = "";
                if (deviceTier == 3) {
                    ratingBasedAdvice = "Based on your specifications, we recommend high-end devices that match your requirements.";
                } else if (deviceTier == 2) {
                    ratingBasedAdvice = "Based on your specifications, we recommend mid-range devices that balance performance and value.";
                } else {
                    ratingBasedAdvice = "Based on your specifications, we recommend budget-friendly devices that meet your basic needs.";
                }

                // Add purpose-specific features
                if (purpose.equals("Gaming")) {
                    featuresView.append("• Gaming optimizations\n");
                    featuresView.append("• High refresh rate display\n");
                    featuresView.append("• Advanced cooling system");
                } else if (purpose.equals("Photography")) {
                    featuresView.append("• Advanced camera system\n");
                    featuresView.append("• Multiple lenses\n");
                    featuresView.append("• Professional photo modes");
                } else if (purpose.equals("Multimedia")) {
                    featuresView.append("• High-quality display\n");
                    featuresView.append("• Good speakers\n");
                    featuresView.append("• Long battery life");
                } else if (purpose.equals("Business")) {
                    featuresView.append("• Security features\n");
                    featuresView.append("• Productivity tools\n");
                    featuresView.append("• Reliable performance");
                }

                // Set the content
                adviceView.setText(ratingBasedAdvice);
                preferencesView.setText(preferences.toString());

                // Create and show the dialog
                AlertDialog.Builder builder = new AlertDialog.Builder(MobileActivity.this);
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
                        Toast.makeText(MobileActivity.this, "No web browser found", Toast.LENGTH_SHORT).show();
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

class DeviceScore {
    Device device;
    int score;
    String explanation;
    DeviceScore(Device device, int score) {
        this.device = device;
        this.score = score;
    }
} 