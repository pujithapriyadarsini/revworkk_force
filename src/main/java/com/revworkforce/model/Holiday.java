
package com.revworkforce.model;

public class Holiday {

    private int id;
    private String name;
    private String date;

    public Holiday(int id, String name, String date) {
        this.id = id;
        this.name = name;
        this.date = date;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDate() { return date; }

}
