package com.example.heltysteps;

import java.util.ArrayList;
import java.util.List;

/**
 * Model class representing nearby supermarkets and health stores for diet ingredients.
 */
public class Supermarket {
    private String name;
    private String distance;
    private String address;
    private String dietIngredients;
    private double latitude;
    private double longitude;


    public Supermarket() {
    }

    public Supermarket(String name, String distance, String address, String dietIngredients, double latitude, double longitude) {
        this.name = name;
        this.distance = distance;
        this.address = address;
        this.dietIngredients = dietIngredients;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDistance() {
        return distance;
    }

    public void setDistance(String distance) {
        this.distance = distance;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDietIngredients() {
        return dietIngredients;
    }

    public void setDietIngredients(String dietIngredients) {
        this.dietIngredients = dietIngredients;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    /**
     * Predefined list of nearby supermarkets stocking diet & healthy lifestyle ingredients.
     */
    public static List<Supermarket> getSampleSupermarkets() {
        List<Supermarket> list = new ArrayList<>();
        list.add(new Supermarket("שופרסל גרין (Shufersal Green)", "0.8 ק\"מ", "מתחם מזון בריאות ואורגני", "שיבולת שועל, קינואה, חלב שקדים, פילה סלמון, חזה עוף, יוגורט יווני, פירות יער", 32.0853, 34.7818));
        list.add(new Supermarket("רמי לוי - מחלקת בריאות (Rami Levy)", "1.2 ק\"מ", "מרכז הקניות והבריאות", "ירקות אורגניים, חזה הודו, ביצים קשות, דבש טבעי, אגוזים וזרעי צ'יה", 32.0800, 34.7800));
        list.add(new Supermarket("סופר-פארם טבע (Super-Pharm Natural)", "1.5 ק\"מ", "שדרות הבריאות", "תוספי תזונה, אבקות חלבון איכותיות, חטיפי חלבון, פירות קפואים", 32.0900, 34.7850));
        list.add(new Supermarket("עדן טבע מרקט (Eden Teva)", "2.1 ק\"מ", "מרכז המזון הטבעי", "קמח מלא, אבוקדו טרי, קטניות, עדשים אדומות, חמאת בוטנים טבעית", 32.0750, 34.7900));
        return list;
    }
}
