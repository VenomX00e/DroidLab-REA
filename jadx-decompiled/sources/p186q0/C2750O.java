package p186q0;

import p002A1.C0017c;
import p035H.C0751v;
import p044J.C0902d;
import p045J0.C0905a;
import p087T.AbstractC1363k;
import p110Z2.C1522a;
import p112a0.C1549H;
import p156j3.AbstractC2350m;
import p177o0.AbstractC2623F;
import p190r.AbstractC2864i;
import p191r0.C2974r;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: q0.O */
/* JADX INFO: loaded from: classes.dex */
public final class C2750O {

    /* JADX INFO: renamed from: a */
    public final C2736A f9441a;

    /* JADX INFO: renamed from: c */
    public boolean f9443c;

    /* JADX INFO: renamed from: d */
    public boolean f9444d;

    /* JADX INFO: renamed from: i */
    public C0905a f9449i;

    /* JADX INFO: renamed from: b */
    public final C1522a f9442b = new C1522a(19);

    /* JADX INFO: renamed from: e */
    public final C1522a f9445e = new C1522a(21);

    /* JADX INFO: renamed from: f */
    public final C0902d f9446f = new C0902d(new C2736A[16]);

    /* JADX INFO: renamed from: g */
    public final long f9447g = 1;

    /* JADX INFO: renamed from: h */
    public final C0902d f9448h = new C0902d(new C2749N[16]);

    public C2750O(C2736A c2736a) {
        this.f9441a = c2736a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: b */
    public static boolean m5345b(C2736A c2736a, C0905a c0905a) {
        boolean zM5308g0;
        C2736A c2736a2 = c2736a.f9322k;
        C2744I c2744i = c2736a.f9310D;
        if (c2736a2 == null) {
            return false;
        }
        if (c0905a == null) {
            C2742G c2742g = c2744i.f9418s;
            C0905a c0905a2 = c2742g != null ? c2742g.f9367t : null;
            if (c0905a2 == null || c2736a2 == null) {
                zM5308g0 = false;
            } else {
                AbstractC3284h.m5895b(c2742g);
                zM5308g0 = c2742g.m5308g0(c0905a2.f3531a);
            }
        } else if (c2736a2 != null) {
            C2742G c2742g2 = c2744i.f9418s;
            AbstractC3284h.m5895b(c2742g2);
            zM5308g0 = c2742g2.m5308g0(c0905a.f3531a);
        } else {
            zM5308g0 = false;
        }
        C2736A c2736aM5257q = c2736a.m5257q();
        if (zM5308g0 && c2736aM5257q != null) {
            if (c2736aM5257q.f9322k == null) {
                C2736A.m5223P(c2736aM5257q, false, 3);
                return zM5308g0;
            }
            if (c2736a.m5256p() == 1) {
                C2736A.m5222N(c2736aM5257q, false, 3);
                return zM5308g0;
            }
            if (c2736a.m5256p() == 2) {
                c2736aM5257q.m5237M(false);
            }
        }
        return zM5308g0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m5346c(C2736A c2736a, C0905a c0905a) {
        boolean zM5320i0;
        if (c0905a != null) {
            if (c2736a.f9318L == 3) {
                c2736a.m5246f();
            }
            zM5320i0 = c2736a.f9310D.f9417r.m5320i0(c0905a.f3531a);
        } else {
            C2743H c2743h = c2736a.f9310D.f9417r;
            C0905a c0905a2 = c2743h.f9390q ? new C0905a(c2743h.f8988l) : null;
            if (c0905a2 != null) {
                if (c2736a.f9318L == 3) {
                    c2736a.m5246f();
                }
                zM5320i0 = c2736a.f9310D.f9417r.m5320i0(c0905a2.f3531a);
            } else {
                zM5320i0 = false;
            }
        }
        C2736A c2736aM5257q = c2736a.m5257q();
        if (zM5320i0 && c2736aM5257q != null) {
            int i4 = c2736a.f9310D.f9417r.f9392s;
            if (i4 == 1) {
                C2736A.m5223P(c2736aM5257q, false, 3);
                return zM5320i0;
            }
            if (i4 == 2) {
                c2736aM5257q.m5238O(false);
            }
        }
        return zM5320i0;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m5347h(C2736A c2736a) {
        C2743H c2743h = c2736a.f9310D.f9417r;
        return c2743h.f9392s == 1 || c2743h.f9374A.m5271e();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m5348a(boolean z4) {
        Object[] objArr;
        C1522a c1522a = this.f9445e;
        if (z4) {
            C0902d c0902d = (C0902d) c1522a.f5312j;
            c0902d.m1680h();
            C2736A c2736a = this.f9441a;
            c0902d.m1675c(c2736a);
            c2736a.f9316J = true;
        }
        C0902d c0902d2 = (C0902d) c1522a.f5312j;
        c0902d2.m1689q(C2768d0.f9519b);
        int i4 = c0902d2.f3519k;
        C2736A[] c2736aArr = (C2736A[]) c1522a.f5313k;
        if (c2736aArr != null) {
            int length = c2736aArr.length;
            objArr = c2736aArr;
            if (length < i4) {
                objArr = new C2736A[Math.max(16, i4)];
            }
        } else {
            objArr = new C2736A[Math.max(16, i4)];
        }
        c1522a.f5313k = null;
        for (int i5 = 0; i5 < i4; i5++) {
            objArr[i5] = c0902d2.f3517i[i5];
        }
        c0902d2.m1680h();
        for (int i6 = i4 - 1; -1 < i6; i6--) {
            C2736A c2736a2 = objArr[i6];
            AbstractC3284h.m5895b(c2736a2);
            if (c2736a2.f9316J) {
                C1522a.m2746C(c2736a2);
            }
        }
        c1522a.f5313k = objArr;
    }

    /* JADX INFO: renamed from: d */
    public final void m5349d() {
        C0902d c0902d = this.f9448h;
        if (c0902d.m1685m()) {
            int i4 = c0902d.f3519k;
            if (i4 > 0) {
                Object[] objArr = c0902d.f3517i;
                int i5 = 0;
                do {
                    C2749N c2749n = (C2749N) objArr[i5];
                    C2736A c2736a = c2749n.f9438a;
                    boolean z4 = c2749n.f9440c;
                    C2736A c2736a2 = c2749n.f9438a;
                    if (c2736a.m5227C()) {
                        if (c2749n.f9439b) {
                            C2736A.m5222N(c2736a2, z4, 2);
                        } else {
                            C2736A.m5223P(c2736a2, z4, 2);
                        }
                    }
                    i5++;
                } while (i5 < i4);
            }
            c0902d.m1680h();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m5350e(C2736A c2736a) {
        C0902d c0902dM5261u = c2736a.m5261u();
        int i4 = c0902dM5261u.f3519k;
        if (i4 > 0) {
            Object[] objArr = c0902dM5261u.f3517i;
            int i5 = 0;
            do {
                C2736A c2736a2 = (C2736A) objArr[i5];
                if (AbstractC3284h.m5894a(c2736a2.m5229E(), Boolean.TRUE) && !c2736a2.f9317K) {
                    if (this.f9442b.m2748B(c2736a2, true)) {
                        c2736a2.m5230F();
                    }
                    m5350e(c2736a2);
                }
                i5++;
            } while (i5 < i4);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m5351f(C2736A c2736a, boolean z4) {
        C1522a c1522a = this.f9442b;
        if (((C2794q0) ((C1522a) (z4 ? c1522a.f5312j : c1522a.f5313k)).f5313k).isEmpty()) {
            return;
        }
        if (!this.f9443c) {
            AbstractC2350m.m4566D("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
            throw null;
        }
        C2744I c2744i = c2736a.f9310D;
        if (z4 ? c2744i.f9406g : c2744i.f9403d) {
            AbstractC2350m.m4565C("node not yet measured");
            throw null;
        }
        m5352g(c2736a, z4);
    }

    /* JADX INFO: renamed from: g */
    public final void m5352g(C2736A c2736a, boolean z4) {
        C2742G c2742g;
        C2737B c2737b;
        C0902d c0902dM5261u = c2736a.m5261u();
        int i4 = c0902dM5261u.f3519k;
        C1522a c1522a = this.f9442b;
        if (i4 > 0) {
            Object[] objArr = c0902dM5261u.f3517i;
            int i5 = 0;
            do {
                C2736A c2736a2 = (C2736A) objArr[i5];
                if ((!z4 && m5347h(c2736a2)) || (z4 && (c2736a2.m5256p() == 1 || ((c2742g = c2736a2.f9310D.f9418s) != null && (c2737b = c2742g.f9371x) != null && c2737b.m5271e())))) {
                    boolean zM5292p = AbstractC2739D.m5292p(c2736a2);
                    C2744I c2744i = c2736a2.f9310D;
                    if (zM5292p && !z4) {
                        if (c2744i.f9406g && c1522a.m2748B(c2736a2, true)) {
                            m5356l(c2736a2, true, false);
                        } else {
                            m5351f(c2736a2, true);
                        }
                    }
                    if ((z4 ? c2744i.f9406g : c2744i.f9403d) && c1522a.m2748B(c2736a2, z4)) {
                        m5356l(c2736a2, z4, false);
                    }
                    if (!(z4 ? c2744i.f9406g : c2744i.f9403d)) {
                        m5352g(c2736a2, z4);
                    }
                }
                i5++;
            } while (i5 < i4);
        }
        C2744I c2744i2 = c2736a.f9310D;
        if ((z4 ? c2744i2.f9406g : c2744i2.f9403d) && c1522a.m2748B(c2736a, z4)) {
            m5356l(c2736a, z4, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0119 A[EDGE_INSN: B:100:0x0119->B:83:0x0119 BREAK  A[LOOP:1: B:38:0x0084->B:82:0x0116], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0116 A[LOOP:1: B:38:0x0084->B:82:0x0116, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13, types: [T.k] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [T.k] */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [J.d] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [J.d] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX INFO: renamed from: i */
    public final boolean m5353i(InterfaceC3202a interfaceC3202a) {
        boolean z4;
        AbstractC1363k abstractC1363k;
        ?? M5282f;
        C2736A c2736a;
        C1522a c1522a = this.f9442b;
        C2736A c2736a2 = this.f9441a;
        if (!c2736a2.m5227C()) {
            AbstractC2350m.m4565C("performMeasureAndLayout called with unattached root");
            throw null;
        }
        if (!c2736a2.m5228D()) {
            AbstractC2350m.m4565C("performMeasureAndLayout called with unplaced root");
            throw null;
        }
        if (this.f9443c) {
            AbstractC2350m.m4565C("performMeasureAndLayout called during measure layout");
            throw null;
        }
        int i4 = 0;
        if (this.f9449i != null) {
            this.f9443c = true;
            this.f9444d = true;
            try {
                if (c1522a.m2750E()) {
                    z4 = false;
                    while (true) {
                        boolean zM2750E = c1522a.m2750E();
                        C1522a c1522a2 = (C1522a) c1522a.f5312j;
                        if (!zM2750E) {
                            break;
                        }
                        boolean zIsEmpty = ((C2794q0) c1522a2.f5313k).isEmpty();
                        boolean z5 = !zIsEmpty;
                        if (zIsEmpty) {
                            C1522a c1522a3 = (C1522a) c1522a.f5313k;
                            C2736A c2736a3 = (C2736A) ((C2794q0) c1522a3.f5313k).first();
                            c1522a3.m2752G(c2736a3);
                            c2736a = c2736a3;
                        } else {
                            c2736a = (C2736A) ((C2794q0) c1522a2.f5313k).first();
                            c1522a2.m2752G(c2736a);
                        }
                        boolean zM5356l = m5356l(c2736a, z5, true);
                        if (c2736a == c2736a2 && zM5356l) {
                            z4 = true;
                        }
                    }
                    if (interfaceC3202a != null) {
                        interfaceC3202a.mo135a();
                    }
                } else {
                    z4 = false;
                }
                this.f9443c = false;
                this.f9444d = false;
            } catch (Throwable th) {
                this.f9443c = false;
                this.f9444d = false;
                throw th;
            }
        } else {
            z4 = false;
        }
        C0902d c0902d = this.f9446f;
        int i5 = c0902d.f3519k;
        if (i5 > 0) {
            Object[] objArr = c0902d.f3517i;
            int i6 = 0;
            while (true) {
                C0751v c0751v = ((C2736A) objArr[i6]).f9309C;
                C2793q c2793q = (C2793q) c0751v.f3043c;
                boolean zM5403h = AbstractC2762a0.m5403h(128);
                if (zM5403h) {
                    abstractC1363k = c2793q.f9562P;
                } else {
                    abstractC1363k = c2793q.f9562P.f4906m;
                    if (abstractC1363k == null) {
                        break;
                    }
                    i6++;
                    if (i6 >= i5) {
                        break;
                    }
                    i4 = 0;
                }
                C1549H c1549h = AbstractC2760Z.f9476L;
                AbstractC1363k abstractC1363kM5371I0 = c2793q.m5371I0(zM5403h);
                while (true) {
                    if (abstractC1363kM5371I0 != null && (abstractC1363kM5371I0.f4905l & 128) != 0) {
                        if ((abstractC1363kM5371I0.f4904k & 128) != 0) {
                            ?? r12 = abstractC1363kM5371I0;
                            ?? c0902d2 = 0;
                            while (r12 != 0) {
                                if (r12 instanceof InterfaceC2796s) {
                                    ((InterfaceC2796s) r12).mo5408Q((C2793q) c0751v.f3043c);
                                } else {
                                    if ((r12.f4904k & 128) != 0 && (r12 instanceof AbstractC2779j)) {
                                        AbstractC1363k abstractC1363k2 = ((AbstractC2779j) r12).f9542w;
                                        int i7 = i4;
                                        M5282f = r12;
                                        c0902d2 = c0902d2;
                                        while (abstractC1363k2 != null) {
                                            if ((abstractC1363k2.f4904k & 128) != 0) {
                                                i7++;
                                                c0902d2 = c0902d2;
                                                if (i7 == 1) {
                                                    M5282f = abstractC1363k2;
                                                } else {
                                                    if (c0902d2 == 0) {
                                                        c0902d2 = new C0902d(new AbstractC1363k[16]);
                                                    }
                                                    if (M5282f != 0) {
                                                        c0902d2.m1675c(M5282f);
                                                        M5282f = 0;
                                                    }
                                                    c0902d2.m1675c(abstractC1363k2);
                                                }
                                            }
                                            abstractC1363k2 = abstractC1363k2.f4907n;
                                            M5282f = M5282f;
                                            c0902d2 = c0902d2;
                                        }
                                        if (i7 == 1) {
                                        }
                                        i4 = 0;
                                        r12 = M5282f;
                                        c0902d2 = c0902d2;
                                    }
                                    M5282f = AbstractC2739D.m5282f(c0902d2);
                                    i4 = 0;
                                    r12 = M5282f;
                                    c0902d2 = c0902d2;
                                }
                                M5282f = AbstractC2739D.m5282f(c0902d2);
                                i4 = 0;
                                r12 = M5282f;
                                c0902d2 = c0902d2;
                            }
                        }
                        if (abstractC1363kM5371I0 == abstractC1363k) {
                            break;
                        }
                        abstractC1363kM5371I0 = abstractC1363kM5371I0.f4907n;
                        i4 = 0;
                    } else {
                        break;
                        break;
                    }
                }
                i6++;
                if (i6 >= i5) {
                    break;
                    break;
                }
                i4 = 0;
            }
        }
        c0902d.m1680h();
        return z4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [T.k] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [T.k] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [J.d] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [J.d] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, q0.A] */
    /* JADX INFO: renamed from: j */
    public final void m5354j(C2736A c2736a, long j4) {
        AbstractC1363k abstractC1363k;
        boolean z4 = c2736a.f9317K;
        C2744I c2744i = c2736a.f9310D;
        if (z4) {
            return;
        }
        C2736A c2736a2 = this.f9441a;
        if (c2736a.equals(c2736a2)) {
            AbstractC2350m.m4565C("measureAndLayout called on root");
            throw null;
        }
        if (!c2736a2.m5227C()) {
            AbstractC2350m.m4565C("performMeasureAndLayout called with unattached root");
            throw null;
        }
        if (!c2736a2.m5228D()) {
            AbstractC2350m.m4565C("performMeasureAndLayout called with unplaced root");
            throw null;
        }
        if (this.f9443c) {
            AbstractC2350m.m4565C("performMeasureAndLayout called during measure layout");
            throw null;
        }
        if (this.f9449i != null) {
            this.f9443c = true;
            this.f9444d = false;
            try {
                C1522a c1522a = this.f9442b;
                ((C1522a) c1522a.f5312j).m2752G(c2736a);
                ((C1522a) c1522a.f5313k).m2752G(c2736a);
                if (m5345b(c2736a, new C0905a(j4)) || c2744i.f9407h) {
                    if (AbstractC3284h.m5894a(c2736a.m5229E(), Boolean.TRUE)) {
                        c2736a.m5230F();
                    }
                }
                m5350e(c2736a);
                m5346c(c2736a, new C0905a(j4));
                if (c2744i.f9404e && c2736a.m5228D()) {
                    c2736a.m5236L();
                    ((C0902d) this.f9445e.f5312j).m1675c(c2736a);
                    c2736a.f9316J = true;
                }
                m5349d();
                this.f9443c = false;
                this.f9444d = false;
            } catch (Throwable th) {
                this.f9443c = false;
                this.f9444d = false;
                throw th;
            }
        }
        C0902d c0902d = this.f9446f;
        int i4 = c0902d.f3519k;
        if (i4 > 0) {
            Object[] objArr = c0902d.f3517i;
            int i5 = 0;
            do {
                C0751v c0751v = ((C2736A) objArr[i5]).f9309C;
                C2793q c2793q = (C2793q) c0751v.f3043c;
                boolean zM5403h = AbstractC2762a0.m5403h(128);
                if (zM5403h) {
                    abstractC1363k = c2793q.f9562P;
                } else {
                    abstractC1363k = c2793q.f9562P.f4906m;
                    if (abstractC1363k == null) {
                        break;
                    }
                    i5++;
                }
                C1549H c1549h = AbstractC2760Z.f9476L;
                AbstractC1363k abstractC1363kM5371I0 = c2793q.m5371I0(zM5403h);
                while (true) {
                    if (abstractC1363kM5371I0 != null && (abstractC1363kM5371I0.f4905l & 128) != 0) {
                        if ((abstractC1363kM5371I0.f4904k & 128) != 0) {
                            ?? M5282f = abstractC1363kM5371I0;
                            ?? c0902d2 = 0;
                            while (M5282f != 0) {
                                if (M5282f instanceof InterfaceC2796s) {
                                    ((InterfaceC2796s) M5282f).mo5408Q((C2793q) c0751v.f3043c);
                                } else if ((M5282f.f4904k & 128) != 0 && (M5282f instanceof AbstractC2779j)) {
                                    AbstractC1363k abstractC1363k2 = ((AbstractC2779j) M5282f).f9542w;
                                    int i6 = 0;
                                    M5282f = M5282f;
                                    c0902d2 = c0902d2;
                                    while (abstractC1363k2 != null) {
                                        if ((abstractC1363k2.f4904k & 128) != 0) {
                                            i6++;
                                            c0902d2 = c0902d2;
                                            if (i6 == 1) {
                                                M5282f = abstractC1363k2;
                                            } else {
                                                if (c0902d2 == 0) {
                                                    c0902d2 = new C0902d(new AbstractC1363k[16]);
                                                }
                                                if (M5282f != 0) {
                                                    c0902d2.m1675c(M5282f);
                                                    M5282f = 0;
                                                }
                                                c0902d2.m1675c(abstractC1363k2);
                                            }
                                        }
                                        abstractC1363k2 = abstractC1363k2.f4907n;
                                        M5282f = M5282f;
                                        c0902d2 = c0902d2;
                                    }
                                    if (i6 != 1) {
                                        M5282f = AbstractC2739D.m5282f(c0902d2);
                                    }
                                }
                                M5282f = AbstractC2739D.m5282f(c0902d2);
                            }
                        }
                        if (abstractC1363kM5371I0 == abstractC1363k) {
                            break;
                        } else {
                            abstractC1363kM5371I0 = abstractC1363kM5371I0.f4907n;
                        }
                    } else {
                        break;
                        break;
                    }
                }
                i5++;
            } while (i5 < i4);
        }
        c0902d.m1680h();
    }

    /* JADX INFO: renamed from: k */
    public final void m5355k() {
        C1522a c1522a = this.f9442b;
        if (c1522a.m2750E()) {
            C2736A c2736a = this.f9441a;
            if (!c2736a.m5227C()) {
                AbstractC2350m.m4565C("performMeasureAndLayout called with unattached root");
                throw null;
            }
            if (!c2736a.m5228D()) {
                AbstractC2350m.m4565C("performMeasureAndLayout called with unplaced root");
                throw null;
            }
            if (this.f9443c) {
                AbstractC2350m.m4565C("performMeasureAndLayout called during measure layout");
                throw null;
            }
            if (this.f9449i != null) {
                this.f9443c = true;
                this.f9444d = false;
                try {
                    if (!((C2794q0) ((C1522a) c1522a.f5312j).f5313k).isEmpty()) {
                        if (c2736a.f9322k != null) {
                            m5358n(c2736a, true);
                        } else {
                            m5357m(c2736a);
                        }
                    }
                    m5358n(c2736a, false);
                } finally {
                    this.f9443c = false;
                    this.f9444d = false;
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m5356l(C2736A c2736a, boolean z4, boolean z5) {
        C0905a c0905a;
        boolean zM5345b;
        AbstractC2623F placementScope;
        C2793q c2793q;
        C2736A c2736aM5257q;
        C2742G c2742g;
        C2737B c2737b;
        C2742G c2742g2;
        C2737B c2737b2;
        boolean z6 = c2736a.f9317K;
        C2744I c2744i = c2736a.f9310D;
        if (z6 || (!c2736a.m5228D() && !c2744i.f9417r.f9399z && ((!c2744i.f9403d || !m5347h(c2736a)) && !AbstractC3284h.m5894a(c2736a.m5229E(), Boolean.TRUE) && ((!c2744i.f9406g || (c2736a.m5256p() != 1 && ((c2742g2 = c2744i.f9418s) == null || (c2737b2 = c2742g2.f9371x) == null || !c2737b2.m5271e()))) && !c2744i.f9417r.f9374A.m5271e() && ((c2742g = c2744i.f9418s) == null || (c2737b = c2742g.f9371x) == null || !c2737b.m5271e()))))) {
            return false;
        }
        C2736A c2736a2 = this.f9441a;
        if (c2736a == c2736a2) {
            c0905a = this.f9449i;
            AbstractC3284h.m5895b(c0905a);
        } else {
            c0905a = null;
        }
        if (z4) {
            zM5345b = c2744i.f9406g ? m5345b(c2736a, c0905a) : false;
            if (z5 && ((zM5345b || c2744i.f9407h) && AbstractC3284h.m5894a(c2736a.m5229E(), Boolean.TRUE))) {
                c2736a.m5230F();
            }
        } else {
            boolean zM5346c = c2744i.f9403d ? m5346c(c2736a, c0905a) : false;
            if (z5 && c2744i.f9404e && (c2736a == c2736a2 || ((c2736aM5257q = c2736a.m5257q()) != null && c2736aM5257q.m5228D() && c2744i.f9417r.f9399z))) {
                if (c2736a == c2736a2) {
                    if (c2736a.f9318L == 3) {
                        c2736a.m5247g();
                    }
                    C2736A c2736aM5257q2 = c2736a.m5257q();
                    if (c2736aM5257q2 == null || (c2793q = (C2793q) c2736aM5257q2.f9309C.f3043c) == null || (placementScope = c2793q.f9429p) == null) {
                        placementScope = ((C2974r) AbstractC2739D.m5298v(c2736a)).getPlacementScope();
                    }
                    AbstractC2623F.m5078f(placementScope, c2744i.f9417r, 0, 0);
                } else {
                    c2736a.m5236L();
                }
                ((C0902d) this.f9445e.f5312j).m1675c(c2736a);
                c2736a.f9316J = true;
            }
            zM5345b = zM5346c;
        }
        m5349d();
        return zM5345b;
    }

    /* JADX INFO: renamed from: m */
    public final void m5357m(C2736A c2736a) {
        C0902d c0902dM5261u = c2736a.m5261u();
        int i4 = c0902dM5261u.f3519k;
        if (i4 > 0) {
            Object[] objArr = c0902dM5261u.f3517i;
            int i5 = 0;
            do {
                C2736A c2736a2 = (C2736A) objArr[i5];
                if (m5347h(c2736a2)) {
                    if (AbstractC2739D.m5292p(c2736a2)) {
                        m5358n(c2736a2, true);
                    } else {
                        m5357m(c2736a2);
                    }
                }
                i5++;
            } while (i5 < i4);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m5358n(C2736A c2736a, boolean z4) {
        C0905a c0905a;
        if (c2736a.f9317K) {
            return;
        }
        if (c2736a == this.f9441a) {
            c0905a = this.f9449i;
            AbstractC3284h.m5895b(c0905a);
        } else {
            c0905a = null;
        }
        if (z4) {
            m5345b(c2736a, c0905a);
        } else {
            m5346c(c2736a, c0905a);
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m5359o(C2736A c2736a, boolean z4) {
        C2744I c2744i = c2736a.f9310D;
        C2744I c2744i2 = c2736a.f9310D;
        int iM5506d = AbstractC2864i.m5506d(c2744i.f9402c);
        if (iM5506d != 0 && iM5506d != 1) {
            if (iM5506d == 2 || iM5506d == 3) {
                this.f9448h.m1675c(new C2749N(c2736a, false, z4));
            } else {
                if (iM5506d != 4) {
                    throw new C0017c();
                }
                if (!c2744i2.f9403d || z4) {
                    c2744i2.f9403d = true;
                    if (c2736a.f9317K || (!c2736a.m5228D() && (!c2744i2.f9403d || !m5347h(c2736a)))) {
                        return false;
                    }
                    C2736A c2736aM5257q = c2736a.m5257q();
                    if (c2736aM5257q == null || !c2736aM5257q.f9310D.f9403d) {
                        this.f9442b.m2767y(c2736a, false);
                    }
                    if (!this.f9444d) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final void m5360p(long j4) {
        C0905a c0905a = this.f9449i;
        if (c0905a == null ? false : C0905a.m1691b(c0905a.f3531a, j4)) {
            return;
        }
        if (this.f9443c) {
            AbstractC2350m.m4565C("updateRootConstraints called while measuring");
            throw null;
        }
        this.f9449i = new C0905a(j4);
        C2736A c2736a = this.f9441a;
        C2736A c2736a2 = c2736a.f9322k;
        C2744I c2744i = c2736a.f9310D;
        if (c2736a2 != null) {
            c2744i.f9406g = true;
        }
        c2744i.f9403d = true;
        this.f9442b.m2767y(c2736a, c2736a2 != null);
    }
}
