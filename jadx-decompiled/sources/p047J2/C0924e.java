package p047J2;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import android.view.WindowManager;
import com.lightsourcelabs.droidlab.GestureDetectionService;

/* JADX INFO: renamed from: J2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0924e implements SensorEventListener {

    /* JADX INFO: renamed from: i */
    public final GestureDetectionService f3574i;

    /* JADX INFO: renamed from: j */
    public WindowManager f3575j;

    /* JADX INFO: renamed from: k */
    public View f3576k;

    /* JADX INFO: renamed from: l */
    public final Handler f3577l = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: m */
    public boolean f3578m;

    /* JADX INFO: renamed from: n */
    public boolean f3579n;

    /* JADX INFO: renamed from: o */
    public boolean f3580o;

    public C0924e(GestureDetectionService gestureDetectionService) {
        this.f3574i = gestureDetectionService;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i4) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent == null) {
            return;
        }
        if (sensorEvent.sensor.getType() == 8) {
            float f = sensorEvent.values[0];
            this.f3578m = f < sensorEvent.sensor.getMaximumRange() && f < 5.0f;
        } else if (sensorEvent.sensor.getType() == 5) {
            this.f3579n = sensorEvent.values[0] < 2.0f;
        }
        boolean z4 = this.f3578m && this.f3579n;
        Handler handler = this.f3577l;
        if (z4 && !this.f3580o) {
            if (Settings.canDrawOverlays(this.f3574i)) {
                handler.post(new RunnableC0923d(this, 0));
            }
        } else {
            if (z4 || !this.f3580o) {
                return;
            }
            handler.post(new RunnableC0923d(this, 1));
        }
    }
}
