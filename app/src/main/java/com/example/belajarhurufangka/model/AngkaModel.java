package com.example.belajarhurufangka.model;

public class AngkaModel {
    private String angka;
    private int imageResId;
    private int soundResId;

    public AngkaModel(String angka, int imageResId, int soundResId) {
        this.angka = angka;
        this.imageResId = imageResId;
        this.soundResId = soundResId;
    }

    public String getAngka() { return angka; }
    public int getImageResId() { return imageResId; }
    public int getSoundResId() { return soundResId; }
}
