package io.github.stepa780.goniometer;

import android.content.Context;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import android.print.PrintAttributes;
import android.print.PrintManager;
import android.speech.tts.TextToSpeech;
import android.webkit.JavascriptInterface;

import org.json.JSONArray;

import java.util.Locale;

/** window.Native in the web app. */
public class Bridge {
    private final MainActivity act;
    private final Vibrator vib;
    private TextToSpeech tts;
    private boolean ttsReady;

    Bridge(MainActivity a) {
        act = a;
        if (Build.VERSION.SDK_INT >= 31) {
            VibratorManager vm = (VibratorManager) a.getSystemService(Context.VIBRATOR_MANAGER_SERVICE);
            vib = vm.getDefaultVibrator();
        } else {
            vib = (Vibrator) a.getSystemService(Context.VIBRATOR_SERVICE);
        }
        tts = new TextToSpeech(a.getApplicationContext(), status -> {
            if (status == TextToSpeech.SUCCESS) {
                tts.setLanguage(Locale.getDefault());
                ttsReady = true;
            }
        });
    }

    /**
     * Pattern as JSON: [on, off, on, ...] in ms, or a single number.
     * Uses the alarm vibration category so it still buzzes when the phone is on silent
     * (the browser's own vibration is switched off in silent mode).
     */
    @JavascriptInterface
    public boolean vibrate(String json) {
        if (vib == null || !vib.hasVibrator()) return false;
        try {
            long[] timings;
            String t = json.trim();
            if (t.startsWith("[")) {
                JSONArray arr = new JSONArray(t);
                timings = new long[arr.length() + 1];
                timings[0] = 0;
                for (int i = 0; i < arr.length(); i++) timings[i + 1] = Math.max(0, arr.getLong(i));
            } else {
                timings = new long[]{0, Math.max(1, Long.parseLong(t))};
            }
            if (Build.VERSION.SDK_INT >= 33) {
                vib.vibrate(VibrationEffect.createWaveform(timings, -1),
                        VibrationAttributes.createForUsage(VibrationAttributes.USAGE_ALARM));
            } else {
                AudioAttributes aa = new AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_ALARM)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build();
                if (Build.VERSION.SDK_INT >= 26) vib.vibrate(VibrationEffect.createWaveform(timings, -1), aa);
                else vib.vibrate(timings, -1, aa);
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @JavascriptInterface
    public void speak(String text) {
        if (tts != null && ttsReady) tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "gonio");
    }

    @JavascriptInterface
    public void splashDone() {
        act.runOnUiThread(act::splashDone);
    }

    @JavascriptInterface
    public void keepAwake(boolean on) {
        act.runOnUiThread(() -> act.keepAwake(on));
    }

    @JavascriptInterface
    public void saveFile(String name, String text) {
        act.runOnUiThread(() -> act.saveText(name, text));
    }

    @JavascriptInterface
    public void print() {
        act.runOnUiThread(() -> {
            PrintManager pm = (PrintManager) act.getSystemService(Context.PRINT_SERVICE);
            pm.print("Goniometer summary", act.web.createPrintDocumentAdapter("Goniometer summary"),
                    new PrintAttributes.Builder().build());
        });
    }

    void shutdown() {
        if (tts != null) { tts.shutdown(); tts = null; }
    }
}
