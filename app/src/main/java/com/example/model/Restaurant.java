package com.example.model;

public class Restaurant {
    private String name;
    private String address;
    private boolean deliver;
    private boolean takeaway;
    private boolean dinein;
    private String phone;
    private String web;

    public Restaurant(String name, String phone, String web, String address, boolean deliver, boolean takeaway, boolean dinein) {
        this.name = name;
        this.address = address;
        this.dinein = dinein;
        this.takeaway = takeaway;
        this.deliver = deliver;
        this.web =web;
        this.phone=phone;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public boolean isDeliver() {
        return deliver;
    }

    public void setDeliver(boolean deliver) {
        this.deliver = deliver;
    }

    public boolean isTakeaway() {
        return takeaway;
    }

    public void setTakeaway(boolean takeaway) {
        this.takeaway = takeaway;
    }

    public boolean isDivein() {
        return dinein;
    }

    public void setDivein(boolean divein) {
        this.dinein = divein;
    }
    public String getPhone() {
        return phone;
    }
    public String getWeb() {
        return web;
    }
    @Override
    public String toString() {
        return name + " - " +phone + "" + web + "" + address + " [Delivery: " + deliver + ", Takeaway: " + takeaway + ", Dine-in: " + dinein + "]";
    }

}