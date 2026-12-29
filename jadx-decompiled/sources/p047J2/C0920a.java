package p047J2;

import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.util.Log;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import p013C2.C0126n;
import p013C2.C0137x;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: J2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0920a implements SensorEventListener {

    /* JADX INFO: renamed from: i */
    public final GestureDetectionService f3555i;

    /* JADX INFO: renamed from: j */
    public final C0126n f3556j;

    /* JADX INFO: renamed from: k */
    public final C0137x f3557k = new C0137x(0.85f);

    /* JADX INFO: renamed from: l */
    public int f3558l;

    /* JADX INFO: renamed from: m */
    public long f3559m;

    /* JADX INFO: renamed from: n */
    public int f3560n;

    /* JADX INFO: renamed from: o */
    public long f3561o;

    /* JADX INFO: renamed from: p */
    public long f3562p;

    public C0920a(GestureDetectionService gestureDetectionService, C0126n c0126n) {
        this.f3555i = gestureDetectionService;
        this.f3556j = c0126n;
    }

    /* JADX INFO: renamed from: a */
    public final void m1735a() {
        this.f3558l = 0;
        this.f3559m = 0L;
        this.f3560n = 0;
        this.f3561o = 0L;
    }

    /* JADX INFO: renamed from: b */
    public final void m1736b(SensorManager sensorManager) {
        AbstractC3284h.m5898e(sensorManager, "sensorManager");
        Sensor defaultSensor = sensorManager.getDefaultSensor(10);
        if (defaultSensor != null) {
            sensorManager.registerListener(this, defaultSensor, 0);
            Log.d("DroidLab.ChopChop", "ChopChop registered with linear accelerometer");
        } else {
            Log.w("DroidLab.ChopChop", "Linear Accelerometer not available for ChopChop");
        }
        m1735a();
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i4) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent == null || sensorEvent.sensor.getType() != 10) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f3562p < 600) {
            m1735a();
            return;
        }
        if (this.f3560n > 0 && jCurrentTimeMillis - this.f3561o > 1500) {
            m1735a();
        }
        float fM396a = this.f3557k.m396a(sensorEvent.values[1]);
        SharedPreferences sharedPreferences = this.f3555i.getSharedPreferences("droidlab_prefs", 0);
        AbstractC3284h.m5895b(sharedPreferences);
        float f = 50.0f;
        try {
            f = sharedPreferences.getFloat("feature_config_chop_chop_sensitivity", 50.0f);
        } catch (ClassCastException unused) {
            try {
                f = sharedPreferences.getInt("feature_config_chop_chop_sensitivity", (int) 50.0f);
            } catch (ClassCastException unused2) {
                try {
                    f = sharedPreferences.getLong("feature_config_chop_chop_sensitivity", (long) 50.0f);
                } catch (ClassCastException unused3) {
                }
            }
        }
        if (Math.abs(fM396a) > 14.0f - (f * 0.1f)) {
            int i4 = fM396a > 0.0f ? 1 : -1;
            int i5 = this.f3558l;
            if (i5 == 0 || i5 == i4 || jCurrentTimeMillis - this.f3559m >= 250) {
                this.f3558l = i4;
                this.f3559m = jCurrentTimeMillis;
                return;
            }
            this.f3558l = 0;
            this.f3559m = 0L;
            long j4 = jCurrentTimeMillis - this.f3561o;
            if (j4 >= 1500) {
                this.f3560n = 1;
                this.f3561o = jCurrentTimeMillis;
                return;
            }
            if (j4 >= 350) {
                int i6 = this.f3560n + 1;
                this.f3560n = i6;
                if (i6 < 2) {
                    this.f3561o = jCurrentTimeMillis;
                    return;
                }
                Log.d("DroidLab.ChopChop", "Chop-Chop Confirmed!");
                this.f3556j.mo135a();
                m1735a();
                this.f3562p = jCurrentTimeMillis;
            }
        }
    }
}
