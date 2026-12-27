package com.example.mohammed;

public class Course {
    private final int imageResId;
    private final String title;
    private final String credits;

    public Course(int imageResId, String title, String credits) {
        this.imageResId = imageResId;
        this.title = title;
        this.credits = credits;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getTitle() {
        return title;
    }

    public String getCredits() {
        return credits;
    }
}