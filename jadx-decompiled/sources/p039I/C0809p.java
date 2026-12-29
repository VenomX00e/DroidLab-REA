package p039I;

import java.util.ArrayList;
import p035H.C0678M0;
import p035H.C0710c;
import p035H.C0713d;
import p035H.C0751v;
import p156j3.AbstractC2348k;
import p162l.C2488j0;

/* JADX INFO: renamed from: I.p */
/* JADX INFO: loaded from: classes.dex */
public final class C0809p extends AbstractC0791C {

    /* JADX INFO: renamed from: c */
    public static final C0809p f3218c = new C0809p(1, 0, 2);

    @Override // p039I.AbstractC0791C
    /* JADX INFO: renamed from: a */
    public final void mo1572a(C0792D c0792d, C2488j0 c2488j0, C0678M0 c0678m0, C0751v c0751v) throws Throwable {
        C0710c c0710c;
        int iM1328c;
        int iM1576b = c0792d.m1576b(0);
        Throwable th = null;
        if (c0678m0.f2839n != 0) {
            C0713d.m1401u("Cannot move a group while inserting");
            throw null;
        }
        if (iM1576b < 0) {
            C0713d.m1401u("Parameter offset is out of bounds");
            throw null;
        }
        if (iM1576b == 0) {
            return;
        }
        int i4 = c0678m0.f2845t;
        int i5 = c0678m0.f2847v;
        int i6 = c0678m0.f2846u;
        int i7 = i4;
        while (iM1576b > 0) {
            i7 += c0678m0.f2827b[(c0678m0.m1340p(i7) * 5) + 3];
            if (i7 > i6) {
                C0713d.m1401u("Parameter offset is out of bounds");
                throw null;
            }
            iM1576b--;
        }
        int i8 = c0678m0.f2827b[(c0678m0.m1340p(i7) * 5) + 3];
        int iM1331f = c0678m0.m1331f(c0678m0.f2827b, c0678m0.m1340p(c0678m0.f2845t));
        int iM1331f2 = c0678m0.m1331f(c0678m0.f2827b, c0678m0.m1340p(i7));
        int i9 = i7 + i8;
        int iM1331f3 = c0678m0.m1331f(c0678m0.f2827b, c0678m0.m1340p(i9));
        int i10 = iM1331f3 - iM1331f2;
        c0678m0.m1343s(i10, Math.max(c0678m0.f2845t - 1, 0));
        c0678m0.m1342r(i8);
        int[] iArr = c0678m0.f2827b;
        int iM1340p = c0678m0.m1340p(i9) * 5;
        AbstractC2348k.m4532n0(c0678m0.m1340p(i4) * 5, iM1340p, (i8 * 5) + iM1340p, iArr, iArr);
        if (i10 > 0) {
            Object[] objArr = c0678m0.f2828c;
            AbstractC2348k.m4533o0(objArr, objArr, iM1331f, c0678m0.m1332g(iM1331f2 + i10), c0678m0.m1332g(iM1331f3 + i10));
        }
        int i11 = iM1331f2 + i10;
        int i12 = i11 - iM1331f;
        int i13 = c0678m0.f2836k;
        int i14 = c0678m0.f2837l;
        int length = c0678m0.f2828c.length;
        int i15 = c0678m0.f2838m;
        int i16 = i4 + i8;
        int i17 = i4;
        while (i17 < i16) {
            Throwable th2 = th;
            int iM1340p2 = c0678m0.m1340p(i17);
            int i18 = i17;
            int i19 = i12;
            iArr[(iM1340p2 * 5) + 4] = C0678M0.m1313h(C0678M0.m1313h(c0678m0.m1331f(iArr, iM1340p2) - i12, i15 < iM1340p2 ? 0 : i13, i14, length), c0678m0.f2836k, c0678m0.f2837l, c0678m0.f2828c.length);
            i17 = i18 + 1;
            th = th2;
            i12 = i19;
            i13 = i13;
        }
        Throwable th3 = th;
        int i20 = i9 + i8;
        int iM1338n = c0678m0.m1338n();
        int iM1393m = C0713d.m1393m(c0678m0.f2829d, i9, iM1338n);
        ArrayList arrayList = new ArrayList();
        if (iM1393m >= 0) {
            while (iM1393m < c0678m0.f2829d.size() && (iM1328c = c0678m0.m1328c((c0710c = (C0710c) c0678m0.f2829d.get(iM1393m)))) >= i9 && iM1328c < i20) {
                arrayList.add(c0710c);
                c0678m0.f2829d.remove(iM1393m);
            }
        }
        int i21 = i4 - i9;
        int size = arrayList.size();
        for (int i22 = 0; i22 < size; i22++) {
            C0710c c0710c2 = (C0710c) arrayList.get(i22);
            int iM1328c2 = c0678m0.m1328c(c0710c2) + i21;
            if (iM1328c2 >= c0678m0.f2832g) {
                c0710c2.f2924a = -(iM1338n - iM1328c2);
            } else {
                c0710c2.f2924a = iM1328c2;
            }
            c0678m0.f2829d.add(C0713d.m1393m(c0678m0.f2829d, iM1328c2, iM1338n), c0710c2);
        }
        if (c0678m0.m1315B(i9, i8)) {
            C0713d.m1401u("Unexpectedly removed anchors");
            throw th3;
        }
        c0678m0.m1336l(i5, c0678m0.f2846u, i4);
        if (i10 > 0) {
            c0678m0.m1316C(i11, i10, i9 - 1);
        }
    }

    @Override // p039I.AbstractC0791C
    /* JADX INFO: renamed from: b */
    public final String mo1573b(int i4) {
        return i4 == 0 ? "offset" : super.mo1573b(i4);
    }
}
