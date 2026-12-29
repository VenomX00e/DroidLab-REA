package p039I;

import p035H.C0666G0;
import p035H.C0678M0;
import p035H.C0713d;
import p035H.C0751v;
import p035H.C0752v0;
import p162l.C2488j0;

/* JADX INFO: renamed from: I.x */
/* JADX INFO: loaded from: classes.dex */
public final class C0817x extends AbstractC0791C {

    /* JADX INFO: renamed from: c */
    public static final C0817x f3226c = new C0817x(1, 0, 2);

    @Override // p039I.AbstractC0791C
    /* JADX INFO: renamed from: a */
    public final void mo1572a(C0792D c0792d, C2488j0 c2488j0, C0678M0 c0678m0, C0751v c0751v) {
        int iM1576b = c0792d.m1576b(0);
        int iM1339o = c0678m0.m1339o();
        int i4 = c0678m0.f2847v;
        int iM1318E = c0678m0.m1318E(c0678m0.f2827b, c0678m0.m1340p(i4));
        int iM1331f = c0678m0.m1331f(c0678m0.f2827b, c0678m0.m1340p(i4 + 1));
        for (int iMax = Math.max(iM1318E, iM1331f - iM1576b); iMax < iM1331f; iMax++) {
            Object obj = c0678m0.f2828c[c0678m0.m1332g(iMax)];
            if (obj instanceof C0666G0) {
                c0751v.m1496h(((C0666G0) obj).f2783a, iM1339o - iMax, -1, -1);
            } else if (obj instanceof C0752v0) {
                ((C0752v0) obj).m1503d();
            }
        }
        C0713d.m1374L(iM1576b > 0);
        int i5 = c0678m0.f2847v;
        int iM1318E2 = c0678m0.m1318E(c0678m0.f2827b, c0678m0.m1340p(i5));
        int iM1331f2 = c0678m0.m1331f(c0678m0.f2827b, c0678m0.m1340p(i5 + 1)) - iM1576b;
        C0713d.m1374L(iM1331f2 >= iM1318E2);
        c0678m0.m1316C(iM1331f2, iM1576b, i5);
        int i6 = c0678m0.f2834i;
        if (i6 >= iM1318E2) {
            c0678m0.f2834i = i6 - iM1576b;
        }
    }

    @Override // p039I.AbstractC0791C
    /* JADX INFO: renamed from: b */
    public final String mo1573b(int i4) {
        return i4 == 0 ? "count" : super.mo1573b(i4);
    }
}
