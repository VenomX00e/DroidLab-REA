package p186q0;

import p011C0.C0058e;
import p026F0.C0450e;
import p044J.C0902d;
import p045J0.C0905a;
import p045J0.C0911g;
import p106Y2.AbstractC1489d;
import p156j3.AbstractC2350m;
import p177o0.AbstractC2624G;
import p177o0.InterfaceC2657w;
import p190r.AbstractC2864i;
import p191r0.C2974r;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: q0.G */
/* JADX INFO: loaded from: classes.dex */
public final class C2742G extends AbstractC2624G implements InterfaceC2657w, InterfaceC2761a, InterfaceC2752Q {

    /* JADX INFO: renamed from: A */
    public boolean f9356A;

    /* JADX INFO: renamed from: C */
    public Object f9358C;

    /* JADX INFO: renamed from: D */
    public boolean f9359D;

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ C2744I f9360E;

    /* JADX INFO: renamed from: n */
    public boolean f9361n;

    /* JADX INFO: renamed from: r */
    public boolean f9365r;

    /* JADX INFO: renamed from: s */
    public boolean f9366s;

    /* JADX INFO: renamed from: t */
    public C0905a f9367t;

    /* JADX INFO: renamed from: v */
    public InterfaceC3204c f9369v;

    /* JADX INFO: renamed from: w */
    public boolean f9370w;

    /* JADX INFO: renamed from: o */
    public int f9362o = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: p */
    public int f9363p = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: q */
    public int f9364q = 3;

    /* JADX INFO: renamed from: u */
    public long f9368u = 0;

    /* JADX INFO: renamed from: x */
    public final C2737B f9371x = new C2737B(this, 1);

    /* JADX INFO: renamed from: y */
    public final C0902d f9372y = new C0902d(new C2742G[16]);

    /* JADX INFO: renamed from: z */
    public boolean f9373z = true;

    /* JADX INFO: renamed from: B */
    public boolean f9357B = true;

    public C2742G(C2744I c2744i) {
        this.f9360E = c2744i;
        this.f9358C = c2744i.f9417r.f9397x;
    }

    @Override // p186q0.InterfaceC2752Q
    /* JADX INFO: renamed from: H */
    public final void mo5300H() {
        C2744I c2744i = this.f9360E;
        if (Boolean.FALSE.equals(c2744i.m5321a().mo5367E0() != null ? Boolean.FALSE : null)) {
            return;
        }
        c2744i.m5321a().mo5367E0();
    }

    @Override // p186q0.InterfaceC2761a
    /* JADX INFO: renamed from: M */
    public final void mo5301M() {
        C2736A.m5222N(this.f9360E.f9400a, false, 7);
    }

    @Override // p177o0.AbstractC2624G
    /* JADX INFO: renamed from: T */
    public final void mo5085T(long j4, float f, InterfaceC3204c interfaceC3204c) {
        m5307f0(j4, interfaceC3204c);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m5302a0() {
        boolean z4 = this.f9370w;
        this.f9370w = true;
        C2744I c2744i = this.f9360E;
        if (!z4 && c2744i.f9406g) {
            C2736A.m5222N(c2744i.f9400a, true, 6);
        }
        C0902d c0902dM5261u = c2744i.f9400a.m5261u();
        int i4 = c0902dM5261u.f3519k;
        if (i4 > 0) {
            Object[] objArr = c0902dM5261u.f3517i;
            int i5 = 0;
            do {
                C2736A c2736a = (C2736A) objArr[i5];
                C2742G c2742g = c2736a.f9310D.f9418s;
                if (c2742g == null) {
                    throw new IllegalArgumentException("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
                }
                if (c2742g.f9363p != Integer.MAX_VALUE) {
                    c2742g.m5302a0();
                    C2736A.m5224Q(c2736a);
                }
                i5++;
            } while (i5 < i4);
        }
    }

    @Override // p186q0.InterfaceC2761a
    /* JADX INFO: renamed from: b */
    public final C2737B mo5303b() {
        return this.f9371x;
    }

    /* JADX INFO: renamed from: b0 */
    public final void m5304b0() {
        if (this.f9370w) {
            int i4 = 0;
            this.f9370w = false;
            C0902d c0902dM5261u = this.f9360E.f9400a.m5261u();
            int i5 = c0902dM5261u.f3519k;
            if (i5 > 0) {
                Object[] objArr = c0902dM5261u.f3517i;
                do {
                    C2742G c2742g = ((C2736A) objArr[i4]).f9310D.f9418s;
                    AbstractC3284h.m5895b(c2742g);
                    c2742g.m5304b0();
                    i4++;
                } while (i4 < i5);
            }
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m5305c0() {
        C0902d c0902dM5261u;
        int i4;
        C2744I c2744i = this.f9360E;
        if (c2744i.f9416q <= 0 || (i4 = (c0902dM5261u = c2744i.f9400a.m5261u()).f3519k) <= 0) {
            return;
        }
        Object[] objArr = c0902dM5261u.f3517i;
        int i5 = 0;
        do {
            C2736A c2736a = (C2736A) objArr[i5];
            C2744I c2744i2 = c2736a.f9310D;
            if ((c2744i2.f9414o || c2744i2.f9415p) && !c2744i2.f9407h) {
                c2736a.m5237M(false);
            }
            C2742G c2742g = c2744i2.f9418s;
            if (c2742g != null) {
                c2742g.m5305c0();
            }
            i5++;
        } while (i5 < i4);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    @Override // p177o0.InterfaceC2657w
    /* JADX INFO: renamed from: d */
    public final AbstractC2624G mo5123d(long j4) {
        C2744I c2744i = this.f9360E;
        C2736A c2736a = c2744i.f9400a;
        C2736A c2736a2 = c2744i.f9400a;
        C2736A c2736aM5257q = c2736a.m5257q();
        int i4 = 2;
        if ((c2736aM5257q != null ? c2736aM5257q.f9310D.f9402c : 0) == 2) {
            c2744i.f9401b = false;
        } else {
            C2736A c2736aM5257q2 = c2736a2.m5257q();
            if ((c2736aM5257q2 != null ? c2736aM5257q2.f9310D.f9402c : 0) == 4) {
                c2744i.f9401b = false;
            }
        }
        C2736A c2736aM5257q3 = c2736a2.m5257q();
        if (c2736aM5257q3 != null) {
            C2744I c2744i2 = c2736aM5257q3.f9310D;
            if (this.f9364q != 3 && !c2736a2.f9308B) {
                AbstractC2350m.m4566D("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                throw null;
            }
            int iM5506d = AbstractC2864i.m5506d(c2744i2.f9402c);
            if (iM5506d == 0 || iM5506d == 1) {
                i4 = 1;
            } else if (iM5506d != 2 && iM5506d != 3) {
                throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(AbstractC1489d.m2675y(c2744i2.f9402c)));
            }
            this.f9364q = i4;
        } else {
            this.f9364q = 3;
        }
        if (c2736a2.f9318L == 3) {
            c2736a2.m5246f();
        }
        m5308g0(j4);
        return this;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m5306e0() {
        C2744I c2744i;
        int i4;
        this.f9359D = true;
        C2736A c2736aM5257q = this.f9360E.f9400a.m5257q();
        if (!this.f9370w) {
            m5302a0();
            if (this.f9361n && c2736aM5257q != null) {
                c2736aM5257q.m5237M(false);
            }
        }
        if (c2736aM5257q == null) {
            this.f9363p = 0;
        } else if (!this.f9361n && ((i4 = (c2744i = c2736aM5257q.f9310D).f9402c) == 3 || i4 == 4)) {
            if (this.f9363p != Integer.MAX_VALUE) {
                AbstractC2350m.m4566D("Place was called on a node which was placed already");
                throw null;
            }
            int i5 = c2744i.f9409j;
            this.f9363p = i5;
            c2744i.f9409j = i5 + 1;
        }
        mo5311n();
    }

    @Override // p177o0.AbstractC2624G, p177o0.InterfaceC2657w
    /* JADX INFO: renamed from: f */
    public final Object mo5088f() {
        return this.f9358C;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m5307f0(long j4, InterfaceC3204c interfaceC3204c) {
        C2744I c2744i = this.f9360E;
        C2736A c2736a = c2744i.f9400a;
        C2736A c2736a2 = c2744i.f9400a;
        if (c2736a.f9317K) {
            AbstractC2350m.m4565C("place is called on a deactivated node");
            throw null;
        }
        c2744i.f9402c = 4;
        this.f9365r = true;
        this.f9359D = false;
        if (!C0911g.m1714a(j4, this.f9368u)) {
            if (c2744i.f9415p || c2744i.f9414o) {
                c2744i.f9407h = true;
            }
            m5305c0();
        }
        InterfaceC2772f0 interfaceC2772f0M5298v = AbstractC2739D.m5298v(c2736a2);
        if (c2744i.f9407h || !this.f9370w) {
            c2744i.m5326f(false);
            this.f9371x.f9342e = false;
            C2776h0 snapshotObserver = ((C2974r) interfaceC2772f0M5298v).getSnapshotObserver();
            C2741F c2741f = new C2741F(c2744i, interfaceC2772f0M5298v, j4);
            snapshotObserver.getClass();
            if (c2736a2.f9322k != null) {
                snapshotObserver.m5420a(c2736a2, snapshotObserver.f9539g, c2741f);
            } else {
                snapshotObserver.m5420a(c2736a2, snapshotObserver.f9538f, c2741f);
            }
        } else {
            AbstractC2748M abstractC2748MMo5367E0 = c2744i.m5321a().mo5367E0();
            AbstractC3284h.m5895b(abstractC2748MMo5367E0);
            abstractC2748MMo5367E0.m5343w0(C0911g.m1716c(j4, abstractC2748MMo5367E0.f8989m));
            m5306e0();
        }
        this.f9368u = j4;
        this.f9369v = interfaceC3204c;
        c2744i.f9402c = 5;
    }

    /* JADX INFO: renamed from: g0 */
    public final boolean m5308g0(long j4) {
        C2744I c2744i = this.f9360E;
        C2736A c2736a = c2744i.f9400a;
        C2736A c2736a2 = c2744i.f9400a;
        if (c2736a.f9317K) {
            AbstractC2350m.m4565C("measure is called on a deactivated node");
            throw null;
        }
        C2736A c2736aM5257q = c2736a.m5257q();
        c2736a2.f9308B = c2736a2.f9308B || (c2736aM5257q != null && c2736aM5257q.f9308B);
        if (!c2736a2.f9310D.f9406g) {
            C0905a c0905a = this.f9367t;
            if (c0905a == null ? false : C0905a.m1691b(c0905a.f3531a, j4)) {
                InterfaceC2772f0 interfaceC2772f0 = c2736a2.f9328q;
                if (interfaceC2772f0 != null) {
                    ((C2974r) interfaceC2772f0).m5667k(c2736a2, true);
                }
                c2736a2.m5239R();
                return false;
            }
        }
        this.f9367t = new C0905a(j4);
        m5087X(j4);
        this.f9371x.f9341d = false;
        C0902d c0902dM5261u = c2736a2.m5261u();
        int i4 = c0902dM5261u.f3519k;
        if (i4 > 0) {
            Object[] objArr = c0902dM5261u.f3517i;
            int i5 = 0;
            do {
                C2742G c2742g = ((C2736A) objArr[i5]).f9310D.f9418s;
                AbstractC3284h.m5895b(c2742g);
                c2742g.f9371x.getClass();
                i5++;
            } while (i5 < i4);
        }
        long jM6040e = this.f9366s ? this.f8987k : AbstractC3457a.m6040e(Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.f9366s = true;
        AbstractC2748M abstractC2748MMo5367E0 = c2744i.m5321a().mo5367E0();
        if (!(abstractC2748MMo5367E0 != null)) {
            AbstractC2350m.m4566D("Lookahead result from lookaheadRemeasure cannot be null");
            throw null;
        }
        c2744i.f9402c = 2;
        c2744i.f9406g = false;
        C2776h0 snapshotObserver = ((C2974r) AbstractC2739D.m5298v(c2736a2)).getSnapshotObserver();
        C0450e c0450e = new C0450e(c2744i, j4, 1);
        snapshotObserver.getClass();
        if (c2736a2.f9322k != null) {
            snapshotObserver.m5420a(c2736a2, snapshotObserver.f9534b, c0450e);
        } else {
            snapshotObserver.m5420a(c2736a2, snapshotObserver.f9535c, c0450e);
        }
        c2744i.f9407h = true;
        c2744i.f9408i = true;
        if (AbstractC2739D.m5292p(c2736a2)) {
            c2744i.f9404e = true;
            c2744i.f9405f = true;
        } else {
            c2744i.f9403d = true;
        }
        c2744i.f9402c = 5;
        m5086W(AbstractC3457a.m6040e(abstractC2748MMo5367E0.f8985i, abstractC2748MMo5367E0.f8986j));
        return (((int) (jM6040e >> 32)) == abstractC2748MMo5367E0.f8985i && ((int) (4294967295L & jM6040e)) == abstractC2748MMo5367E0.f8986j) ? false : true;
    }

    @Override // p186q0.InterfaceC2761a
    /* JADX INFO: renamed from: i */
    public final C2793q mo5309i() {
        return (C2793q) this.f9360E.f9400a.f9309C.f3043c;
    }

    @Override // p186q0.InterfaceC2761a
    /* JADX INFO: renamed from: l */
    public final InterfaceC2761a mo5310l() {
        C2744I c2744i;
        C2736A c2736aM5257q = this.f9360E.f9400a.m5257q();
        if (c2736aM5257q == null || (c2744i = c2736aM5257q.f9310D) == null) {
            return null;
        }
        return c2744i.f9418s;
    }

    @Override // p186q0.InterfaceC2761a
    /* JADX INFO: renamed from: n */
    public final void mo5311n() {
        C0902d c0902dM5261u;
        int i4;
        this.f9356A = true;
        C2737B c2737b = this.f9371x;
        c2737b.m5274h();
        C2744I c2744i = this.f9360E;
        boolean z4 = c2744i.f9407h;
        C2736A c2736a = c2744i.f9400a;
        if (z4 && (i4 = (c0902dM5261u = c2736a.m5261u()).f3519k) > 0) {
            Object[] objArr = c0902dM5261u.f3517i;
            int i5 = 0;
            do {
                C2736A c2736a2 = (C2736A) objArr[i5];
                C2744I c2744i2 = c2736a2.f9310D;
                if (c2744i2.f9406g && c2736a2.m5256p() == 1) {
                    C2742G c2742g = c2744i2.f9418s;
                    AbstractC3284h.m5895b(c2742g);
                    C2742G c2742g2 = c2744i2.f9418s;
                    C0905a c0905a = c2742g2 != null ? c2742g2.f9367t : null;
                    AbstractC3284h.m5895b(c0905a);
                    if (c2742g.m5308g0(c0905a.f3531a)) {
                        C2736A.m5222N(c2736a, false, 7);
                    }
                }
                i5++;
            } while (i5 < i4);
        }
        C2791p c2791p = mo5309i().f9563Q;
        AbstractC3284h.m5895b(c2791p);
        if (c2744i.f9408i || (!c2791p.f9428o && c2744i.f9407h)) {
            c2744i.f9407h = false;
            int i6 = c2744i.f9402c;
            c2744i.f9402c = 4;
            InterfaceC2772f0 interfaceC2772f0M5298v = AbstractC2739D.m5298v(c2736a);
            c2744i.m5327g(false);
            C2776h0 snapshotObserver = ((C2974r) interfaceC2772f0M5298v).getSnapshotObserver();
            C2740E c2740e = new C2740E(this, c2791p, c2744i, 0);
            snapshotObserver.getClass();
            if (c2736a.f9322k != null) {
                snapshotObserver.m5420a(c2736a, snapshotObserver.f9540h, c2740e);
            } else {
                snapshotObserver.m5420a(c2736a, snapshotObserver.f9537e, c2740e);
            }
            c2744i.f9402c = i6;
            if (c2744i.f9414o && c2791p.f9428o) {
                requestLayout();
            }
            c2744i.f9408i = false;
        }
        if (c2737b.f9339b && c2737b.m5271e()) {
            c2737b.m5273g();
        }
        this.f9356A = false;
    }

    @Override // p186q0.InterfaceC2761a
    public final void requestLayout() {
        this.f9360E.f9400a.m5237M(false);
    }

    @Override // p186q0.InterfaceC2761a
    /* JADX INFO: renamed from: v */
    public final boolean mo5312v() {
        return this.f9370w;
    }

    @Override // p186q0.InterfaceC2761a
    /* JADX INFO: renamed from: x */
    public final void mo5313x(C0058e c0058e) {
        C0902d c0902dM5261u = this.f9360E.f9400a.m5261u();
        int i4 = c0902dM5261u.f3519k;
        if (i4 > 0) {
            Object[] objArr = c0902dM5261u.f3517i;
            int i5 = 0;
            do {
                C2742G c2742g = ((C2736A) objArr[i5]).f9310D.f9418s;
                AbstractC3284h.m5895b(c2742g);
                c0058e.mo64h(c2742g);
                i5++;
            } while (i5 < i4);
        }
    }
}
