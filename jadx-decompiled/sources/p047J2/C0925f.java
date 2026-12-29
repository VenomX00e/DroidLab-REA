package p047J2;

import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.PowerManager;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Log;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: J2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0925f implements SensorEventListener {

    /* JADX INFO: renamed from: i */
    public final GestureDetectionService f3581i;

    /* JADX INFO: renamed from: j */
    public final PowerManager f3582j;

    /* JADX INFO: renamed from: k */
    public float f3583k;

    public C0925f(GestureDetectionService gestureDetectionService) {
        this.f3581i = gestureDetectionService;
        Object systemService = gestureDetectionService.getSystemService("power");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        this.f3582j = (PowerManager) systemService;
        this.f3583k = -1.0f;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i4) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent == null || sensorEvent.sensor.getType() != 8) {
            return;
        }
        GestureDetectionService gestureDetectionService = this.f3581i;
        boolean z4 = false;
        SharedPreferences sharedPreferences = gestureDetectionService.getSharedPreferences("droidlab_prefs", 0);
        float f = sharedPreferences.getFloat("feature_config_pocket_wake_distance", 5.0f);
        boolean z5 = sharedPreferences.getBoolean("feature_config_pocket_wake_haptic", true);
        float f4 = sensorEvent.values[0];
        float maximumRange = sensorEvent.sensor.getMaximumRange();
        if (f4 < maximumRange && f4 < f) {
            z4 = true;
        }
        float f5 = this.f3583k;
        if (f5 != -1.0f && f5 < maximumRange && f5 < f && !z4) {
            Log.d("DroidLab.PocketWake", "Proximity transitioned Near -> Far. Waking up screen.");
            PowerManager powerManager = this.f3582j;
            if (!powerManager.isInteractive()) {
                try {
                    powerManager.newWakeLock(268435466, "DroidLab:PocketWakeWakeLock").acquire(3000L);
                    Log.d("DroidLab.PocketWake", "Acquired WakeLock to wake screen from Pocket Wake");
                    if (z5) {
                        Object systemService = gestureDetectionService.getSystemService("vibrator");
                        Vibrator vibrator = systemService instanceof Vibrator ? (Vibrator) systemService : null;
                        if (vibrator != null) {
                            vibrator.vibrate(VibrationEffect.createOneShot(60L, -1));
                        }
                    }
                } catch (Exception e2) {
                    AbstractC0025a.m60v("Failed to acquire wake lock in PocketWake: ", e2.getMessage(), "DroidLab.PocketWake");
                }
            }
        }
        this.f3583k = f4;
    }
}
