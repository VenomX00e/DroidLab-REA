package p039I;

import java.util.ArrayList;
import p035H.C0666G0;
import p035H.C0678M0;
import p035H.C0710c;
import p035H.C0713d;
import p035H.C0751v;
import p162l.C2488j0;

/* JADX INFO: renamed from: I.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0798e extends AbstractC0791C {

    /* JADX INFO: renamed from: c */
    public static final C0798e f3203c = new C0798e(0, 2, 1);

    @Override // p039I.AbstractC0791C
    /* JADX INFO: renamed from: a */
    public final void mo1572a(C0792D c0792d, C2488j0 c2488j0, C0678M0 c0678m0, C0751v c0751v) {
        C0710c c0710c = (C0710c) c0792d.m1577c(0);
        Object objM1577c = c0792d.m1577c(1);
        if (objM1577c instanceof C0666G0) {
            ((ArrayList) c0751v.f3043c).add(((C0666G0) objM1577c).f2783a);
        }
        if (c0678m0.f2839n != 0) {
            C0713d.m1401u("Can only append a slot if not current inserting");
            throw null;
        }
        int i4 = c0678m0.f2834i;
        int i5 = c0678m0.f2835j;
        int iM1328c = c0678m0.m1328c(c0710c);
        int iM1331f = c0678m0.m1331f(c0678m0.f2827b, c0678m0.m1340p(iM1328c + 1));
        c0678m0.f2834i = iM1331f;
        c0678m0.f2835j = iM1331f;
        c0678m0.m1343s(1, iM1328c);
        if (i4 >= iM1331f) {
            i4++;
            i5++;
        }
        c0678m0.f2828c[iM1331f] = objM1577c;
        c0678m0.f2834i = i4;
        c0678m0.f2835j = i5;
    }

    @Override // p039I.AbstractC0791C
    /* JADX INFO: renamed from: c */
    public final String mo1574c(int i4) {
        if (i4 == 0) {
            return "anchor";
        }
        return i4 == 1 ? "value" : super.mo1574c(i4);
    }
}
