package p177o0;

import p045J0.C0911g;
import p107Z.C1506c;
import p107Z.C1507d;
import p156j3.AbstractC2350m;
import p183p2.AbstractC2686a;
import p186q0.AbstractC2748M;
import p186q0.AbstractC2760Z;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: o0.v */
/* JADX INFO: loaded from: classes.dex */
public final class C2656v implements InterfaceC2644j {

    /* JADX INFO: renamed from: i */
    public final AbstractC2748M f9062i;

    public C2656v(AbstractC2748M abstractC2748M) {
        this.f9062i = abstractC2748M;
    }

    @Override // p177o0.InterfaceC2644j
    /* JADX INFO: renamed from: C */
    public final boolean mo5104C() {
        return this.f9062i.f9432s.mo5369G0().f4914u;
    }

    @Override // p177o0.InterfaceC2644j
    /* JADX INFO: renamed from: G */
    public final long mo5105G() {
        AbstractC2748M abstractC2748M = this.f9062i;
        return AbstractC3457a.m6040e(abstractC2748M.f8985i, abstractC2748M.f8986j);
    }

    /* JADX INFO: renamed from: a */
    public final long m5122a(InterfaceC2644j interfaceC2644j, long j4) {
        boolean z4 = interfaceC2644j instanceof C2656v;
        AbstractC2748M abstractC2748M = this.f9062i;
        if (!z4) {
            AbstractC2748M abstractC2748MM5102g = AbstractC2639e.m5102g(abstractC2748M);
            long jM5122a = m5122a(abstractC2748MM5102g.f9435v, j4);
            AbstractC2760Z abstractC2760Z = abstractC2748MM5102g.f9432s;
            abstractC2760Z.getClass();
            return C1506c.m2726h(jM5122a, abstractC2760Z.m5377O0(interfaceC2644j, 0L));
        }
        AbstractC2748M abstractC2748M2 = ((C2656v) interfaceC2644j).f9062i;
        AbstractC2760Z abstractC2760Z2 = abstractC2748M2.f9432s;
        abstractC2760Z2.m5379Q0();
        AbstractC2748M abstractC2748MMo5367E0 = abstractC2748M.f9432s.m5365C0(abstractC2760Z2).mo5367E0();
        if (abstractC2748MMo5367E0 != null) {
            long jM1715b = C0911g.m1715b(C0911g.m1716c(abstractC2748M2.m5344x0(abstractC2748MMo5367E0, false), (((long) Math.round(C1506c.m2723e(j4))) & 4294967295L) | (((long) Math.round(C1506c.m2722d(j4))) << 32)), abstractC2748M.m5344x0(abstractC2748MMo5367E0, false));
            return AbstractC2686a.m5193e((int) (jM1715b >> 32), (int) (jM1715b & 4294967295L));
        }
        AbstractC2748M abstractC2748MM5102g2 = AbstractC2639e.m5102g(abstractC2748M2);
        long jM1716c = C0911g.m1716c(C0911g.m1716c(abstractC2748M2.m5344x0(abstractC2748MM5102g2, false), abstractC2748MM5102g2.f9433t), (((long) Math.round(C1506c.m2723e(j4))) & 4294967295L) | (((long) Math.round(C1506c.m2722d(j4))) << 32));
        AbstractC2748M abstractC2748MM5102g3 = AbstractC2639e.m5102g(abstractC2748M);
        long jM1715b2 = C0911g.m1715b(jM1716c, C0911g.m1716c(abstractC2748M.m5344x0(abstractC2748MM5102g3, false), abstractC2748MM5102g3.f9433t));
        long jM5193e = AbstractC2686a.m5193e((int) (jM1715b2 >> 32), (int) (jM1715b2 & 4294967295L));
        AbstractC2760Z abstractC2760Z3 = abstractC2748MM5102g3.f9432s.f9493u;
        AbstractC3284h.m5895b(abstractC2760Z3);
        AbstractC2760Z abstractC2760Z4 = abstractC2748MM5102g2.f9432s.f9493u;
        AbstractC3284h.m5895b(abstractC2760Z4);
        return abstractC2760Z3.m5377O0(abstractC2760Z4, jM5193e);
    }

    @Override // p177o0.InterfaceC2644j
    /* JADX INFO: renamed from: e */
    public final long mo5106e(long j4) {
        AbstractC2748M abstractC2748M = this.f9062i;
        AbstractC2760Z abstractC2760Z = abstractC2748M.f9432s;
        AbstractC2748M abstractC2748MM5102g = AbstractC2639e.m5102g(abstractC2748M);
        return abstractC2760Z.mo5106e(C1506c.m2726h(j4, C1506c.m2725g(m5122a(abstractC2748MM5102g.f9435v, 0L), abstractC2748M.f9432s.m5377O0(abstractC2748MM5102g.f9432s, 0L))));
    }

    @Override // p177o0.InterfaceC2644j
    /* JADX INFO: renamed from: h */
    public final InterfaceC2644j mo5107h() {
        AbstractC2748M abstractC2748MMo5367E0;
        if (!mo5104C()) {
            AbstractC2350m.m4566D("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        AbstractC2760Z abstractC2760Z = ((AbstractC2760Z) this.f9062i.f9432s.f9491s.f9309C.f3044d).f9493u;
        if (abstractC2760Z == null || (abstractC2748MMo5367E0 = abstractC2760Z.mo5367E0()) == null) {
            return null;
        }
        return abstractC2748MMo5367E0.f9435v;
    }

    @Override // p177o0.InterfaceC2644j
    /* JADX INFO: renamed from: j */
    public final C1507d mo5108j(InterfaceC2644j interfaceC2644j, boolean z4) {
        return this.f9062i.f9432s.mo5108j(interfaceC2644j, z4);
    }
}
