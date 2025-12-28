package com.example.agrosync_practice;

import android.content.Context;

public class Crop {
    private String name, introduction, plantingTime, harvestingTime, irrigationRequirements, fertilizersUsed;

    // Constructor, getters, and setters not shown for brevity

    public Crop(String name, String introduction, String plantingTime, String harvestingTime, String irrigationRequirements, String fertilizersUsed) {
        this.name = name;
        this.introduction = introduction;
        this.plantingTime = plantingTime;
        this.harvestingTime = harvestingTime;
        this.irrigationRequirements = irrigationRequirements;
        this.fertilizersUsed = fertilizersUsed;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIntroduction() {
        return introduction;
    }

    public void setIntroduction(String introduction) {
        this.introduction = introduction;
    }

    public String getPlantingTime() {
        return plantingTime;
    }

    public void setPlantingTime(String plantingTime) {
        this.plantingTime = plantingTime;
    }

    public String getHarvestingTime() {
        return harvestingTime;
    }

    public void setHarvestingTime(String harvestingTime) {
        this.harvestingTime = harvestingTime;
    }

    public String getIrrigationRequirements() {
        return irrigationRequirements;
    }

    public void setIrrigationRequirements(String irrigationRequirements) {
        this.irrigationRequirements = irrigationRequirements;
    }

    public String getFertilizersUsed() {
        return fertilizersUsed;
    }

    public void setFertilizersUsed(String fertilizersUsed) {
        this.fertilizersUsed = fertilizersUsed;
    }

    public int getImageResourceId(Context context) {
        // This method assumes you have image files named as lowercase crop names with underscores instead of spaces
        String resourceName = name.toLowerCase().replace(" ", "_").replace("-", "_");
        int resourceId = context.getResources().getIdentifier(resourceName, "drawable", context.getPackageName());
        // If no resource found, you might want to return a default image
        return resourceId != 0 ? resourceId : R.drawable.w;
    }
}
