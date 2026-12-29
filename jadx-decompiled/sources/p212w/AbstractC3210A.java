package p212w;

import p035H.C0733m;
import p035H.C0741q;
import p087T.C1353a;
import p087T.C1355c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: w.A */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3210A {

    /* JADX INFO: renamed from: a */
    public static final C3211B f10925a = new C3211B(AbstractC3220g.f10938a, C1353a.f4886r);

    /* JADX INFO: renamed from: a */
    public static final C3211B m5813a(InterfaceC3214a interfaceC3214a, C1355c c1355c, C0741q c0741q, int i4) {
        if (AbstractC3284h.m5894a(interfaceC3214a, AbstractC3220g.f10938a) && c1355c.equals(C1353a.f4886r)) {
            c0741q.m1446S(-849081669);
            c0741q.m1476r(false);
            return f10925a;
        }
        c0741q.m1446S(-849030798);
        boolean z4 = true;
        boolean z5 = (((i4 & 14) ^ 6) > 4 && c0741q.m1465g(interfaceC3214a)) || (i4 & 6) == 4;
        if ((((i4 & 112) ^ 48) <= 32 || !c0741q.m1465g(c1355c)) && (i4 & 48) != 32) {
            z4 = false;
        }
        boolean z6 = z5 | z4;
        Object objM1438J = c0741q.m1438J();
        if (z6 || objM1438J == C0733m.f2959a) {
            objM1438J = new C3211B(interfaceC3214a, c1355c);
            c0741q.m1457b0(objM1438J);
        }
        C3211B c3211b = (C3211B) objM1438J;
        c0741q.m1476r(false);
        return c3211b;
    }
}
