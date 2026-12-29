package p185q;

import p011C0.C0058e;
import p035H.C0733m;
import p035H.C0741q;
import p035H.InterfaceC0706a1;
import p112a0.C1574r;
import p118b0.AbstractC1809c;
import p190r.AbstractC2860g;
import p190r.AbstractC2873m0;
import p190r.C2869k0;
import p190r.C2871l0;

/* JADX INFO: renamed from: q.M */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2701M {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC0706a1 m5218a(long j4, C2869k0 c2869k0, String str, C0741q c0741q) {
        boolean zM1465g = c0741q.m1465g(C1574r.m2990f(j4));
        Object objM1438J = c0741q.m1438J();
        if (zM1465g || objM1438J == C0733m.f2959a) {
            AbstractC1809c abstractC1809cM2990f = C1574r.m2990f(j4);
            C2712c c2712c = C2712c.f9219m;
            C0058e c0058e = new C0058e(15, abstractC1809cM2990f);
            C2871l0 c2871l0 = AbstractC2873m0.f9837a;
            C2871l0 c2871l1 = new C2871l0(c2712c, c0058e);
            c0741q.m1457b0(c2871l1);
            objM1438J = c2871l1;
        }
        return AbstractC2860g.m5490b(new C1574r(j4), (C2871l0) objM1438J, c2869k0, null, str, null, c0741q, 24960, 8);
    }
}
