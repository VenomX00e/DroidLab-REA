package p212w;

import java.util.List;
import p045J0.C0905a;
import p087T.C1356d;
import p156j3.C2358u;
import p177o0.AbstractC2624G;
import p177o0.InterfaceC2657w;
import p177o0.InterfaceC2658x;
import p177o0.InterfaceC2659y;
import p177o0.InterfaceC2660z;
import p216w3.C3293q;

/* JADX INFO: renamed from: w.o */
/* JADX INFO: loaded from: classes.dex */
public final class C3228o implements InterfaceC2658x {

    /* JADX INFO: renamed from: a */
    public final C1356d f10967a;

    /* JADX INFO: renamed from: b */
    public final boolean f10968b;

    public C3228o(C1356d c1356d, boolean z4) {
        this.f10967a = c1356d;
        this.f10968b = z4;
    }

    @Override // p177o0.InterfaceC2658x
    /* JADX INFO: renamed from: a */
    public final InterfaceC2659y mo65a(InterfaceC2660z interfaceC2660z, List list, long j4) {
        long j5;
        long jM1690a;
        boolean zIsEmpty = list.isEmpty();
        C2358u c2358u = C2358u.f8137i;
        if (zIsEmpty) {
            return interfaceC2660z.mo5110p0(C0905a.m1699j(j4), C0905a.m1698i(j4), c2358u, C3223j.f10947l);
        }
        if (this.f10968b) {
            j5 = j4;
            jM1690a = j5;
        } else {
            j5 = j4;
            jM1690a = C0905a.m1690a(j5, 0, 0);
        }
        if (list.size() == 1) {
            InterfaceC2657w interfaceC2657w = (InterfaceC2657w) list.get(0);
            interfaceC2657w.mo5088f();
            AbstractC2624G abstractC2624GMo5123d = interfaceC2657w.mo5123d(jM1690a);
            int iMax = Math.max(C0905a.m1699j(j5), abstractC2624GMo5123d.f8985i);
            int iMax2 = Math.max(C0905a.m1698i(j5), abstractC2624GMo5123d.f8986j);
            return interfaceC2660z.mo5110p0(iMax, iMax2, c2358u, new C3226m(abstractC2624GMo5123d, interfaceC2657w, interfaceC2660z, iMax, iMax2, this));
        }
        AbstractC2624G[] abstractC2624GArr = new AbstractC2624G[list.size()];
        C3293q c3293q = new C3293q();
        c3293q.f11162i = C0905a.m1699j(j4);
        C3293q c3293q2 = new C3293q();
        c3293q2.f11162i = C0905a.m1698i(j4);
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            InterfaceC2657w interfaceC2657w2 = (InterfaceC2657w) list.get(i4);
            interfaceC2657w2.mo5088f();
            AbstractC2624G abstractC2624GMo5123d2 = interfaceC2657w2.mo5123d(jM1690a);
            abstractC2624GArr[i4] = abstractC2624GMo5123d2;
            c3293q.f11162i = Math.max(c3293q.f11162i, abstractC2624GMo5123d2.f8985i);
            c3293q2.f11162i = Math.max(c3293q2.f11162i, abstractC2624GMo5123d2.f8986j);
        }
        return interfaceC2660z.mo5110p0(c3293q.f11162i, c3293q2.f11162i, c2358u, new C3227n(abstractC2624GArr, list, interfaceC2660z, c3293q, c3293q2, this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3228o)) {
            return false;
        }
        C3228o c3228o = (C3228o) obj;
        return this.f10967a.equals(c3228o.f10967a) && this.f10968b == c3228o.f10968b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f10968b) + (this.f10967a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxMeasurePolicy(alignment=" + this.f10967a + ", propagateMinConstraints=" + this.f10968b + ')';
    }
}
