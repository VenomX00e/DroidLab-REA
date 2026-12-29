package p101X;

import p003A2.C0020c;
import p011C0.C0058e;
import p035H.C0758y0;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p087T.AbstractC1363k;
import p156j3.AbstractC2350m;
import p186q0.AbstractC2739D;
import p186q0.C2738C;
import p186q0.InterfaceC2764b0;
import p186q0.InterfaceC2783l;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: X.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1446b extends AbstractC1363k implements InterfaceC2764b0, InterfaceC1445a, InterfaceC2783l {

    /* JADX INFO: renamed from: v */
    public final C1447c f5081v;

    /* JADX INFO: renamed from: w */
    public boolean f5082w;

    /* JADX INFO: renamed from: x */
    public final C0058e f5083x;

    public C1446b(C1447c c1447c, C0058e c0058e) {
        this.f5081v = c1447c;
        this.f5083x = c0058e;
        c1447c.f5084i = this;
    }

    /* JADX INFO: renamed from: C0 */
    public final void m2545C0() {
        this.f5082w = false;
        this.f5081v.f5085j = null;
        AbstractC2739D.m5289m(this);
    }

    @Override // p186q0.InterfaceC2764b0
    /* JADX INFO: renamed from: H */
    public final void mo2546H() {
        m2545C0();
    }

    @Override // p101X.InterfaceC1445a
    /* JADX INFO: renamed from: a */
    public final InterfaceC0906b mo2543a() {
        return AbstractC2739D.m5296t(this).f9335x;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [v3.c, w3.i] */
    @Override // p186q0.InterfaceC2783l
    /* JADX INFO: renamed from: b */
    public final void mo138b(C2738C c2738c) {
        boolean z4 = this.f5082w;
        C1447c c1447c = this.f5081v;
        if (!z4) {
            c1447c.f5085j = null;
            AbstractC2739D.m5293q(this, new C0758y0(this, 2, c1447c));
            if (c1447c.f5085j == null) {
                AbstractC2350m.m4567E("DrawResult not defined, did you forget to call onDraw?");
                throw null;
            }
            this.f5082w = true;
        }
        C0020c c0020c = c1447c.f5085j;
        AbstractC3284h.m5895b(c0020c);
        ((AbstractC3285i) c0020c.f43j).mo64h(c2738c);
    }

    @Override // p101X.InterfaceC1445a
    /* JADX INFO: renamed from: c */
    public final long mo2544c() {
        return AbstractC3457a.m6027V(AbstractC2739D.m5294r(this, 128).f8987k);
    }

    @Override // p186q0.InterfaceC2783l
    /* JADX INFO: renamed from: g0 */
    public final void mo2547g0() {
        m2545C0();
    }

    @Override // p101X.InterfaceC1445a
    public final EnumC0914j getLayoutDirection() {
        return AbstractC2739D.m5296t(this).f9336y;
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: v0 */
    public final void mo2423v0() {
    }
}
