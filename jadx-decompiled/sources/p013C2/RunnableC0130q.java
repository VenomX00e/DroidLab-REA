package p013C2;

import android.appwidget.AppWidgetHost;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import p018D2.AbstractC0225R0;
import p018D2.AbstractC0262a1;
import p018D2.C0171D1;
import p018D2.C0230S1;
import p018D2.C0244W;
import p018D2.C0246W1;
import p018D2.C0265b;
import p018D2.C0279d3;
import p018D2.C0291g0;
import p018D2.C0337p1;
import p018D2.C0340q;
import p018D2.C0343q2;
import p018D2.C0357u0;
import p018D2.ComponentCallbacks2C0314k3;
import p018D2.RunnableC0185H;
import p159k1.C2412i;

/* JADX INFO: renamed from: C2.q */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0130q implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f384i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ GestureDetectionService f385j;

    public /* synthetic */ RunnableC0130q(GestureDetectionService gestureDetectionService, int i4) {
        this.f384i = i4;
        this.f385j = gestureDetectionService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f384i;
        boolean z4 = false;
        int i5 = 1;
        GestureDetectionService gestureDetectionService = this.f385j;
        switch (i4) {
            case 0:
                boolean z5 = GestureDetectionService.f6735O0;
                boolean zM4105l = gestureDetectionService.m4105l(null);
                if (zM4105l || !(gestureDetectionService.m4108o("notch_touch") || gestureDetectionService.m4107n("notch_touch_visualize"))) {
                    C0171D1 c0171d1 = gestureDetectionService.f6817x;
                    if (c0171d1 != null) {
                        c0171d1.m455f();
                    }
                } else {
                    C0171D1 c0171d2 = gestureDetectionService.f6817x;
                    if (c0171d2 != null) {
                        c0171d2.m457i();
                    }
                }
                if (zM4105l || !gestureDetectionService.m4108o("side_sense")) {
                    C0246W1 c0246w1 = gestureDetectionService.f6819y;
                    if (c0246w1 != null) {
                        c0246w1.m602j();
                    }
                } else {
                    C0246W1 c0246w2 = gestureDetectionService.f6819y;
                    if (c0246w2 != null) {
                        c0246w2.m604m();
                    }
                }
                if (zM4105l || !gestureDetectionService.m4112s()) {
                    C0343q2 c0343q2 = gestureDetectionService.f6821z;
                    if (c0343q2 != null) {
                        c0343q2.m816m();
                    }
                } else {
                    C0343q2 c0343q3 = gestureDetectionService.f6821z;
                    if (c0343q3 != null) {
                        c0343q3.m823v();
                    }
                }
                if (zM4105l || !gestureDetectionService.m4108o("action_orb")) {
                    C0340q c0340q = gestureDetectionService.f6743C;
                    if (c0340q != null) {
                        c0340q.m791c();
                    }
                } else {
                    C0340q c0340q2 = gestureDetectionService.f6743C;
                    if (c0340q2 != null) {
                        c0340q2.m796h(new C0265b(c0340q2, i5));
                    }
                }
                if (zM4105l || !gestureDetectionService.m4108o("clipboard")) {
                    C0291g0 c0291g0 = gestureDetectionService.f6745D;
                    if (c0291g0 != null) {
                        c0291g0.m664b(true);
                        FrameLayout frameLayout = c0291g0.f1177h;
                        if (frameLayout != null) {
                            try {
                                c0291g0.f1172c.removeView(frameLayout);
                                break;
                            } catch (Exception unused) {
                            }
                        }
                        c0291g0.f1177h = null;
                    }
                } else {
                    C0291g0 c0291g1 = gestureDetectionService.f6745D;
                    if (c0291g1 != null) {
                        c0291g1.m667e();
                    }
                }
                C0357u0 c0357u0 = gestureDetectionService.f6747E;
                if (c0357u0 != null) {
                    c0357u0.m843c(zM4105l);
                }
                if (zM4105l) {
                    C0230S1 c0230s1 = gestureDetectionService.f6739A;
                    if (c0230s1 != null) {
                        c0230s1.m550c();
                    }
                    ComponentCallbacks2C0314k3 componentCallbacks2C0314k3 = gestureDetectionService.f6741B;
                    if (componentCallbacks2C0314k3 != null) {
                        componentCallbacks2C0314k3.m679b(false);
                    }
                    C0279d3 c0279d3 = gestureDetectionService.f6749F;
                    if (c0279d3 != null) {
                        c0279d3.m656s();
                    }
                } else {
                    C0230S1 c0230s2 = gestureDetectionService.f6739A;
                    if (c0230s2 != null) {
                        c0230s2.m553g();
                    }
                    ComponentCallbacks2C0314k3 componentCallbacks2C0314k4 = gestureDetectionService.f6741B;
                    if (componentCallbacks2C0314k4 != null) {
                        componentCallbacks2C0314k4.m680c();
                    }
                    C0279d3 c0279d4 = gestureDetectionService.f6749F;
                    if (c0279d4 != null) {
                        c0279d4.m632C();
                    }
                }
                if (!zM4105l && gestureDetectionService.m4108o("camera_toolkit")) {
                    z4 = true;
                }
                boolean zM4106m = gestureDetectionService.m4106m(GestureDetectionService.m4089f());
                C0244W c0244wM4368w = C0244W.f925i.m4368w(gestureDetectionService);
                if (z4 && zM4106m) {
                    c0244wM4368w.m591f();
                } else {
                    c0244wM4368w.m590e();
                }
                break;
            case 1:
                gestureDetectionService.m4104k(gestureDetectionService.f6820y0, true);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                boolean z6 = GestureDetectionService.f6735O0;
                gestureDetectionService.m4099d(false);
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                boolean z7 = GestureDetectionService.f6735O0;
                gestureDetectionService.m4099d(false);
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                Log.d("GestureDetection", "Refreshing overlays after 250ms keyguard dismiss delay.");
                gestureDetectionService.m4117x();
                WindowManager windowManager = AbstractC0225R0.f807a;
                new Handler(Looper.getMainLooper()).post(new RunnableC0185H(gestureDetectionService, 3));
                WindowManager windowManager2 = AbstractC0262a1.f1031a;
                new Handler(Looper.getMainLooper()).post(new RunnableC0185H(gestureDetectionService, 8));
                AppWidgetHost appWidgetHost = C0337p1.f1581a;
                C0337p1.m736C(gestureDetectionService);
                gestureDetectionService.f6760K0 = null;
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                boolean z8 = GestureDetectionService.f6735O0;
                gestureDetectionService.m4099d(true);
                break;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                Log.d("GestureDetection", "Significant motion triggered. Resuming sensors.");
                GestureDetectionService.m4088a(gestureDetectionService);
                break;
            default:
                Log.d("GestureDetection", "Tilt detector triggered. Resuming sensors.");
                GestureDetectionService.m4088a(gestureDetectionService);
                break;
        }
    }
}
