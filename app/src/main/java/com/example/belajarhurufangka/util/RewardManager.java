package com.example.belajarhurufangka.util;

import android.content.Context;
import android.content.SharedPreferences;

public class RewardManager {
    private static final String PREF_NAME = "RewardPrefs";
    private static final String KEY_STARS = "total_stars";
    private SharedPreferences sharedPreferences;

    public RewardManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void addStar() {
        int currentStars = getStars();
        sharedPreferences.edit().putInt(KEY_STARS, currentStars + 1).apply();
    }

    public int getStars() {
        return sharedPreferences.getInt(KEY_STARS, 0);
    }
}
