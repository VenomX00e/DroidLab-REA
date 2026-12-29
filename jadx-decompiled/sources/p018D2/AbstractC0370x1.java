package p018D2;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import android.view.WindowManager;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import p013C2.RunnableC0083I;
import p013C2.RunnableC0095V;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.x1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0370x1 {

    /* JADX INFO: renamed from: a */
    public static WindowManager f1845a;

    /* JADX INFO: renamed from: b */
    public static C0366w1 f1846b;

    /* JADX INFO: renamed from: c */
    public static final Handler f1847c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d */
    public static boolean f1848d;

    /* JADX INFO: renamed from: a */
    public static void m867a() {
        f1847c.post(new RunnableC0083I(6));
    }

    /* JADX INFO: renamed from: b */
    public static void m868b(Context context) {
        AbstractC3284h.m5898e(context, "context");
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        if (tapAccessibilityService == null && !Settings.canDrawOverlays(context)) {
            Log.w("DroidLab.MultiFinger", "Overlay permission not granted. Skipping Multi-Finger Swiper overlay.");
        } else {
            f1847c.post(new RunnableC0095V(tapAccessibilityService, 8, context));
        }
    }
}
