package p186q0;

import java.util.List;
import p010C.C0051g;
import p011C0.C0058e;
import p035H.C0751v;
import p035H.C0758y0;
import p044J.C0899a;
import p044J.C0902d;
import p045J0.C0905a;
import p045J0.C0911g;
import p045J0.C0913i;
import p106Y2.AbstractC1489d;
import p156j3.AbstractC2350m;
import p177o0.AbstractC2623F;
import p177o0.AbstractC2624G;
import p177o0.InterfaceC2657w;
import p190r.AbstractC2864i;
import p191r0.C2974r;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: q0.H */
/* JADX INFO: loaded from: classes.dex */
public final class C2743H extends AbstractC2624G implements InterfaceC2657w, InterfaceC2761a, InterfaceC2752Q {

    /* JADX INFO: renamed from: D */
    public boolean f9377D;

    /* JADX INFO: renamed from: F */
    public float f9379F;

    /* JADX INFO: renamed from: G */
    public boolean f9380G;

    /* JADX INFO: renamed from: H */
    public InterfaceC3204c f9381H;

    /* JADX INFO: renamed from: J */
    public float f9383J;

    /* JADX INFO: renamed from: K */
    public final C0758y0 f9384K;

    /* JADX INFO: renamed from: L */
    public boolean f9385L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C2744I f9386M;

    /* JADX INFO: renamed from: n */
    public boolean f9387n;

    /* JADX INFO: renamed from: q */
    public boolean f9390q;

    /* JADX INFO: renamed from: r */
    public boolean f9391r;

    /* JADX INFO: renamed from: u */
    public InterfaceC3204c f9394u;

    /* JADX INFO: renamed from: v */
    public float f9395v;

    /* JADX INFO: renamed from: x */
    public Object f9397x;

    /* JADX INFO: renamed from: y */
    public boolean f9398y;

    /* JADX INFO: renamed from: z */
    public boolean f9399z;

    /* JADX INFO: renamed from: o */
    public int f9388o = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: p */
    public int f9389p = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: s */
    public int f9392s = 3;

    /* JADX INFO: renamed from: t */
    public long f9393t = 0;

    /* JADX INFO: renamed from: w */
    public boolean f9396w = true;

    /* JADX INFO: renamed from: A */
    public final C2737B f9374A = new C2737B(this, 0);

    /* JADX INFO: renamed from: B */
    public final C0902d f9375B = new C0902d(new C2743H[16]);

    /* JADX INFO: renamed from: C */
    public boolean f9376C = true;

    /* JADX INFO: renamed from: E */
    public final C0051g f9378E = new C0051g(22, this);

    /* JADX INFO: renamed from: I */
    public long f9382I = 0;

    public C2743H(C2744I c2744i) {
        this.f9386M = c2744i;
        this.f9384K = new C0758y0(c2744i, 6, this);
    }

    @Override // p186q0.InterfaceC2752Q
    /* JADX INFO: renamed from: H */
    public final void mo5300H() {
        this.f9386M.m5321a().getClass();
    }

    @Override // p186q0.InterfaceC2761a
    /* JADX INFO: renamed from: M */
    public final void mo5301M() {
        C2736A.m5223P(this.f9386M.f9400a, false, 7);
    }

    @Override // p177o0.AbstractC2624G
    /* JADX INFO: renamed from: T */
    public final void mo5085T(long j4, float f, InterfaceC3204c interfaceC3204c) {
        AbstractC2623F placementScope;
        C2744I c2744i = this.f9386M;
        C2736A c2736a = c2744i.f9400a;
        this.f9399z = true;
        if (!C0911g.m1714a(j4, this.f9393t) || this.f9385L) {
            if (c2744i.f9412m || c2744i.f9411l || this.f9385L) {
                c2744i.f9404e = true;
                this.f9385L = false;
            }
            m5317e0();
        }
        if (AbstractC2739D.m5292p(c2736a)) {
            AbstractC2760Z abstractC2760Z = c2744i.m5321a().f9493u;
            if (abstractC2760Z == null || (placementScope = abstractC2760Z.f9429p) == null) {
                placementScope = ((C2974r) AbstractC2739D.m5298v(c2736a)).getPlacementScope();
            }
            C2742G c2742g = c2744i.f9418s;
            AbstractC3284h.m5895b(c2742g);
            C2736A c2736aM5257q = c2736a.m5257q();
            if (c2736aM5257q != null) {
                c2736aM5257q.f9310D.f9409j = 0;
            }
            c2742g.f9363p = Integer.MAX_VALUE;
            AbstractC2623F.m5076d(placementScope, c2742g, (int) (j4 >> 32), (int) (4294967295L & j4));
        }
        C2742G c2742g2 = c2744i.f9418s;
        if (c2742g2 == null || c2742g2.f9365r) {
            m5319g0(j4, f, interfaceC3204c);
        } else {
            AbstractC2350m.m4566D("Error: Placement happened before lookahead.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final List m5314a0() {
        C2736A c2736a = this.f9386M.f9400a;
        c2736a.m5243V();
        boolean z4 = this.f9376C;
        C0902d c0902d = this.f9375B;
        if (!z4) {
            return c0902d.m1679g();
        }
        C0902d c0902dM5261u = c2736a.m5261u();
        int i4 = c0902dM5261u.f3519k;
        if (i4 > 0) {
            Object[] objArr = c0902dM5261u.f3517i;
            int i5 = 0;
            do {
                C2736A c2736a2 = (C2736A) objArr[i5];
                if (c0902d.f3519k <= i5) {
                    c0902d.m1675c(c2736a2.f9310D.f9417r);
                } else {
                    C2743H c2743h = c2736a2.f9310D.f9417r;
                    Object[] objArr2 = c0902d.f3517i;
                    Object obj = objArr2[i5];
                    objArr2[i5] = c2743h;
                }
                i5++;
            } while (i5 < i4);
        }
        c0902d.m1688p(((C0899a) c2736a.m5253m()).f3511i.f3519k, c0902d.f3519k);
        this.f9376C = false;
        return c0902d.m1679g();
    }

    @Override // p186q0.InterfaceC2761a
    /* JADX INFO: renamed from: b */
    public final C2737B mo5303b() {
        return this.f9374A;
    }

    /* JADX INFO: renamed from: b0 */
    public final void m5315b0() {
        boolean z4 = this.f9398y;
        this.f9398y = true;
        C2736A c2736a = this.f9386M.f9400a;
        if (!z4) {
            C2744I c2744i = c2736a.f9310D;
            if (c2744i.f9403d) {
                C2736A.m5223P(c2736a, true, 6);
            } else if (c2744i.f9406g) {
                C2736A.m5222N(c2736a, true, 6);
            }
        }
        C0751v c0751v = c2736a.f9309C;
        AbstractC2760Z abstractC2760Z = ((C2793q) c0751v.f3043c).f9492t;
        for (AbstractC2760Z abstractC2760Z2 = (AbstractC2760Z) c0751v.f3044d; !AbstractC3284h.m5894a(abstractC2760Z2, abstractC2760Z) && abstractC2760Z2 != null; abstractC2760Z2 = abstractC2760Z2.f9492t) {
            if (abstractC2760Z2.f9489J) {
                abstractC2760Z2.m5375M0();
            }
        }
        C0902d c0902dM5261u = c2736a.m5261u();
        int i4 = c0902dM5261u.f3519k;
        if (i4 > 0) {
            Object[] objArr = c0902dM5261u.f3517i;
            int i5 = 0;
            do {
                C2736A c2736a2 = (C2736A) objArr[i5];
                if (c2736a2.m5258r() != Integer.MAX_VALUE) {
                    c2736a2.f9310D.f9417r.m5315b0();
                    C2736A.m5224Q(c2736a2);
                }
                i5++;
            } while (i5 < i4);
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m5316c0() {
        C2736A c2736a = this.f9386M.f9400a;
        if (this.f9398y) {
            int i4 = 0;
            this.f9398y = false;
            C0751v c0751v = c2736a.f9309C;
            AbstractC2760Z abstractC2760Z = ((C2793q) c0751v.f3043c).f9492t;
            for (AbstractC2760Z abstractC2760Z2 = (AbstractC2760Z) c0751v.f3044d; !AbstractC3284h.m5894a(abstractC2760Z2, abstractC2760Z) && abstractC2760Z2 != null; abstractC2760Z2 = abstractC2760Z2.f9492t) {
                if (abstractC2760Z2.f9490K != null) {
                    abstractC2760Z2.m5388Z0(null, false);
                    abstractC2760Z2.f9491s.m5238O(false);
                }
            }
            C0902d c0902dM5261u = c2736a.m5261u();
            int i5 = c0902dM5261u.f3519k;
            if (i5 > 0) {
                Object[] objArr = c0902dM5261u.f3517i;
                do {
                    ((C2736A) objArr[i4]).f9310D.f9417r.m5316c0();
                    i4++;
                } while (i4 < i5);
            }
        }
    }

    @Override // p177o0.InterfaceC2657w
    /* JADX INFO: renamed from: d */
    public final AbstractC2624G mo5123d(long j4) {
        int i4;
        C2744I c2744i = this.f9386M;
        C2736A c2736a = c2744i.f9400a;
        if (c2736a.f9318L == 3) {
            c2736a.m5246f();
        }
        if (AbstractC2739D.m5292p(c2736a)) {
            C2742G c2742g = c2744i.f9418s;
            AbstractC3284h.m5895b(c2742g);
            c2742g.f9364q = 3;
            c2742g.mo5123d(j4);
        }
        C2736A c2736aM5257q = c2736a.m5257q();
        if (c2736aM5257q != null) {
            C2744I c2744i2 = c2736aM5257q.f9310D;
            if (this.f9392s != 3 && !c2736a.f9308B) {
                AbstractC2350m.m4566D("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                throw null;
            }
            int iM5506d = AbstractC2864i.m5506d(c2744i2.f9402c);
            if (iM5506d != 0) {
                i4 = 2;
                if (iM5506d != 2) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(AbstractC1489d.m2675y(c2744i2.f9402c)));
                }
            } else {
                i4 = 1;
            }
            this.f9392s = i4;
        } else {
            this.f9392s = 3;
        }
        m5320i0(j4);
        return this;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m5317e0() {
        C0902d c0902dM5261u;
        int i4;
        C2744I c2744i = this.f9386M;
        if (c2744i.f9413n <= 0 || (i4 = (c0902dM5261u = c2744i.f9400a.m5261u()).f3519k) <= 0) {
            return;
        }
        Object[] objArr = c0902dM5261u.f3517i;
        int i5 = 0;
        do {
            C2736A c2736a = (C2736A) objArr[i5];
            C2744I c2744i2 = c2736a.f9310D;
            if ((c2744i2.f9411l || c2744i2.f9412m) && !c2744i2.f9404e) {
                c2736a.m5238O(false);
            }
            c2744i2.f9417r.m5317e0();
            i5++;
        } while (i5 < i4);
    }

    @Override // p177o0.AbstractC2624G, p177o0.InterfaceC2657w
    /* JADX INFO: renamed from: f */
    public final Object mo5088f() {
        return this.f9397x;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m5318f0() {
        this.f9380G = true;
        C2736A c2736a = this.f9386M.f9400a;
        C2736A c2736aM5257q = c2736a.m5257q();
        float f = mo5309i().f9484E;
        C0751v c0751v = c2736a.f9309C;
        AbstractC2760Z abstractC2760Z = (AbstractC2760Z) c0751v.f3044d;
        C2793q c2793q = (C2793q) c0751v.f3043c;
        while (abstractC2760Z != c2793q) {
            AbstractC3284h.m5896c(abstractC2760Z, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            C2799v c2799v = (C2799v) abstractC2760Z;
            f += c2799v.f9484E;
            abstractC2760Z = c2799v.f9492t;
        }
        if (f != this.f9379F) {
            this.f9379F = f;
            if (c2736aM5257q != null) {
                c2736aM5257q.m5233I();
            }
            if (c2736aM5257q != null) {
                c2736aM5257q.m5264x();
            }
        }
        if (!this.f9398y) {
            if (c2736aM5257q != null) {
                c2736aM5257q.m5264x();
            }
            m5315b0();
            if (this.f9387n && c2736aM5257q != null) {
                c2736aM5257q.m5238O(false);
            }
        }
        if (c2736aM5257q == null) {
            this.f9389p = 0;
        } else if (!this.f9387n) {
            C2744I c2744i = c2736aM5257q.f9310D;
            if (c2744i.f9402c == 3) {
                if (this.f9389p != Integer.MAX_VALUE) {
                    AbstractC2350m.m4566D("Place was called on a node which was placed already");
                    throw null;
                }
                int i4 = c2744i.f9410k;
                this.f9389p = i4;
                c2744i.f9410k = i4 + 1;
            }
        }
        mo5311n();
    }

    /* JADX INFO: renamed from: g0 */
    public final void m5319g0(long j4, float f, InterfaceC3204c interfaceC3204c) {
        C2744I c2744i = this.f9386M;
        C2736A c2736a = c2744i.f9400a;
        if (c2736a.f9317K) {
            AbstractC2350m.m4565C("place is called on a deactivated node");
            throw null;
        }
        c2744i.f9402c = 3;
        this.f9393t = j4;
        this.f9395v = f;
        this.f9394u = interfaceC3204c;
        this.f9391r = true;
        this.f9380G = false;
        InterfaceC2772f0 interfaceC2772f0M5298v = AbstractC2739D.m5298v(c2736a);
        if (c2744i.f9404e || !this.f9398y) {
            this.f9374A.f9342e = false;
            c2744i.m5324d(false);
            this.f9381H = interfaceC3204c;
            this.f9382I = j4;
            this.f9383J = f;
            C2776h0 snapshotObserver = ((C2974r) interfaceC2772f0M5298v).getSnapshotObserver();
            snapshotObserver.m5420a(c2736a, snapshotObserver.f9538f, this.f9384K);
        } else {
            AbstractC2760Z abstractC2760ZM5321a = c2744i.m5321a();
            abstractC2760ZM5321a.m5383U0(C0911g.m1716c(j4, abstractC2760ZM5321a.f8989m), f, interfaceC3204c);
            m5318f0();
        }
        c2744i.f9402c = 5;
    }

    @Override // p186q0.InterfaceC2761a
    /* JADX INFO: renamed from: i */
    public final C2793q mo5309i() {
        return (C2793q) this.f9386M.f9400a.f9309C.f3043c;
    }

    /* JADX INFO: renamed from: i0 */
    public final boolean m5320i0(long j4) {
        C2744I c2744i = this.f9386M;
        C2736A c2736a = c2744i.f9400a;
        if (c2736a.f9317K) {
            AbstractC2350m.m4565C("measure is called on a deactivated node");
            throw null;
        }
        InterfaceC2772f0 interfaceC2772f0M5298v = AbstractC2739D.m5298v(c2736a);
        C2736A c2736aM5257q = c2736a.m5257q();
        boolean z4 = true;
        c2736a.f9308B = c2736a.f9308B || (c2736aM5257q != null && c2736aM5257q.f9308B);
        if (!c2736a.f9310D.f9403d && C0905a.m1691b(this.f8988l, j4)) {
            ((C2974r) interfaceC2772f0M5298v).m5667k(c2736a, false);
            c2736a.m5239R();
            return false;
        }
        this.f9374A.f9341d = false;
        C0902d c0902dM5261u = c2736a.m5261u();
        int i4 = c0902dM5261u.f3519k;
        if (i4 > 0) {
            Object[] objArr = c0902dM5261u.f3517i;
            int i5 = 0;
            do {
                ((C2736A) objArr[i5]).f9310D.f9417r.f9374A.getClass();
                i5++;
            } while (i5 < i4);
        }
        this.f9390q = true;
        long j5 = c2744i.m5321a().f8987k;
        m5087X(j4);
        if (c2744i.f9402c != 5) {
            AbstractC2350m.m4566D("layout state is not idle before measure starts");
            throw null;
        }
        c2744i.f9402c = 1;
        c2744i.f9403d = false;
        c2744i.f9419t = j4;
        C2776h0 snapshotObserver = ((C2974r) AbstractC2739D.m5298v(c2736a)).getSnapshotObserver();
        snapshotObserver.m5420a(c2736a, snapshotObserver.f9535c, c2744i.f9420u);
        if (c2744i.f9402c == 1) {
            c2744i.f9404e = true;
            c2744i.f9405f = true;
            c2744i.f9402c = 5;
        }
        if (C0913i.m1718a(c2744i.m5321a().f8987k, j5) && c2744i.m5321a().f8985i == this.f8985i && c2744i.m5321a().f8986j == this.f8986j) {
            z4 = false;
        }
        m5086W(AbstractC3457a.m6040e(c2744i.m5321a().f8985i, c2744i.m5321a().f8986j));
        return z4;
    }

    @Override // p186q0.InterfaceC2761a
    /* JADX INFO: renamed from: l */
    public final InterfaceC2761a mo5310l() {
        C2744I c2744i;
        C2736A c2736aM5257q = this.f9386M.f9400a.m5257q();
        if (c2736aM5257q == null || (c2744i = c2736aM5257q.f9310D) == null) {
            return null;
        }
        return c2744i.f9417r;
    }

    @Override // p186q0.InterfaceC2761a
    /* JADX INFO: renamed from: n */
    public final void mo5311n() {
        C0902d c0902dM5261u;
        int i4;
        boolean zM5320i0;
        this.f9377D = true;
        C2737B c2737b = this.f9374A;
        c2737b.m5274h();
        C2744I c2744i = this.f9386M;
        C2736A c2736a = c2744i.f9400a;
        if (c2744i.f9404e && (i4 = (c0902dM5261u = c2736a.m5261u()).f3519k) > 0) {
            Object[] objArr = c0902dM5261u.f3517i;
            int i5 = 0;
            do {
                C2736A c2736a2 = (C2736A) objArr[i5];
                C2744I c2744i2 = c2736a2.f9310D;
                if (c2744i2.f9403d) {
                    C2743H c2743h = c2744i2.f9417r;
                    if (c2743h.f9392s == 1) {
                        C0905a c0905a = c2743h.f9390q ? new C0905a(c2743h.f8988l) : null;
                        if (c0905a != null) {
                            if (c2736a2.f9318L == 3) {
                                c2736a2.m5246f();
                            }
                            zM5320i0 = c2736a2.f9310D.f9417r.m5320i0(c0905a.f3531a);
                        } else {
                            zM5320i0 = false;
                        }
                        if (zM5320i0) {
                            C2736A.m5223P(c2736a, false, 7);
                        }
                    }
                }
                i5++;
            } while (i5 < i4);
        }
        if (c2744i.f9405f || (!mo5309i().f9428o && c2744i.f9404e)) {
            c2744i.f9404e = false;
            int i6 = c2744i.f9402c;
            c2744i.f9402c = 3;
            c2744i.m5325e(false);
            C2776h0 snapshotObserver = ((C2974r) AbstractC2739D.m5298v(c2736a)).getSnapshotObserver();
            snapshotObserver.m5420a(c2736a, snapshotObserver.f9537e, this.f9378E);
            c2744i.f9402c = i6;
            if (mo5309i().f9428o && c2744i.f9411l) {
                requestLayout();
            }
            c2744i.f9405f = false;
        }
        if (c2737b.f9339b && c2737b.m5271e()) {
            c2737b.m5273g();
        }
        this.f9377D = false;
    }

    @Override // p186q0.InterfaceC2761a
    public final void requestLayout() {
        this.f9386M.f9400a.m5238O(false);
    }

    @Override // p186q0.InterfaceC2761a
    /* JADX INFO: renamed from: v */
    public final boolean mo5312v() {
        return this.f9398y;
    }

    @Override // p186q0.InterfaceC2761a
    /* JADX INFO: renamed from: x */
    public final void mo5313x(C0058e c0058e) {
        C0902d c0902dM5261u = this.f9386M.f9400a.m5261u();
        int i4 = c0902dM5261u.f3519k;
        if (i4 > 0) {
            Object[] objArr = c0902dM5261u.f3517i;
            int i5 = 0;
            do {
                c0058e.mo64h(((C2736A) objArr[i5]).f9310D.f9417r);
                i5++;
            } while (i5 < i4);
        }
    }
}
