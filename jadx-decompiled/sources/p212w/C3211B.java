package p212w;

import java.util.List;
import p035H.C0667H;
import p045J0.C0905a;
import p087T.C1355c;
import p111a.AbstractC1541a;
import p156j3.C2358u;
import p163l0.AbstractC2517d;
import p177o0.AbstractC2624G;
import p177o0.InterfaceC2658x;
import p177o0.InterfaceC2659y;
import p177o0.InterfaceC2660z;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: w.B */
/* JADX INFO: loaded from: classes.dex */
public final class C3211B implements InterfaceC2658x, InterfaceC3238y {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3214a f10926a;

    /* JADX INFO: renamed from: b */
    public final C1355c f10927b;

    public C3211B(InterfaceC3214a interfaceC3214a, C1355c c1355c) {
        this.f10926a = interfaceC3214a;
        this.f10927b = c1355c;
    }

    @Override // p177o0.InterfaceC2658x
    /* JADX INFO: renamed from: a */
    public final InterfaceC2659y mo65a(InterfaceC2660z interfaceC2660z, List list, long j4) {
        return AbstractC2517d.m4920m(this, C0905a.m1699j(j4), C0905a.m1698i(j4), C0905a.m1697h(j4), C0905a.m1696g(j4), interfaceC2660z.mo1702K(this.f10926a.mo1777a()), interfaceC2660z, list, new AbstractC2624G[list.size()], list.size());
    }

    @Override // p212w.InterfaceC3238y
    /* JADX INFO: renamed from: b */
    public final int mo5814b(AbstractC2624G abstractC2624G) {
        return abstractC2624G.f8986j;
    }

    @Override // p212w.InterfaceC3238y
    /* JADX INFO: renamed from: c */
    public final long mo5815c(int i4, int i5, int i6, boolean z4) {
        if (!z4) {
            return AbstractC1541a.m2822d(i4, i5, 0, i6);
        }
        int iMin = Math.min(i4, 262142);
        int iMin2 = i5 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i5, 262142);
        int iM2835o = AbstractC1541a.m2835o(iMin2 == Integer.MAX_VALUE ? iMin : iMin2);
        return AbstractC1541a.m2822d(iMin, iMin2, Math.min(iM2835o, 0), i6 != Integer.MAX_VALUE ? Math.min(iM2835o, i6) : Integer.MAX_VALUE);
    }

    @Override // p212w.InterfaceC3238y
    /* JADX INFO: renamed from: d */
    public final void mo5816d(int i4, InterfaceC2660z interfaceC2660z, int[] iArr, int[] iArr2) {
        this.f10926a.mo1778b(interfaceC2660z, i4, iArr, interfaceC2660z.getLayoutDirection(), iArr2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p212w.InterfaceC3238y
    /* JADX INFO: renamed from: e */
    public final InterfaceC2659y mo5817e(AbstractC2624G[] abstractC2624GArr, InterfaceC2660z interfaceC2660z, int[] iArr, int i4, int i5) {
        return interfaceC2660z.mo5110p0(i4, i5, C2358u.f8137i, new C0667H(abstractC2624GArr, this, i5, iArr, 3));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3211B)) {
            return false;
        }
        C3211B c3211b = (C3211B) obj;
        return AbstractC3284h.m5894a(this.f10926a, c3211b.f10926a) && this.f10927b.equals(c3211b.f10927b);
    }

    @Override // p212w.InterfaceC3238y
    /* JADX INFO: renamed from: f */
    public final int mo5818f(AbstractC2624G abstractC2624G) {
        return abstractC2624G.f8985i;
    }

    public final int hashCode() {
        return Float.hashCode(this.f10927b.f4893a) + (this.f10926a.hashCode() * 31);
    }

    public final String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.f10926a + ", verticalAlignment=" + this.f10927b + ')';
    }
}
