package p186q0;

import p045J0.C0905a;
import p177o0.AbstractC2624G;
import p177o0.C2643i;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: q0.u */
/* JADX INFO: loaded from: classes.dex */
public final class C2798u extends AbstractC2748M {

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ C2799v f9569y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2798u(C2799v c2799v) {
        super(c2799v);
        this.f9569y = c2799v;
    }

    @Override // p186q0.AbstractC2747L
    /* JADX INFO: renamed from: a0 */
    public final int mo5330a0(C2643i c2643i) {
        int iM5279c = AbstractC2739D.m5279c(this, c2643i);
        this.f9437x.put(c2643i, Integer.valueOf(iM5279c));
        return iM5279c;
    }

    @Override // p177o0.InterfaceC2657w
    /* JADX INFO: renamed from: d */
    public final AbstractC2624G mo5123d(long j4) {
        m5087X(j4);
        new C0905a(j4);
        C2799v c2799v = this.f9569y;
        InterfaceC2797t interfaceC2797t = c2799v.f9571P;
        AbstractC2760Z abstractC2760Z = c2799v.f9492t;
        AbstractC3284h.m5895b(abstractC2760Z);
        AbstractC2748M abstractC2748MMo5367E0 = abstractC2760Z.mo5367E0();
        AbstractC3284h.m5895b(abstractC2748MMo5367E0);
        AbstractC2748M.m5341u0(this, interfaceC2797t.mo139v(this, abstractC2748MMo5367E0, j4));
        return this;
    }
}
