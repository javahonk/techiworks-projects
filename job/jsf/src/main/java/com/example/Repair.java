package com.example;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;

@Named
@ViewScoped
public class Repair implements Serializable {
    private String name;
    private String bike;
    private String phone;
    private int hours = 1;

    public String getGreeting() {
        return name == null || name.isBlank() ? "" : "Hello " + name.strip() + "!";
    }

    public int getPrice() { return hours * 45; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getBike() { return bike; }
    public void setBike(String bike) { this.bike = bike; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public int getHours() { return hours; }
    public void setHours(int hours) { this.hours = hours; }
}
