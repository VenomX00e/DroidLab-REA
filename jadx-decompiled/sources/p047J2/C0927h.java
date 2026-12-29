package p047J2;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.PowerManager;
import android.util.Log;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: J2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0927h implements SensorEventListener {

    /* JADX INFO: renamed from: i */
    public final PowerManager f3597i;

    /* JADX INFO: renamed from: j */
    public PowerManager.WakeLock f3598j;

    /* JADX INFO: renamed from: k */
    public final int f3599k;

    /* JADX INFO: renamed from: l */
    public final float[] f3600l;

    /* JADX INFO: renamed from: m */
    public int f3601m;

    /* JADX INFO: renamed from: n */
    public boolean f3602n;

    public C0927h(GestureDetectionService gestureDetectionService) {
        Object systemService = gestureDetectionService.getSystemService("power");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        this.f3597i = (PowerManager) systemService;
        this.f3599k = 30;
        this.f3600l = new float[30];
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i4) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        PowerManager.WakeLock wakeLock;
        if (sensorEvent == null || sensorEvent.sensor.getType() != 4) {
            return;
        }
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        float f4 = fArr[1];
        float f5 = fArr[2];
        float fSqrt = (float) Math.sqrt((f5 * f5) + (f4 * f4) + (f * f));
        int i4 = this.f3601m;
        float[] fArr2 = this.f3600l;
        fArr2[i4] = fSqrt;
        int i5 = this.f3599k;
        int i6 = (i4 + 1) % i5;
        this.f3601m = i6;
        if (i6 == 0) {
            this.f3602n = true;
        }
        if (this.f3602n) {
            float fPow = 0.0f;
            float f6 = 0.0f;
            for (float f7 : fArr2) {
                f6 += f7;
            }
            float f8 = i5;
            float f9 = f6 / f8;
            for (float f10 : fArr2) {
                fPow += (float) Math.pow(f10 - f9, 2.0d);
            }
            float fSqrt2 = (float) Math.sqrt(fPow / f8);
            if (0.02f > fSqrt2 || fSqrt2 > 0.4f) {
                return;
            }
            Log.d("DroidLab.SmartBacklight", "User holding device detected (StdDev: " + fSqrt2 + " rad/s). Suppressing screen timeout.");
            try {
                PowerManager.WakeLock wakeLock2 = this.f3598j;
                if (wakeLock2 == null || wakeLock2.isHeld() || (wakeLock = this.f3598j) == null) {
                    return;
                }
                wakeLock.acquire(5000L);
            } catch (Exception e2) {
                AbstractC0025a.m60v("Failed to acquire backlight wake lock: ", e2.getMessage(), "DroidLab.SmartBacklight");
            }
        }
    }
}
