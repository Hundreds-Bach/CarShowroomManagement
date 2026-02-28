/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Hundreds
 */
public class Car { // class doi tuong car
    private String carID;
    private String brandID;
    private String color;
    private String frameID;
    private String engineID;

    public Car(String carID, String brandID, String color, String frameID, String engineID) {
        this.carID = carID;
        this.brandID = brandID;
        this.color = color;
        this.frameID = frameID;
        this.engineID = engineID;
    }
    
    @Override
    public boolean equals(Object obj) {
       if ((obj instanceof Car)==false) return false; 
       Car r = (Car)obj;
       if (this==r) return true;
       return this.carID.equals(r.carID);
    }

    public Car(String carID) {
        this.carID = carID;
    }

    public String getCarID() {
        return carID;
    }

    public String getBrandID() {
        return brandID;
    }

    public String getColor() {
        return color;
    }

    public String getFrameID() {
        return frameID;
    }

    public String getEngineID() {
        return engineID;
    }

    public void setCarID(String carID) {
        this.carID = carID;
    }

    public void setBrandID(String brandID) {
        this.brandID = brandID;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setFrameID(String frameID) {
        this.frameID = frameID;
    }

    public void setEngineID(String engineID) {
        this.engineID = engineID;
    }

    @Override
    public String toString() {
        return carID + ", " + brandID + ", " + color + ", " + frameID + ", " + engineID;
    }

    public String formatted(){
        return String.format("| %-6s | %-10s | %-10s | %-10s | %-10s |", carID, brandID, color, frameID, engineID);
    }
}//class Car
