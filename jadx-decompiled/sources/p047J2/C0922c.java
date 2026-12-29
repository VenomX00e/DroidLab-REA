package p047J2;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.media.AudioManager;
import android.util.Log;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: J2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0922c implements SensorEventListener {

    /* JADX INFO: renamed from: i */
    public float f3569i = 9.8f;

    /* JADX INFO: renamed from: j */
    public boolean f3570j;

    /* JADX INFO: renamed from: k */
    public final AudioManager f3571k;

    public C0922c(GestureDetectionService gestureDetectionService) {
        Object systemService = gestureDetectionService.getSystemService("audio");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.f3571k = (AudioManager) systemService;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i4) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent == null || sensorEvent.sensor.getType() != 1) {
            return;
        }
        float f = (sensorEvent.values[2] * 0.2f) + (this.f3569i * 0.8f);
        this.f3569i = f;
        if (f > 8.5f && f < 10.5f) {
            this.f3570j = true;
            return;
        }
        if (!this.f3570j || f >= 7.0f) {
            return;
        }
        this.f3570j = false;
        AudioManager audioManager = this.f3571k;
        if (audioManager.getMode() == 1) {
            Log.d("DroidLab.LiftToSilence", "Device lifted while ringing - muting ringer stream.");
            try {
                audioManager.adjustStreamVolume(2, -100, 0);
            } catch (Exception e2) {
                AbstractC0025a.m60v("Failed to mute ringer: ", e2.getMessage(), "DroidLab.LiftToSilence");
            }
            GestureDetectionService gestureDetectionService = GestureDetectionService.f6738R0;
            if (gestureDetectionService != null) {
                gestureDetectionService.m4114u();
            }
        }
    }
}
