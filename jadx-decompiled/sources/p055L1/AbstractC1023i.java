package p055L1;

import android.content.Context;
import android.text.TextUtils;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarProvider;
import p019D3.AbstractC0388i;
import p027F1.C0465h;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: L1.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1023i {
    /* JADX INFO: renamed from: a */
    public static SidecarInterface m1887a(Context context) {
        AbstractC3284h.m5898e(context, "context");
        return SidecarProvider.getSidecarImpl(context.getApplicationContext());
    }

    /* JADX INFO: renamed from: b */
    public static C0465h m1888b() {
        try {
            String apiVersion = SidecarProvider.getApiVersion();
            if (TextUtils.isEmpty(apiVersion)) {
                return null;
            }
            C0465h c0465h = C0465h.f2189n;
            return AbstractC0388i.m914M(apiVersion);
        } catch (NoClassDefFoundError | UnsupportedOperationException unused) {
            return null;
        }
    }
}
