package p055L1;

import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import p156j3.C2357t;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: L1.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1016b {
    /* JADX INFO: renamed from: a */
    public static int m1874a(SidecarDeviceState sidecarDeviceState) {
        AbstractC3284h.m5898e(sidecarDeviceState, "sidecarDeviceState");
        try {
            try {
                return sidecarDeviceState.posture;
            } catch (NoSuchFieldError unused) {
                Object objInvoke = SidecarDeviceState.class.getMethod("getPosture", null).invoke(sidecarDeviceState, null);
                AbstractC3284h.m5896c(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                return ((Integer) objInvoke).intValue();
            }
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m1875b(SidecarDeviceState sidecarDeviceState) {
        AbstractC3284h.m5898e(sidecarDeviceState, "sidecarDeviceState");
        int iM1874a = m1874a(sidecarDeviceState);
        if (iM1874a < 0 || iM1874a > 4) {
            return 0;
        }
        return iM1874a;
    }

    /* JADX INFO: renamed from: c */
    public static List m1876c(SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
        C2357t c2357t = C2357t.f8136i;
        AbstractC3284h.m5898e(sidecarWindowLayoutInfo, "info");
        try {
            try {
                List list = sidecarWindowLayoutInfo.displayFeatures;
                return list == null ? c2357t : list;
            } catch (NoSuchFieldError unused) {
                Object objInvoke = SidecarWindowLayoutInfo.class.getMethod("getDisplayFeatures", null).invoke(sidecarWindowLayoutInfo, null);
                AbstractC3284h.m5896c(objInvoke, "null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>");
                return (List) objInvoke;
            }
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m1877d(SidecarDeviceState sidecarDeviceState, int i4) {
        try {
            try {
                sidecarDeviceState.posture = i4;
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
        } catch (NoSuchFieldError unused2) {
            SidecarDeviceState.class.getMethod("setPosture", Integer.TYPE).invoke(sidecarDeviceState, Integer.valueOf(i4));
        }
    }
}
