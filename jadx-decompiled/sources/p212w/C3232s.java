package p212w;

import java.util.List;
import p045J0.C0905a;
import p087T.C1354b;
import p111a.AbstractC1541a;
import p156j3.C2358u;
import p163l0.AbstractC2517d;
import p177o0.AbstractC2624G;
import p177o0.InterfaceC2658x;
import p177o0.InterfaceC2659y;
import p177o0.InterfaceC2660z;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: w.s */
/* JADX INFO: loaded from: classes.dex */
public final class C3232s implements InterfaceC2658x, InterfaceC3238y {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3218e f10975a;

    /* JADX INFO: renamed from: b */
    public final C1354b f10976b;

    public C3232s(InterfaceC3218e interfaceC3218e, C1354b c1354b) {
        this.f10975a = interfaceC3218e;
        this.f10976b = c1354b;
    }

    @Override // p177o0.InterfaceC2658x
    /* JADX INFO: renamed from: a */
    public final InterfaceC2659y mo65a(InterfaceC2660z interfaceC2660z, List list, long j4) {
        return AbstractC2517d.m4920m(this, C0905a.m1698i(j4), C0905a.m1699j(j4), C0905a.m1696g(j4), C0905a.m1697h(j4), interfaceC2660z.mo1702K(this.f10975a.mo1777a()), interfaceC2660z, list, new AbstractC2624G[list.size()], list.size());
    }

    @Override // p212w.InterfaceC3238y
    /* JADX INFO: renamed from: b */
    public final int mo5814b(AbstractC2624G abstractC2624G) {
        return abstractC2624G.f8985i;
    }

    @Override // p212w.InterfaceC3238y
    /* JADX INFO: renamed from: c */
    public final long mo5815c(int i4, int i5, int i6, boolean z4) {
        if (!z4) {
            return AbstractC1541a.m2822d(0, i6, i4, i5);
        }
        int iMin = Math.min(i4, 262142);
        int iMin2 = i5 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i5, 262142);
        int iM2835o = AbstractC1541a.m2835o(iMin2 == Integer.MAX_VALUE ? iMin : iMin2);
        return AbstractC1541a.m2822d(Math.min(iM2835o, 0), i6 != Integer.MAX_VALUE ? Math.min(iM2835o, i6) : Integer.MAX_VALUE, iMin, iMin2);
    }

    @Override // p212w.InterfaceC3238y
    /* JADX INFO: renamed from: d */
    public final void mo5816d(int i4, InterfaceC2660z interfaceC2660z, int[] iArr, int[] iArr2) {
        this.f10975a.mo1779c(i4, interfaceC2660z, iArr, iArr2);
    }

    @Override // p212w.InterfaceC3238y
    /* JADX INFO: renamed from: e */
    public final InterfaceC2659y mo5817e(AbstractC2624G[] abstractC2624GArr, InterfaceC2660z interfaceC2660z, int[] iArr, int i4, int i5) {
        return interfaceC2660z.mo5110p0(i5, i4, C2358u.f8137i, new C3231r(abstractC2624GArr, this, i5, interfaceC2660z, iArr));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3232s)) {
            return false;
        }
        C3232s c3232s = (C3232s) obj;
        return AbstractC3284h.m5894a(this.f10975a, c3232s.f10975a) && this.f10976b.equals(c3232s.f10976b);
    }

    @Override // p212w.InterfaceC3238y
    /* JADX INFO: renamed from: f */
    public final int mo5818f(AbstractC2624G abstractC2624G) {
        return abstractC2624G.f8986j;
    }

    public final int hashCode() {
        return Float.hashCode(this.f10976b.f4892a) + (this.f10975a.hashCode() * 31);
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.f10975a + ", horizontalAlignment=" + this.f10976b + ')';
    }
}
