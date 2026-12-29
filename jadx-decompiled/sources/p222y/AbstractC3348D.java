package p222y;

import p008B2.C0039g;
import p029F3.AbstractC0624y;
import p035H.AbstractC0689S0;
import p035H.C0654A0;
import p035H.C0665G;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0716e;
import p035H.C0724h0;
import p035H.C0726i0;
import p035H.C0732l0;
import p035H.InterfaceC0717e0;
import p045J0.InterfaceC0906b;
import p068O1.C1142f;
import p074P2.C1235d;
import p079R.AbstractC1290h;
import p079R.AbstractC1302t;
import p107Z.C1506c;
import p111a.AbstractC1541a;
import p152i3.C2246m;
import p156j3.AbstractC2349l;
import p158k0.C2387f;
import p158k0.C2396o;
import p162l.C2488j0;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p179o3.AbstractC2672i;
import p190r.C2838P;
import p195s.C3028W;
import p195s.EnumC3025T;
import p199t.C3120n;
import p199t.C3122o;
import p199t.EnumC3080L;
import p207v.C3182g;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p213w0.C3257r;
import p217x.C3304F;
import p217x.C3311d;
import p217x.C3314g;
import p217x.C3326s;
import p217x.C3328u;
import p217x.C3330w;
import p217x.InterfaceC3305G;
import p217x.InterfaceC3329v;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: y.D */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3348D {

    /* JADX INFO: renamed from: A */
    public final InterfaceC0717e0 f11282A;

    /* JADX INFO: renamed from: B */
    public final InterfaceC0717e0 f11283B;

    /* JADX INFO: renamed from: C */
    public final C0732l0 f11284C;

    /* JADX INFO: renamed from: D */
    public final C0732l0 f11285D;

    /* JADX INFO: renamed from: E */
    public final C0732l0 f11286E;

    /* JADX INFO: renamed from: F */
    public final C0732l0 f11287F;

    /* JADX INFO: renamed from: a */
    public final C0732l0 f11288a;

    /* JADX INFO: renamed from: b */
    public final C2396o f11289b;

    /* JADX INFO: renamed from: c */
    public final C1142f f11290c;

    /* JADX INFO: renamed from: d */
    public int f11291d;

    /* JADX INFO: renamed from: e */
    public int f11292e;

    /* JADX INFO: renamed from: f */
    public long f11293f;

    /* JADX INFO: renamed from: g */
    public long f11294g;

    /* JADX INFO: renamed from: h */
    public float f11295h;

    /* JADX INFO: renamed from: i */
    public float f11296i;

    /* JADX INFO: renamed from: j */
    public final C1235d f11297j;

    /* JADX INFO: renamed from: k */
    public final boolean f11298k;

    /* JADX INFO: renamed from: l */
    public int f11299l;

    /* JADX INFO: renamed from: m */
    public InterfaceC3329v f11300m;

    /* JADX INFO: renamed from: n */
    public boolean f11301n;

    /* JADX INFO: renamed from: o */
    public final C0732l0 f11302o;

    /* JADX INFO: renamed from: p */
    public InterfaceC0906b f11303p;

    /* JADX INFO: renamed from: q */
    public final C3182g f11304q;

    /* JADX INFO: renamed from: r */
    public final C0726i0 f11305r;

    /* JADX INFO: renamed from: s */
    public final C0726i0 f11306s;

    /* JADX INFO: renamed from: t */
    public final C3330w f11307t;

    /* JADX INFO: renamed from: u */
    public final C2387f f11308u;

    /* JADX INFO: renamed from: v */
    public final C3311d f11309v;

    /* JADX INFO: renamed from: w */
    public final C0732l0 f11310w;

    /* JADX INFO: renamed from: x */
    public final C3345A f11311x;

    /* JADX INFO: renamed from: y */
    public long f11312y;

    /* JADX INFO: renamed from: z */
    public final C3328u f11313z;

    public AbstractC3348D(float f, int i4) {
        double d3 = f;
        if (-0.5d > d3 || d3 > 0.5d) {
            throw new IllegalArgumentException(("currentPageOffsetFraction " + f + " is not within the range -0.5 to 0.5").toString());
        }
        C1506c c1506c = new C1506c(0L);
        C0702Z c0702z = C0702Z.f2914n;
        this.f11288a = C0713d.m1369G(c1506c, c0702z);
        this.f11289b = new C2396o(19, this);
        C1142f c1142f = new C1142f();
        c1142f.f4257b = this;
        c1142f.f4258c = C0713d.m1368F(i4);
        c1142f.f4259d = C0713d.m1367E(f);
        c1142f.f4261f = new C3326s(i4);
        this.f11290c = c1142f;
        this.f11291d = i4;
        this.f11293f = Long.MAX_VALUE;
        C3257r c3257r = new C3257r(4, this);
        C1235d c1235d = new C1235d();
        c1235d.f4534a = c3257r;
        c1235d.f4535b = new C3122o(c1235d);
        c1235d.f4536c = new C3028W();
        Boolean bool = Boolean.FALSE;
        C0702Z c0702z2 = C0702Z.f2914n;
        c1235d.f4537d = C0713d.m1369G(bool, c0702z2);
        c1235d.f4538e = C0713d.m1369G(bool, c0702z2);
        c1235d.f4539f = C0713d.m1369G(bool, c0702z2);
        this.f11297j = c1235d;
        this.f11298k = true;
        this.f11299l = -1;
        C3378w c3378w = AbstractC3353I.f11324b;
        C0702Z c0702z3 = C0702Z.f2911k;
        this.f11302o = C0713d.m1369G(c3378w, c0702z3);
        this.f11303p = AbstractC3353I.f11325c;
        this.f11304q = new C3182g();
        this.f11305r = C0713d.m1368F(-1);
        this.f11306s = C0713d.m1368F(i4);
        C0039g c0039g = AbstractC0689S0.f2868a;
        new C0716e(0);
        new C0665G();
        new C0716e(0);
        new C0665G();
        this.f11307t = new C3330w();
        this.f11308u = new C2387f(2);
        this.f11309v = new C3311d();
        this.f11310w = C0713d.m1369G(null, c0702z);
        this.f11311x = new C3345A(this);
        this.f11312y = AbstractC1541a.m2824e(0, 0, 15);
        this.f11313z = new C3328u();
        C2246m c2246m = C2246m.f7694a;
        this.f11282A = C0713d.m1369G(c2246m, c0702z3);
        this.f11283B = C0713d.m1369G(c2246m, c0702z3);
        Boolean bool2 = Boolean.FALSE;
        this.f11284C = C0713d.m1369G(bool2, c0702z);
        this.f11285D = C0713d.m1369G(bool2, c0702z);
        this.f11286E = C0713d.m1369G(bool2, c0702z);
        this.f11287F = C0713d.m1369G(bool2, c0702z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008e, code lost:
    
        if (r7 == r5) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object m5932p(AbstractC3348D abstractC3348D, EnumC3025T enumC3025T, InterfaceC3206e interfaceC3206e, AbstractC2666c abstractC2666c) {
        C3346B c3346b;
        if (abstractC2666c instanceof C3346B) {
            c3346b = (C3346B) abstractC2666c;
            int i4 = c3346b.f11278q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3346b.f11278q = i4 - Integer.MIN_VALUE;
            } else {
                c3346b = new C3346B(abstractC3348D, abstractC2666c);
            }
        } else {
            c3346b = new C3346B(abstractC3348D, abstractC2666c);
        }
        Object obj = c3346b.f11276o;
        int i5 = c3346b.f11278q;
        C2246m c2246m = C2246m.f7694a;
        Object obj2 = EnumC2577a.f8847i;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj);
            c3346b.f11273l = abstractC3348D;
            c3346b.f11274m = enumC3025T;
            c3346b.f11275n = (AbstractC2672i) interfaceC3206e;
            c3346b.f11278q = 1;
            Object objM5921e = abstractC3348D.f11309v.m5921e(c3346b);
            if (objM5921e != obj2) {
                objM5921e = c2246m;
            }
            if (objM5921e != obj2) {
            }
            return obj2;
        }
        if (i5 == 1) {
            interfaceC3206e = (InterfaceC3206e) c3346b.f11275n;
            enumC3025T = c3346b.f11274m;
            abstractC3348D = c3346b.f11273l;
            AbstractC3457a.m6026U(obj);
        } else {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            abstractC3348D = c3346b.f11273l;
            AbstractC3457a.m6026U(obj);
        }
        abstractC3348D.f11305r.m1413h(-1);
        return c2246m;
        if (!abstractC3348D.f11297j.m2241g()) {
            abstractC3348D.f11306s.m1413h(abstractC3348D.m5938g());
        }
        C1235d c1235d = abstractC3348D.f11297j;
        c3346b.f11273l = abstractC3348D;
        c3346b.f11274m = null;
        c3346b.f11275n = null;
        c3346b.f11278q = 2;
        c1235d.getClass();
        Object objM1203f = AbstractC0624y.m1203f(new C3120n(c1235d, enumC3025T, interfaceC3206e, null), c3346b);
        if (objM1203f != EnumC2577a.f8847i) {
            objM1203f = C2246m.f7694a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: a */
    public final Object m5933a(int i4, C2838P c2838p, AbstractC2666c abstractC2666c) {
        C3381z c3381z;
        AbstractC3348D abstractC3348D;
        C2838P c2838p2;
        int i5 = i4;
        if (abstractC2666c instanceof C3381z) {
            c3381z = (C3381z) abstractC2666c;
            int i6 = c3381z.f11441q;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c3381z.f11441q = i6 - Integer.MIN_VALUE;
            } else {
                c3381z = new C3381z(this, abstractC2666c);
            }
        } else {
            c3381z = new C3381z(this, abstractC2666c);
        }
        Object obj = c3381z.f11439o;
        int i7 = c3381z.f11441q;
        C2246m c2246m = C2246m.f7694a;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i7 == 0) {
            AbstractC3457a.m6026U(obj);
            if ((i5 != m5938g() || ((C0724h0) this.f11290c.f4259d).m1410g() != 0.0f) && mo5940i() != 0) {
                c3381z.f11436l = this;
                c3381z.f11437m = c2838p;
                c3381z.f11438n = i5;
                c3381z.f11441q = 1;
                Object objM5921e = this.f11309v.m5921e(c3381z);
                if (objM5921e != enumC2577a) {
                    objM5921e = c2246m;
                }
                if (objM5921e != enumC2577a) {
                    abstractC3348D = this;
                    c2838p2 = c2838p;
                }
            }
        }
        if (i7 != 1) {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
            return c2246m;
        }
        i5 = c3381z.f11438n;
        C2838P c2838p3 = c3381z.f11437m;
        abstractC3348D = c3381z.f11436l;
        AbstractC3457a.m6026U(obj);
        c2838p2 = c2838p3;
        double d3 = 0.0f;
        if (-0.5d > d3 || d3 > 0.5d) {
            throw new IllegalArgumentException(("pageOffsetFraction 0.0 is not within the range -0.5 to 0.5").toString());
        }
        int iM5935d = abstractC3348D.m5935d(i5);
        float fM5942k = 0.0f * abstractC3348D.m5942k();
        C2396o c2396o = abstractC3348D.f11289b;
        C0654A0 c0654a0 = new C0654A0(14, abstractC3348D);
        c3381z.f11436l = null;
        c3381z.f11437m = null;
        c3381z.f11441q = 2;
        float f = AbstractC3353I.f11323a;
        Object objM5946o = ((AbstractC3348D) c2396o.f8324j).m5946o(EnumC3025T.f10377i, new C3351G(c0654a0, iM5935d, c2396o, fM5942k, c2838p2, null), c3381z);
        if (objM5946o != enumC2577a) {
            objM5946o = c2246m;
        }
        if (objM5946o != enumC2577a) {
            objM5946o = c2246m;
        }
        return objM5946o == enumC2577a ? enumC2577a : c2246m;
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX INFO: renamed from: c */
    public final void m5934c(C3378w c3378w, boolean z4) {
        C3366k c3366k = c3378w.f11426i;
        C1142f c1142f = this.f11290c;
        boolean z5 = true;
        if (z4) {
            ((C0724h0) c1142f.f4259d).m1411h(c3378w.f11427j);
        } else {
            c1142f.getClass();
            ?? r10 = c3378w.f11418a;
            c1142f.f4260e = c3366k != null ? c3366k.f11370d : null;
            if (c1142f.f4256a || !r10.isEmpty()) {
                c1142f.f4256a = true;
                int i4 = c3366k != null ? c3366k.f11367a : 0;
                float f = c3378w.f11427j;
                ((C0726i0) c1142f.f4258c).m1413h(i4);
                C3326s c3326s = (C3326s) c1142f.f4261f;
                if (i4 != c3326s.f11247j) {
                    c3326s.f11247j = i4;
                    int i5 = (i4 / 30) * 30;
                    c3326s.f11246i.setValue(AbstractC3457a.m6028W(Math.max(i5 - 100, 0), i5 + 130));
                }
                ((C0724h0) c1142f.f4259d).m1411h(f);
            }
            if (this.f11299l != -1 && !r10.isEmpty()) {
                if (this.f11299l != (this.f11301n ? ((C3366k) AbstractC2349l.m4552X(r10)).f11367a + 1 : ((C3366k) AbstractC2349l.m4547S(r10)).f11367a - 1)) {
                    this.f11299l = -1;
                    InterfaceC3329v interfaceC3329v = this.f11300m;
                    if (interfaceC3329v != null) {
                        interfaceC3329v.cancel();
                    }
                    this.f11300m = null;
                }
            }
        }
        this.f11302o.setValue(c3378w);
        boolean z6 = c3378w.f11429l;
        C3366k c3366k2 = c3378w.f11425h;
        this.f11284C.setValue(Boolean.valueOf(z6));
        if ((c3366k2 != null ? c3366k2.f11367a : 0) == 0 && c3378w.f11428k == 0) {
            z5 = false;
        }
        this.f11285D.setValue(Boolean.valueOf(z5));
        if (c3366k2 != null) {
            this.f11291d = c3366k2.f11367a;
        }
        this.f11292e = c3378w.f11428k;
        AbstractC1290h abstractC1290hM2330c = AbstractC1302t.m2330c();
        InterfaceC3204c interfaceC3204cMo2270f = abstractC1290hM2330c != null ? abstractC1290hM2330c.mo2270f() : null;
        AbstractC1290h abstractC1290hM2331d = AbstractC1302t.m2331d(abstractC1290hM2330c);
        try {
            if (Math.abs(this.f11296i) > 0.5f && this.f11298k && m5944m(this.f11296i)) {
                m5945n(this.f11296i, c3378w);
            }
            AbstractC1302t.m2333f(abstractC1290hM2330c, abstractC1290hM2331d, interfaceC3204cMo2270f);
            this.f11293f = AbstractC3353I.m5947a(c3378w, mo5940i());
            mo5940i();
            int iM5954a = (int) (c3378w.f11422e == EnumC3080L.f10572j ? c3378w.m5954a() >> 32 : c3378w.m5954a() & 4294967295L);
            c3378w.f11430m.getClass();
            this.f11294g = AbstractC3457a.m6059p(0, 0, iM5954a);
        } catch (Throwable th) {
            AbstractC1302t.m2333f(abstractC1290hM2330c, abstractC1290hM2331d, interfaceC3204cMo2270f);
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m5935d(int i4) {
        if (mo5940i() > 0) {
            return AbstractC3457a.m6059p(i4, 0, mo5940i() - 1);
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m5936e() {
        return ((Boolean) this.f11285D.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m5937f() {
        return ((Boolean) this.f11284C.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: g */
    public final int m5938g() {
        return ((C0726i0) this.f11290c.f4258c).m1412g();
    }

    /* JADX INFO: renamed from: h */
    public final C3378w m5939h() {
        return (C3378w) this.f11302o.getValue();
    }

    /* JADX INFO: renamed from: i */
    public abstract int mo5940i();

    /* JADX INFO: renamed from: j */
    public final int m5941j() {
        return ((C3378w) this.f11302o.getValue()).f11419b;
    }

    /* JADX INFO: renamed from: k */
    public final int m5942k() {
        return ((C3378w) this.f11302o.getValue()).f11420c + m5941j();
    }

    /* JADX INFO: renamed from: l */
    public final long m5943l() {
        return ((C1506c) this.f11288a.getValue()).f5254a;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m5944m(float f) {
        if (m5939h().f11422e == EnumC3080L.f10571i) {
            if (Math.signum(f) == Math.signum(-C1506c.m2723e(m5943l()))) {
                return true;
            }
        } else if (Math.signum(f) == Math.signum(-C1506c.m2722d(m5943l()))) {
            return true;
        }
        return ((int) C1506c.m2722d(m5943l())) == 0 && ((int) C1506c.m2723e(m5943l())) == 0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX INFO: renamed from: n */
    public final void m5945n(float f, C3378w c3378w) {
        InterfaceC3329v interfaceC3329v;
        InterfaceC3329v interfaceC3329v2;
        InterfaceC3329v interfaceC3329v3;
        InterfaceC3329v interfaceC3329v4;
        ?? r4 = c3378w.f11418a;
        if (this.f11298k && !r4.isEmpty()) {
            boolean z4 = f > 0.0f;
            int i4 = z4 ? ((C3366k) AbstractC2349l.m4552X(r4)).f11367a + 1 : ((C3366k) AbstractC2349l.m4547S(r4)).f11367a - 1;
            if (i4 < 0 || i4 >= mo5940i()) {
                return;
            }
            if (i4 != this.f11299l) {
                if (this.f11301n != z4 && (interfaceC3329v4 = this.f11300m) != null) {
                    interfaceC3329v4.cancel();
                }
                this.f11301n = z4;
                this.f11299l = i4;
                long j4 = this.f11312y;
                C3330w c3330w = this.f11307t;
                C2488j0 c2488j0 = c3330w.f11256b;
                if (c2488j0 != null) {
                    C3304F c3304f = new C3304F(c2488j0, i4, j4, c3330w.f11255a);
                    ((InterfaceC3305G) c2488j0.f8629d).mo5919d(c3304f);
                    interfaceC3329v3 = c3304f;
                } else {
                    interfaceC3329v3 = C3314g.f11208i;
                }
                this.f11300m = interfaceC3329v3;
            }
            if (z4) {
                if ((((C3366k) AbstractC2349l.m4552X(r4)).f11378l + (c3378w.f11419b + c3378w.f11420c)) - c3378w.f11424g >= f || (interfaceC3329v2 = this.f11300m) == null) {
                    return;
                }
                interfaceC3329v2.mo5914a();
                return;
            }
            if (c3378w.f11423f - ((C3366k) AbstractC2349l.m4547S(r4)).f11378l >= (-f) || (interfaceC3329v = this.f11300m) == null) {
                return;
            }
            interfaceC3329v.mo5914a();
        }
    }

    /* JADX INFO: renamed from: o */
    public final Object m5946o(EnumC3025T enumC3025T, InterfaceC3206e interfaceC3206e, AbstractC2666c abstractC2666c) {
        return m5932p(this, enumC3025T, interfaceC3206e, abstractC2666c);
    }
}
