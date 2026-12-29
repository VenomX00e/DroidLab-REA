package p191r0;

import android.R;
import java.util.LinkedHashMap;
import p119b1.C1828c;
import p119b1.C1833h;
import p213w0.AbstractC3247h;
import p213w0.C3240a;
import p213w0.C3252m;

/* JADX INFO: renamed from: r0.v */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2982v {
    /* JADX INFO: renamed from: a */
    public static final void m5689a(C1833h c1833h, C3252m c3252m) {
        boolean zM5563e = AbstractC2905H.m5563e(c3252m);
        LinkedHashMap linkedHashMap = c3252m.f11039d.f11031i;
        if (zM5563e) {
            Object obj = linkedHashMap.get(AbstractC3247h.f11026v);
            if (obj == null) {
                obj = null;
            }
            C3240a c3240a = (C3240a) obj;
            if (c3240a != null) {
                c1833h.m3736b(new C1828c(null, R.id.accessibilityActionPageUp, c3240a.f10994a, null));
            }
            Object obj2 = linkedHashMap.get(AbstractC3247h.f11028x);
            if (obj2 == null) {
                obj2 = null;
            }
            C3240a c3240a2 = (C3240a) obj2;
            if (c3240a2 != null) {
                c1833h.m3736b(new C1828c(null, R.id.accessibilityActionPageDown, c3240a2.f10994a, null));
            }
            Object obj3 = linkedHashMap.get(AbstractC3247h.f11027w);
            if (obj3 == null) {
                obj3 = null;
            }
            C3240a c3240a3 = (C3240a) obj3;
            if (c3240a3 != null) {
                c1833h.m3736b(new C1828c(null, R.id.accessibilityActionPageLeft, c3240a3.f10994a, null));
            }
            Object obj4 = linkedHashMap.get(AbstractC3247h.f11029y);
            if (obj4 == null) {
                obj4 = null;
            }
            C3240a c3240a4 = (C3240a) obj4;
            if (c3240a4 != null) {
                c1833h.m3736b(new C1828c(null, R.id.accessibilityActionPageRight, c3240a4.f10994a, null));
            }
        }
    }
}
