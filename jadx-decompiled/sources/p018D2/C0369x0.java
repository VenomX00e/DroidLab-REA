package p018D2;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import p029F3.AbstractC0624y;
import p029F3.C0602m;
import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.x0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0369x0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public SensorManager f1840m;

    /* JADX INFO: renamed from: n */
    public HandlerThread f1841n;

    /* JADX INFO: renamed from: o */
    public C0365w0 f1842o;

    /* JADX INFO: renamed from: p */
    public int f1843p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Context f1844q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0369x0(Context context, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f1844q = context;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0369x0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0369x0(this.f1844q, interfaceC2542c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.hardware.SensorEventListener] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.os.HandlerThread] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.hardware.SensorManager] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) throws Throwable {
        SensorManager sensorManager;
        Exception e2;
        HandlerThread handlerThread;
        C0365w0 c0365w0;
        ?? r4 = this.f1843p;
        boolean zBooleanValue = false;
        ?? r5 = 1;
        try {
            if (r4 == 0) {
                AbstractC3457a.m6026U(obj);
                Object systemService = this.f1844q.getSystemService("sensor");
                SensorManager sensorManager2 = systemService instanceof SensorManager ? (SensorManager) systemService : null;
                if (sensorManager2 == null) {
                    return Boolean.FALSE;
                }
                Sensor defaultSensor = sensorManager2.getDefaultSensor(9);
                if (defaultSensor == null && (defaultSensor = sensorManager2.getDefaultSensor(1)) == null) {
                    return Boolean.FALSE;
                }
                HandlerThread handlerThread2 = new HandlerThread("FlashNotifFaceDown");
                handlerThread2.start();
                Handler handler = new Handler(handlerThread2.getLooper());
                C0602m c0602mM1198a = AbstractC0624y.m1198a();
                C0365w0 c0365w1 = new C0365w0(c0602mM1198a);
                try {
                    sensorManager2.registerListener(c0365w1, defaultSensor, 0, handler);
                    C0361v0 c0361v0 = new C0361v0(c0602mM1198a, null);
                    this.f1840m = sensorManager2;
                    this.f1841n = handlerThread2;
                    this.f1842o = c0365w1;
                    this.f1843p = 1;
                    Object objM1197B = AbstractC0624y.m1197B(400L, c0361v0, this);
                    EnumC2577a enumC2577a = EnumC2577a.f8847i;
                    if (objM1197B == enumC2577a) {
                        return enumC2577a;
                    }
                    sensorManager = sensorManager2;
                    obj = objM1197B;
                    handlerThread = handlerThread2;
                    c0365w0 = c0365w1;
                } catch (Exception e4) {
                    sensorManager = sensorManager2;
                    e2 = e4;
                    handlerThread = handlerThread2;
                    c0365w0 = c0365w1;
                    Log.w("DroidLab:FlashNotif", "Error checking face down sensor state: " + e2.getMessage());
                } catch (Throwable th) {
                    ?? r6 = sensorManager2;
                    th = th;
                    r5 = handlerThread2;
                    r4 = c0365w1;
                    try {
                        r6.unregisterListener(r4);
                    } catch (Exception unused) {
                    }
                    try {
                        r5.quitSafely();
                        throw th;
                    } catch (Exception unused2) {
                        throw th;
                    }
                }
            } else {
                if (r4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0365w0 = this.f1842o;
                handlerThread = this.f1841n;
                sensorManager = this.f1840m;
                try {
                    AbstractC3457a.m6026U(obj);
                } catch (Exception e5) {
                    e2 = e5;
                    Log.w("DroidLab:FlashNotif", "Error checking face down sensor state: " + e2.getMessage());
                }
            }
            Boolean bool = (Boolean) obj;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
            try {
                sensorManager.unregisterListener(c0365w0);
            } catch (Exception unused3) {
            }
            try {
                handlerThread.quitSafely();
            } catch (Exception unused4) {
            }
            return Boolean.valueOf(zBooleanValue);
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
