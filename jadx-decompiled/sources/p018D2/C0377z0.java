package p018D2;

import android.content.Context;
import android.hardware.camera2.CameraManager;
import p005B.AbstractC0025a;
import p029F3.AbstractC0557E;
import p029F3.AbstractC0624y;
import p029F3.C0601l0;
import p029F3.C0603m0;
import p053K3.C0983c;
import p061M3.C1090e;
import p163l0.AbstractC2517d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0377z0 {

    /* JADX INFO: renamed from: a */
    public static C0601l0 f1888a;

    /* JADX INFO: renamed from: b */
    public static final C0983c f1889b;

    static {
        C1090e c1090e = AbstractC0557E.f2515a;
        C0603m0 c0603m0M1200c = AbstractC0624y.m1200c();
        c1090e.getClass();
        f1889b = AbstractC0624y.m1199b(AbstractC2517d.m4923p(c1090e, c0603m0M1200c));
    }

    /* JADX INFO: renamed from: a */
    public static final void m887a(CameraManager cameraManager, String str, boolean z4) {
        try {
            cameraManager.setTorchMode(str, z4);
        } catch (Exception e2) {
            AbstractC0025a.m53o("setTorchMode failed: ", e2.getMessage(), "DroidLab:FlashNotif");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m888b(Context context, String str, boolean z4) {
        AbstractC3284h.m5898e(context, "context");
        C0601l0 c0601l0 = f1888a;
        if (c0601l0 != null) {
            c0601l0.mo1112a(null);
        }
        f1888a = AbstractC0624y.m1215r(f1889b, null, new C0373y0(z4, context, str, null), 3);
    }
}
