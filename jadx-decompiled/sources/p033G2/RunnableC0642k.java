package p033G2;

import android.content.Context;
import android.os.Handler;
import android.os.PowerManager;
import android.util.Log;
import android.view.WindowManager;
import p005B.AbstractC0025a;
import p013C2.C0134u;
import p159k1.C2412i;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: G2.k */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0642k implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2673i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0646o f2674j;

    public /* synthetic */ RunnableC0642k(C0646o c0646o, int i4) {
        this.f2673i = i4;
        this.f2674j = c0646o;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PowerManager.WakeLock wakeLock;
        switch (this.f2673i) {
            case 0:
                C0646o c0646o = this.f2674j;
                if (!c0646o.f2701l && c0646o.f2694e != null) {
                    Log.d("ScreenOffFxManager", "Cancelling in-app preview due to activity pause");
                    c0646o.m1245a();
                    break;
                }
                break;
            case 1:
                Log.d("ScreenOffFxManager", "Screen Off FX animation completed: failsafe timeout reached, cleaning up overlay");
                this.f2674j.m1245a();
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C0646o c0646o2 = this.f2674j;
                Handler handler = c0646o2.f2691b;
                Context context = c0646o2.f2690a;
                C0134u c0134u = c0646o2.f2697h;
                if (c0134u != null) {
                    try {
                        context.unregisterReceiver(c0134u);
                        break;
                    } catch (Exception unused) {
                    }
                }
                c0646o2.f2697h = null;
                Runnable runnable = c0646o2.f2698i;
                if (runnable != null) {
                    handler.removeCallbacks(runnable);
                }
                c0646o2.f2698i = null;
                RunnableC0642k runnableC0642k = c0646o2.f2699j;
                if (runnableC0642k != null) {
                    handler.removeCallbacks(runnableC0642k);
                }
                c0646o2.f2699j = null;
                C0647p c0647p = c0646o2.f2694e;
                WindowManager windowManager = c0646o2.f2700k;
                if (windowManager == null) {
                    Object systemService = context.getSystemService("window");
                    AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                    windowManager = (WindowManager) systemService;
                }
                if (c0647p != null) {
                    try {
                        try {
                            c0647p.m1251a();
                            windowManager.removeViewImmediate(c0647p);
                        } catch (Exception e2) {
                            AbstractC0025a.m60v("Error removing Screen Off FX overlay: ", e2.getMessage(), "ScreenOffFxManager");
                        }
                    } catch (Exception unused2) {
                        windowManager.removeView(c0647p);
                    }
                }
                c0646o2.f2694e = null;
                c0646o2.f2700k = null;
                c0646o2.f2695f = false;
                c0646o2.f2701l = false;
                try {
                    PowerManager.WakeLock wakeLock2 = c0646o2.f2693d;
                    if (wakeLock2 != null && wakeLock2.isHeld() && (wakeLock = c0646o2.f2693d) != null) {
                        wakeLock.release();
                    }
                    break;
                } catch (Exception unused3) {
                }
                c0646o2.f2693d = null;
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                C0646o c0646o3 = this.f2674j;
                Runnable runnable2 = c0646o3.f2698i;
                Handler handler2 = c0646o3.f2691b;
                if (runnable2 != null) {
                    handler2.removeCallbacks(runnable2);
                }
                c0646o3.f2698i = null;
                RunnableC0642k runnableC0642k2 = c0646o3.f2699j;
                if (runnableC0642k2 != null) {
                    handler2.removeCallbacks(runnableC0642k2);
                }
                RunnableC0642k runnableC0642k3 = new RunnableC0642k(c0646o3, 5);
                c0646o3.f2699j = runnableC0642k3;
                handler2.postDelayed(runnableC0642k3, 100L);
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                C0646o c0646o4 = this.f2674j;
                Runnable runnable3 = c0646o4.f2698i;
                Handler handler3 = c0646o4.f2691b;
                if (runnable3 != null) {
                    handler3.removeCallbacks(runnable3);
                }
                c0646o4.f2698i = null;
                RunnableC0642k runnableC0642k4 = c0646o4.f2699j;
                if (runnableC0642k4 != null) {
                    handler3.removeCallbacks(runnableC0642k4);
                }
                c0646o4.f2699j = null;
                Log.d("ScreenOffFxManager", "Screen wake event received: cleaning up overlay immediately");
                c0646o4.m1245a();
                break;
            default:
                Log.d("ScreenOffFxManager", "ACTION_SCREEN_OFF: display panel is dark, cleaning up overlay");
                C0646o c0646o5 = this.f2674j;
                c0646o5.m1245a();
                c0646o5.f2699j = null;
                break;
        }
    }
}
