package com.fpt.csw.model;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

/**
 * Weather information class for APTECH-FORECAST system
 * Contains weather data for different regions in Vietnam
 */
@XmlRootElement(name = "weather")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(propOrder = {"region", "regionName", "highTemp", "lowTemp", "humidity", "windSpeed"})
public class Weather {
    
    @XmlElement(required = true)
    private String region; // Mã vùng (VD: HN, HP, HCM)
    
    @XmlElement(required = true)
    private String regionName; // Tên vùng (VD: Hà Nội, Hải Phòng, TP HCM)
    
    @XmlElement(required = true)
    private int highTemp; // Nhiệt độ cao nhất
    
    @XmlElement(required = true)
    private int lowTemp; // Nhiệt độ thấp nhất
    
    @XmlElement(required = true)
    private int humidity; // Độ ẩm không khí
    
    @XmlElement(required = true)
    private double windSpeed; // Tốc độ gió trung bình
    
    // Default constructor
    public Weather() {
    }
    
    // Constructor with parameters
    public Weather(String region, String regionName, int highTemp, int lowTemp, int humidity, double windSpeed) {
        this.region = region;
        this.regionName = regionName;
        this.highTemp = highTemp;
        this.lowTemp = lowTemp;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
    }
    
    // Getters and Setters
    public String getRegion() {
        return region;
    }
    
    public void setRegion(String region) {
        this.region = region;
    }
    
    public String getRegionName() {
        return regionName;
    }
    
    public void setRegionName(String regionName) {
        this.regionName = regionName;
    }
    
    public int getHighTemp() {
        return highTemp;
    }
    
    public void setHighTemp(int highTemp) {
        this.highTemp = highTemp;
    }
    
    public int getLowTemp() {
        return lowTemp;
    }
    
    public void setLowTemp(int lowTemp) {
        this.lowTemp = lowTemp;
    }
    
    public int getHumidity() {
        return humidity;
    }
    
    public void setHumidity(int humidity) {
        this.humidity = humidity;
    }
    
    public double getWindSpeed() {
        return windSpeed;
    }
    
    public void setWindSpeed(double windSpeed) {
        this.windSpeed = windSpeed;
    }
    
    @Override
    public String toString() {
        return "Weather{" +
                "region='" + region + '\'' +
                ", regionName='" + regionName + '\'' +
                ", highTemp=" + highTemp +
                ", lowTemp=" + lowTemp +
                ", humidity=" + humidity +
                ", windSpeed=" + windSpeed +
                '}';
    }
}