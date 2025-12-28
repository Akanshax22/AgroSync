////package com.example.agrosync_practice;
////
////import android.view.LayoutInflater;
////import android.view.View;
////import android.view.ViewGroup;
////import android.widget.TextView;
////
////import androidx.annotation.NonNull;
////import androidx.recyclerview.widget.RecyclerView;
////
////import java.util.List;
////
////public class CropAdapter extends RecyclerView.Adapter<CropAdapter.CropViewHolder> {
////
////    private List<Crop> cropList;
////
////    public CropAdapter(List<Crop> cropList) {
////        this.cropList = cropList;
////    }
////
////    @NonNull
////    @Override
////    public CropViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
////        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.crop_item, parent, false);
////        return new CropViewHolder(itemView);
////    }
////
////    @Override
////    public void onBindViewHolder(@NonNull CropViewHolder holder, int position) {
////        Crop crop = cropList.get(position);
////        holder.cropName.setText(crop.getName());
////        holder.cropIntroduction.setText(crop.getIntroduction());
////        holder.plantingTime.setText(crop.getPlantingTime());
////        holder.harvestingTime.setText(crop.getHarvestingTime());
////        holder.irrigationRequirements.setText(crop.getIrrigationRequirements());
////        holder.fertilizersUsed.setText(crop.getFertilizersUsed());
////    }
////
////    @Override
////    public int getItemCount() {
////        return cropList.size();
////    }
////
////    static class CropViewHolder extends RecyclerView.ViewHolder {
////        TextView cropName, cropIntroduction, plantingTime, harvestingTime, irrigationRequirements, fertilizersUsed;
////        CropViewHolder(View view) {
////            super(view);
////            cropName = view.findViewById(R.id.cropName);
////            cropIntroduction = view.findViewById(R.id.cropIntroduction);
////            plantingTime = view.findViewById(R.id.plantingTime);
////            harvestingTime = view.findViewById(R.id.harvestingTime);
////            irrigationRequirements = view.findViewById(R.id.irrigationRequirements);
////            fertilizersUsed = view.findViewById(R.id.fertilizersUsed);
////        }
////    }
////}
////
////
//
//package com.example.agrosync_practice;
//
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.TextView;
//
//import androidx.annotation.NonNull;
//import androidx.recyclerview.widget.RecyclerView;
//
//import java.util.List;
//
//public class CropAdapter extends RecyclerView.Adapter<CropAdapter.CropViewHolder> {
//
//    private List<Crop> cropList;
//
//    public CropAdapter(List<Crop> cropList) {
//        this.cropList = cropList;
//    }
//
//    @NonNull
//    @Override
//    public CropViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
//        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.crop_item, parent, false);
//        return new CropViewHolder(itemView);
//    }
//
//    @Override
//    public void onBindViewHolder(@NonNull CropViewHolder holder, int position) {
//        Crop crop = cropList.get(position);
//        holder.cropName.setText(crop.getName() != null ? crop.getName() : "N/A");
//        holder.cropIntroduction.setText(crop.getIntroduction() != null ? crop.getIntroduction() : "No description available");
//        holder.plantingTime.setText(crop.getPlantingTime() != null ? crop.getPlantingTime() : "No planting info");
//        holder.harvestingTime.setText(crop.getHarvestingTime() != null ? crop.getHarvestingTime() : "No harvesting info");
//        holder.irrigationRequirements.setText(crop.getIrrigationRequirements() != null ? crop.getIrrigationRequirements() : "No irrigation info");
//        holder.fertilizersUsed.setText(crop.getFertilizersUsed() != null ? crop.getFertilizersUsed() : "No fertilizer info");
//    }
//
//    @Override
//    public int getItemCount() {
//        return cropList.size();
//    }
//
//    static class CropViewHolder extends RecyclerView.ViewHolder {
//        TextView cropName, cropIntroduction, plantingTime, harvestingTime, irrigationRequirements, fertilizersUsed;
//
//        CropViewHolder(View view) {
//            super(view);
//            cropName = view.findViewById(R.id.cropName);
//            cropIntroduction = view.findViewById(R.id.cropIntroduction);
//            plantingTime = view.findViewById(R.id.plantingTime);
//            harvestingTime = view.findViewById(R.id.harvestingTime);
//            irrigationRequirements = view.findViewById(R.id.irrigationRequirements);
//            fertilizersUsed = view.findViewById(R.id.fertilizersUsed);
//        }
//    }
//}
//

package com.example.agrosync_practice;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CropAdapter extends RecyclerView.Adapter<CropAdapter.CropViewHolder> {

    private List<Crop> cropList;

    public CropAdapter(List<Crop> cropList) {
        this.cropList = cropList;
    }

    @NonNull
    @Override
    public CropViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the layout for each item
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.crop_item, parent, false);
        return new CropViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull CropViewHolder holder, int position) {
        Crop crop = cropList.get(position);

        // Set text for each TextView and image for ImageView with null checking
        holder.cropName.setText(crop.getName() != null ? crop.getName() : "N/A");
        holder.cropIntroduction.setText(crop.getIntroduction() != null ? crop.getIntroduction() : "No description available");
        holder.plantingTime.setText(crop.getPlantingTime() != null ? crop.getPlantingTime() : "No planting info");
        holder.harvestingTime.setText(crop.getHarvestingTime() != null ? crop.getHarvestingTime() : "No harvesting info");
        holder.irrigationRequirements.setText(crop.getIrrigationRequirements() != null ? crop.getIrrigationRequirements() : "No irrigation info");
        holder.fertilizersUsed.setText(crop.getFertilizersUsed() != null ? crop.getFertilizersUsed() : "No fertilizer info");

        // Ensure that the image resource is correctly retrieved and set
        if (crop.getImageResourceId(holder.itemView.getContext()) != 0) {
            holder.cropImage.setImageResource(crop.getImageResourceId(holder.itemView.getContext()));
        } else {
            holder.cropImage.setImageResource(R.drawable.w); // Fallback to a default image if none found
        }
    }

    @Override
    public int getItemCount() {
        return cropList.size(); // Returns the total number of items in the list
    }

    static class CropViewHolder extends RecyclerView.ViewHolder {
        TextView cropName, cropIntroduction, plantingTime, harvestingTime, irrigationRequirements, fertilizersUsed;
        ImageView cropImage; // ImageView to display the crop image

        CropViewHolder(View view) {
            super(view);
            // Initialize each view component by finding it by its ID
            cropName = view.findViewById(R.id.cropName);
            cropIntroduction = view.findViewById(R.id.cropIntroduction);
            plantingTime = view.findViewById(R.id.plantingTime);
            harvestingTime = view.findViewById(R.id.harvestingTime);
            irrigationRequirements = view.findViewById(R.id.irrigationRequirements);
            fertilizersUsed = view.findViewById(R.id.fertilizersUsed);
            cropImage = view.findViewById(R.id.cropImage); // Initialize the ImageView
        }
    }
}

