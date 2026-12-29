package p191r0;

import java.util.List;
import p176o.AbstractC2602k;
import p176o.C2610s;
import p176o.C2611t;
import p213w0.C3248i;
import p213w0.C3252m;

/* JADX INFO: renamed from: r0.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2985w0 {

    /* JADX INFO: renamed from: a */
    public final C3248i f10280a;

    /* JADX INFO: renamed from: b */
    public final C2611t f10281b;

    public C2985w0(C3252m c3252m, C2610s c2610s) {
        this.f10280a = c3252m.f11039d;
        int[] iArr = AbstractC2602k.f8913a;
        this.f10281b = new C2611t();
        List listM5837h = C3252m.m5837h(c3252m, 4);
        int size = listM5837h.size();
        for (int i4 = 0; i4 < size; i4++) {
            C3252m c3252m2 = (C3252m) listM5837h.get(i4);
            if (c2610s.m5041b(c3252m2.f11042g)) {
                this.f10281b.m5048a(c3252m2.f11042g);
            }
        }
    }
}
