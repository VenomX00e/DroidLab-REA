package p186q0;

import java.util.List;
import p010C.C0051g;
import p035H.C0743r;
import p035H.C0751v;
import p035H.C0757y;
import p035H.C0758y0;
import p035H.InterfaceC0729k;
import p035H.InterfaceC0759z;
import p044J.C0899a;
import p044J.C0902d;
import p045J0.C0905a;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p087T.AbstractC1363k;
import p087T.C1361i;
import p087T.InterfaceC1364l;
import p101X.C1446b;
import p106Y2.AbstractC1489d;
import p110Z2.C1522a;
import p112a0.C1549H;
import p112a0.InterfaceC1571o;
import p127d0.C2003b;
import p156j3.AbstractC2350m;
import p177o0.C2654t;
import p177o0.InterfaceC2658x;
import p190r.AbstractC2864i;
import p191r0.AbstractC2905H;
import p191r0.C2974r;
import p191r0.InterfaceC2894B0;
import p213w0.AbstractC3249j;
import p213w0.C3248i;
import p216w3.AbstractC3284h;
import p216w3.C3295s;

/* JADX INFO: renamed from: q0.A */
/* JADX INFO: loaded from: classes.dex */
public final class C2736A implements InterfaceC0729k, InterfaceC2774g0, InterfaceC2773g {

    /* JADX INFO: renamed from: N */
    public static final C2801x f9304N = new C2801x();

    /* JADX INFO: renamed from: O */
    public static final C2800w f9305O = new C2800w();

    /* JADX INFO: renamed from: P */
    public static final C0743r f9306P = new C0743r(2);

    /* JADX INFO: renamed from: A */
    public InterfaceC0759z f9307A;

    /* JADX INFO: renamed from: B */
    public boolean f9308B;

    /* JADX INFO: renamed from: C */
    public final C0751v f9309C;

    /* JADX INFO: renamed from: D */
    public final C2744I f9310D;

    /* JADX INFO: renamed from: E */
    public C2654t f9311E;

    /* JADX INFO: renamed from: F */
    public AbstractC2760Z f9312F;

    /* JADX INFO: renamed from: G */
    public boolean f9313G;

    /* JADX INFO: renamed from: H */
    public InterfaceC1364l f9314H;

    /* JADX INFO: renamed from: I */
    public InterfaceC1364l f9315I;

    /* JADX INFO: renamed from: J */
    public boolean f9316J;

    /* JADX INFO: renamed from: K */
    public boolean f9317K;

    /* JADX INFO: renamed from: L */
    public int f9318L;

    /* JADX INFO: renamed from: M */
    public int f9319M;

    /* JADX INFO: renamed from: i */
    public final boolean f9320i;

    /* JADX INFO: renamed from: j */
    public int f9321j;

    /* JADX INFO: renamed from: k */
    public C2736A f9322k;

    /* JADX INFO: renamed from: l */
    public int f9323l;

    /* JADX INFO: renamed from: m */
    public final C1522a f9324m;

    /* JADX INFO: renamed from: n */
    public C0902d f9325n;

    /* JADX INFO: renamed from: o */
    public boolean f9326o;

    /* JADX INFO: renamed from: p */
    public C2736A f9327p;

    /* JADX INFO: renamed from: q */
    public InterfaceC2772f0 f9328q;

    /* JADX INFO: renamed from: r */
    public int f9329r;

    /* JADX INFO: renamed from: s */
    public boolean f9330s;

    /* JADX INFO: renamed from: t */
    public C3248i f9331t;

    /* JADX INFO: renamed from: u */
    public final C0902d f9332u;

    /* JADX INFO: renamed from: v */
    public boolean f9333v;

    /* JADX INFO: renamed from: w */
    public InterfaceC2658x f9334w;

    /* JADX INFO: renamed from: x */
    public InterfaceC0906b f9335x;

    /* JADX INFO: renamed from: y */
    public EnumC0914j f9336y;

    /* JADX INFO: renamed from: z */
    public InterfaceC2894B0 f9337z;

    public C2736A(int i4) {
        this(AbstractC3249j.f11034a.addAndGet(1), (i4 & 1) == 0);
    }

    /* JADX INFO: renamed from: N */
    public static void m5222N(C2736A c2736a, boolean z4, int i4) {
        C2736A c2736aM5257q;
        if ((i4 & 1) != 0) {
            z4 = false;
        }
        boolean z5 = (i4 & 2) != 0;
        boolean z6 = (i4 & 4) != 0;
        if (c2736a.f9322k == null) {
            AbstractC2350m.m4566D("Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope");
            throw null;
        }
        InterfaceC2772f0 interfaceC2772f0 = c2736a.f9328q;
        if (interfaceC2772f0 == null || c2736a.f9330s || c2736a.f9320i) {
            return;
        }
        ((C2974r) interfaceC2772f0).m5679y(c2736a, true, z4, z5);
        if (z6) {
            C2742G c2742g = c2736a.f9310D.f9418s;
            AbstractC3284h.m5895b(c2742g);
            C2744I c2744i = c2742g.f9360E;
            C2736A c2736aM5257q2 = c2744i.f9400a.m5257q();
            int i5 = c2744i.f9400a.f9318L;
            if (c2736aM5257q2 == null || i5 == 3) {
                return;
            }
            while (c2736aM5257q2.f9318L == i5 && (c2736aM5257q = c2736aM5257q2.m5257q()) != null) {
                c2736aM5257q2 = c2736aM5257q;
            }
            int iM5506d = AbstractC2864i.m5506d(i5);
            if (iM5506d == 0) {
                if (c2736aM5257q2.f9322k != null) {
                    m5222N(c2736aM5257q2, z4, 6);
                    return;
                } else {
                    m5223P(c2736aM5257q2, z4, 6);
                    return;
                }
            }
            if (iM5506d != 1) {
                throw new IllegalStateException("Intrinsics isn't used by the parent");
            }
            if (c2736aM5257q2.f9322k != null) {
                c2736aM5257q2.m5237M(z4);
            } else {
                c2736aM5257q2.m5238O(z4);
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public static void m5223P(C2736A c2736a, boolean z4, int i4) {
        InterfaceC2772f0 interfaceC2772f0;
        C2736A c2736aM5257q;
        if ((i4 & 1) != 0) {
            z4 = false;
        }
        boolean z5 = (i4 & 2) != 0;
        boolean z6 = (i4 & 4) != 0;
        if (c2736a.f9330s || c2736a.f9320i || (interfaceC2772f0 = c2736a.f9328q) == null) {
            return;
        }
        ((C2974r) interfaceC2772f0).m5679y(c2736a, false, z4, z5);
        if (z6) {
            C2736A c2736a2 = c2736a.f9310D.f9417r.f9386M.f9400a;
            C2736A c2736aM5257q2 = c2736a2.m5257q();
            int i5 = c2736a2.f9318L;
            if (c2736aM5257q2 == null || i5 == 3) {
                return;
            }
            while (c2736aM5257q2.f9318L == i5 && (c2736aM5257q = c2736aM5257q2.m5257q()) != null) {
                c2736aM5257q2 = c2736aM5257q;
            }
            int iM5506d = AbstractC2864i.m5506d(i5);
            if (iM5506d == 0) {
                m5223P(c2736aM5257q2, z4, 6);
            } else {
                if (iM5506d != 1) {
                    throw new IllegalStateException("Intrinsics isn't used by the parent");
                }
                c2736aM5257q2.m5238O(z4);
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    public static void m5224Q(C2736A c2736a) {
        C2744I c2744i = c2736a.f9310D;
        if (AbstractC2803z.f9573a[AbstractC2864i.m5506d(c2744i.f9402c)] != 1) {
            throw new IllegalStateException("Unexpected state ".concat(AbstractC1489d.m2675y(c2744i.f9402c)));
        }
        if (c2744i.f9406g) {
            m5222N(c2736a, true, 6);
            return;
        }
        if (c2744i.f9407h) {
            c2736a.m5237M(true);
        }
        if (c2744i.f9403d) {
            m5223P(c2736a, true, 6);
        } else if (c2744i.f9404e) {
            c2736a.m5238O(true);
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m5225A() {
        this.f9331t = null;
        ((C2974r) AbstractC2739D.m5298v(this)).m5659A();
    }

    /* JADX INFO: renamed from: B */
    public final void m5226B() {
        C2736A c2736a;
        if (this.f9323l > 0) {
            this.f9326o = true;
        }
        if (!this.f9320i || (c2736a = this.f9327p) == null) {
            return;
        }
        c2736a.m5226B();
    }

    /* JADX INFO: renamed from: C */
    public final boolean m5227C() {
        return this.f9328q != null;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m5228D() {
        return this.f9310D.f9417r.f9398y;
    }

    /* JADX INFO: renamed from: E */
    public final Boolean m5229E() {
        C2742G c2742g = this.f9310D.f9418s;
        if (c2742g != null) {
            return Boolean.valueOf(c2742g.f9370w);
        }
        return null;
    }

    /* JADX INFO: renamed from: F */
    public final void m5230F() {
        C2736A c2736aM5257q;
        if (this.f9318L == 3) {
            m5247g();
        }
        C2742G c2742g = this.f9310D.f9418s;
        AbstractC3284h.m5895b(c2742g);
        try {
            c2742g.f9361n = true;
            if (!c2742g.f9365r) {
                AbstractC2350m.m4566D("replace() called on item that was not placed");
                throw null;
            }
            c2742g.f9359D = false;
            boolean z4 = c2742g.f9370w;
            c2742g.m5307f0(c2742g.f9368u, c2742g.f9369v);
            if (z4 && !c2742g.f9359D && (c2736aM5257q = c2742g.f9360E.f9400a.m5257q()) != null) {
                c2736aM5257q.m5237M(false);
            }
            c2742g.f9361n = false;
        } catch (Throwable th) {
            c2742g.f9361n = false;
            throw th;
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m5231G(int i4, int i5, int i6) throws NoSuchMethodException, ClassNotFoundException {
        if (i4 == i5) {
            return;
        }
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = i4 > i5 ? i4 + i7 : i4;
            int i9 = i4 > i5 ? i5 + i7 : (i5 + i6) - 2;
            C1522a c1522a = this.f9324m;
            C0902d c0902d = (C0902d) c1522a.f5312j;
            C0051g c0051g = (C0051g) c1522a.f5313k;
            Object objM1687o = c0902d.m1687o(i8);
            c0051g.mo135a();
            ((C0902d) c1522a.f5312j).m1674b(i9, (C2736A) objM1687o);
            c0051g.mo135a();
        }
        m5233I();
        m5226B();
        m5266z();
    }

    /* JADX INFO: renamed from: H */
    public final void m5232H(C2736A c2736a) {
        if (c2736a.f9310D.f9413n > 0) {
            C2744I c2744i = this.f9310D;
            c2744i.m5322b(c2744i.f9413n - 1);
        }
        if (this.f9328q != null) {
            c2736a.m5249i();
        }
        c2736a.f9327p = null;
        ((AbstractC2760Z) c2736a.f9309C.f3044d).f9493u = null;
        if (c2736a.f9320i) {
            this.f9323l--;
            C0902d c0902d = (C0902d) c2736a.f9324m.f5312j;
            int i4 = c0902d.f3519k;
            if (i4 > 0) {
                Object[] objArr = c0902d.f3517i;
                int i5 = 0;
                do {
                    ((AbstractC2760Z) ((C2736A) objArr[i5]).f9309C.f3044d).f9493u = null;
                    i5++;
                } while (i5 < i4);
            }
        }
        m5226B();
        m5233I();
    }

    /* JADX INFO: renamed from: I */
    public final void m5233I() {
        if (!this.f9320i) {
            this.f9333v = true;
            return;
        }
        C2736A c2736aM5257q = m5257q();
        if (c2736aM5257q != null) {
            c2736aM5257q.m5233I();
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m5234J() {
        C1522a c1522a = this.f9324m;
        C0902d c0902d = (C0902d) c1522a.f5312j;
        C0902d c0902d2 = (C0902d) c1522a.f5312j;
        int i4 = c0902d.f3519k;
        while (true) {
            i4--;
            if (-1 >= i4) {
                c0902d2.m1680h();
                ((C0051g) c1522a.f5313k).mo135a();
                return;
            }
            m5232H((C2736A) c0902d2.f3517i[i4]);
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m5235K(int i4, int i5) throws NoSuchMethodException, ClassNotFoundException {
        if (i5 < 0) {
            AbstractC2350m.m4565C("count (" + i5 + ") must be greater than 0");
            throw null;
        }
        int i6 = (i5 + i4) - 1;
        if (i4 > i6) {
            return;
        }
        while (true) {
            C1522a c1522a = this.f9324m;
            m5232H((C2736A) ((C0902d) c1522a.f5312j).f3517i[i6]);
            Object objM1687o = ((C0902d) c1522a.f5312j).m1687o(i6);
            ((C0051g) c1522a.f5313k).mo135a();
            if (i6 == i4) {
                return;
            } else {
                i6--;
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m5236L() {
        C2736A c2736aM5257q;
        if (this.f9318L == 3) {
            m5247g();
        }
        C2743H c2743h = this.f9310D.f9417r;
        c2743h.getClass();
        try {
            c2743h.f9387n = true;
            if (!c2743h.f9391r) {
                AbstractC2350m.m4566D("replace called on unplaced item");
                throw null;
            }
            boolean z4 = c2743h.f9398y;
            c2743h.m5319g0(c2743h.f9393t, c2743h.f9395v, c2743h.f9394u);
            if (z4 && !c2743h.f9380G && (c2736aM5257q = c2743h.f9386M.f9400a.m5257q()) != null) {
                c2736aM5257q.m5238O(false);
            }
            c2743h.f9387n = false;
        } catch (Throwable th) {
            c2743h.f9387n = false;
            throw th;
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m5237M(boolean z4) {
        InterfaceC2772f0 interfaceC2772f0;
        if (this.f9320i || (interfaceC2772f0 = this.f9328q) == null) {
            return;
        }
        ((C2974r) interfaceC2772f0).m5680z(this, true, z4);
    }

    /* JADX INFO: renamed from: O */
    public final void m5238O(boolean z4) {
        InterfaceC2772f0 interfaceC2772f0;
        if (this.f9320i || (interfaceC2772f0 = this.f9328q) == null) {
            return;
        }
        ((C2974r) interfaceC2772f0).m5680z(this, false, z4);
    }

    /* JADX INFO: renamed from: R */
    public final void m5239R() {
        C0902d c0902dM5261u = m5261u();
        int i4 = c0902dM5261u.f3519k;
        if (i4 > 0) {
            Object[] objArr = c0902dM5261u.f3517i;
            int i5 = 0;
            do {
                C2736A c2736a = (C2736A) objArr[i5];
                int i6 = c2736a.f9319M;
                c2736a.f9318L = i6;
                if (i6 != 3) {
                    c2736a.m5239R();
                }
                i5++;
            } while (i5 < i4);
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m5240S(InterfaceC0906b interfaceC0906b) {
        if (AbstractC3284h.m5894a(this.f9335x, interfaceC0906b)) {
            return;
        }
        this.f9335x = interfaceC0906b;
        m5266z();
        C2736A c2736aM5257q = m5257q();
        if (c2736aM5257q != null) {
            c2736aM5257q.m5264x();
        }
        m5265y();
        for (AbstractC1363k abstractC1363k = (AbstractC1363k) this.f9309C.f3046f; abstractC1363k != null; abstractC1363k = abstractC1363k.f4907n) {
            if ((abstractC1363k.f4904k & 16) != 0) {
                ((InterfaceC2782k0) abstractC1363k).mo4730h();
            } else if (abstractC1363k instanceof C1446b) {
                ((C1446b) abstractC1363k).m2545C0();
            }
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m5241T(C2736A c2736a) {
        if (AbstractC3284h.m5894a(c2736a, this.f9322k)) {
            return;
        }
        this.f9322k = c2736a;
        if (c2736a != null) {
            C2744I c2744i = this.f9310D;
            if (c2744i.f9418s == null) {
                c2744i.f9418s = new C2742G(c2744i);
            }
            C0751v c0751v = this.f9309C;
            AbstractC2760Z abstractC2760Z = ((C2793q) c0751v.f3043c).f9492t;
            for (AbstractC2760Z abstractC2760Z2 = (AbstractC2760Z) c0751v.f3044d; !AbstractC3284h.m5894a(abstractC2760Z2, abstractC2760Z) && abstractC2760Z2 != null; abstractC2760Z2 = abstractC2760Z2.f9492t) {
                abstractC2760Z2.mo5364B0();
            }
        }
        m5266z();
    }

    /* JADX INFO: renamed from: U */
    public final void m5242U(InterfaceC1364l interfaceC1364l) {
        if (this.f9320i && this.f9314H != C1361i.f4901a) {
            AbstractC2350m.m4565C("Modifiers are not supported on virtual LayoutNodes");
            throw null;
        }
        if (this.f9317K) {
            AbstractC2350m.m4565C("modifier is updated when deactivated");
            throw null;
        }
        if (m5227C()) {
            m5244d(interfaceC1364l);
        } else {
            this.f9315I = interfaceC1364l;
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m5243V() {
        if (this.f9323l <= 0 || !this.f9326o) {
            return;
        }
        int i4 = 0;
        this.f9326o = false;
        C0902d c0902d = this.f9325n;
        if (c0902d == null) {
            c0902d = new C0902d(new C2736A[16]);
            this.f9325n = c0902d;
        }
        c0902d.m1680h();
        C0902d c0902d2 = (C0902d) this.f9324m.f5312j;
        int i5 = c0902d2.f3519k;
        if (i5 > 0) {
            Object[] objArr = c0902d2.f3517i;
            do {
                C2736A c2736a = (C2736A) objArr[i4];
                if (c2736a.f9320i) {
                    c0902d.m1676d(c0902d.f3519k, c2736a.m5261u());
                } else {
                    c0902d.m1675c(c2736a);
                }
                i4++;
            } while (i4 < i5);
        }
        C2744I c2744i = this.f9310D;
        c2744i.f9417r.f9376C = true;
        C2742G c2742g = c2744i.f9418s;
        if (c2742g != null) {
            c2742g.f9373z = true;
        }
    }

    @Override // p035H.InterfaceC0729k
    /* JADX INFO: renamed from: a */
    public final void mo1415a() {
        if (!m5227C()) {
            AbstractC2350m.m4565C("onReuse is only expected on attached node");
            throw null;
        }
        C2654t c2654t = this.f9311E;
        if (c2654t != null) {
            c2654t.m5118f(false);
        }
        boolean z4 = this.f9317K;
        C0751v c0751v = this.f9309C;
        if (z4) {
            this.f9317K = false;
            m5225A();
        } else {
            AbstractC1363k abstractC1363k = (C2788n0) c0751v.f3045e;
            for (AbstractC1363k abstractC1363k2 = abstractC1363k; abstractC1363k2 != null; abstractC1363k2 = abstractC1363k2.f4906m) {
                if (abstractC1363k2.f4914u) {
                    abstractC1363k2.mo2425x0();
                }
            }
            for (AbstractC1363k abstractC1363k3 = abstractC1363k; abstractC1363k3 != null; abstractC1363k3 = abstractC1363k3.f4906m) {
                if (abstractC1363k3.f4914u) {
                    abstractC1363k3.mo2427z0();
                }
            }
            while (abstractC1363k != null) {
                if (abstractC1363k.f4914u) {
                    abstractC1363k.mo2421t0();
                }
                abstractC1363k = abstractC1363k.f4906m;
            }
        }
        this.f9321j = AbstractC3249j.f11034a.addAndGet(1);
        for (AbstractC1363k abstractC1363k4 = (AbstractC1363k) c0751v.f3046f; abstractC1363k4 != null; abstractC1363k4 = abstractC1363k4.f4907n) {
            abstractC1363k4.mo2420s0();
        }
        c0751v.m1497i();
        m5224Q(this);
    }

    @Override // p035H.InterfaceC0729k
    /* JADX INFO: renamed from: b */
    public final void mo1416b() {
        C2654t c2654t = this.f9311E;
        if (c2654t != null) {
            c2654t.mo1416b();
        }
        C0751v c0751v = this.f9309C;
        AbstractC2760Z abstractC2760Z = ((C2793q) c0751v.f3043c).f9492t;
        for (AbstractC2760Z abstractC2760Z2 = (AbstractC2760Z) c0751v.f3044d; !AbstractC3284h.m5894a(abstractC2760Z2, abstractC2760Z) && abstractC2760Z2 != null; abstractC2760Z2 = abstractC2760Z2.f9492t) {
            abstractC2760Z2.f9494v = true;
            abstractC2760Z2.f9488I.mo135a();
            if (abstractC2760Z2.f9490K != null) {
                abstractC2760Z2.m5388Z0(null, false);
                abstractC2760Z2.f9491s.m5238O(false);
            }
        }
    }

    @Override // p035H.InterfaceC0729k
    /* JADX INFO: renamed from: c */
    public final void mo1417c() {
        C2654t c2654t = this.f9311E;
        if (c2654t != null) {
            c2654t.m5118f(true);
        }
        this.f9317K = true;
        AbstractC1363k abstractC1363k = (C2788n0) this.f9309C.f3045e;
        for (AbstractC1363k abstractC1363k2 = abstractC1363k; abstractC1363k2 != null; abstractC1363k2 = abstractC1363k2.f4906m) {
            if (abstractC1363k2.f4914u) {
                abstractC1363k2.mo2425x0();
            }
        }
        for (AbstractC1363k abstractC1363k3 = abstractC1363k; abstractC1363k3 != null; abstractC1363k3 = abstractC1363k3.f4906m) {
            if (abstractC1363k3.f4914u) {
                abstractC1363k3.mo2427z0();
            }
        }
        while (abstractC1363k != null) {
            if (abstractC1363k.f4914u) {
                abstractC1363k.mo2421t0();
            }
            abstractC1363k = abstractC1363k.f4906m;
        }
        if (m5227C()) {
            m5225A();
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 4281. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: d */
    public final void m5244d(p087T.InterfaceC1364l r17) {
        /*
            Method dump skipped, instruction units count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p186q0.C2736A.m5244d(T.l):void");
    }

    /* JADX INFO: renamed from: e */
    public final void m5245e(InterfaceC2772f0 interfaceC2772f0) {
        C2736A c2736a;
        if (this.f9328q != null) {
            AbstractC2350m.m4566D("Cannot attach " + this + " as it already is attached.  Tree: " + m5248h(0));
            throw null;
        }
        C2736A c2736a2 = this.f9327p;
        if (c2736a2 != null && !AbstractC3284h.m5894a(c2736a2.f9328q, interfaceC2772f0)) {
            StringBuilder sb = new StringBuilder("Attaching to a different owner(");
            sb.append(interfaceC2772f0);
            sb.append(") than the parent's owner(");
            C2736A c2736aM5257q = m5257q();
            sb.append(c2736aM5257q != null ? c2736aM5257q.f9328q : null);
            sb.append("). This tree: ");
            sb.append(m5248h(0));
            sb.append(" Parent tree: ");
            C2736A c2736a3 = this.f9327p;
            sb.append(c2736a3 != null ? c2736a3.m5248h(0) : null);
            AbstractC2350m.m4566D(sb.toString());
            throw null;
        }
        C2736A c2736aM5257q2 = m5257q();
        C2744I c2744i = this.f9310D;
        if (c2736aM5257q2 == null) {
            c2744i.f9417r.f9398y = true;
            C2742G c2742g = c2744i.f9418s;
            if (c2742g != null) {
                c2742g.f9370w = true;
            }
        }
        C0751v c0751v = this.f9309C;
        ((AbstractC2760Z) c0751v.f3044d).f9493u = c2736aM5257q2 != null ? (C2793q) c2736aM5257q2.f9309C.f3043c : null;
        this.f9328q = interfaceC2772f0;
        this.f9329r = (c2736aM5257q2 != null ? c2736aM5257q2.f9329r : -1) + 1;
        InterfaceC1364l interfaceC1364l = this.f9315I;
        if (interfaceC1364l != null) {
            m5244d(interfaceC1364l);
        }
        this.f9315I = null;
        if (c0751v.m1494f(8)) {
            m5225A();
        }
        interfaceC2772f0.getClass();
        C2736A c2736a4 = this.f9327p;
        if (c2736a4 == null || (c2736a = c2736a4.f9322k) == null) {
            c2736a = this.f9322k;
        }
        m5241T(c2736a);
        if (this.f9322k == null && c0751v.m1494f(512)) {
            m5241T(this);
        }
        if (!this.f9317K) {
            for (AbstractC1363k abstractC1363k = (AbstractC1363k) c0751v.f3046f; abstractC1363k != null; abstractC1363k = abstractC1363k.f4907n) {
                abstractC1363k.mo2420s0();
            }
        }
        C0902d c0902d = (C0902d) this.f9324m.f5312j;
        int i4 = c0902d.f3519k;
        if (i4 > 0) {
            Object[] objArr = c0902d.f3517i;
            int i5 = 0;
            do {
                ((C2736A) objArr[i5]).m5245e(interfaceC2772f0);
                i5++;
            } while (i5 < i4);
        }
        if (!this.f9317K) {
            c0751v.m1497i();
        }
        m5266z();
        if (c2736aM5257q2 != null) {
            c2736aM5257q2.m5266z();
        }
        AbstractC2760Z abstractC2760Z = ((C2793q) c0751v.f3043c).f9492t;
        for (AbstractC2760Z abstractC2760Z2 = (AbstractC2760Z) c0751v.f3044d; !AbstractC3284h.m5894a(abstractC2760Z2, abstractC2760Z) && abstractC2760Z2 != null; abstractC2760Z2 = abstractC2760Z2.f9492t) {
            abstractC2760Z2.m5388Z0(abstractC2760Z2.f9496x, true);
            InterfaceC2770e0 interfaceC2770e0 = abstractC2760Z2.f9490K;
            if (interfaceC2770e0 != null) {
                interfaceC2770e0.invalidate();
            }
        }
        c2744i.m5328h();
        if (this.f9317K) {
            return;
        }
        AbstractC1363k abstractC1363k2 = (AbstractC1363k) c0751v.f3046f;
        if ((abstractC1363k2.f4905l & 7168) != 0) {
            while (abstractC1363k2 != null) {
                int i6 = abstractC1363k2.f4904k;
                if (((i6 & 4096) != 0) | ((i6 & 1024) != 0) | ((i6 & 2048) != 0)) {
                    AbstractC2762a0.m5396a(abstractC1363k2);
                }
                abstractC1363k2 = abstractC1363k2.f4907n;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m5246f() {
        this.f9319M = this.f9318L;
        this.f9318L = 3;
        C0902d c0902dM5261u = m5261u();
        int i4 = c0902dM5261u.f3519k;
        if (i4 > 0) {
            Object[] objArr = c0902dM5261u.f3517i;
            int i5 = 0;
            do {
                C2736A c2736a = (C2736A) objArr[i5];
                if (c2736a.f9318L != 3) {
                    c2736a.m5246f();
                }
                i5++;
            } while (i5 < i4);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m5247g() {
        this.f9319M = this.f9318L;
        this.f9318L = 3;
        C0902d c0902dM5261u = m5261u();
        int i4 = c0902dM5261u.f3519k;
        if (i4 > 0) {
            Object[] objArr = c0902dM5261u.f3517i;
            int i5 = 0;
            do {
                C2736A c2736a = (C2736A) objArr[i5];
                if (c2736a.f9318L == 2) {
                    c2736a.m5247g();
                }
                i5++;
            } while (i5 < i4);
        }
    }

    /* JADX INFO: renamed from: h */
    public final String m5248h(int i4) {
        StringBuilder sb = new StringBuilder();
        for (int i5 = 0; i5 < i4; i5++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        C0902d c0902dM5261u = m5261u();
        int i6 = c0902dM5261u.f3519k;
        if (i6 > 0) {
            Object[] objArr = c0902dM5261u.f3517i;
            int i7 = 0;
            do {
                sb.append(((C2736A) objArr[i7]).m5248h(i4 + 1));
                i7++;
            } while (i7 < i6);
        }
        String string = sb.toString();
        if (i4 != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        AbstractC3284h.m5897d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: i */
    public final void m5249i() {
        C2737B c2737b;
        InterfaceC2772f0 interfaceC2772f0 = this.f9328q;
        if (interfaceC2772f0 == null) {
            StringBuilder sb = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            C2736A c2736aM5257q = m5257q();
            sb.append(c2736aM5257q != null ? c2736aM5257q.m5248h(0) : null);
            AbstractC2350m.m4567E(sb.toString());
            throw null;
        }
        C2736A c2736aM5257q2 = m5257q();
        C2744I c2744i = this.f9310D;
        if (c2736aM5257q2 != null) {
            c2736aM5257q2.m5264x();
            c2736aM5257q2.m5266z();
            c2744i.f9417r.f9392s = 3;
            C2742G c2742g = c2744i.f9418s;
            if (c2742g != null) {
                c2742g.f9364q = 3;
            }
        }
        C2737B c2737b2 = c2744i.f9417r.f9374A;
        c2737b2.f9339b = true;
        c2737b2.f9340c = false;
        c2737b2.f9341d = false;
        c2737b2.f9342e = false;
        c2737b2.f9343f = null;
        C2742G c2742g2 = c2744i.f9418s;
        if (c2742g2 != null && (c2737b = c2742g2.f9371x) != null) {
            c2737b.f9339b = true;
            c2737b.f9340c = false;
            c2737b.f9341d = false;
            c2737b.f9342e = false;
            c2737b.f9343f = null;
        }
        C0751v c0751v = this.f9309C;
        boolean zM1494f = c0751v.m1494f(8);
        AbstractC1363k abstractC1363k = (C2788n0) c0751v.f3045e;
        if (zM1494f) {
            m5225A();
        }
        for (AbstractC1363k abstractC1363k2 = abstractC1363k; abstractC1363k2 != null; abstractC1363k2 = abstractC1363k2.f4906m) {
            if (abstractC1363k2.f4914u) {
                abstractC1363k2.mo2427z0();
            }
        }
        this.f9330s = true;
        C0902d c0902d = (C0902d) this.f9324m.f5312j;
        int i4 = c0902d.f3519k;
        if (i4 > 0) {
            Object[] objArr = c0902d.f3517i;
            int i5 = 0;
            do {
                ((C2736A) objArr[i5]).m5249i();
                i5++;
            } while (i5 < i4);
        }
        this.f9330s = false;
        while (abstractC1363k != null) {
            if (abstractC1363k.f4914u) {
                abstractC1363k.mo2421t0();
            }
            abstractC1363k = abstractC1363k.f4906m;
        }
        C2974r c2974r = (C2974r) interfaceC2772f0;
        C2750O c2750o = c2974r.f10202O;
        C1522a c1522a = c2750o.f9442b;
        ((C1522a) c1522a.f5312j).m2752G(this);
        ((C1522a) c1522a.f5313k).m2752G(this);
        ((C0902d) c2750o.f9445e.f5312j).m1686n(this);
        c2974r.f10194G = true;
        this.f9328q = null;
        m5241T(null);
        this.f9329r = 0;
        C2743H c2743h = c2744i.f9417r;
        c2743h.f9389p = Integer.MAX_VALUE;
        c2743h.f9388o = Integer.MAX_VALUE;
        c2743h.f9398y = false;
        C2742G c2742g3 = c2744i.f9418s;
        if (c2742g3 != null) {
            c2742g3.f9363p = Integer.MAX_VALUE;
            c2742g3.f9362o = Integer.MAX_VALUE;
            c2742g3.f9370w = false;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m5250j(InterfaceC1571o interfaceC1571o, C2003b c2003b) {
        ((AbstractC2760Z) this.f9309C.f3044d).m5394y0(interfaceC1571o, c2003b);
    }

    /* JADX INFO: renamed from: k */
    public final void m5251k() {
        if (this.f9322k != null) {
            m5222N(this, false, 5);
        } else {
            m5223P(this, false, 5);
        }
        C2743H c2743h = this.f9310D.f9417r;
        C0905a c0905a = c2743h.f9390q ? new C0905a(c2743h.f8988l) : null;
        if (c0905a != null) {
            InterfaceC2772f0 interfaceC2772f0 = this.f9328q;
            if (interfaceC2772f0 != null) {
                ((C2974r) interfaceC2772f0).m5674t(this, c0905a.f3531a);
                return;
            }
            return;
        }
        InterfaceC2772f0 interfaceC2772f1 = this.f9328q;
        if (interfaceC2772f1 != null) {
            ((C2974r) interfaceC2772f1).m5673s(true);
        }
    }

    /* JADX INFO: renamed from: l */
    public final List m5252l() {
        C2742G c2742g = this.f9310D.f9418s;
        AbstractC3284h.m5895b(c2742g);
        C0902d c0902d = c2742g.f9372y;
        C2744I c2744i = c2742g.f9360E;
        c2744i.f9400a.m5253m();
        if (!c2742g.f9373z) {
            return c0902d.m1679g();
        }
        C2736A c2736a = c2744i.f9400a;
        C0902d c0902dM5261u = c2736a.m5261u();
        int i4 = c0902dM5261u.f3519k;
        if (i4 > 0) {
            Object[] objArr = c0902dM5261u.f3517i;
            int i5 = 0;
            do {
                C2736A c2736a2 = (C2736A) objArr[i5];
                if (c0902d.f3519k <= i5) {
                    C2742G c2742g2 = c2736a2.f9310D.f9418s;
                    AbstractC3284h.m5895b(c2742g2);
                    c0902d.m1675c(c2742g2);
                } else {
                    C2742G c2742g3 = c2736a2.f9310D.f9418s;
                    AbstractC3284h.m5895b(c2742g3);
                    Object[] objArr2 = c0902d.f3517i;
                    Object obj = objArr2[i5];
                    objArr2[i5] = c2742g3;
                }
                i5++;
            } while (i5 < i4);
        }
        c0902d.m1688p(((C0899a) c2736a.m5253m()).f3511i.f3519k, c0902d.f3519k);
        c2742g.f9373z = false;
        return c0902d.m1679g();
    }

    /* JADX INFO: renamed from: m */
    public final List m5253m() {
        return m5261u().m1679g();
    }

    /* JADX INFO: renamed from: n */
    public final C3248i m5254n() {
        if (!m5227C() || this.f9317K) {
            return null;
        }
        if (!this.f9309C.m1494f(8) || this.f9331t != null) {
            return this.f9331t;
        }
        C3295s c3295s = new C3295s();
        c3295s.f11164i = new C3248i();
        C2776h0 snapshotObserver = ((C2974r) AbstractC2739D.m5298v(this)).getSnapshotObserver();
        snapshotObserver.m5420a(this, snapshotObserver.f9536d, new C0758y0(this, 5, c3295s));
        C3248i c3248i = (C3248i) c3295s.f11164i;
        this.f9331t = c3248i;
        return c3248i;
    }

    /* JADX INFO: renamed from: o */
    public final List m5255o() {
        return ((C0902d) this.f9324m.f5312j).m1679g();
    }

    /* JADX INFO: renamed from: p */
    public final int m5256p() {
        int i4;
        C2742G c2742g = this.f9310D.f9418s;
        if (c2742g == null || (i4 = c2742g.f9364q) == 0) {
            return 3;
        }
        return i4;
    }

    /* JADX INFO: renamed from: q */
    public final C2736A m5257q() {
        C2736A c2736a = this.f9327p;
        while (c2736a != null && c2736a.f9320i) {
            c2736a = c2736a.f9327p;
        }
        return c2736a;
    }

    /* JADX INFO: renamed from: r */
    public final int m5258r() {
        return this.f9310D.f9417r.f9389p;
    }

    @Override // p186q0.InterfaceC2774g0
    /* JADX INFO: renamed from: s */
    public final boolean mo5259s() {
        return m5227C();
    }

    /* JADX INFO: renamed from: t */
    public final C0902d m5260t() {
        boolean z4 = this.f9333v;
        C0902d c0902d = this.f9332u;
        if (z4) {
            c0902d.m1680h();
            c0902d.m1676d(c0902d.f3519k, m5261u());
            c0902d.m1689q(f9306P);
            this.f9333v = false;
        }
        return c0902d;
    }

    public final String toString() {
        return AbstractC2905H.m5577s(this) + " children: " + ((C0899a) m5253m()).f3511i.f3519k + " measurePolicy: " + this.f9334w;
    }

    /* JADX INFO: renamed from: u */
    public final C0902d m5261u() {
        m5243V();
        if (this.f9323l == 0) {
            return (C0902d) this.f9324m.f5312j;
        }
        C0902d c0902d = this.f9325n;
        AbstractC3284h.m5895b(c0902d);
        return c0902d;
    }

    /* JADX INFO: renamed from: v */
    public final void m5262v(long j4, C2789o c2789o, boolean z4, boolean z5) {
        C0751v c0751v = this.f9309C;
        AbstractC2760Z abstractC2760Z = (AbstractC2760Z) c0751v.f3044d;
        C1549H c1549h = AbstractC2760Z.f9476L;
        ((AbstractC2760Z) c0751v.f3044d).m5373K0(AbstractC2760Z.f9478N, abstractC2760Z.m5366D0(j4), c2789o, z4, z5);
    }

    /* JADX INFO: renamed from: w */
    public final void m5263w(int i4, C2736A c2736a) throws NoSuchMethodException, ClassNotFoundException {
        if (c2736a.f9327p != null) {
            StringBuilder sb = new StringBuilder("Cannot insert ");
            sb.append(c2736a);
            sb.append(" because it already has a parent. This tree: ");
            sb.append(m5248h(0));
            sb.append(" Other tree: ");
            C2736A c2736a2 = c2736a.f9327p;
            sb.append(c2736a2 != null ? c2736a2.m5248h(0) : null);
            AbstractC2350m.m4566D(sb.toString());
            throw null;
        }
        if (c2736a.f9328q != null) {
            AbstractC2350m.m4566D("Cannot insert " + c2736a + " because it already has an owner. This tree: " + m5248h(0) + " Other tree: " + c2736a.m5248h(0));
            throw null;
        }
        c2736a.f9327p = this;
        C1522a c1522a = this.f9324m;
        ((C0902d) c1522a.f5312j).m1674b(i4, c2736a);
        ((C0051g) c1522a.f5313k).mo135a();
        m5233I();
        if (c2736a.f9320i) {
            this.f9323l++;
        }
        m5226B();
        InterfaceC2772f0 interfaceC2772f0 = this.f9328q;
        if (interfaceC2772f0 != null) {
            c2736a.m5245e(interfaceC2772f0);
        }
        if (c2736a.f9310D.f9413n > 0) {
            C2744I c2744i = this.f9310D;
            c2744i.m5322b(c2744i.f9413n + 1);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m5264x() {
        if (this.f9313G) {
            C0751v c0751v = this.f9309C;
            AbstractC2760Z abstractC2760Z = (C2793q) c0751v.f3043c;
            AbstractC2760Z abstractC2760Z2 = ((AbstractC2760Z) c0751v.f3044d).f9493u;
            this.f9312F = null;
            while (!AbstractC3284h.m5894a(abstractC2760Z, abstractC2760Z2)) {
                if ((abstractC2760Z != null ? abstractC2760Z.f9490K : null) != null) {
                    this.f9312F = abstractC2760Z;
                    break;
                }
                abstractC2760Z = abstractC2760Z != null ? abstractC2760Z.f9493u : null;
            }
        }
        AbstractC2760Z abstractC2760Z3 = this.f9312F;
        if (abstractC2760Z3 != null && abstractC2760Z3.f9490K == null) {
            AbstractC2350m.m4567E("layer was not set");
            throw null;
        }
        if (abstractC2760Z3 != null) {
            abstractC2760Z3.m5375M0();
            return;
        }
        C2736A c2736aM5257q = m5257q();
        if (c2736aM5257q != null) {
            c2736aM5257q.m5264x();
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m5265y() {
        C0751v c0751v = this.f9309C;
        AbstractC2760Z abstractC2760Z = (AbstractC2760Z) c0751v.f3044d;
        C2793q c2793q = (C2793q) c0751v.f3043c;
        while (abstractC2760Z != c2793q) {
            AbstractC3284h.m5896c(abstractC2760Z, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            C2799v c2799v = (C2799v) abstractC2760Z;
            InterfaceC2770e0 interfaceC2770e0 = c2799v.f9490K;
            if (interfaceC2770e0 != null) {
                interfaceC2770e0.invalidate();
            }
            abstractC2760Z = c2799v.f9492t;
        }
        InterfaceC2770e0 interfaceC2770e1 = ((C2793q) c0751v.f3043c).f9490K;
        if (interfaceC2770e1 != null) {
            interfaceC2770e1.invalidate();
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m5266z() {
        if (this.f9322k != null) {
            m5222N(this, false, 7);
        } else {
            m5223P(this, false, 7);
        }
    }

    public C2736A(int i4, boolean z4) {
        this.f9320i = z4;
        this.f9321j = i4;
        this.f9324m = new C1522a(20, new C0902d(new C2736A[16]), new C0051g(21, this), false);
        this.f9332u = new C0902d(new C2736A[16]);
        this.f9333v = true;
        this.f9334w = f9304N;
        this.f9335x = AbstractC2739D.f9348a;
        this.f9336y = EnumC0914j.f3546i;
        this.f9337z = f9305O;
        InterfaceC0759z.f3092a.getClass();
        this.f9307A = C0757y.f3088b;
        this.f9318L = 3;
        this.f9319M = 3;
        this.f9309C = new C0751v(this);
        this.f9310D = new C2744I(this);
        this.f9313G = true;
        this.f9314H = C1361i.f4901a;
    }
}
