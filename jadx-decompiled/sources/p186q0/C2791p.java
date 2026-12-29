package p186q0;

import p044J.C0902d;
import p177o0.AbstractC2624G;
import p177o0.C2643i;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: q0.p */
/* JADX INFO: loaded from: classes.dex */
public final class C2791p extends AbstractC2748M {
    @Override // p186q0.AbstractC2747L
    /* JADX INFO: renamed from: a0 */
    public final int mo5330a0(C2643i c2643i) {
        C2742G c2742g = this.f9432s.f9491s.f9310D.f9418s;
        AbstractC3284h.m5895b(c2742g);
        C2737B c2737b = c2742g.f9371x;
        C2744I c2744i = c2742g.f9360E;
        if (c2744i.f9402c == 2) {
            c2737b.f9341d = true;
            if (c2737b.f9339b) {
                c2744i.f9407h = true;
                c2744i.f9408i = true;
            }
        } else {
            c2737b.f9342e = true;
        }
        C2791p c2791p = c2742g.mo5309i().f9563Q;
        if (c2791p != null) {
            c2791p.f9428o = true;
        }
        c2742g.mo5311n();
        C2791p c2791p2 = c2742g.mo5309i().f9563Q;
        if (c2791p2 != null) {
            c2791p2.f9428o = false;
        }
        Integer num = (Integer) c2737b.f9344g.get(c2643i);
        int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.f9437x.put(c2643i, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    @Override // p177o0.InterfaceC2657w
    /* JADX INFO: renamed from: d */
    public final AbstractC2624G mo5123d(long j4) {
        m5087X(j4);
        AbstractC2760Z abstractC2760Z = this.f9432s;
        C0902d c0902dM5261u = abstractC2760Z.f9491s.m5261u();
        int i4 = c0902dM5261u.f3519k;
        if (i4 > 0) {
            Object[] objArr = c0902dM5261u.f3517i;
            int i5 = 0;
            do {
                C2742G c2742g = ((C2736A) objArr[i5]).f9310D.f9418s;
                AbstractC3284h.m5895b(c2742g);
                c2742g.f9364q = 3;
                i5++;
            } while (i5 < i4);
        }
        C2736A c2736a = abstractC2760Z.f9491s;
        AbstractC2748M.m5341u0(this, c2736a.f9334w.mo65a(this, c2736a.m5252l(), j4));
        return this;
    }

    @Override // p186q0.AbstractC2748M
    /* JADX INFO: renamed from: v0 */
    public final void mo5342v0() {
        C2742G c2742g = this.f9432s.f9491s.f9310D.f9418s;
        AbstractC3284h.m5895b(c2742g);
        c2742g.m5306e0();
    }
}
