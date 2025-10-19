package com.speke.spekeapartments;

public class SwimmingArea {
    private String name = "Swimming";
    private int occupants = 0;
    private boolean[] lights = new boolean[3]; 

    public void addOccupants(int n) {
        if (n >= 0) {
            occupants += n;
        }
    }
    public void removeOccupants(int n) {
        if (n >= 0) {
            occupants = Math.max(0, occupants - n);
        }
    }
    public void turnOnLight(int num) {
        if (num >= 1 && num <= 3) {
            lights[num - 1] = true;
        }
    }
    public void turnOffLight(int num) {
        if (num >= 1 && num <= 3) {
            lights[num - 1] = false;
        }
    }
    public String getStatus() {
        StringBuilder sb = new StringBuilder();
        sb.append("Area: ").append(name).append("\n");
        sb.append("Occupants: ").append(occupants).append("\n");
        sb.append("Lights: ");
        for (int i = 0; i < 3; i++) {
            sb.append("Light").append(i + 1).append(": ").append(lights[i] ? "ON" : "OFF").append(" ");
        }
        return sb.toString();
    }
    public String getName() {
        return name;
    }
}