//package com.example.agrosync_practice;
//
//public class GoiDetail {
//    private String GroceryName, GroceryPlace, GroceryPrice;
//    private Long GroceryTime;
//
//    public GoiDetail(String groceryName, String groceryPlace, String groceryPrice, Long groceryTime) {
//        GroceryName = groceryName;
//        GroceryPlace = groceryPlace;
//        GroceryPrice = groceryPrice;
//        GroceryTime = groceryTime;
//    }
//
//    public GoiDetail() {
//    }
//
//    public String getGroceryName() {
//        return GroceryName;
//    }
//
//    public void setGroceryName(String groceryName) {
//        GroceryName = groceryName;
//    }
//
//    public String getGroceryPlace() {
//        return GroceryPlace;
//    }
//
//    public void setGroceryPlace(String groceryPlace) {
//        GroceryPlace = groceryPlace;
//    }
//
//    public String getGroceryPrice() {
//        return GroceryPrice;
//    }
//
//    public void setGroceryPrice(String groceryPrice) {
//        GroceryPrice = groceryPrice;
//    }
//
//    public Long getGroceryTime() {
//        return GroceryTime;
//    }
//
//    public void setGroceryTime(Long groceryTime) {
//        GroceryTime = groceryTime;
//    }
//}

package com.example.agrosync_practice;

public class GoiDetail {
    private String GroceryName, GroceryPlace, GroceryPrice, GroceryMinPrice, GroceryMaxPrice,GroceryDate;


    public GoiDetail(String groceryName, String groceryPlace, String groceryPrice, String groceryMinPrice, String groceryMaxPrice, String groceryDate) {
        GroceryName = groceryName;
        GroceryPlace = groceryPlace;
        GroceryPrice = groceryPrice;
        GroceryMinPrice = groceryMinPrice;
        GroceryMaxPrice = groceryMaxPrice;
        GroceryDate = groceryDate;
    }

    public GoiDetail() {
    }

    public String getGroceryName() {
        return GroceryName;
    }

    public void setGroceryName(String groceryName) {
        GroceryName = groceryName;
    }

    public String getGroceryPlace() {
        return GroceryPlace;
    }

    public void setGroceryPlace(String groceryPlace) {
        GroceryPlace = groceryPlace;
    }

    public String getGroceryPrice() {
        return GroceryPrice;
    }

    public void setGroceryPrice(String groceryPrice) {
        GroceryPrice = groceryPrice;
    }

    public String getGroceryMinPrice(){
        return GroceryMinPrice;
    }
    public void setGroceryMinPrice(String groceryMinPrice){
        GroceryMinPrice = groceryMinPrice;
    }

    public String getGroceryMaxPrice(){
        return GroceryMaxPrice;
    }
    public void setGroceryMaxPrice(String groceryMaxPrice){
        GroceryMaxPrice = groceryMaxPrice;
    }

    public String getGroceryDate(){
        return GroceryDate;
    }
    public void setGroceryDate(String groceryDate){
        GroceryDate = groceryDate;
    }

}

