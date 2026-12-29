package p212w;

import p035H.C0733m;
import p035H.C0741q;
import p087T.C1353a;
import p087T.C1354b;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: w.q */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3230q {

    /* JADX INFO: renamed from: a */
    public static final C3232s f10969a = new C3232s(AbstractC3220g.f10939b, C1353a.f4889u);

    /* JADX INFO: renamed from: a */
    public static final C3232s m5831a(InterfaceC3218e interfaceC3218e, C1354b c1354b, C0741q c0741q, int i4) {
        if (AbstractC3284h.m5894a(interfaceC3218e, AbstractC3220g.f10939b) && c1354b.equals(C1353a.f4889u)) {
            c0741q.m1446S(345962472);
            c0741q.m1476r(false);
            return f10969a;
        }
        c0741q.m1446S(346016319);
        boolean z4 = true;
        boolean z5 = (((i4 & 14) ^ 6) > 4 && c0741q.m1465g(interfaceC3218e)) || (i4 & 6) == 4;
        if ((((i4 & 112) ^ 48) <= 32 || !c0741q.m1465g(c1354b)) && (i4 & 48) != 32) {
            z4 = false;
        }
        boolean z6 = z5 | z4;
        Object objM1438J = c0741q.m1438J();
        if (z6 || objM1438J == C0733m.f2959a) {
            objM1438J = new C3232s(interfaceC3218e, c1354b);
            c0741q.m1457b0(objM1438J);
        }
        C3232s c3232s = (C3232s) objM1438J;
        c0741q.m1476r(false);
        return c3232s;
    }
}
