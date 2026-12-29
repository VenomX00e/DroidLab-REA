package p047J2;

import android.app.NotificationManager;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.PowerManager;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Log;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: J2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0921b implements SensorEventListener {

    /* JADX INFO: renamed from: i */
    public final GestureDetectionService f3563i;

    /* JADX INFO: renamed from: j */
    public float f3564j;

    /* JADX INFO: renamed from: k */
    public float f3565k;

    /* JADX INFO: renamed from: l */
    public float f3566l = 9.8f;

    /* JADX INFO: renamed from: m */
    public boolean f3567m;

    /* JADX INFO: renamed from: n */
    public boolean f3568n;

    public C0921b(GestureDetectionService gestureDetectionService) {
        this.f3563i = gestureDetectionService;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m1737a() {
        float f = this.f3564j;
        float f4 = this.f3565k;
        float f5 = (f4 * f4) + (f * f);
        float f6 = this.f3566l;
        float fSqrt = (float) Math.sqrt((f6 * f6) + f5);
        if (fSqrt < 6.0f) {
            return;
        }
        float f7 = this.f3566l;
        Object[] objArr = ((f7 > (-8.0f) ? 1 : (f7 == (-8.0f) ? 0 : -1)) < 0) == true && (((Math.abs(f7) / fSqrt) > 0.9f ? 1 : ((Math.abs(f7) / fSqrt) == 0.9f ? 0 : -1)) > 0) == true && this.f3567m;
        GestureDetectionService gestureDetectionService = this.f3563i;
        boolean z4 = gestureDetectionService.getSharedPreferences("droidlab_prefs", 0).getBoolean("feature_config_flip_to_shhh_lock_screen", false);
        if (objArr == true && !this.f3568n) {
            Log.d("DroidLab.FlipToShhh", "Device flipped face-down - activating DND");
            m1738b(true);
            Object systemService = gestureDetectionService.getSystemService("vibrator");
            Vibrator vibrator = systemService instanceof Vibrator ? (Vibrator) systemService : null;
            if (vibrator != null) {
                vibrator.vibrate(VibrationEffect.createOneShot(80L, -1));
            }
            if (z4) {
                TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
                if (tapAccessibilityService == null) {
                    Log.w("DroidLab.FlipToShhh", "AccessibilityService instance null - cannot lock screen");
                    return;
                } else if (Build.VERSION.SDK_INT < 28) {
                    Log.w("DroidLab.FlipToShhh", "GLOBAL_ACTION_LOCK_SCREEN requires Android 9+");
                    return;
                } else {
                    tapAccessibilityService.performGlobalAction(8);
                    Log.d("DroidLab.FlipToShhh", "Locked screen via AccessibilityService on FlipToShhh");
                    return;
                }
            }
            return;
        }
        if (objArr == true || !this.f3568n) {
            return;
        }
        Log.d("DroidLab.FlipToShhh", "Device picked up - deactivating DND");
        m1738b(false);
        Object systemService2 = gestureDetectionService.getSystemService("vibrator");
        Vibrator vibrator2 = systemService2 instanceof Vibrator ? (Vibrator) systemService2 : null;
        if (vibrator2 != null) {
            vibrator2.vibrate(VibrationEffect.createOneShot(80L, -1));
        }
        if (z4) {
            Object systemService3 = gestureDetectionService.getSystemService("power");
            PowerManager powerManager = systemService3 instanceof PowerManager ? (PowerManager) systemService3 : null;
            if (powerManager == null || powerManager.isInteractive()) {
                return;
            }
            try {
                powerManager.newWakeLock(805306378, "DroidLab:FlipToShhhWakeLock").acquire(3000L);
                Log.d("DroidLab.FlipToShhh", "Woke screen from FlipToShhh pickup");
            } catch (Exception e2) {
                AbstractC0025a.m60v("Failed to acquire wake lock in FlipToShhh: ", e2.getMessage(), "DroidLab.FlipToShhh");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1738b(boolean z4) {
        int i4;
        String str = "none";
        GestureDetectionService gestureDetectionService = this.f3563i;
        Object systemService = gestureDetectionService.getSystemService("notification");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        if (!notificationManager.isNotificationPolicyAccessGranted()) {
            Log.w("DroidLab.FlipToShhh", "Notification Policy Access NOT granted for FlipToShhh");
            return;
        }
        if (z4) {
            try {
                String string = gestureDetectionService.getSharedPreferences("droidlab_prefs", 0).getString("feature_config_flip_to_shhh_filter", "none");
                if (string != null) {
                    str = string;
                }
                if (str.equals("priority")) {
                    i4 = 2;
                } else {
                    i4 = str.equals("alarms") ? 4 : 3;
                }
            } catch (Exception e2) {
                AbstractC0025a.m60v("Failed to set interruption filter: ", e2.getMessage(), "DroidLab.FlipToShhh");
                return;
            }
        } else {
            i4 = 1;
        }
        notificationManager.setInterruptionFilter(i4);
        this.f3568n = z4;
    }

    /* JADX INFO: renamed from: c */
    public final void m1739c(SensorManager sensorManager) {
        AbstractC3284h.m5898e(sensorManager, "sensorManager");
        Sensor defaultSensor = sensorManager.getDefaultSensor(1);
        Sensor defaultSensor2 = sensorManager.getDefaultSensor(8);
        if (defaultSensor != null) {
            sensorManager.registerListener(this, defaultSensor, 3);
        }
        if (defaultSensor2 != null) {
            sensorManager.registerListener(this, defaultSensor2, 3);
        }
        Log.d("DroidLab.FlipToShhh", "FlipToShhh registered listeners");
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i4) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent == null) {
            return;
        }
        boolean z4 = false;
        if (sensorEvent.sensor.getType() != 1) {
            if (sensorEvent.sensor.getType() == 8) {
                float f = sensorEvent.values[0];
                if (f < sensorEvent.sensor.getMaximumRange() && f < 5.0f) {
                    z4 = true;
                }
                this.f3567m = z4;
                m1737a();
                return;
            }
            return;
        }
        float f4 = this.f3564j * 0.8f;
        float f5 = 1 - 0.8f;
        float[] fArr = sensorEvent.values;
        this.f3564j = (fArr[0] * f5) + f4;
        this.f3565k = (fArr[1] * f5) + (this.f3565k * 0.8f);
        this.f3566l = (f5 * fArr[2]) + (this.f3566l * 0.8f);
        m1737a();
    }
}
