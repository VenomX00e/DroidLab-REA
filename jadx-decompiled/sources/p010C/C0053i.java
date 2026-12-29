package p010C;

import java.util.LinkedHashMap;
import java.util.Map;
import p011C0.InterfaceC0057d;
import p014C3.InterfaceC0144e;
import p019D3.AbstractC0388i;
import p026F0.C0449d;
import p026F0.C0451f;
import p040I0.C0826g;
import p045J0.C0905a;
import p045J0.C0907c;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p087T.AbstractC1363k;
import p111a.AbstractC1541a;
import p112a0.AbstractC1570n;
import p112a0.C1551J;
import p112a0.C1574r;
import p112a0.InterfaceC1571o;
import p123c0.AbstractC1849c;
import p123c0.C1852f;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2360w;
import p156j3.C2357t;
import p163l0.AbstractC2517d;
import p177o0.AbstractC2624G;
import p177o0.AbstractC2637c;
import p177o0.InterfaceC2657w;
import p177o0.InterfaceC2659y;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2747L;
import p186q0.C2738C;
import p186q0.InterfaceC2783l;
import p186q0.InterfaceC2786m0;
import p186q0.InterfaceC2797t;
import p213w0.AbstractC3247h;
import p213w0.AbstractC3258s;
import p213w0.C3240a;
import p213w0.C3248i;
import p213w0.C3255p;
import p213w0.C3259t;
import p216w3.AbstractC3284h;
import p223y0.C3382A;
import p223y0.C3385a;
import p223y0.C3387c;
import p223y0.C3405u;
import p223y0.InterfaceC3396l;
import p226y3.AbstractC3457a;
import p228z0.C3487w;

/* JADX INFO: renamed from: C.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0053i extends AbstractC1363k implements InterfaceC2797t, InterfaceC2783l, InterfaceC2786m0 {

    /* JADX INFO: renamed from: A */
    public int f153A;

    /* JADX INFO: renamed from: B */
    public int f154B;

    /* JADX INFO: renamed from: C */
    public Map f155C;

    /* JADX INFO: renamed from: D */
    public C0048d f156D;

    /* JADX INFO: renamed from: E */
    public C0050f f157E;

    /* JADX INFO: renamed from: F */
    public C0049e f158F;

    /* JADX INFO: renamed from: v */
    public String f159v;

    /* JADX INFO: renamed from: w */
    public C3382A f160w;

    /* JADX INFO: renamed from: x */
    public InterfaceC0057d f161x;

    /* JADX INFO: renamed from: y */
    public int f162y;

    /* JADX INFO: renamed from: z */
    public boolean f163z;

    @Override // p186q0.InterfaceC2786m0
    /* JADX INFO: renamed from: C */
    public final void mo136C(C3248i c3248i) {
        C0050f c0050f = this.f157E;
        if (c0050f == null) {
            c0050f = new C0050f(this, 0);
            this.f157E = c0050f;
        }
        C3387c c3387c = new C3387c(this.f159v, null, null, null);
        InterfaceC0144e[] interfaceC0144eArr = AbstractC3258s.f11091a;
        c3248i.m5836d(C3255p.f11081t, AbstractC2350m.m4591t(c3387c));
        C0049e c0049e = this.f158F;
        if (c0049e != null) {
            boolean z4 = c0049e.f145c;
            C3259t c3259t = C3255p.f11083v;
            InterfaceC0144e[] interfaceC0144eArr2 = AbstractC3258s.f11091a;
            InterfaceC0144e interfaceC0144e = interfaceC0144eArr2[15];
            c3259t.m5856a(c3248i, Boolean.valueOf(z4));
            C3387c c3387c2 = new C3387c(c0049e.f144b, null, null, null);
            C3259t c3259t2 = C3255p.f11082u;
            InterfaceC0144e interfaceC0144e2 = interfaceC0144eArr2[14];
            c3259t2.m5856a(c3248i, c3387c2);
        }
        c3248i.m5836d(AbstractC3247h.f11014j, new C3240a(null, new C0050f(this, 1)));
        c3248i.m5836d(AbstractC3247h.f11015k, new C3240a(null, new C0050f(this, 2)));
        c3248i.m5836d(AbstractC3247h.f11016l, new C3240a(null, new C0051g(0, this)));
        c3248i.m5836d(AbstractC3247h.f11005a, new C3240a(null, c0050f));
    }

    /* JADX INFO: renamed from: C0 */
    public final C0048d m137C0() {
        if (this.f156D == null) {
            this.f156D = new C0048d(this.f159v, this.f160w, this.f161x, this.f162y, this.f163z, this.f153A, this.f154B);
        }
        C0048d c0048d = this.f156D;
        AbstractC3284h.m5895b(c0048d);
        return c0048d;
    }

    @Override // p186q0.InterfaceC2783l
    /* JADX INFO: renamed from: b */
    public final void mo138b(C2738C c2738c) {
        C0048d c0048dM137C0;
        if (this.f4914u) {
            C0049e c0049e = this.f158F;
            if (c0049e == null || !c0049e.f145c || (c0048dM137C0 = c0049e.f146d) == null) {
                c0048dM137C0 = m137C0();
                c0048dM137C0.m134a(c2738c);
            } else {
                c0048dM137C0.m134a(c2738c);
            }
            C3385a c3385a = c0048dM137C0.f136j;
            if (c3385a == null) {
                throw new IllegalArgumentException(("no paragraph (layoutCache=" + this.f156D + ", textSubstitution=" + this.f158F + ')').toString());
            }
            InterfaceC1571o interfaceC1571oM87E = c2738c.f9346i.f6422j.m87E();
            boolean z4 = c0048dM137C0.f137k;
            if (z4) {
                long j4 = c0048dM137C0.f138l;
                interfaceC1571oM87E.mo2940l();
                interfaceC1571oM87E.mo2936h(0.0f, 0.0f, (int) (j4 >> 32), (int) (j4 & 4294967295L), 1);
            }
            try {
                C3405u c3405u = this.f160w.f11443a;
                C0826g c0826g = c3405u.f11579m;
                if (c0826g == null) {
                    c0826g = C0826g.f3240b;
                }
                C1551J c1551j = c3405u.f11580n;
                if (c1551j == null) {
                    c1551j = C1551J.f5357d;
                }
                AbstractC1849c abstractC1849c = c3405u.f11581o;
                if (abstractC1849c == null) {
                    abstractC1849c = C1852f.f6426b;
                }
                AbstractC1570n abstractC1570nMo1616c = c3405u.f11567a.mo1616c();
                if (abstractC1570nMo1616c != null) {
                    float fMo1614a = this.f160w.f11443a.f11567a.mo1614a();
                    C0451f c0451f = c3385a.f11448a.f2148o;
                    int i4 = c0451f.f2159c;
                    c0451f.m1044c(abstractC1570nMo1616c, AbstractC1541a.m2831k(c3385a.m5959c(), c3385a.m5958b()), fMo1614a);
                    c0451f.m1047f(c1551j);
                    c0451f.m1048g(c0826g);
                    c0451f.m1046e(abstractC1849c);
                    c0451f.m1043b(3);
                    c3385a.m5960d(interfaceC1571oM87E);
                    c0451f.m1043b(i4);
                } else {
                    long jM5956a = C1574r.f5403g;
                    if (jM5956a == 16) {
                        jM5956a = this.f160w.m5956a() != 16 ? this.f160w.m5956a() : C1574r.f5398b;
                    }
                    C0451f c0451f2 = c3385a.f11448a.f2148o;
                    int i5 = c0451f2.f2159c;
                    c0451f2.m1045d(jM5956a);
                    c0451f2.m1047f(c1551j);
                    c0451f2.m1048g(c0826g);
                    c0451f2.m1046e(abstractC1849c);
                    c0451f2.m1043b(3);
                    c3385a.m5960d(interfaceC1571oM87E);
                    c0451f2.m1043b(i5);
                }
            } finally {
                if (z4) {
                    interfaceC1571oM87E.mo2939k();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:142:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:145:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:147:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:151:0x0303  */
    /* JADX WARN: Code duplicated, block: B:152:0x0305  */
    /* JADX WARN: Code duplicated, block: B:154:0x030b  */
    /* JADX WARN: Code duplicated, block: B:155:0x030d  */
    /* JADX WARN: Code duplicated, block: B:159:0x0315  */
    @Override // p186q0.InterfaceC2797t
    /* JADX INFO: renamed from: v */
    public final InterfaceC2659y mo139v(AbstractC2747L abstractC2747L, InterfaceC2657w interfaceC2657w, long j4) {
        C0048d c0048dM137C0;
        long jM2822d;
        InterfaceC3396l interfaceC3396l;
        long j5;
        boolean z4;
        char c2;
        InterfaceC3396l interfaceC3396l2;
        C3487w c3487w;
        int i4;
        int iMin;
        int iMin2;
        int i5;
        Map linkedHashMap;
        int iM1698i;
        C0049e c0049e = this.f158F;
        if (c0049e == null || !c0049e.f145c || (c0048dM137C0 = c0049e.f146d) == null) {
            c0048dM137C0 = m137C0();
            c0048dM137C0.m134a(abstractC2747L);
        } else {
            c0048dM137C0.m134a(abstractC2747L);
        }
        EnumC0914j layoutDirection = abstractC2747L.getLayoutDirection();
        if (c0048dM137C0.f133g > 1) {
            C0046b c0046b = c0048dM137C0.f139m;
            C3382A c3382a = c0048dM137C0.f128b;
            InterfaceC0906b interfaceC0906b = c0048dM137C0.f135i;
            AbstractC3284h.m5895b(interfaceC0906b);
            InterfaceC0057d interfaceC0057d = c0048dM137C0.f129c;
            if ((c0046b == null || layoutDirection != c0046b.f118a || !AbstractC3284h.m5894a(c3382a, c0046b.f119b) || interfaceC0906b.mo1705a() != c0046b.f120c.f3532i || interfaceC0057d != c0046b.f121d) && ((c0046b = C0046b.f117h) == null || layoutDirection != c0046b.f118a || !AbstractC3284h.m5894a(c3382a, c0046b.f119b) || interfaceC0906b.mo1705a() != c0046b.f120c.f3532i || interfaceC0057d != c0046b.f121d)) {
                c0046b = new C0046b(layoutDirection, AbstractC2360w.m4617p(c3382a, layoutDirection), new C0907c(interfaceC0906b.mo1705a(), interfaceC0906b.mo1707k()), interfaceC0057d);
                C0046b.f117h = c0046b;
            }
            c0048dM137C0.f139m = c0046b;
            int i6 = c0048dM137C0.f133g;
            C0907c c0907c = c0046b.f120c;
            float f = c0046b.f124g;
            float fM5958b = c0046b.f123f;
            if (Float.isNaN(f) || Float.isNaN(fM5958b)) {
                float fM5958b2 = AbstractC2517d.m4913f(AbstractC0047c.f125a, c0046b.f122e, AbstractC1541a.m2824e(0, 0, 15), c0907c, c0046b.f121d, 1).m5958b();
                fM5958b = AbstractC2517d.m4913f(AbstractC0047c.f126b, c0046b.f122e, AbstractC1541a.m2824e(0, 0, 15), c0907c, c0046b.f121d, 2).m5958b() - fM5958b2;
                c0046b.f124g = fM5958b2;
                c0046b.f123f = fM5958b;
                f = fM5958b2;
            }
            if (i6 != 1) {
                int iRound = Math.round((fM5958b * (i6 - 1)) + f);
                iM1698i = iRound >= 0 ? iRound : 0;
                int iM1696g = C0905a.m1696g(j4);
                if (iM1698i > iM1696g) {
                    iM1698i = iM1696g;
                }
            } else {
                iM1698i = C0905a.m1698i(j4);
            }
            jM2822d = AbstractC1541a.m2822d(C0905a.m1699j(j4), C0905a.m1697h(j4), iM1698i, C0905a.m1696g(j4));
        } else {
            jM2822d = j4;
        }
        C3385a c3385a = c0048dM137C0.f136j;
        if (c3385a != null && (interfaceC3396l = c0048dM137C0.f140n) != null && !interfaceC3396l.mo693a() && layoutDirection == c0048dM137C0.f141o) {
            if (!C0905a.m1691b(jM2822d, c0048dM137C0.f142p)) {
                j5 = 4294967295L;
                if (C0905a.m1697h(jM2822d) == C0905a.m1697h(c0048dM137C0.f142p) && C0905a.m1696g(jM2822d) >= c3385a.m5958b() && !c3385a.f11451d.f11793c) {
                }
                interfaceC3396l2 = c0048dM137C0.f140n;
                if (interfaceC3396l2 != null) {
                    interfaceC3396l2.mo693a();
                }
                C3385a c3385a2 = c0048dM137C0.f136j;
                AbstractC3284h.m5895b(c3385a2);
                c3487w = c3385a2.f11451d;
                long j6 = c0048dM137C0.f138l;
                if (z4) {
                    AbstractC2739D.m5294r(this, 2).m5375M0();
                    linkedHashMap = this.f155C;
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap(2);
                    }
                    linkedHashMap.put(AbstractC2637c.f9008a, Integer.valueOf(Math.round(c3487w.m6110c(0))));
                    linkedHashMap.put(AbstractC2637c.f9009b, Integer.valueOf(Math.round(c3487w.m6110c(c3487w.f11795e - 1))));
                    this.f155C = linkedHashMap;
                }
                i4 = (int) (j6 >> c2);
                int i7 = (int) (j6 & j5);
                iMin = Math.min(i4, 262142);
                if (i4 == Integer.MAX_VALUE) {
                    iMin2 = Integer.MAX_VALUE;
                } else {
                    iMin2 = Math.min(i4, 262142);
                }
                if (iMin2 == Integer.MAX_VALUE) {
                    i5 = iMin;
                } else {
                    i5 = iMin2;
                }
                int iM2835o = AbstractC1541a.m2835o(i5);
                AbstractC2624G abstractC2624GMo5123d = interfaceC2657w.mo5123d(AbstractC1541a.m2822d(iMin, iMin2, Math.min(iM2835o, i7), i7 != Integer.MAX_VALUE ? Math.min(iM2835o, i7) : Integer.MAX_VALUE));
                Map map = this.f155C;
                AbstractC3284h.m5895b(map);
                return abstractC2747L.mo5111w(i4, i7, map, new C0052h(abstractC2624GMo5123d, 0));
            }
            j5 = 4294967295L;
            if (!C0905a.m1691b(jM2822d, c0048dM137C0.f142p)) {
                C3385a c3385a3 = c0048dM137C0.f136j;
                AbstractC3284h.m5895b(c3385a3);
                long jM2839v = AbstractC1541a.m2839v(jM2822d, AbstractC3457a.m6040e(AbstractC0388i.m946r(Math.min(c3385a3.f11448a.f2150q.m6098b(), c3385a3.m5959c())), AbstractC0388i.m946r(c3385a3.m5958b())));
                c0048dM137C0.f138l = jM2839v;
                c0048dM137C0.f137k = c0048dM137C0.f130d != 3 && (((float) ((int) (jM2839v >> 32))) < c3385a3.m5959c() || ((float) ((int) (jM2839v & j5))) < c3385a3.m5958b());
                c0048dM137C0.f142p = jM2822d;
            }
            z4 = false;
            c2 = ' ';
            interfaceC3396l2 = c0048dM137C0.f140n;
            if (interfaceC3396l2 != null) {
                interfaceC3396l2.mo693a();
            }
            C3385a c3385a4 = c0048dM137C0.f136j;
            AbstractC3284h.m5895b(c3385a4);
            c3487w = c3385a4.f11451d;
            long j7 = c0048dM137C0.f138l;
            if (z4) {
                AbstractC2739D.m5294r(this, 2).m5375M0();
                linkedHashMap = this.f155C;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap(2);
                }
                linkedHashMap.put(AbstractC2637c.f9008a, Integer.valueOf(Math.round(c3487w.m6110c(0))));
                linkedHashMap.put(AbstractC2637c.f9009b, Integer.valueOf(Math.round(c3487w.m6110c(c3487w.f11795e - 1))));
                this.f155C = linkedHashMap;
            }
            i4 = (int) (j7 >> c2);
            int i8 = (int) (j7 & j5);
            iMin = Math.min(i4, 262142);
            if (i4 == Integer.MAX_VALUE) {
                iMin2 = Integer.MAX_VALUE;
            } else {
                iMin2 = Math.min(i4, 262142);
            }
            if (iMin2 == Integer.MAX_VALUE) {
                i5 = iMin;
            } else {
                i5 = iMin2;
            }
            int iM2835o2 = AbstractC1541a.m2835o(i5);
            AbstractC2624G abstractC2624GMo5123d2 = interfaceC2657w.mo5123d(AbstractC1541a.m2822d(iMin, iMin2, Math.min(iM2835o2, i8), i8 != Integer.MAX_VALUE ? Math.min(iM2835o2, i8) : Integer.MAX_VALUE));
            Map map2 = this.f155C;
            AbstractC3284h.m5895b(map2);
            return abstractC2747L.mo5111w(i4, i8, map2, new C0052h(abstractC2624GMo5123d2, 0));
        }
        j5 = 4294967295L;
        InterfaceC3396l c0449d = c0048dM137C0.f140n;
        if (c0449d == null || layoutDirection != c0048dM137C0.f141o || c0449d.mo693a()) {
            c0048dM137C0.f141o = layoutDirection;
            String str = c0048dM137C0.f127a;
            C3382A c3382aM4617p = AbstractC2360w.m4617p(c0048dM137C0.f128b, layoutDirection);
            InterfaceC0906b interfaceC0906b2 = c0048dM137C0.f135i;
            AbstractC3284h.m5895b(interfaceC0906b2);
            InterfaceC0057d interfaceC0057d2 = c0048dM137C0.f129c;
            C2357t c2357t = C2357t.f8136i;
            c0449d = new C0449d(str, c3382aM4617p, c2357t, c2357t, interfaceC0057d2, interfaceC0906b2);
        }
        c0048dM137C0.f140n = c0449d;
        boolean z5 = c0048dM137C0.f131e;
        int i9 = c0048dM137C0.f130d;
        float fMo694b = c0449d.mo694b();
        int iM1697h = ((z5 || i9 == 2) && C0905a.m1693d(jM2822d)) ? C0905a.m1697h(jM2822d) : Integer.MAX_VALUE;
        if (C0905a.m1699j(jM2822d) != iM1697h) {
            iM1697h = AbstractC3457a.m6059p(AbstractC0388i.m946r(fMo694b), C0905a.m1699j(jM2822d), iM1697h);
        }
        int iM1696g2 = C0905a.m1696g(jM2822d);
        c2 = ' ';
        int iMin3 = Math.min(0, 262142);
        int iMin4 = iM1697h == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(iM1697h, 262142);
        int iM2835o3 = AbstractC1541a.m2835o(iMin4 == Integer.MAX_VALUE ? iMin3 : iMin4);
        long jM2822d2 = AbstractC1541a.m2822d(iMin3, iMin4, Math.min(iM2835o3, 0), iM1696g2 != Integer.MAX_VALUE ? Math.min(iM2835o3, iM1696g2) : Integer.MAX_VALUE);
        boolean z6 = c0048dM137C0.f131e;
        int i10 = c0048dM137C0.f130d;
        int i11 = c0048dM137C0.f132f;
        C3385a c3385a5 = new C3385a((C0449d) c0449d, ((z6 || i10 != 2) && i11 >= 1) ? i11 : 1, i10 == 2, jM2822d2);
        c0048dM137C0.f142p = jM2822d;
        long jM2839v2 = AbstractC1541a.m2839v(jM2822d, AbstractC3457a.m6040e(AbstractC0388i.m946r(c3385a5.m5959c()), AbstractC0388i.m946r(c3385a5.m5958b())));
        c0048dM137C0.f138l = jM2839v2;
        c0048dM137C0.f137k = c0048dM137C0.f130d != 3 && (((float) ((int) (jM2839v2 >> 32))) < c3385a5.m5959c() || ((float) ((int) (jM2839v2 & j5))) < c3385a5.m5958b());
        c0048dM137C0.f136j = c3385a5;
        z4 = true;
        interfaceC3396l2 = c0048dM137C0.f140n;
        if (interfaceC3396l2 != null) {
            interfaceC3396l2.mo693a();
        }
        C3385a c3385a6 = c0048dM137C0.f136j;
        AbstractC3284h.m5895b(c3385a6);
        c3487w = c3385a6.f11451d;
        long j8 = c0048dM137C0.f138l;
        if (z4) {
            AbstractC2739D.m5294r(this, 2).m5375M0();
            linkedHashMap = this.f155C;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
            }
            linkedHashMap.put(AbstractC2637c.f9008a, Integer.valueOf(Math.round(c3487w.m6110c(0))));
            linkedHashMap.put(AbstractC2637c.f9009b, Integer.valueOf(Math.round(c3487w.m6110c(c3487w.f11795e - 1))));
            this.f155C = linkedHashMap;
        }
        i4 = (int) (j8 >> c2);
        int i12 = (int) (j8 & j5);
        iMin = Math.min(i4, 262142);
        if (i4 == Integer.MAX_VALUE) {
            iMin2 = Integer.MAX_VALUE;
        } else {
            iMin2 = Math.min(i4, 262142);
        }
        if (iMin2 == Integer.MAX_VALUE) {
            i5 = iMin;
        } else {
            i5 = iMin2;
        }
        int iM2835o4 = AbstractC1541a.m2835o(i5);
        AbstractC2624G abstractC2624GMo5123d3 = interfaceC2657w.mo5123d(AbstractC1541a.m2822d(iMin, iMin2, Math.min(iM2835o4, i12), i12 != Integer.MAX_VALUE ? Math.min(iM2835o4, i12) : Integer.MAX_VALUE));
        Map map3 = this.f155C;
        AbstractC3284h.m5895b(map3);
        return abstractC2747L.mo5111w(i4, i12, map3, new C0052h(abstractC2624GMo5123d3, 0));
    }
}
