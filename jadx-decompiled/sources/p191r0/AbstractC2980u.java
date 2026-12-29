package p191r0;

import android.R;
import p119b1.C1828c;
import p119b1.C1833h;
import p213w0.AbstractC3247h;
import p213w0.C3240a;
import p213w0.C3252m;

/* JADX INFO: renamed from: r0.u */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2980u {
    /* JADX INFO: renamed from: a */
    public static final void m5684a(C1833h c1833h, C3252m c3252m) {
        if (AbstractC2905H.m5563e(c3252m)) {
            Object obj = c3252m.f11039d.f11031i.get(AbstractC3247h.f11011g);
            if (obj == null) {
                obj = null;
            }
            C3240a c3240a = (C3240a) obj;
            if (c3240a != null) {
                c1833h.m3736b(new C1828c(null, R.id.accessibilityActionSetProgress, c3240a.f10994a, null));
            }
        }
    }
}
