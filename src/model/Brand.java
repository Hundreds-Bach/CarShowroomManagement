/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Hundreds
 */
public class Brand implements Comparable<Brand>{ // class doi tuong brand
    private String brandID;
    private String brandName;
    private String soundBrand;
    private Double price;
    // Ctor tìm kiếm
    public Brand(String brandID) {
        this.brandID = brandID;
    }

    public Brand(String brandID, String brandName, String soundBrand, Double price) {
        this.brandID = brandID;
        this.brandName = brandName;
        this.soundBrand = soundBrand;
        this.price = price;
    }
    // hành vi so sánh dựa trên brandID bằng nhau khi tìm kiếm
    @Override
    public boolean equals(Object obj) {
       if ((obj instanceof Brand)==false) return false; 
       Brand b = (Brand)obj;
       if (this==b) return true;
       return this.brandID.equals(b.brandID);
    }

    public String getBrandID() {
        return brandID;
    }

    public String getBrandName() {
        return brandName;
    }

    public String getSoundBrand() {
        return soundBrand;
    }

    public Double getPrice() {
        return price;
    }

    public void setBrandID(String brandID) {
        this.brandID = brandID;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public void setSoundBrand(String soundBrand) {
        this.soundBrand = soundBrand;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
    
    public String convertPrice(double price){
        return price + "B";
    }

    @Override
    public String toString() {
        return brandID + ", " + brandName + ", " + soundBrand + ": " + price + "B";
    }
    
    public String formatted(){
        return String.format("| %-10s | %-42s | %-14s | %-7s |", brandID, brandName, soundBrand, convertPrice(price));

    }
    /*
    dung de sort
    */
    @Override
    public int compareTo(Brand o) {
        if(this.getBrandName().equals(o.brandName)){
            if(this.price > o.price)return -1;
            if(this.price == o.price)return 0;
            if(this.price < o.price)return 1;
        }
        return this.getBrandName().compareTo(o.getBrandName());
    }
}
