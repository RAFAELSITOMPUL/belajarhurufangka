package com.example.belajarhurufangka.model;

public class HurufModel {
    private String huruf;
    private int imageResId;
    private int soundResId;

    public HurufModel(String huruf, int imageResId, int soundResId) {
        this.huruf = huruf;
        this.imageResId = imageResId;
        this.soundResId = soundResId;
    }

    public String getHuruf() { return huruf; }
    public int getImageResId() { return imageResId; }
    public int getSoundResId() { return soundResId; }
}
