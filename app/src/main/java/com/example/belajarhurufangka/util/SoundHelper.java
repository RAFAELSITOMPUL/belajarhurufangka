package com.example.belajarhurufangka.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.speech.tts.TextToSpeech;
import java.util.Locale;

public class SoundHelper {
    private TextToSpeech tts;
    private boolean isReady = false;
    private SharedPreferences prefs;

    public SoundHelper(Context context) {
        prefs = context.getSharedPreferences("AppSettings", Context.MODE_PRIVATE);
        tts = new TextToSpeech(context, status -> {
            if (status == TextToSpeech.SUCCESS) {
                tts.setLanguage(new Locale("id", "ID"));
                isReady = true;
            }
        });
    }

    public void speak(String text) {
        // Cek apakah suara dihidupkan di pengaturan
        boolean isSoundEnabled = prefs.getBoolean("sound", true);
        
        if (isReady && tts != null && isSoundEnabled) {
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null);
        }
    }

    public void shutdown() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
    }
}
