package p047J2;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.AudioManager;
import android.util.Log;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: J2.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0933n implements SensorEventListener {

    /* JADX INFO: renamed from: i */
    public final GestureDetectionService f3622i;

    /* JADX INFO: renamed from: j */
    public final AudioManager f3623j;

    /* JADX INFO: renamed from: k */
    public float f3624k;

    /* JADX INFO: renamed from: l */
    public long f3625l;

    public C0933n(GestureDetectionService gestureDetectionService) {
        this.f3622i = gestureDetectionService;
        Object systemService = gestureDetectionService.getSystemService("audio");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.f3623j = (AudioManager) systemService;
        this.f3624k = -1.0f;
    }

    /* JADX INFO: renamed from: a */
    public final void m1752a(SensorManager sensorManager) {
        AbstractC3284h.m5898e(sensorManager, "sensorManager");
        Sensor defaultSensor = sensorManager.getDefaultSensor(8);
        if (defaultSensor != null) {
            sensorManager.registerListener(this, defaultSensor, 3);
            Log.d("DroidLab.WaveToSilence", "WaveToSilence registered proximity sensor");
        }
        this.f3624k = -1.0f;
        this.f3625l = 0L;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i4) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003d, code lost:
    
        r10 = true;
     */
    @Override // android.hardware.SensorEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent == null || sensorEvent.sensor.getType() != 8) {
            return;
        }
        float f = sensorEvent.values[0];
        float maximumRange = sensorEvent.sensor.getMaximumRange();
        boolean z4 = maximumRange <= 5.0f ? f < maximumRange : f < 5.0f;
        float f4 = this.f3624k;
        if (f4 != -1.0f) {
            boolean z5 = maximumRange > 5.0f ? false : false;
            if (!z5 && z4) {
                this.f3625l = System.currentTimeMillis();
            } else if (z5 && !z4 && this.f3625l != 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f3625l;
                this.f3625l = 0L;
                long j4 = (long) this.f3622i.getSharedPreferences("droidlab_prefs", 0).getFloat("feature_config_wave_to_silence_duration", 600.0f);
                if (100 <= jCurrentTimeMillis && jCurrentTimeMillis <= j4) {
                    Log.d("DroidLab.WaveToSilence", "Wave gesture detected! Duration: " + jCurrentTimeMillis + "ms (Max threshold: " + j4 + "ms)");
                    AudioManager audioManager = this.f3623j;
                    if (audioManager.getMode() == 1) {
                        Log.d("DroidLab.WaveToSilence", "Device is ringing - silencing ringer via Wave-to-Silence.");
                        try {
                            audioManager.adjustStreamVolume(2, -100, 0);
                        } catch (Exception e2) {
                            AbstractC0025a.m60v("Failed to mute ringer: ", e2.getMessage(), "DroidLab.WaveToSilence");
                        }
                        GestureDetectionService gestureDetectionService = GestureDetectionService.f6738R0;
                        if (gestureDetectionService != null) {
                            gestureDetectionService.m4114u();
                        }
                    }
                }
            }
        }
        this.f3624k = f;
    }
}
