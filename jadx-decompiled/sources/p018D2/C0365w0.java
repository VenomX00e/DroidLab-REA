package p018D2;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import p029F3.C0602m;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: D2.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0365w0 implements SensorEventListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C0602m f1826i;

    public C0365w0(C0602m c0602m) {
        this.f1826i = c0602m;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i4) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) throws IllegalAccessException, InvocationTargetException {
        if (sensorEvent == null) {
            return;
        }
        float[] fArr = sensorEvent.values;
        boolean z4 = false;
        float f = fArr[0];
        float f4 = fArr[1];
        float f5 = fArr[2];
        float fSqrt = (float) Math.sqrt((f5 * f5) + (f4 * f4) + (f * f));
        if (fSqrt < 3.0f) {
            return;
        }
        if (f5 < -5.0f && Math.abs(f5) / fSqrt > 0.6f) {
            z4 = true;
        }
        float fAbs = Math.abs(f5) / fSqrt;
        StringBuilder sbM5505c = AbstractC2864i.m5505c("FaceDown check: z=", f5, ", mag=", fSqrt, ", ratio=");
        sbM5505c.append(fAbs);
        sbM5505c.append(", isFaceDown=");
        sbM5505c.append(z4);
        Log.d("DroidLab:FlashNotif", sbM5505c.toString());
        C0602m c0602m = this.f1826i;
        if (c0602m.m1148P()) {
            return;
        }
        c0602m.m1150R(Boolean.valueOf(z4));
    }
}
