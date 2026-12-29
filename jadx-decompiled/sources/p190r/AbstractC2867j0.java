package p190r;

import p011C0.C0058e;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0721g;
import p035H.C0733m;
import p035H.C0741q;
import p110Z2.C1522a;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: r.j0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2867j0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f9816a = 0;

    static {
        AbstractC2686a.m5178H(C2865i0.f9813j);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [v3.c, w3.i] */
    /* JADX WARN: Type inference failed for: r5v5, types: [v3.c, w3.i] */
    /* JADX INFO: renamed from: a */
    public static final C2847Z m5508a(C2861g0 c2861g0, C2871l0 c2871l0, String str, C0741q c0741q, int i4, int i5) {
        C2846Y c2846y;
        if ((i5 & 2) != 0) {
            str = "DeferredAnimation";
        }
        boolean zM1465g = c0741q.m1465g(c2861g0);
        Object objM1438J = c0741q.m1438J();
        Object obj = C0733m.f2959a;
        if (zM1465g || objM1438J == obj) {
            objM1438J = new C2847Z(c2861g0, c2871l0, str);
            c0741q.m1457b0(objM1438J);
        }
        C2847Z c2847z = (C2847Z) objM1438J;
        boolean zM1465g2 = c0741q.m1465g(c2861g0) | c0741q.m1467i(c2847z);
        Object objM1438J2 = c0741q.m1438J();
        if (zM1465g2 || objM1438J2 == obj) {
            objM1438J2 = new C0721g(c2861g0, 13, c2847z);
            c0741q.m1457b0(objM1438J2);
        }
        C0713d.m1383c(c2847z, (InterfaceC3204c) objM1438J2, c0741q);
        if (c2861g0.m5496f() && (c2846y = (C2846Y) c2847z.f9718b.getValue()) != null) {
            C2861g0 c2861g1 = c2847z.f9719c;
            c2846y.f9713i.m5473e(c2846y.f9715k.mo64h(c2861g1.m5495e().mo5220b()), c2846y.f9715k.mo64h(c2861g1.m5495e().mo5221c()), (InterfaceC2890z) c2846y.f9714j.mo64h(c2861g1.m5495e()));
        }
        return c2847z;
    }

    /* JADX INFO: renamed from: b */
    public static final C2861g0 m5509b(Object obj, String str, C0741q c0741q, int i4) {
        Object objM1438J = c0741q.m1438J();
        C0702Z c0702z = C0733m.f2959a;
        if (objM1438J == c0702z) {
            objM1438J = new C2861g0(new C1522a(23, obj), null, str);
            c0741q.m1457b0(objM1438J);
        }
        C2861g0 c2861g0 = (C2861g0) objM1438J;
        c2861g0.m5491a(obj, c0741q, (i4 & 8) | 48 | (i4 & 14));
        Object objM1438J2 = c0741q.m1438J();
        if (objM1438J2 == c0702z) {
            objM1438J2 = new C0058e(18, c2861g0);
            c0741q.m1457b0(objM1438J2);
        }
        C0713d.m1383c(c2861g0, (InterfaceC3204c) objM1438J2, c0741q);
        return c2861g0;
    }
}
