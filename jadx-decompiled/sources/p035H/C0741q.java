package p035H;

import android.os.Trace;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import p003A2.C0020c;
import p005B.AbstractC0025a;
import p039I.AbstractC0791C;
import p039I.C0790B;
import p039I.C0793E;
import p039I.C0794a;
import p039I.C0795b;
import p039I.C0796c;
import p039I.C0798e;
import p039I.C0799f;
import p039I.C0801h;
import p039I.C0802i;
import p039I.C0803j;
import p039I.C0804k;
import p039I.C0805l;
import p039I.C0806m;
import p039I.C0807n;
import p039I.C0808o;
import p039I.C0809p;
import p039I.C0811r;
import p039I.C0812s;
import p039I.C0814u;
import p039I.C0816w;
import p039I.C0817x;
import p039I.C0818y;
import p039I.C0819z;
import p044J.C0902d;
import p071P.C1192b;
import p071P.C1194d;
import p071P.C1195e;
import p079R.AbstractC1298p;
import p083S.AbstractC1318b;
import p152i3.C2239f;
import p156j3.AbstractC2354q;
import p159k1.C2412i;
import p162l.C2488j0;
import p176o.AbstractC2589H;
import p176o.C2582A;
import p176o.C2584C;
import p176o.C2585D;
import p176o.C2608q;
import p176o.C2610s;
import p176o.C2615x;
import p176o.C2616y;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3298v;
import p221x3.InterfaceC3340a;
import p221x3.InterfaceC3342c;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: H.q */
/* JADX INFO: loaded from: classes.dex */
public final class C0741q {

    /* JADX INFO: renamed from: A */
    public int f2984A;

    /* JADX INFO: renamed from: B */
    public boolean f2985B;

    /* JADX INFO: renamed from: C */
    public final C0739p f2986C;

    /* JADX INFO: renamed from: D */
    public final C0742q0 f2987D;

    /* JADX INFO: renamed from: E */
    public boolean f2988E;

    /* JADX INFO: renamed from: F */
    public C0672J0 f2989F;

    /* JADX INFO: renamed from: G */
    public C0674K0 f2990G;

    /* JADX INFO: renamed from: H */
    public C0678M0 f2991H;

    /* JADX INFO: renamed from: I */
    public boolean f2992I;

    /* JADX INFO: renamed from: J */
    public InterfaceC0740p0 f2993J;

    /* JADX INFO: renamed from: K */
    public C0794a f2994K;

    /* JADX INFO: renamed from: L */
    public final C0795b f2995L;

    /* JADX INFO: renamed from: M */
    public C0710c f2996M;

    /* JADX INFO: renamed from: N */
    public C0796c f2997N;

    /* JADX INFO: renamed from: O */
    public boolean f2998O;

    /* JADX INFO: renamed from: P */
    public int f2999P;

    /* JADX INFO: renamed from: a */
    public final C2488j0 f3000a;

    /* JADX INFO: renamed from: b */
    public final AbstractC0747t f3001b;

    /* JADX INFO: renamed from: c */
    public final C0674K0 f3002c;

    /* JADX INFO: renamed from: d */
    public final C2584C f3003d;

    /* JADX INFO: renamed from: e */
    public final C0794a f3004e;

    /* JADX INFO: renamed from: f */
    public final C0794a f3005f;

    /* JADX INFO: renamed from: g */
    public final C0753w f3006g;

    /* JADX INFO: renamed from: i */
    public C0738o0 f3008i;

    /* JADX INFO: renamed from: j */
    public int f3009j;

    /* JADX INFO: renamed from: k */
    public int f3010k;

    /* JADX INFO: renamed from: l */
    public int f3011l;

    /* JADX INFO: renamed from: n */
    public int[] f3013n;

    /* JADX INFO: renamed from: o */
    public C2608q f3014o;

    /* JADX INFO: renamed from: p */
    public boolean f3015p;

    /* JADX INFO: renamed from: q */
    public boolean f3016q;

    /* JADX INFO: renamed from: u */
    public C0020c f3020u;

    /* JADX INFO: renamed from: v */
    public boolean f3021v;

    /* JADX INFO: renamed from: x */
    public boolean f3023x;

    /* JADX INFO: renamed from: z */
    public int f3025z;

    /* JADX INFO: renamed from: h */
    public final C0742q0 f3007h = new C0742q0(1);

    /* JADX INFO: renamed from: m */
    public final C0685Q f3012m = new C0685Q();

    /* JADX INFO: renamed from: r */
    public final ArrayList f3017r = new ArrayList();

    /* JADX INFO: renamed from: s */
    public final C0685Q f3018s = new C0685Q();

    /* JADX INFO: renamed from: t */
    public InterfaceC0740p0 f3019t = C1195e.f4449l;

    /* JADX INFO: renamed from: w */
    public final C0685Q f3022w = new C0685Q();

    /* JADX INFO: renamed from: y */
    public int f3024y = -1;

    public C0741q(C2488j0 c2488j0, AbstractC0747t abstractC0747t, C0674K0 c0674k0, C2584C c2584c, C0794a c0794a, C0794a c0794a2, C0753w c0753w) {
        this.f3000a = c2488j0;
        this.f3001b = abstractC0747t;
        this.f3002c = c0674k0;
        this.f3003d = c2584c;
        this.f3004e = c0794a;
        this.f3005f = c0794a2;
        this.f3006g = c0753w;
        this.f2985B = abstractC0747t.mo1271e() || abstractC0747t.mo1269c();
        this.f2986C = new C0739p(0, this);
        this.f2987D = new C0742q0(1);
        C0672J0 c0672j0M1311d = c0674k0.m1311d();
        c0672j0M1311d.m1296c();
        this.f2989F = c0672j0M1311d;
        C0674K0 c0674k1 = new C0674K0();
        if (abstractC0747t.mo1271e()) {
            c0674k1.m1310c();
        }
        if (abstractC0747t.mo1269c()) {
            c0674k1.f2821r = new C2610s();
        }
        this.f2990G = c0674k1;
        C0678M0 c0678m0M1312f = c0674k1.m1312f();
        c0678m0M1312f.m1330e(true);
        this.f2991H = c0678m0M1312f;
        this.f2995L = new C0795b(this, c0794a);
        C0672J0 c0672j0M1311d2 = this.f2990G.m1311d();
        try {
            C0710c c0710cM1294a = c0672j0M1311d2.m1294a(0);
            c0672j0M1311d2.m1296c();
            this.f2996M = c0710cM1294a;
            this.f2997N = new C0796c();
        } catch (Throwable th) {
            c0672j0M1311d2.m1296c();
            throw th;
        }
    }

    /* JADX INFO: renamed from: L */
    public static final int m1428L(C0741q c0741q, int i4, boolean z4, int i5) {
        C0672J0 c0672j0 = c0741q.f2989F;
        C0795b c0795b = c0741q.f2995L;
        int[] iArr = c0672j0.f2799b;
        int i6 = i4 * 5;
        if ((iArr[i6 + 1] & 134217728) != 0) {
            int i7 = iArr[i6];
            Object objM1303j = c0672j0.m1303j(iArr, i4);
            if (i7 == 206 && AbstractC3284h.m5894a(objM1303j, C0713d.f2930e)) {
                Object objM1300g = c0672j0.m1300g(i4, 0);
                C0735n c0735n = objM1300g instanceof C0735n ? (C0735n) objM1300g : null;
                if (c0735n != null) {
                    for (C0741q c0741q2 : c0735n.f2965i.f2973e) {
                        C0795b c0795b2 = c0741q2.f2995L;
                        C0674K0 c0674k0 = c0741q2.f3002c;
                        if (c0674k0.f2813j > 0 && C0713d.m1387g(c0674k0.f2812i, 0)) {
                            C0794a c0794a = new C0794a();
                            c0741q2.f2994K = c0794a;
                            C0672J0 c0672j0M1311d = c0674k0.m1311d();
                            try {
                                c0741q2.f2989F = c0672j0M1311d;
                                C0794a c0794a2 = c0795b2.f3189b;
                                try {
                                    c0795b2.f3189b = c0794a;
                                    c0741q2.m1439K(0);
                                    c0795b2.m1610b();
                                    if (c0795b2.f3190c) {
                                        c0795b2.f3189b.f3187e.m1607b0(C0816w.f3225c);
                                        if (c0795b2.f3190c) {
                                            c0795b2.m1612d(false);
                                            c0795b2.m1612d(false);
                                            c0795b2.f3189b.f3187e.m1607b0(C0802i.f3207c);
                                            c0795b2.f3190c = false;
                                        }
                                    }
                                    c0795b2.f3189b = c0794a2;
                                    c0672j0M1311d.m1296c();
                                } catch (Throwable th) {
                                    c0795b2.f3189b = c0794a2;
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                c0672j0M1311d.m1296c();
                                throw th2;
                            }
                        }
                        c0741q.f3001b.mo1276l(c0741q2.f3006g);
                    }
                }
                return C0713d.m1394n(iArr, i4);
            }
            if (!C0713d.m1392l(iArr, i4)) {
                return C0713d.m1394n(iArr, i4);
            }
        } else if (C0713d.m1387g(iArr, i4)) {
            int i8 = iArr[i6 + 3] + i4;
            int iM1428L = 0;
            for (int i9 = i4 + 1; i9 < i8; i9 += iArr[(i9 * 5) + 3]) {
                boolean zM1392l = C0713d.m1392l(iArr, i9);
                if (zM1392l) {
                    c0795b.m1611c();
                    Object objM1302i = c0672j0.m1302i(i9);
                    c0795b.m1611c();
                    c0795b.f3195h.f3026i.add(objM1302i);
                }
                iM1428L += m1428L(c0741q, i9, zM1392l || z4, zM1392l ? 0 : i5 + iM1428L);
                if (zM1392l) {
                    c0795b.m1611c();
                    c0795b.m1609a();
                }
            }
            if (!C0713d.m1392l(iArr, i4)) {
                return iM1428L;
            }
        } else if (!C0713d.m1392l(iArr, i4)) {
            return C0713d.m1394n(iArr, i4);
        }
        return 1;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m1429A() {
        C0752v0 c0752v0M1483y;
        return (this.f2998O || this.f3023x || this.f3021v || (c0752v0M1483y = m1483y()) == null || (c0752v0M1483y.f3050a & 8) != 0) ? false : true;
    }

    /* JADX INFO: renamed from: B */
    public final void m1430B(ArrayList arrayList) {
        C0794a c0794a = this.f3005f;
        C0795b c0795b = this.f2995L;
        C0794a c0794a2 = c0795b.f3189b;
        try {
            c0795b.f3189b = c0794a;
            c0794a.f3187e.m1607b0(C0814u.f3223c);
            if (arrayList.size() <= 0) {
                c0795b.f3189b.f3187e.m1607b0(C0803j.f3208c);
                c0795b.f3193f = 0;
                c0795b.f3189b = c0794a2;
            } else {
                C2239f c2239f = (C2239f) arrayList.get(0);
                AbstractC0711c0 abstractC0711c0 = (AbstractC0711c0) c2239f.f7683i;
                abstractC0711c0.getClass();
                throw null;
            }
        } catch (Throwable th) {
            c0795b.f3189b = c0794a2;
            throw th;
        }
    }

    /* JADX INFO: renamed from: C */
    public final Object m1431C() {
        if (!this.f2998O) {
            Object objM1301h = this.f2989F.m1301h();
            if (!this.f3023x || (objM1301h instanceof C0735n)) {
                return objM1301h;
            }
        } else if (this.f3016q) {
            C0713d.m1401u("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        return C0733m.f2959a;
    }

    /* JADX INFO: renamed from: D */
    public final int m1432D(int i4) {
        int iM1395o = C0713d.m1395o(this.f2989F.f2799b, i4) + 1;
        int i5 = 0;
        while (iM1395o < i4) {
            if (!C0713d.m1391k(this.f2989F.f2799b, iM1395o)) {
                i5++;
            }
            iM1395o += C0713d.m1389i(this.f2989F.f2799b, iM1395o);
        }
        return i5;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m1433E(C0020c c0020c) {
        C0793E c0793e = this.f3004e.f3187e;
        if (!c0793e.m1604Y()) {
            C0713d.m1401u("Expected applyChanges() to have been called");
            throw null;
        }
        if (((C2582A) c0020c.f43j).f8861e <= 0 && this.f3017r.isEmpty()) {
            return false;
        }
        m1474p(c0020c, null);
        return c0793e.m1605Z();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003a  */
    /* JADX WARN: Code duplicated, block: B:134:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:164:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f4 A[LOOP:6: B:34:0x00ae->B:50:0x00f4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:54:0x0108  */
    /* JADX WARN: Code duplicated, block: B:61:0x013f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0141  */
    /* JADX WARN: Code duplicated, block: B:65:0x0146  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:66:0x0154
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX INFO: renamed from: F */
    public final void m1434F() {
        /*
            Method dump skipped, instruction units count: 739
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p035H.C0741q.m1434F():void");
    }

    /* JADX INFO: renamed from: G */
    public final void m1435G() {
        m1439K(this.f2989F.f2804g);
        C0795b c0795b = this.f2995L;
        c0795b.m1612d(false);
        C0685Q c0685q = c0795b.f3191d;
        C0741q c0741q = c0795b.f3188a;
        C0672J0 c0672j0 = c0741q.f2989F;
        if (c0672j0.f2800c > 0) {
            int i4 = c0672j0.f2806i;
            int i5 = c0685q.f2863b;
            if ((i5 > 0 ? c0685q.f2862a[i5 - 1] : -2) != i4) {
                if (!c0795b.f3190c && c0795b.f3192e) {
                    c0795b.m1612d(false);
                    c0795b.f3189b.f3187e.m1607b0(C0805l.f3210c);
                    c0795b.f3190c = true;
                }
                if (i4 > 0) {
                    C0710c c0710cM1294a = c0672j0.m1294a(i4);
                    c0685q.m1355b(i4);
                    c0795b.m1612d(false);
                    C0793E c0793e = c0795b.f3189b.f3187e;
                    C0804k c0804k = C0804k.f3209c;
                    int i6 = c0804k.f3174b;
                    c0793e.m1608c0(c0804k);
                    AbstractC3457a.m6024S(c0793e, 0, c0710cM1294a);
                    int i7 = c0793e.f3185k;
                    int i8 = c0804k.f3173a;
                    if (i7 != C0793E.m1601V(c0793e, i8) || c0793e.f3186l != C0793E.m1601V(c0793e, i6)) {
                        StringBuilder sb = new StringBuilder();
                        int i9 = 0;
                        for (int i10 = 0; i10 < i8; i10++) {
                            if (((1 << i10) & c0793e.f3185k) != 0) {
                                if (i9 > 0) {
                                    sb.append(", ");
                                }
                                sb.append(c0804k.mo1573b(i10));
                                i9++;
                            }
                        }
                        String string = sb.toString();
                        StringBuilder sbM51m = AbstractC0025a.m51m(string, "StringBuilder().apply(builderAction).toString()");
                        int i11 = 0;
                        for (int i12 = 0; i12 < i6; i12++) {
                            if (((1 << i12) & c0793e.f3186l) != 0) {
                                if (i9 > 0) {
                                    sbM51m.append(", ");
                                }
                                sbM51m.append(c0804k.mo1574c(i12));
                                i11++;
                            }
                        }
                        String string2 = sbM51m.toString();
                        AbstractC3284h.m5897d(string2, "StringBuilder().apply(builderAction).toString()");
                        StringBuilder sb2 = new StringBuilder("Error while pushing ");
                        sb2.append(c0804k);
                        sb2.append(". Not all arguments were provided. Missing ");
                        AbstractC0025a.m56r(sb2, i9, " int arguments (", string, ") and ");
                        AbstractC0025a.m61w(sb2, i11, " object arguments (", string2, ").");
                        throw null;
                    }
                    c0795b.f3190c = true;
                }
            }
        }
        c0795b.f3189b.f3187e.m1607b0(C0812s.f3221c);
        int i13 = c0795b.f3193f;
        C0672J0 c0672j1 = c0741q.f2989F;
        c0795b.f3193f = c0672j1.f2799b[(c0672j1.f2804g * 5) + 3] + i13;
    }

    /* JADX INFO: renamed from: H */
    public final void m1436H(InterfaceC0740p0 interfaceC0740p0) {
        C0020c c0020c = this.f3020u;
        if (c0020c == null) {
            c0020c = new C0020c(8);
            this.f3020u = c0020c;
        }
        ((SparseArray) c0020c.f43j).put(this.f2989F.f2804g, interfaceC0740p0);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022  */
    /* JADX INFO: renamed from: I */
    public final void m1437I(int i4, int i5, int i6) {
        C0672J0 c0672j0 = this.f2989F;
        if (i4 == i5) {
            i6 = i4;
        } else if (i4 != i6 && i5 != i6) {
            int[] iArr = c0672j0.f2799b;
            int[] iArr2 = c0672j0.f2799b;
            int i7 = iArr[(i4 * 5) + 2];
            if (i7 == i5) {
                i6 = i5;
            } else {
                int i8 = iArr[(i5 * 5) + 2];
                if (i8 == i4) {
                    i6 = i4;
                } else if (i7 == i8) {
                    i6 = i7;
                } else {
                    int iM1395o = i4;
                    int i9 = 0;
                    while (iM1395o > 0 && iM1395o != i6) {
                        iM1395o = C0713d.m1395o(iArr2, iM1395o);
                        i9++;
                    }
                    int iM1395o2 = i5;
                    int i10 = 0;
                    while (iM1395o2 > 0 && iM1395o2 != i6) {
                        iM1395o2 = C0713d.m1395o(iArr2, iM1395o2);
                        i10++;
                    }
                    int i11 = i9 - i10;
                    int i12 = i4;
                    for (int i13 = 0; i13 < i11; i13++) {
                        i12 = iArr[(i12 * 5) + 2];
                    }
                    int i14 = i10 - i9;
                    int i15 = i5;
                    for (int i16 = 0; i16 < i14; i16++) {
                        i15 = iArr[(i15 * 5) + 2];
                    }
                    i6 = i12;
                    for (int i17 = i15; i6 != i17; i17 = iArr[(i17 * 5) + 2]) {
                        i6 = iArr[(i6 * 5) + 2];
                    }
                }
            }
        }
        while (i4 > 0 && i4 != i6) {
            if (C0713d.m1392l(c0672j0.f2799b, i4)) {
                this.f2995L.m1609a();
            }
            i4 = c0672j0.f2799b[(i4 * 5) + 2];
        }
        m1475q(i5, i6);
    }

    /* JADX INFO: renamed from: J */
    public final Object m1438J() {
        if (!this.f2998O) {
            Object objM1301h = this.f2989F.m1301h();
            if (!this.f3023x || (objM1301h instanceof C0735n)) {
                return objM1301h instanceof C0666G0 ? ((C0666G0) objM1301h).f2783a : objM1301h;
            }
        } else if (this.f3016q) {
            C0713d.m1401u("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        return C0733m.f2959a;
    }

    /* JADX INFO: renamed from: K */
    public final void m1439K(int i4) {
        m1428L(this, i4, false, 0);
        this.f2995L.m1611c();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008f  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00df  */
    /* JADX INFO: renamed from: M */
    public final void m1440M() {
        int iRotateLeft;
        if (this.f3017r.isEmpty()) {
            this.f3010k = this.f2989F.m1305l() + this.f3010k;
            return;
        }
        C0672J0 c0672j0 = this.f2989F;
        int iM1299f = c0672j0.m1299f();
        int[] iArr = c0672j0.f2799b;
        int i4 = c0672j0.f2804g;
        Object objM1303j = i4 < c0672j0.f2805h ? c0672j0.m1303j(iArr, i4) : null;
        Object objM1298e = c0672j0.m1298e();
        int i5 = this.f3011l;
        C0702Z c0702z = C0733m.f2959a;
        if (objM1303j == null) {
            if (objM1298e == null || iM1299f != 207 || objM1298e.equals(c0702z)) {
                iRotateLeft = Integer.rotateLeft(Integer.rotateLeft(this.f2999P, 3) ^ iM1299f, 3) ^ i5;
            } else {
                this.f2999P = Integer.rotateLeft(objM1298e.hashCode() ^ Integer.rotateLeft(this.f2999P, 3), 3) ^ i5;
            }
            m1445R(null, C0713d.m1392l(iArr, c0672j0.f2804g));
            m1434F();
            c0672j0.m1297d();
            if (objM1303j != null) {
                if (objM1303j instanceof Enum) {
                    this.f2999P = Integer.rotateRight(Integer.hashCode(((Enum) objM1303j).ordinal()) ^ Integer.rotateRight(this.f2999P, 3), 3);
                } else {
                    this.f2999P = Integer.rotateRight(Integer.hashCode(objM1303j.hashCode()) ^ Integer.rotateRight(this.f2999P, 3), 3);
                }
            }
            if (objM1298e != null || iM1299f != 207 || objM1298e.equals(c0702z)) {
                this.f2999P = Integer.rotateRight(Integer.rotateRight(this.f2999P ^ i5, 3) ^ Integer.hashCode(iM1299f), 3);
            } else {
                this.f2999P = Integer.rotateRight(Integer.hashCode(objM1298e.hashCode()) ^ Integer.rotateRight(this.f2999P ^ i5, 3), 3);
                return;
            }
        }
        iRotateLeft = Integer.rotateLeft((objM1303j instanceof Enum ? ((Enum) objM1303j).ordinal() : objM1303j.hashCode()) ^ Integer.rotateLeft(this.f2999P, 3), 3);
        this.f2999P = iRotateLeft;
        m1445R(null, C0713d.m1392l(iArr, c0672j0.f2804g));
        m1434F();
        c0672j0.m1297d();
        if (objM1303j != null) {
            if (objM1298e != null) {
            }
            this.f2999P = Integer.rotateRight(Integer.rotateRight(this.f2999P ^ i5, 3) ^ Integer.hashCode(iM1299f), 3);
        } else if (objM1303j instanceof Enum) {
            this.f2999P = Integer.rotateRight(Integer.hashCode(((Enum) objM1303j).ordinal()) ^ Integer.rotateRight(this.f2999P, 3), 3);
        } else {
            this.f2999P = Integer.rotateRight(Integer.hashCode(objM1303j.hashCode()) ^ Integer.rotateRight(this.f2999P, 3), 3);
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m1441N() {
        C0672J0 c0672j0 = this.f2989F;
        int i4 = c0672j0.f2806i;
        this.f3010k = i4 >= 0 ? C0713d.m1394n(c0672j0.f2799b, i4) : 0;
        this.f2989F.m1306m();
    }

    /* JADX INFO: renamed from: O */
    public final void m1442O() {
        if (this.f3010k != 0) {
            C0713d.m1401u("No nodes can be emitted before calling skipAndEndGroup");
            throw null;
        }
        C0752v0 c0752v0M1483y = m1483y();
        if (c0752v0M1483y != null) {
            c0752v0M1483y.f3050a |= 16;
        }
        if (this.f3017r.isEmpty()) {
            m1441N();
        } else {
            m1434F();
        }
    }

    /* JADX WARN: Code duplicated, block: B:197:0x03af  */
    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:226:0x0461  */
    /* JADX WARN: Code duplicated, block: B:229:0x047c  */
    /* JADX WARN: Code duplicated, block: B:230:0x0482 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:231:0x0484 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:232:0x0486  */
    /* JADX WARN: Code duplicated, block: B:234:0x048c  */
    /* JADX WARN: Code duplicated, block: B:236:0x048f  */
    /* JADX WARN: Code duplicated, block: B:241:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:243:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:30:0x0085  */
    /* JADX WARN: Code duplicated, block: B:31:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x008d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0094  */
    /* JADX WARN: Code duplicated, block: B:40:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00da  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:64:0x0105  */
    /* JADX WARN: Code duplicated, block: B:66:0x010c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0114  */
    /* JADX WARN: Code duplicated, block: B:71:0x0126  */
    /* JADX WARN: Code duplicated, block: B:72:0x012b  */
    /* JADX WARN: Code duplicated, block: B:77:0x014f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0157  */
    /* JADX WARN: Code duplicated, block: B:80:0x0161  */
    /* JADX WARN: Code duplicated, block: B:83:0x0175  */
    /* JADX WARN: Code duplicated, block: B:93:0x0195  */
    /* JADX WARN: Code duplicated, block: B:95:0x019e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28, types: [int] */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v5, types: [H.p0] */
    /* JADX INFO: renamed from: P */
    public final void m1443P(int i4, int i5, Object obj, Object obj2) {
        int iRotateLeft;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        C0738o0 c0738o0;
        C0738o0 c0738o1;
        ArrayList arrayList;
        C2610s c2610s;
        int i6;
        Object objValueOf;
        C2582A c2582a;
        Object objM4980e;
        ?? r4;
        C0678M0 c0678m0;
        int i7;
        int i8;
        Object[] objArr;
        int i9;
        Object[] objArr2;
        Object[] objArr3;
        Object[] objArr4;
        int i10;
        C0672J0 c0672j0;
        int[] iArr;
        ArrayList arrayList2;
        int i11;
        boolean z9;
        ?? M1394n;
        C0672J0 c0672j1;
        int i12;
        Object objM1303j;
        C0678M0 c0678m1;
        int i13;
        C0738o0 c0738o2;
        C0741q c0741q = this;
        Object obj3 = obj;
        Throwable th = null;
        if (c0741q.f3016q) {
            C0713d.m1401u("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        int i14 = c0741q.f3011l;
        C0702Z c0702z = C0733m.f2959a;
        if (obj3 == null) {
            if (obj2 == null || i4 != 207 || obj2.equals(c0702z)) {
                iRotateLeft = i14 ^ Integer.rotateLeft(Integer.rotateLeft(c0741q.f2999P, 3) ^ i4, 3);
            } else {
                c0741q.f2999P = i14 ^ Integer.rotateLeft(obj2.hashCode() ^ Integer.rotateLeft(c0741q.f2999P, 3), 3);
            }
            z4 = true;
            if (obj3 == null) {
                c0741q.f3011l++;
            }
            if (i5 != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (c0741q.f2998O) {
                c0741q.f2989F.f2808k++;
                c0678m1 = c0741q.f2991H;
                i13 = c0678m1.f2845t;
                if (z5) {
                    c0678m1.m1321H(i4, c0702z, c0702z, true);
                } else if (obj2 != null) {
                    if (obj3 == null) {
                        obj3 = c0702z;
                    }
                    c0678m1.m1321H(i4, obj3, obj2, false);
                } else {
                    if (obj3 == null) {
                        obj3 = c0702z;
                    }
                    c0678m1.m1321H(i4, obj3, c0702z, false);
                }
                c0738o2 = c0741q.f3008i;
                if (c0738o2 != null) {
                    int i15 = (-2) - i13;
                    C0692U c0692u = new C0692U(-1, i4, i15, -1);
                    c0738o2.f2980e.m5047h(i15, new C0679N(-1, c0741q.f3009j - c0738o2.f2977b, 0));
                    c0738o2.f2979d.add(c0692u);
                }
                c0741q.m1481w(z5, null);
                return;
            }
            if (i5 != 1 && c0741q.f3023x) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (c0741q.f3008i == null) {
                int iM1299f = c0741q.f2989F.m1299f();
                if (!z6 && iM1299f == i4) {
                    c0672j1 = c0741q.f2989F;
                    i12 = c0672j1.f2804g;
                    if (i12 < c0672j1.f2805h) {
                        objM1303j = c0672j1.m1303j(c0672j1.f2799b, i12);
                    } else {
                        objM1303j = null;
                    }
                    if (AbstractC3284h.m5894a(obj3, objM1303j)) {
                        c0741q.m1445R(obj2, z5);
                        z7 = z6;
                        z8 = true;
                        th = null;
                    }
                }
                c0672j0 = c0741q.f2989F;
                iArr = c0672j0.f2799b;
                arrayList2 = new ArrayList();
                if (c0672j0.f2808k > 0) {
                    i11 = c0672j0.f2804g;
                    while (i11 < c0672j0.f2805h) {
                        int i16 = i11 * 5;
                        z9 = z4;
                        int i17 = iArr[i16];
                        Object objM1303j2 = c0672j0.m1303j(iArr, i11);
                        if (C0713d.m1392l(iArr, i11)) {
                            M1394n = z9;
                        } else {
                            M1394n = C0713d.m1394n(iArr, i11);
                        }
                        arrayList2.add(new C0692U(objM1303j2, i17, i11, M1394n));
                        i11 += iArr[i16 + 3];
                        z6 = z6;
                        z4 = z9;
                    }
                }
                z7 = z6;
                z8 = z4;
                c0741q.f3008i = new C0738o0(c0741q.f3009j, arrayList2);
            } else {
                z7 = z6;
                z8 = true;
                th = null;
            }
            c0738o0 = c0741q.f3008i;
            if (c0738o0 != null) {
                arrayList = c0738o0.f2979d;
                c2610s = c0738o0.f2980e;
                i6 = c0738o0.f2977b;
                if (obj3 != null) {
                    objValueOf = new C0690T(Integer.valueOf(i4), obj3);
                } else {
                    objValueOf = Integer.valueOf(i4);
                }
                c2582a = ((C0714d0) c0738o0.f2981f.getValue()).f2934a;
                objM4980e = c2582a.m4980e(objValueOf);
                if (objM4980e != null) {
                    if ((objM4980e instanceof List) || ((objM4980e instanceof InterfaceC3340a) && !(objM4980e instanceof InterfaceC3342c))) {
                        c2582a.m4982g(objValueOf);
                    } else {
                        List listM5908b = AbstractC3298v.m5908b(objM4980e);
                        Object objRemove = listM5908b.remove(0);
                        if (listM5908b.isEmpty()) {
                            c2582a.m4982g(objValueOf);
                        }
                        objM4980e = objRemove;
                    }
                    AbstractC3284h.m5896c(objM4980e, "null cannot be cast to non-null type V of androidx.compose.runtime.MutableScatterMultiMap.pop_impl$lambda$1");
                } else {
                    objM4980e = th;
                }
                C0692U c0692u2 = (C0692U) objM4980e;
                if (!z7 || c0692u2 == null) {
                    z5 = z5;
                    c0741q.f2989F.f2808k++;
                    c0741q.f2998O = true;
                    r4 = th;
                    c0741q.f2993J = r4;
                    if (c0741q.f2991H.f2848w) {
                        C0678M0 c0678m0M1312f = c0741q.f2990G.m1312f();
                        c0741q.f2991H = c0678m0M1312f;
                        c0678m0M1312f.m1317D();
                        c0741q.f2992I = false;
                        c0741q.f2993J = r4;
                    }
                    c0741q.f2991H.m1329d();
                    c0678m0 = c0741q.f2991H;
                    int i18 = c0678m0.f2845t;
                    if (z5) {
                        c0678m0.m1321H(i4, c0702z, c0702z, true);
                        i7 = 0;
                    } else if (obj2 != null) {
                        if (obj3 == null) {
                            obj3 = c0702z;
                        }
                        i7 = 0;
                        c0678m0.m1321H(i4, obj3, obj2, false);
                    } else {
                        i7 = 0;
                        if (obj3 == null) {
                            obj3 = c0702z;
                        }
                        c0678m0.m1321H(i4, obj3, c0702z, false);
                    }
                    c0741q.f2996M = c0741q.f2991H.m1327b(i18);
                    int i19 = (-2) - i18;
                    C0692U c0692u3 = new C0692U(-1, i4, i19, -1);
                    c2610s.m5047h(i19, new C0679N(-1, c0741q.f3009j - i6, i7));
                    arrayList.add(c0692u3);
                    ArrayList arrayList3 = new ArrayList();
                    if (!z5) {
                        i7 = c0741q.f3009j;
                    }
                    c0738o1 = new C0738o0(i7, arrayList3);
                } else {
                    int i20 = c0692u2.f2878c;
                    arrayList.add(c0692u2);
                    C0679N c0679n = (C0679N) c2610s.m5044e(i20);
                    c0741q.f3009j = (c0679n != null ? c0679n.f2851b : -1) + i6;
                    C0679N c0679n2 = (C0679N) c2610s.m5044e(i20);
                    int i21 = c0679n2 != null ? c0679n2.f2850a : -1;
                    int i22 = c0738o0.f2978c;
                    int i23 = i21 - i22;
                    int i24 = 8;
                    if (i21 <= i22) {
                        if (i22 > i21) {
                            Object[] objArr5 = c2610s.f8940c;
                            long[] jArr = c2610s.f8938a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i25 = 0;
                                while (true) {
                                    long j4 = jArr[i25];
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i26 = 8 - ((~(i25 - length)) >>> 31);
                                        int i27 = 0;
                                        while (i27 < i26) {
                                            if ((j4 & 255) < 128) {
                                                C0679N c0679n3 = (C0679N) objArr5[(i25 << 3) + i27];
                                                objArr2 = objArr5;
                                                int i28 = c0679n3.f2850a;
                                                if (i28 == i21) {
                                                    c0679n3.f2850a = i22;
                                                    i9 = i21;
                                                } else {
                                                    i9 = i21;
                                                    if (i9 + 1 <= i28 && i28 < i22) {
                                                        c0679n3.f2850a = i28 - 1;
                                                    }
                                                }
                                            } else {
                                                i9 = i21;
                                                objArr2 = objArr5;
                                            }
                                            j4 >>= 8;
                                            i27++;
                                            objArr5 = objArr2;
                                            i21 = i9;
                                        }
                                        i8 = i21;
                                        objArr = objArr5;
                                        if (i26 != 8) {
                                            break;
                                        }
                                    } else {
                                        i8 = i21;
                                        objArr = objArr5;
                                    }
                                    if (i25 == length) {
                                        break;
                                    }
                                    i25++;
                                    objArr5 = objArr;
                                    i21 = i8;
                                }
                            }
                        }
                    } else {
                        Object[] objArr6 = c2610s.f8940c;
                        long[] jArr2 = c2610s.f8938a;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i29 = 0;
                            while (true) {
                                long j5 = jArr2[i29];
                                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i30 = 8 - ((~(i29 - length2)) >>> 31);
                                    int i31 = 0;
                                    while (i31 < i30) {
                                        if ((j5 & 255) < 128) {
                                            i10 = i24;
                                            C0679N c0679n4 = (C0679N) objArr6[(i29 << 3) + i31];
                                            objArr4 = objArr6;
                                            int i32 = c0679n4.f2850a;
                                            if (i32 == i21) {
                                                c0679n4.f2850a = i22;
                                            } else if (i22 <= i32 && i32 < i21) {
                                                c0679n4.f2850a = i32 + 1;
                                            }
                                        } else {
                                            objArr4 = objArr6;
                                            i10 = i24;
                                        }
                                        j5 >>= i10;
                                        i31++;
                                        objArr6 = objArr4;
                                        i24 = i10;
                                    }
                                    objArr3 = objArr6;
                                    if (i30 != i24) {
                                        break;
                                    }
                                } else {
                                    objArr3 = objArr6;
                                }
                                if (i29 == length2) {
                                    break;
                                }
                                i29++;
                                objArr6 = objArr3;
                                i24 = 8;
                            }
                        }
                    }
                    C0795b c0795b = c0741q.f2995L;
                    int i33 = c0795b.f3193f;
                    C0741q c0741q2 = c0795b.f3188a;
                    c0795b.f3193f = (i20 - c0741q2.f2989F.f2804g) + i33;
                    c0741q.f2989F.m1304k(i20);
                    if (i23 > 0) {
                        c0795b.m1612d(false);
                        C0685Q c0685q = c0795b.f3191d;
                        C0672J0 c0672j2 = c0741q2.f2989F;
                        if (c0672j2.f2800c > 0) {
                            int i34 = c0672j2.f2806i;
                            int i35 = c0685q.f2863b;
                            if ((i35 > 0 ? c0685q.f2862a[i35 - 1] : -2) != i34) {
                                if (!c0795b.f3190c && c0795b.f3192e) {
                                    c0795b.m1612d(false);
                                    c0795b.f3189b.f3187e.m1607b0(C0805l.f3210c);
                                    c0795b.f3190c = z8;
                                }
                                if (i34 > 0) {
                                    C0710c c0710cM1294a = c0672j2.m1294a(i34);
                                    c0685q.m1355b(i34);
                                    c0795b.m1612d(false);
                                    C0793E c0793e = c0795b.f3189b.f3187e;
                                    C0804k c0804k = C0804k.f3209c;
                                    int i36 = c0804k.f3174b;
                                    c0793e.m1608c0(c0804k);
                                    AbstractC3457a.m6024S(c0793e, 0, c0710cM1294a);
                                    int i37 = c0793e.f3185k;
                                    int i38 = c0804k.f3173a;
                                    if (i37 != C0793E.m1601V(c0793e, i38) || c0793e.f3186l != C0793E.m1601V(c0793e, i36)) {
                                        int i39 = 1;
                                        StringBuilder sb = new StringBuilder();
                                        int i40 = 0;
                                        int i41 = 0;
                                        while (i40 < i38) {
                                            if (((i39 << i40) & c0793e.f3185k) != 0) {
                                                if (i41 > 0) {
                                                    sb.append(", ");
                                                }
                                                sb.append(c0804k.mo1573b(i40));
                                                i41++;
                                            }
                                            i40++;
                                            i39 = 1;
                                        }
                                        String string = sb.toString();
                                        StringBuilder sbM51m = AbstractC0025a.m51m(string, "StringBuilder().apply(builderAction).toString()");
                                        int i42 = 0;
                                        int i43 = 0;
                                        while (i42 < i36) {
                                            int i44 = i36;
                                            if (((1 << i42) & c0793e.f3186l) != 0) {
                                                if (i41 > 0) {
                                                    sbM51m.append(", ");
                                                }
                                                sbM51m.append(c0804k.mo1574c(i42));
                                                i43++;
                                            }
                                            i42++;
                                            i36 = i44;
                                        }
                                        String string2 = sbM51m.toString();
                                        AbstractC3284h.m5897d(string2, "StringBuilder().apply(builderAction).toString()");
                                        StringBuilder sb2 = new StringBuilder("Error while pushing ");
                                        sb2.append(c0804k);
                                        sb2.append(". Not all arguments were provided. Missing ");
                                        AbstractC0025a.m56r(sb2, i41, " int arguments (", string, ") and ");
                                        AbstractC0025a.m61w(sb2, i43, " object arguments (", string2, ").");
                                        throw th;
                                    }
                                    c0795b.f3190c = true;
                                }
                            }
                        }
                        C0793E c0793e2 = c0795b.f3189b.f3187e;
                        C0809p c0809p = C0809p.f3218c;
                        int i45 = c0809p.f3174b;
                        c0793e2.m1608c0(c0809p);
                        AbstractC3457a.m6023R(c0793e2, 0, i23);
                        int i46 = c0793e2.f3185k;
                        int i47 = c0809p.f3173a;
                        if (i46 != C0793E.m1601V(c0793e2, i47) || c0793e2.f3186l != C0793E.m1601V(c0793e2, i45)) {
                            StringBuilder sb3 = new StringBuilder();
                            int i48 = 0;
                            int i49 = 0;
                            while (i48 < i47) {
                                int i50 = i47;
                                if ((c0793e2.f3185k & (1 << i48)) != 0) {
                                    if (i49 > 0) {
                                        sb3.append(", ");
                                    }
                                    sb3.append(c0809p.mo1573b(i48));
                                    i49++;
                                }
                                i48++;
                                i47 = i50;
                            }
                            String string3 = sb3.toString();
                            StringBuilder sbM51m2 = AbstractC0025a.m51m(string3, "StringBuilder().apply(builderAction).toString()");
                            int i51 = 0;
                            int i52 = 0;
                            while (i51 < i45) {
                                int i53 = i45;
                                if (((1 << i51) & c0793e2.f3186l) != 0) {
                                    if (i49 > 0) {
                                        sbM51m2.append(", ");
                                    }
                                    sbM51m2.append(c0809p.mo1574c(i51));
                                    i52++;
                                }
                                i51++;
                                i45 = i53;
                            }
                            String string4 = sbM51m2.toString();
                            AbstractC3284h.m5897d(string4, "StringBuilder().apply(builderAction).toString()");
                            StringBuilder sb4 = new StringBuilder("Error while pushing ");
                            sb4.append(c0809p);
                            sb4.append(". Not all arguments were provided. Missing ");
                            AbstractC0025a.m56r(sb4, i49, " int arguments (", string3, ") and ");
                            AbstractC0025a.m61w(sb4, i52, " object arguments (", string4, ").");
                            throw th;
                        }
                    }
                    c0741q = this;
                    c0741q.m1445R(obj2, z5);
                }
                c0741q.m1481w(z5, c0738o1);
            }
            z5 = z5;
            c0738o1 = null;
            c0741q.m1481w(z5, c0738o1);
        }
        iRotateLeft = Integer.rotateLeft((obj3 instanceof Enum ? ((Enum) obj3).ordinal() : obj3.hashCode()) ^ Integer.rotateLeft(c0741q.f2999P, 3), 3);
        c0741q.f2999P = iRotateLeft;
        z4 = true;
        if (obj3 == null) {
            c0741q.f3011l++;
        }
        if (i5 != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (c0741q.f2998O) {
            c0741q.f2989F.f2808k++;
            c0678m1 = c0741q.f2991H;
            i13 = c0678m1.f2845t;
            if (z5) {
                c0678m1.m1321H(i4, c0702z, c0702z, true);
            } else if (obj2 != null) {
                if (obj3 == null) {
                    obj3 = c0702z;
                }
                c0678m1.m1321H(i4, obj3, obj2, false);
            } else {
                if (obj3 == null) {
                    obj3 = c0702z;
                }
                c0678m1.m1321H(i4, obj3, c0702z, false);
            }
            c0738o2 = c0741q.f3008i;
            if (c0738o2 != null) {
                int i110 = (-2) - i13;
                C0692U c0692u4 = new C0692U(-1, i4, i110, -1);
                c0738o2.f2980e.m5047h(i110, new C0679N(-1, c0741q.f3009j - c0738o2.f2977b, 0));
                c0738o2.f2979d.add(c0692u4);
            }
            c0741q.m1481w(z5, null);
            return;
        }
        if (i5 != 1) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (c0741q.f3008i == null) {
            int iM1299f2 = c0741q.f2989F.m1299f();
            if (!z6) {
                c0672j1 = c0741q.f2989F;
                i12 = c0672j1.f2804g;
                if (i12 < c0672j1.f2805h) {
                    objM1303j = c0672j1.m1303j(c0672j1.f2799b, i12);
                } else {
                    objM1303j = null;
                }
                if (AbstractC3284h.m5894a(obj3, objM1303j)) {
                    c0741q.m1445R(obj2, z5);
                    z7 = z6;
                    z8 = true;
                    th = null;
                }
            }
            c0672j0 = c0741q.f2989F;
            iArr = c0672j0.f2799b;
            arrayList2 = new ArrayList();
            if (c0672j0.f2808k > 0) {
                i11 = c0672j0.f2804g;
                while (i11 < c0672j0.f2805h) {
                    int i111 = i11 * 5;
                    z9 = z4;
                    int i112 = iArr[i111];
                    Object objM1303j3 = c0672j0.m1303j(iArr, i11);
                    if (C0713d.m1392l(iArr, i11)) {
                        M1394n = z9;
                    } else {
                        M1394n = C0713d.m1394n(iArr, i11);
                    }
                    arrayList2.add(new C0692U(objM1303j3, i112, i11, M1394n));
                    i11 += iArr[i111 + 3];
                    z6 = z6;
                    z4 = z9;
                }
            }
            z7 = z6;
            z8 = z4;
            c0741q.f3008i = new C0738o0(c0741q.f3009j, arrayList2);
        } else {
            z7 = z6;
            z8 = true;
            th = null;
        }
        c0738o0 = c0741q.f3008i;
        if (c0738o0 != null) {
            arrayList = c0738o0.f2979d;
            c2610s = c0738o0.f2980e;
            i6 = c0738o0.f2977b;
            if (obj3 != null) {
                objValueOf = new C0690T(Integer.valueOf(i4), obj3);
            } else {
                objValueOf = Integer.valueOf(i4);
            }
            c2582a = ((C0714d0) c0738o0.f2981f.getValue()).f2934a;
            objM4980e = c2582a.m4980e(objValueOf);
            if (objM4980e != null) {
                if (objM4980e instanceof List) {
                    c2582a.m4982g(objValueOf);
                } else {
                    c2582a.m4982g(objValueOf);
                }
                AbstractC3284h.m5896c(objM4980e, "null cannot be cast to non-null type V of androidx.compose.runtime.MutableScatterMultiMap.pop_impl$lambda$1");
            } else {
                objM4980e = th;
            }
            C0692U c0692u5 = (C0692U) objM4980e;
            if (z7) {
            }
            z5 = z5;
            c0741q.f2989F.f2808k++;
            c0741q.f2998O = true;
            r4 = th;
            c0741q.f2993J = r4;
            if (c0741q.f2991H.f2848w) {
                C0678M0 c0678m0M1312f2 = c0741q.f2990G.m1312f();
                c0741q.f2991H = c0678m0M1312f2;
                c0678m0M1312f2.m1317D();
                c0741q.f2992I = false;
                c0741q.f2993J = r4;
            }
            c0741q.f2991H.m1329d();
            c0678m0 = c0741q.f2991H;
            int i113 = c0678m0.f2845t;
            if (z5) {
                c0678m0.m1321H(i4, c0702z, c0702z, true);
                i7 = 0;
            } else if (obj2 != null) {
                if (obj3 == null) {
                    obj3 = c0702z;
                }
                i7 = 0;
                c0678m0.m1321H(i4, obj3, obj2, false);
            } else {
                i7 = 0;
                if (obj3 == null) {
                    obj3 = c0702z;
                }
                c0678m0.m1321H(i4, obj3, c0702z, false);
            }
            c0741q.f2996M = c0741q.f2991H.m1327b(i113);
            int i114 = (-2) - i113;
            C0692U c0692u6 = new C0692U(-1, i4, i114, -1);
            c2610s.m5047h(i114, new C0679N(-1, c0741q.f3009j - i6, i7));
            arrayList.add(c0692u6);
            ArrayList arrayList4 = new ArrayList();
            if (!z5) {
                i7 = c0741q.f3009j;
            }
            c0738o1 = new C0738o0(i7, arrayList4);
            c0741q.m1481w(z5, c0738o1);
        }
        z5 = z5;
        c0738o1 = null;
        c0741q.m1481w(z5, c0738o1);
    }

    /* JADX INFO: renamed from: Q */
    public final void m1444Q(int i4, C0720f0 c0720f0) {
        m1443P(i4, 0, c0720f0, null);
    }

    /* JADX INFO: renamed from: R */
    public final void m1445R(Object obj, boolean z4) {
        if (z4) {
            C0672J0 c0672j0 = this.f2989F;
            if (c0672j0.f2808k <= 0) {
                if (C0713d.m1392l(c0672j0.f2799b, c0672j0.f2804g)) {
                    c0672j0.m1307n();
                    return;
                } else {
                    C0713d.m1377O("Expected a node group");
                    throw null;
                }
            }
            return;
        }
        if (obj != null && this.f2989F.m1298e() != obj) {
            C0795b c0795b = this.f2995L;
            c0795b.getClass();
            c0795b.m1612d(false);
            C0793E c0793e = c0795b.f3189b.f3187e;
            C0818y c0818y = C0818y.f3227c;
            int i4 = c0818y.f3174b;
            c0793e.m1608c0(c0818y);
            AbstractC3457a.m6024S(c0793e, 0, obj);
            int i5 = c0793e.f3185k;
            int i6 = c0818y.f3173a;
            if (i5 != C0793E.m1601V(c0793e, i6) || c0793e.f3186l != C0793E.m1601V(c0793e, i4)) {
                StringBuilder sb = new StringBuilder();
                int i7 = 0;
                for (int i8 = 0; i8 < i6; i8++) {
                    if (((1 << i8) & c0793e.f3185k) != 0) {
                        if (i7 > 0) {
                            sb.append(", ");
                        }
                        sb.append(c0818y.mo1573b(i8));
                        i7++;
                    }
                }
                String string = sb.toString();
                StringBuilder sbM51m = AbstractC0025a.m51m(string, "StringBuilder().apply(builderAction).toString()");
                int i9 = 0;
                for (int i10 = 0; i10 < i4; i10++) {
                    if (((1 << i10) & c0793e.f3186l) != 0) {
                        if (i7 > 0) {
                            sbM51m.append(", ");
                        }
                        sbM51m.append(c0818y.mo1574c(i10));
                        i9++;
                    }
                }
                String string2 = sbM51m.toString();
                AbstractC3284h.m5897d(string2, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb2 = new StringBuilder("Error while pushing ");
                sb2.append(c0818y);
                sb2.append(". Not all arguments were provided. Missing ");
                AbstractC0025a.m56r(sb2, i7, " int arguments (", string, ") and ");
                AbstractC0025a.m61w(sb2, i9, " object arguments (", string2, ").");
                throw null;
            }
        }
        this.f2989F.m1307n();
    }

    /* JADX INFO: renamed from: S */
    public final void m1446S(int i4) {
        int i5;
        int i6;
        if (this.f3008i != null) {
            m1443P(i4, 0, null, null);
            return;
        }
        if (this.f3016q) {
            C0713d.m1401u("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        this.f2999P = this.f3011l ^ Integer.rotateLeft(Integer.rotateLeft(this.f2999P, 3) ^ i4, 3);
        this.f3011l++;
        C0672J0 c0672j0 = this.f2989F;
        boolean z4 = this.f2998O;
        C0702Z c0702z = C0733m.f2959a;
        if (z4) {
            c0672j0.f2808k++;
            this.f2991H.m1321H(i4, c0702z, c0702z, false);
            m1481w(false, null);
            return;
        }
        if (c0672j0.m1299f() == i4 && ((i6 = c0672j0.f2804g) >= c0672j0.f2805h || !C0713d.m1391k(c0672j0.f2799b, i6))) {
            c0672j0.m1307n();
            m1481w(false, null);
            return;
        }
        if (c0672j0.f2808k <= 0 && (i5 = c0672j0.f2804g) != c0672j0.f2805h) {
            int i7 = this.f3009j;
            m1435G();
            this.f2995L.m1613e(i7, c0672j0.m1305l());
            C0713d.m1396p(this.f3017r, i5, c0672j0.f2804g);
        }
        c0672j0.f2808k++;
        this.f2998O = true;
        this.f2993J = null;
        if (this.f2991H.f2848w) {
            C0678M0 c0678m0M1312f = this.f2990G.m1312f();
            this.f2991H = c0678m0M1312f;
            c0678m0M1312f.m1317D();
            this.f2992I = false;
            this.f2993J = null;
        }
        C0678M0 c0678m0 = this.f2991H;
        c0678m0.m1329d();
        int i8 = c0678m0.f2845t;
        c0678m0.m1321H(i4, c0702z, c0702z, false);
        this.f2996M = c0678m0.m1327b(i8);
        m1481w(false, null);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX INFO: renamed from: T */
    public final C0741q m1447T(int i4) {
        C0752v0 c0752v0;
        m1446S(i4);
        boolean z4 = this.f2998O;
        C0742q0 c0742q0 = this.f2987D;
        C0753w c0753w = this.f3006g;
        if (z4) {
            C0752v0 c0752v1 = new C0752v0(c0753w);
            c0742q0.f3026i.add(c0752v1);
            m1459c0(c0752v1);
            c0752v1.f3054e = this.f2984A;
            c0752v1.f3050a &= -17;
            return this;
        }
        int i5 = this.f2989F.f2806i;
        ArrayList arrayList = this.f3017r;
        int iM1363A = C0713d.m1363A(i5, arrayList);
        C0688S c0688s = iM1363A >= 0 ? (C0688S) arrayList.remove(iM1363A) : null;
        Object objM1301h = this.f2989F.m1301h();
        if (AbstractC3284h.m5894a(objM1301h, C0733m.f2959a)) {
            c0752v0 = new C0752v0(c0753w);
            m1459c0(c0752v0);
        } else {
            AbstractC3284h.m5896c(objM1301h, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
            c0752v0 = (C0752v0) objM1301h;
        }
        if (c0688s == null) {
            int i6 = c0752v0.f3050a;
            boolean z5 = (i6 & 64) != 0;
            if (z5) {
                c0752v0.f3050a = i6 & (-65);
            }
            if (z5) {
                c0752v0.f3050a |= 8;
            } else {
                c0752v0.f3050a &= -9;
            }
        } else {
            c0752v0.f3050a |= 8;
        }
        c0742q0.f3026i.add(c0752v0);
        c0752v0.f3054e = this.f2984A;
        c0752v0.f3050a &= -17;
        return this;
    }

    /* JADX INFO: renamed from: U */
    public final void m1448U(Object obj) {
        if (!this.f2998O && this.f2989F.m1299f() == 207 && !AbstractC3284h.m5894a(this.f2989F.m1298e(), obj) && this.f3024y < 0) {
            this.f3024y = this.f2989F.f2804g;
            this.f3023x = true;
        }
        m1443P(207, 0, null, obj);
    }

    /* JADX INFO: renamed from: V */
    public final void m1449V() {
        m1443P(125, 2, null, null);
        this.f3016q = true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: W */
    public final void m1450W() {
        this.f3011l = 0;
        C0674K0 c0674k0 = this.f3002c;
        this.f2989F = c0674k0.m1311d();
        m1443P(100, 0, null, null);
        AbstractC0747t abstractC0747t = this.f3001b;
        abstractC0747t.mo1422m();
        this.f3019t = abstractC0747t.mo1420f();
        this.f3022w.m1355b(this.f3021v ? 1 : 0);
        this.f3021v = m1465g(this.f3019t);
        this.f2993J = null;
        if (!this.f3015p) {
            this.f3015p = abstractC0747t.mo1270d();
        }
        if (!this.f2985B) {
            this.f2985B = abstractC0747t.mo1271e();
        }
        Set set = (Set) C0713d.m1370H(this.f3019t, AbstractC1318b.f4779a);
        if (set != null) {
            set.add(c0674k0);
            abstractC0747t.mo1275j(set);
        }
        m1443P(abstractC0747t.mo1272g(), 0, null, null);
    }

    /* JADX INFO: renamed from: X */
    public final boolean m1451X(C0752v0 c0752v0, Object obj) {
        C0710c c0710c = c0752v0.f3052c;
        if (c0710c == null) {
            return false;
        }
        int iM1309b = this.f2989F.f2798a.m1309b(c0710c);
        if (!this.f2988E || iM1309b < this.f2989F.f2804g) {
            return false;
        }
        ArrayList arrayList = this.f3017r;
        int iM1363A = C0713d.m1363A(iM1309b, arrayList);
        if (iM1363A < 0) {
            int i4 = -(iM1363A + 1);
            if (!(obj instanceof C0669I)) {
                obj = null;
            }
            arrayList.add(i4, new C0688S(c0752v0, iM1309b, obj));
            return true;
        }
        C0688S c0688s = (C0688S) arrayList.get(iM1363A);
        if (!(obj instanceof C0669I)) {
            c0688s.f2867c = null;
            return true;
        }
        Object obj2 = c0688s.f2867c;
        if (obj2 == null) {
            c0688s.f2867c = obj;
            return true;
        }
        if (obj2 instanceof C2585D) {
            ((C2585D) obj2).m4985a(obj);
            return true;
        }
        int i5 = AbstractC2589H.f8885a;
        C2585D c2585d = new C2585D(2);
        c2585d.f8878b[c2585d.m4988d(obj2)] = obj2;
        c2585d.f8878b[c2585d.m4988d(obj)] = obj;
        c0688s.f2867c = c2585d;
        return true;
    }

    /* JADX INFO: renamed from: Y */
    public final void m1452Y(int i4, int i5) {
        if (m1461d0(i4) != i5) {
            if (i4 < 0) {
                C2608q c2608q = this.f3014o;
                if (c2608q == null) {
                    c2608q = new C2608q();
                    this.f3014o = c2608q;
                }
                c2608q.m5035f(i4, i5);
                return;
            }
            int[] iArr = this.f3013n;
            if (iArr == null) {
                int i6 = this.f2989F.f2800c;
                int[] iArr2 = new int[i6];
                Arrays.fill(iArr2, 0, i6, -1);
                this.f3013n = iArr2;
                iArr = iArr2;
            }
            iArr[i4] = i5;
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m1453Z(int i4, int i5) {
        int iM1461d0 = m1461d0(i4);
        if (iM1461d0 != i5) {
            int i6 = i5 - iM1461d0;
            C0742q0 c0742q0 = this.f3007h;
            int size = c0742q0.f3026i.size() - 1;
            while (i4 != -1) {
                int iM1461d1 = m1461d0(i4) + i6;
                m1452Y(i4, iM1461d1);
                for (int i7 = size; -1 < i7; i7--) {
                    C0738o0 c0738o0 = (C0738o0) c0742q0.f3026i.get(i7);
                    if (c0738o0 != null && c0738o0.m1425a(i4, iM1461d1)) {
                        size = i7 - 1;
                        break;
                    }
                }
                if (i4 < 0) {
                    i4 = this.f2989F.f2806i;
                } else if (C0713d.m1392l(this.f2989F.f2799b, i4)) {
                    return;
                } else {
                    i4 = C0713d.m1395o(this.f2989F.f2799b, i4);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1454a() {
        m1468j();
        this.f3007h.f3026i.clear();
        this.f3012m.f2863b = 0;
        this.f3018s.f2863b = 0;
        this.f3022w.f2863b = 0;
        this.f3020u = null;
        C0796c c0796c = this.f2997N;
        c0796c.f3201f.m1602W();
        c0796c.f3200e.m1602W();
        this.f2999P = 0;
        this.f3025z = 0;
        this.f3016q = false;
        this.f2998O = false;
        this.f3023x = false;
        this.f2988E = false;
        this.f3024y = -1;
        C0672J0 c0672j0 = this.f2989F;
        if (!c0672j0.f2803f) {
            c0672j0.m1296c();
        }
        if (this.f2991H.f2848w) {
            return;
        }
        m1482x();
    }

    /* JADX INFO: renamed from: a0 */
    public final C1195e m1455a0(InterfaceC0740p0 interfaceC0740p0, C1195e c1195e) {
        C1195e c1195e2 = (C1195e) interfaceC0740p0;
        c1195e2.getClass();
        C1194d c1194d = new C1194d(c1195e2);
        c1194d.putAll(c1195e);
        C1195e c1195eM2135a = c1194d.m2135a();
        m1444Q(204, C0713d.f2929d);
        m1431C();
        m1459c0(c1195eM2135a);
        m1431C();
        m1459c0(c1195e);
        m1476r(false);
        return c1195eM2135a;
    }

    /* JADX INFO: renamed from: b */
    public final void m1456b(Object obj, InterfaceC3206e interfaceC3206e) {
        int i4 = 0;
        if (this.f2998O) {
            C0793E c0793e = this.f2997N.f3200e;
            C0819z c0819z = C0819z.f3228c;
            int i5 = c0819z.f3174b;
            c0793e.m1608c0(c0819z);
            AbstractC3457a.m6024S(c0793e, 0, obj);
            AbstractC3284h.m5896c(interfaceC3206e, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
            AbstractC3298v.m5910d(2, interfaceC3206e);
            AbstractC3457a.m6024S(c0793e, 1, interfaceC3206e);
            int i6 = c0793e.f3185k;
            int i7 = c0819z.f3173a;
            if (i6 == C0793E.m1601V(c0793e, i7) && c0793e.f3186l == C0793E.m1601V(c0793e, i5)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i8 = 0;
            while (i8 < i7) {
                int i9 = i7;
                if (((1 << i8) & c0793e.f3185k) != 0) {
                    if (i4 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c0819z.mo1573b(i8));
                    i4++;
                }
                i8++;
                i7 = i9;
            }
            String string = sb.toString();
            StringBuilder sbM51m = AbstractC0025a.m51m(string, "StringBuilder().apply(builderAction).toString()");
            int i10 = 0;
            int i11 = 0;
            while (i11 < i5) {
                int i12 = i5;
                if (((1 << i11) & c0793e.f3186l) != 0) {
                    if (i4 > 0) {
                        sbM51m.append(", ");
                    }
                    sbM51m.append(c0819z.mo1574c(i11));
                    i10++;
                }
                i11++;
                i5 = i12;
            }
            String string2 = sbM51m.toString();
            AbstractC3284h.m5897d(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(c0819z);
            sb2.append(". Not all arguments were provided. Missing ");
            AbstractC0025a.m56r(sb2, i4, " int arguments (", string, ") and ");
            AbstractC0025a.m61w(sb2, i10, " object arguments (", string2, ").");
            throw null;
        }
        C0795b c0795b = this.f2995L;
        c0795b.m1610b();
        C0793E c0793e2 = c0795b.f3189b.f3187e;
        C0819z c0819z2 = C0819z.f3228c;
        int i13 = c0819z2.f3174b;
        c0793e2.m1608c0(c0819z2);
        int i14 = 0;
        AbstractC3457a.m6024S(c0793e2, 0, obj);
        AbstractC3284h.m5896c(interfaceC3206e, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        AbstractC3298v.m5910d(2, interfaceC3206e);
        AbstractC3457a.m6024S(c0793e2, 1, interfaceC3206e);
        int i15 = c0793e2.f3185k;
        int i16 = c0819z2.f3173a;
        if (i15 == C0793E.m1601V(c0793e2, i16) && c0793e2.f3186l == C0793E.m1601V(c0793e2, i13)) {
            return;
        }
        StringBuilder sb3 = new StringBuilder();
        for (int i17 = 0; i17 < i16; i17++) {
            if (((1 << i17) & c0793e2.f3185k) != 0) {
                if (i14 > 0) {
                    sb3.append(", ");
                }
                sb3.append(c0819z2.mo1573b(i17));
                i14++;
            }
        }
        String string3 = sb3.toString();
        StringBuilder sbM51m2 = AbstractC0025a.m51m(string3, "StringBuilder().apply(builderAction).toString()");
        int i18 = 0;
        int i19 = 0;
        while (i18 < i13) {
            int i20 = i13;
            if (((1 << i18) & c0793e2.f3186l) != 0) {
                if (i14 > 0) {
                    sbM51m2.append(", ");
                }
                sbM51m2.append(c0819z2.mo1574c(i18));
                i19++;
            }
            i18++;
            i13 = i20;
        }
        String string4 = sbM51m2.toString();
        AbstractC3284h.m5897d(string4, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb4 = new StringBuilder("Error while pushing ");
        sb4.append(c0819z2);
        sb4.append(". Not all arguments were provided. Missing ");
        AbstractC0025a.m56r(sb4, i14, " int arguments (", string3, ") and ");
        AbstractC0025a.m61w(sb4, i19, " object arguments (", string4, ").");
        throw null;
    }

    /* JADX INFO: renamed from: b0 */
    public final void m1457b0(Object obj) {
        int i4;
        C0672J0 c0672j0;
        int i5;
        C0678M0 c0678m0;
        if (obj instanceof InterfaceC0664F0) {
            C0710c c0710cM1294a = null;
            if (this.f2998O) {
                C0793E c0793e = this.f2995L.f3189b.f3187e;
                C0811r c0811r = C0811r.f3220c;
                int i6 = c0811r.f3174b;
                c0793e.m1608c0(c0811r);
                AbstractC3457a.m6024S(c0793e, 0, (InterfaceC0664F0) obj);
                int i7 = c0793e.f3185k;
                int i8 = c0811r.f3173a;
                if (i7 != C0793E.m1601V(c0793e, i8) || c0793e.f3186l != C0793E.m1601V(c0793e, i6)) {
                    StringBuilder sb = new StringBuilder();
                    int i9 = 0;
                    for (int i10 = 0; i10 < i8; i10++) {
                        if (((1 << i10) & c0793e.f3185k) != 0) {
                            if (i9 > 0) {
                                sb.append(", ");
                            }
                            sb.append(c0811r.mo1573b(i10));
                            i9++;
                        }
                    }
                    String string = sb.toString();
                    StringBuilder sbM51m = AbstractC0025a.m51m(string, "StringBuilder().apply(builderAction).toString()");
                    int i11 = 0;
                    for (int i12 = 0; i12 < i6; i12++) {
                        if (((1 << i12) & c0793e.f3186l) != 0) {
                            if (i9 > 0) {
                                sbM51m.append(", ");
                            }
                            sbM51m.append(c0811r.mo1574c(i12));
                            i11++;
                        }
                    }
                    String string2 = sbM51m.toString();
                    AbstractC3284h.m5897d(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb2 = new StringBuilder("Error while pushing ");
                    sb2.append(c0811r);
                    sb2.append(". Not all arguments were provided. Missing ");
                    AbstractC0025a.m56r(sb2, i9, " int arguments (", string, ") and ");
                    AbstractC0025a.m61w(sb2, i11, " object arguments (", string2, ").");
                    throw null;
                }
            }
            this.f3003d.add(obj);
            InterfaceC0664F0 interfaceC0664F0 = (InterfaceC0664F0) obj;
            if (this.f2998O) {
                C0678M0 c0678m1 = this.f2991H;
                int i13 = c0678m1.f2845t;
                if (i13 > c0678m1.f2847v + 1) {
                    int i14 = i13 - 1;
                    int iM1348x = c0678m1.m1348x(c0678m1.f2827b, i14);
                    while (true) {
                        i5 = i14;
                        i14 = iM1348x;
                        c0678m0 = this.f2991H;
                        if (i14 == c0678m0.f2847v || i14 < 0) {
                            break;
                        } else {
                            iM1348x = c0678m0.m1348x(c0678m0.f2827b, i14);
                        }
                    }
                    c0710cM1294a = c0678m0.m1327b(i5);
                }
            } else {
                C0672J0 c0672j1 = this.f2989F;
                int i15 = c0672j1.f2804g;
                if (i15 > c0672j1.f2806i + 1) {
                    int i16 = i15 - 1;
                    int i17 = c0672j1.f2799b[(i16 * 5) + 2];
                    while (true) {
                        i4 = i16;
                        i16 = i17;
                        c0672j0 = this.f2989F;
                        if (i16 == c0672j0.f2806i || i16 < 0) {
                            break;
                        } else {
                            i17 = c0672j0.f2799b[(i16 * 5) + 2];
                        }
                    }
                    c0710cM1294a = c0672j0.m1294a(i4);
                }
            }
            C0666G0 c0666g0 = new C0666G0();
            c0666g0.f2783a = interfaceC0664F0;
            c0666g0.f2784b = c0710cM1294a;
            obj = c0666g0;
        }
        m1459c0(obj);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m1458c(char c2) {
        Object objM1431C = m1431C();
        if ((objM1431C instanceof Character) && c2 == ((Character) objM1431C).charValue()) {
            return false;
        }
        m1459c0(Character.valueOf(c2));
        return true;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m1459c0(Object obj) {
        int i4;
        int i5;
        int i6;
        if (this.f2998O) {
            C0678M0 c0678m0 = this.f2991H;
            if (c0678m0.f2839n <= 0 || c0678m0.f2834i == c0678m0.f2836k) {
                c0678m0.m1349y(obj);
                return;
            }
            C2610s c2610s = c0678m0.f2844s;
            if (c2610s == null) {
                c2610s = new C2610s();
            }
            c0678m0.f2844s = c2610s;
            int i7 = c0678m0.f2847v;
            Object objM5044e = c2610s.m5044e(i7);
            if (objM5044e == null) {
                objM5044e = new C2616y();
                c2610s.m5047h(i7, objM5044e);
            }
            ((C2616y) objM5044e).m5071a(obj);
            return;
        }
        C0672J0 c0672j0 = this.f2989F;
        boolean z4 = c0672j0.f2811n;
        C0795b c0795b = this.f2995L;
        if (!z4) {
            C0710c c0710cM1294a = c0672j0.m1294a(c0672j0.f2806i);
            C0793E c0793e = c0795b.f3189b.f3187e;
            C0798e c0798e = C0798e.f3203c;
            int i8 = c0798e.f3174b;
            c0793e.m1608c0(c0798e);
            AbstractC3457a.m6024S(c0793e, 0, c0710cM1294a);
            AbstractC3457a.m6024S(c0793e, 1, obj);
            int i9 = c0793e.f3185k;
            int i10 = c0798e.f3173a;
            if (i9 == C0793E.m1601V(c0793e, i10) && c0793e.f3186l == C0793E.m1601V(c0793e, i8)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                if (((1 << i12) & c0793e.f3185k) != 0) {
                    if (i11 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c0798e.mo1573b(i12));
                    i11++;
                }
            }
            String string = sb.toString();
            StringBuilder sbM51m = AbstractC0025a.m51m(string, "StringBuilder().apply(builderAction).toString()");
            int i13 = 0;
            int i14 = 0;
            while (i14 < i8) {
                int i15 = i8;
                if (((1 << i14) & c0793e.f3186l) != 0) {
                    if (i11 > 0) {
                        sbM51m.append(", ");
                    }
                    sbM51m.append(c0798e.mo1574c(i14));
                    i13++;
                }
                i14++;
                i8 = i15;
            }
            String string2 = sbM51m.toString();
            AbstractC3284h.m5897d(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(c0798e);
            sb2.append(". Not all arguments were provided. Missing ");
            AbstractC0025a.m56r(sb2, i11, " int arguments (", string, ") and ");
            AbstractC0025a.m61w(sb2, i13, " object arguments (", string2, ").");
            throw null;
        }
        int iM1397q = (c0672j0.f2809l - C0713d.m1397q(c0672j0.f2799b, c0672j0.f2806i)) - 1;
        if (c0795b.f3188a.f2989F.f2806i - c0795b.f3193f >= 0) {
            c0795b.m1612d(true);
            C0793E c0793e2 = c0795b.f3189b.f3187e;
            C0806m c0806m = C0806m.f3214g;
            c0793e2.m1608c0(c0806m);
            AbstractC3457a.m6024S(c0793e2, 0, obj);
            AbstractC3457a.m6023R(c0793e2, 0, iM1397q);
            if (c0793e2.f3185k == C0793E.m1601V(c0793e2, 1) && c0793e2.f3186l == C0793E.m1601V(c0793e2, 1)) {
                return;
            }
            StringBuilder sb3 = new StringBuilder();
            if ((c0793e2.f3185k & 1) != 0) {
                sb3.append(c0806m.mo1573b(0));
                i4 = 1;
            } else {
                i4 = 0;
            }
            String string3 = sb3.toString();
            StringBuilder sbM51m2 = AbstractC0025a.m51m(string3, "StringBuilder().apply(builderAction).toString()");
            if ((c0793e2.f3186l & 1) != 0) {
                if (i4 > 0) {
                    sbM51m2.append(", ");
                }
                sbM51m2.append(c0806m.mo1574c(0));
                i5 = 1;
            } else {
                i5 = 0;
            }
            String string4 = sbM51m2.toString();
            AbstractC3284h.m5897d(string4, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(c0806m);
            sb4.append(". Not all arguments were provided. Missing ");
            AbstractC0025a.m56r(sb4, i4, " int arguments (", string3, ") and ");
            AbstractC0025a.m61w(sb4, i5, " object arguments (", string4, ").");
            throw null;
        }
        C0672J0 c0672j1 = this.f2989F;
        C0710c c0710cM1294a2 = c0672j1.m1294a(c0672j1.f2806i);
        C0793E c0793e3 = c0795b.f3189b.f3187e;
        C0806m c0806m2 = C0806m.f3213f;
        c0793e3.m1608c0(c0806m2);
        AbstractC3457a.m6024S(c0793e3, 0, obj);
        AbstractC3457a.m6024S(c0793e3, 1, c0710cM1294a2);
        AbstractC3457a.m6023R(c0793e3, 0, iM1397q);
        if (c0793e3.f3185k == C0793E.m1601V(c0793e3, 1) && c0793e3.f3186l == C0793E.m1601V(c0793e3, 2)) {
            return;
        }
        StringBuilder sb5 = new StringBuilder();
        if ((c0793e3.f3185k & 1) != 0) {
            sb5.append(c0806m2.mo1573b(0));
            i6 = 1;
        } else {
            i6 = 0;
        }
        String string5 = sb5.toString();
        StringBuilder sbM51m3 = AbstractC0025a.m51m(string5, "StringBuilder().apply(builderAction).toString()");
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 2; i17 < i18; i18 = 2) {
            if (((1 << i17) & c0793e3.f3186l) != 0) {
                if (i6 > 0) {
                    sbM51m3.append(", ");
                }
                sbM51m3.append(c0806m2.mo1574c(i17));
                i16++;
            }
            i17++;
        }
        String string6 = sbM51m3.toString();
        AbstractC3284h.m5897d(string6, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb6 = new StringBuilder("Error while pushing ");
        sb6.append(c0806m2);
        sb6.append(". Not all arguments were provided. Missing ");
        AbstractC0025a.m56r(sb6, i6, " int arguments (", string5, ") and ");
        AbstractC0025a.m61w(sb6, i16, " object arguments (", string6, ").");
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m1460d(float f) {
        Object objM1431C = m1431C();
        if ((objM1431C instanceof Float) && f == ((Number) objM1431C).floatValue()) {
            return false;
        }
        m1459c0(Float.valueOf(f));
        return true;
    }

    /* JADX INFO: renamed from: d0 */
    public final int m1461d0(int i4) {
        int i5;
        if (i4 >= 0) {
            int[] iArr = this.f3013n;
            return (iArr == null || (i5 = iArr[i4]) < 0) ? C0713d.m1394n(this.f2989F.f2799b, i4) : i5;
        }
        C2608q c2608q = this.f3014o;
        if (c2608q == null || c2608q.m5032c(i4) < 0) {
            return 0;
        }
        return c2608q.m5033d(i4);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m1462e(int i4) {
        Object objM1431C = m1431C();
        if ((objM1431C instanceof Integer) && i4 == ((Number) objM1431C).intValue()) {
            return false;
        }
        m1459c0(Integer.valueOf(i4));
        return true;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m1463e0() {
        if (!this.f3016q) {
            C0713d.m1401u("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.f3016q = false;
        if (this.f2998O) {
            C0713d.m1401u("useNode() called while inserting");
            throw null;
        }
        C0672J0 c0672j0 = this.f2989F;
        Object objM1302i = c0672j0.m1302i(c0672j0.f2806i);
        C0795b c0795b = this.f2995L;
        c0795b.m1611c();
        c0795b.f3195h.f3026i.add(objM1302i);
        if (this.f3023x && (objM1302i instanceof InterfaceC0729k)) {
            c0795b.m1610b();
            C0794a c0794a = c0795b.f3189b;
            if (objM1302i != null) {
                c0794a.f3187e.m1607b0(C0790B.f3172c);
            } else {
                c0794a.getClass();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m1464f(long j4) {
        Object objM1431C = m1431C();
        if ((objM1431C instanceof Long) && j4 == ((Number) objM1431C).longValue()) {
            return false;
        }
        m1459c0(Long.valueOf(j4));
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m1465g(Object obj) {
        if (AbstractC3284h.m5894a(m1431C(), obj)) {
            return false;
        }
        m1459c0(obj);
        return true;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m1466h(boolean z4) {
        Object objM1431C = m1431C();
        if ((objM1431C instanceof Boolean) && z4 == ((Boolean) objM1431C).booleanValue()) {
            return false;
        }
        m1459c0(Boolean.valueOf(z4));
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m1467i(Object obj) {
        if (m1431C() == obj) {
            return false;
        }
        m1459c0(obj);
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final void m1468j() {
        this.f3008i = null;
        this.f3009j = 0;
        this.f3010k = 0;
        this.f2999P = 0;
        this.f3016q = false;
        C0795b c0795b = this.f2995L;
        c0795b.f3190c = false;
        c0795b.f3191d.f2863b = 0;
        c0795b.f3193f = 0;
        this.f2987D.f3026i.clear();
        this.f3013n = null;
        this.f3014o = null;
    }

    /* JADX INFO: renamed from: k */
    public final int m1469k(int i4, int i5, int i6, int i7) {
        int iHashCode;
        Object objM1295b;
        if (i4 == i6) {
            return i7;
        }
        C0672J0 c0672j0 = this.f2989F;
        int[] iArr = c0672j0.f2799b;
        if (C0713d.m1391k(iArr, i4)) {
            Object objM1303j = c0672j0.m1303j(iArr, i4);
            if (objM1303j != null) {
                iHashCode = objM1303j instanceof Enum ? ((Enum) objM1303j).ordinal() : objM1303j.hashCode();
            } else {
                iHashCode = 0;
            }
        } else {
            int i8 = c0672j0.f2799b[i4 * 5];
            iHashCode = (i8 != 207 || (objM1295b = c0672j0.m1295b(iArr, i4)) == null || objM1295b.equals(C0733m.f2959a)) ? i8 : objM1295b.hashCode();
        }
        if (iHashCode == 126665345) {
            return iHashCode;
        }
        int i9 = this.f2989F.f2799b[(i4 * 5) + 2];
        if (i9 != i6) {
            i7 = m1469k(i9, m1432D(i9), i6, i7);
        }
        if (C0713d.m1391k(this.f2989F.f2799b, i4)) {
            i5 = 0;
        }
        return Integer.rotateLeft(Integer.rotateLeft(i7, 3) ^ iHashCode, 3) ^ i5;
    }

    /* JADX INFO: renamed from: l */
    public final Object m1470l(AbstractC0746s0 abstractC0746s0) {
        return C0713d.m1370H(m1472n(), abstractC0746s0);
    }

    /* JADX INFO: renamed from: m */
    public final void m1471m(InterfaceC3202a interfaceC3202a) {
        int i4;
        int i5;
        int i6;
        int i7;
        if (!this.f3016q) {
            C0713d.m1401u("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.f3016q = false;
        if (!this.f2998O) {
            C0713d.m1401u("createNode() can only be called when inserting");
            throw null;
        }
        C0685Q c0685q = this.f3012m;
        int i8 = c0685q.f2862a[c0685q.f2863b - 1];
        C0678M0 c0678m0 = this.f2991H;
        C0710c c0710cM1327b = c0678m0.m1327b(c0678m0.f2847v);
        this.f3010k++;
        C0796c c0796c = this.f2997N;
        C0793E c0793e = c0796c.f3200e;
        C0806m c0806m = C0806m.f3211d;
        c0793e.m1608c0(c0806m);
        AbstractC3457a.m6024S(c0793e, 0, interfaceC3202a);
        AbstractC3457a.m6023R(c0793e, 0, i8);
        AbstractC3457a.m6024S(c0793e, 1, c0710cM1327b);
        if (c0793e.f3185k != C0793E.m1601V(c0793e, 1) || c0793e.f3186l != C0793E.m1601V(c0793e, 2)) {
            StringBuilder sb = new StringBuilder();
            if ((1 & c0793e.f3185k) != 0) {
                i4 = 0;
                sb.append(c0806m.mo1573b(0));
                i5 = 1;
            } else {
                i4 = 0;
                i5 = 0;
            }
            String string = sb.toString();
            StringBuilder sbM51m = AbstractC0025a.m51m(string, "StringBuilder().apply(builderAction).toString()");
            int i9 = i4;
            while (i4 < 2) {
                if (((1 << i4) & c0793e.f3186l) != 0) {
                    if (i5 > 0) {
                        sbM51m.append(", ");
                    }
                    sbM51m.append(c0806m.mo1574c(i4));
                    i9++;
                }
                i4++;
            }
            String string2 = sbM51m.toString();
            AbstractC3284h.m5897d(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(c0806m);
            sb2.append(". Not all arguments were provided. Missing ");
            AbstractC0025a.m56r(sb2, i5, " int arguments (", string, ") and ");
            AbstractC0025a.m61w(sb2, i9, " object arguments (", string2, ").");
            throw null;
        }
        C0793E c0793e2 = c0796c.f3201f;
        C0806m c0806m2 = C0806m.f3212e;
        c0793e2.m1608c0(c0806m2);
        AbstractC3457a.m6023R(c0793e2, 0, i8);
        AbstractC3457a.m6024S(c0793e2, 0, c0710cM1327b);
        if (c0793e2.f3185k == C0793E.m1601V(c0793e2, 1) && c0793e2.f3186l == C0793E.m1601V(c0793e2, 1)) {
            return;
        }
        StringBuilder sb3 = new StringBuilder();
        if ((c0793e2.f3185k & 1) != 0) {
            sb3.append(c0806m2.mo1573b(0));
            i6 = 1;
        } else {
            i6 = 0;
        }
        String string3 = sb3.toString();
        StringBuilder sbM51m2 = AbstractC0025a.m51m(string3, "StringBuilder().apply(builderAction).toString()");
        if ((c0793e2.f3186l & 1) != 0) {
            if (i6 > 0) {
                sbM51m2.append(", ");
            }
            sbM51m2.append(c0806m2.mo1574c(0));
            i7 = 1;
        } else {
            i7 = 0;
        }
        String string4 = sbM51m2.toString();
        AbstractC3284h.m5897d(string4, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb4 = new StringBuilder("Error while pushing ");
        sb4.append(c0806m2);
        sb4.append(". Not all arguments were provided. Missing ");
        AbstractC0025a.m56r(sb4, i6, " int arguments (", string3, ") and ");
        AbstractC0025a.m61w(sb4, i7, " object arguments (", string4, ").");
        throw null;
    }

    /* JADX INFO: renamed from: n */
    public final InterfaceC0740p0 m1472n() {
        InterfaceC0740p0 interfaceC0740p0;
        Object obj;
        Object obj2;
        int i4;
        InterfaceC0740p0 interfaceC0740p1 = this.f2993J;
        if (interfaceC0740p1 != null) {
            return interfaceC0740p1;
        }
        int i5 = this.f2989F.f2806i;
        C0720f0 c0720f0 = C0713d.f2928c;
        if (this.f2998O && this.f2992I) {
            int iM1348x = this.f2991H.f2847v;
            while (iM1348x > 0) {
                C0678M0 c0678m0 = this.f2991H;
                if (c0678m0.f2827b[c0678m0.m1340p(iM1348x) * 5] == 202) {
                    C0678M0 c0678m1 = this.f2991H;
                    int iM1340p = c0678m1.m1340p(iM1348x);
                    int i6 = 0;
                    if (C0713d.m1391k(c0678m1.f2827b, iM1340p)) {
                        Object[] objArr = c0678m1.f2828c;
                        int[] iArr = c0678m1.f2827b;
                        int i7 = iM1340p * 5;
                        int i8 = iArr[i7 + 4];
                        switch (iArr[i7 + 1] >> 30) {
                            case 0:
                                i4 = 0;
                                break;
                            case 1:
                            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                i4 = 1;
                                break;
                            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                                i4 = 2;
                                break;
                            default:
                                i4 = 3;
                                break;
                        }
                        obj = objArr[i4 + i8];
                    } else {
                        obj = null;
                    }
                    if (AbstractC3284h.m5894a(obj, c0720f0)) {
                        C0678M0 c0678m2 = this.f2991H;
                        int iM1340p2 = c0678m2.m1340p(iM1348x);
                        if (C0713d.m1390j(c0678m2.f2827b, iM1340p2)) {
                            Object[] objArr2 = c0678m2.f2828c;
                            int[] iArr2 = c0678m2.f2827b;
                            int iM1331f = c0678m2.m1331f(iArr2, iM1340p2);
                            switch (iArr2[(iM1340p2 * 5) + 1] >> 29) {
                                case 0:
                                    break;
                                case 1:
                                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                                    i6 = 1;
                                    break;
                                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                                case C2412i.STRING_FIELD_NUMBER /* 5 */:
                                case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                                    i6 = 2;
                                    break;
                                default:
                                    i6 = 3;
                                    break;
                            }
                            obj2 = objArr2[i6 + iM1331f];
                        } else {
                            obj2 = C0733m.f2959a;
                        }
                        AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        InterfaceC0740p0 interfaceC0740p2 = (InterfaceC0740p0) obj2;
                        this.f2993J = interfaceC0740p2;
                        return interfaceC0740p2;
                    }
                }
                C0678M0 c0678m3 = this.f2991H;
                iM1348x = c0678m3.m1348x(c0678m3.f2827b, iM1348x);
            }
        }
        if (this.f2989F.f2800c > 0) {
            while (i5 > 0) {
                C0672J0 c0672j0 = this.f2989F;
                int[] iArr3 = c0672j0.f2799b;
                int i9 = i5 * 5;
                if (iArr3[i9] == 202 && AbstractC3284h.m5894a(c0672j0.m1303j(iArr3, i5), c0720f0)) {
                    C0020c c0020c = this.f3020u;
                    if (c0020c == null || (interfaceC0740p0 = (InterfaceC0740p0) ((SparseArray) c0020c.f43j).get(i5)) == null) {
                        C0672J0 c0672j1 = this.f2989F;
                        Object objM1295b = c0672j1.m1295b(c0672j1.f2799b, i5);
                        AbstractC3284h.m5896c(objM1295b, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        interfaceC0740p0 = (InterfaceC0740p0) objM1295b;
                    }
                    this.f2993J = interfaceC0740p0;
                    return interfaceC0740p0;
                }
                i5 = this.f2989F.f2799b[i9 + 2];
            }
        }
        InterfaceC0740p0 interfaceC0740p3 = this.f3019t;
        this.f2993J = interfaceC0740p3;
        return interfaceC0740p3;
    }

    /* JADX INFO: renamed from: o */
    public final void m1473o(boolean z4) {
        if (this.f3010k != 0) {
            C0713d.m1401u("No nodes can be emitted before calling dactivateToEndGroup");
            throw null;
        }
        if (this.f2998O) {
            return;
        }
        if (!z4) {
            m1441N();
            return;
        }
        C0672J0 c0672j0 = this.f2989F;
        int i4 = c0672j0.f2804g;
        int i5 = c0672j0.f2805h;
        C0795b c0795b = this.f2995L;
        c0795b.getClass();
        c0795b.m1612d(false);
        c0795b.f3189b.f3187e.m1607b0(C0799f.f3204c);
        C0713d.m1396p(this.f3017r, i4, i5);
        this.f2989F.m1306m();
    }

    /* JADX INFO: renamed from: p */
    public final void m1474p(C0020c c0020c, C1192b c1192b) {
        long[] jArr;
        Object obj;
        int i4;
        C0720f0 c0720f0 = C0713d.f2926a;
        Object obj2 = null;
        if (this.f2988E) {
            C0713d.m1401u("Reentrant composition is not supported");
            throw null;
        }
        Trace.beginSection("Compose:recompose");
        try {
            this.f2984A = AbstractC1298p.m2312k().mo2268d();
            this.f3020u = null;
            C2582A c2582a = (C2582A) c0020c.f43j;
            Object[] objArr = c2582a.f8858b;
            Object[] objArr2 = c2582a.f8859c;
            long[] jArr2 = c2582a.f8857a;
            int length = jArr2.length - 2;
            ArrayList arrayList = this.f3017r;
            if (length >= 0) {
                int i5 = 0;
                while (true) {
                    long j4 = jArr2[i5];
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i6 = 8;
                        int i7 = 8 - ((~(i5 - length)) >>> 31);
                        obj = obj2;
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j4 & 255) < 128) {
                                int i9 = (i5 << 3) + i8;
                                Object obj3 = objArr[i9];
                                Object obj4 = objArr2[i9];
                                i4 = i6;
                                AbstractC3284h.m5896c(obj3, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                                C0710c c0710c = ((C0752v0) obj3).f3052c;
                                if (c0710c != null) {
                                    int i10 = c0710c.f2924a;
                                    C0752v0 c0752v0 = (C0752v0) obj3;
                                    if (obj4 == C0702Z.f2913m) {
                                        obj4 = obj;
                                    }
                                    arrayList.add(new C0688S(c0752v0, i10, obj4));
                                }
                            } else {
                                i4 = i6;
                            }
                            j4 >>= i4;
                            i8++;
                            i6 = i4;
                            jArr2 = jArr2;
                        }
                        jArr = jArr2;
                        if (i7 != i6) {
                            break;
                        }
                    } else {
                        jArr = jArr2;
                        obj = obj2;
                    }
                    if (i5 == length) {
                        break;
                    }
                    i5++;
                    obj2 = obj;
                    jArr2 = jArr;
                }
            }
            AbstractC2354q.m4599K(arrayList, C0713d.f2931f);
            this.f3009j = 0;
            this.f2988E = true;
            try {
                m1450W();
                Object objM1431C = m1431C();
                if (objM1431C != c1192b && c1192b != null) {
                    m1459c0(c1192b);
                }
                C0739p c0739p = this.f2986C;
                C0902d c0902dM1406z = C0713d.m1406z();
                try {
                    c0902dM1406z.m1675c(c0739p);
                    if (c1192b != null) {
                        m1444Q(200, c0720f0);
                        C0713d.m1365C(this, c1192b);
                        m1476r(false);
                    } else if (!this.f3021v || objM1431C == null || objM1431C.equals(C0733m.f2959a)) {
                        m1440M();
                    } else {
                        m1444Q(200, c0720f0);
                        AbstractC3298v.m5910d(2, objM1431C);
                        C0713d.m1365C(this, (InterfaceC3206e) objM1431C);
                        m1476r(false);
                    }
                    c0902dM1406z.m1687o(c0902dM1406z.f3519k - 1);
                    m1480v();
                    this.f2988E = false;
                    arrayList.clear();
                    C0713d.m1374L(this.f2991H.f2848w);
                    m1482x();
                    Trace.endSection();
                } catch (Throwable th) {
                    c0902dM1406z.m1687o(c0902dM1406z.f3519k - 1);
                    throw th;
                }
            } catch (Throwable th2) {
                this.f2988E = false;
                arrayList.clear();
                m1454a();
                C0713d.m1374L(this.f2991H.f2848w);
                m1482x();
                throw th2;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m1475q(int i4, int i5) {
        if (i4 <= 0 || i4 == i5) {
            return;
        }
        m1475q(this.f2989F.f2799b[(i4 * 5) + 2], i5);
        if (C0713d.m1392l(this.f2989F.f2799b, i4)) {
            Object objM1302i = this.f2989F.m1302i(i4);
            C0795b c0795b = this.f2995L;
            c0795b.m1611c();
            c0795b.f3195h.f3026i.add(objM1302i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:168:0x03de  */
    /* JADX WARN: Code duplicated, block: B:247:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:249:0x05f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:250:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:255:0x0618  */
    /* JADX WARN: Code duplicated, block: B:257:0x0624 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:258:0x0626  */
    /* JADX WARN: Code duplicated, block: B:301:0x073a  */
    /* JADX WARN: Code duplicated, block: B:375:0x08f5  */
    /* JADX WARN: Code duplicated, block: B:453:0x0607 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:456:0x0632 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r */
    public final void m1476r(boolean z4) {
        int iHashCode;
        C0685Q c0685q;
        int i4;
        int i5;
        Throwable th;
        C0741q c0741q;
        int i6;
        int i7;
        C0741q c0741q2;
        C0793E c0793e;
        C0807n c0807n;
        int i8;
        int i9;
        int i10;
        StringBuilder sb;
        int i11;
        int i12;
        StringBuilder sbM51m;
        int i13;
        int i14;
        int i15;
        C0685Q c0685q2;
        int i16;
        C0738o0 c0738o0;
        HashSet hashSet;
        int i17;
        int i18;
        int i19;
        ArrayList arrayList;
        int i20;
        int i21;
        int i22;
        Object[] objArr;
        int i23;
        int i24;
        Object[] objArr2;
        long[] jArr;
        long j4;
        long[] jArr2;
        Object obj;
        Object obj2;
        int iHashCode2;
        int i25;
        int i26;
        C0685Q c0685q3 = this.f3012m;
        int i27 = 2;
        int i28 = c0685q3.f2862a[c0685q3.f2863b - 2] - 1;
        boolean z5 = this.f2998O;
        C0702Z c0702z = C0733m.f2959a;
        if (z5) {
            C0678M0 c0678m0 = this.f2991H;
            int i29 = c0678m0.f2847v;
            int i30 = c0678m0.f2827b[c0678m0.m1340p(i29) * 5];
            C0678M0 c0678m1 = this.f2991H;
            int iM1340p = c0678m1.m1340p(i29);
            if (C0713d.m1391k(c0678m1.f2827b, iM1340p)) {
                Object[] objArr3 = c0678m1.f2828c;
                int[] iArr = c0678m1.f2827b;
                int i31 = iM1340p * 5;
                int i32 = iArr[i31 + 4];
                switch (iArr[i31 + 1] >> 30) {
                    case 0:
                        i26 = 0;
                        break;
                    case 1:
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        i26 = 1;
                        break;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        i26 = 2;
                        break;
                    default:
                        i26 = 3;
                        break;
                }
                obj = objArr3[i26 + i32];
            } else {
                obj = null;
            }
            C0678M0 c0678m2 = this.f2991H;
            int iM1340p2 = c0678m2.m1340p(i29);
            if (C0713d.m1390j(c0678m2.f2827b, iM1340p2)) {
                Object[] objArr4 = c0678m2.f2828c;
                int[] iArr2 = c0678m2.f2827b;
                int iM1331f = c0678m2.m1331f(iArr2, iM1340p2);
                switch (iArr2[(iM1340p2 * 5) + 1] >> 29) {
                    case 0:
                        i25 = 0;
                        break;
                    case 1:
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        i25 = 1;
                        break;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        i25 = 2;
                        break;
                    default:
                        i25 = 3;
                        break;
                }
                obj2 = objArr4[i25 + iM1331f];
            } else {
                obj2 = c0702z;
            }
            if (obj != null) {
                iHashCode2 = Integer.hashCode(obj instanceof Enum ? ((Enum) obj).ordinal() : obj.hashCode()) ^ Integer.rotateRight(this.f2999P, 3);
            } else if (obj2 == null || i30 != 207 || obj2.equals(c0702z)) {
                iHashCode2 = Integer.rotateRight(i28 ^ this.f2999P, 3) ^ Integer.hashCode(i30);
            } else {
                this.f2999P = Integer.rotateRight(Integer.rotateRight(i28 ^ this.f2999P, 3) ^ Integer.hashCode(obj2.hashCode()), 3);
            }
            this.f2999P = Integer.rotateRight(iHashCode2, 3);
        } else {
            C0672J0 c0672j0 = this.f2989F;
            int i33 = c0672j0.f2806i;
            int[] iArr3 = c0672j0.f2799b;
            int i34 = iArr3[i33 * 5];
            Object objM1303j = c0672j0.m1303j(iArr3, i33);
            C0672J0 c0672j1 = this.f2989F;
            Object objM1295b = c0672j1.m1295b(c0672j1.f2799b, i33);
            if (objM1303j != null) {
                iHashCode = Integer.hashCode(objM1303j instanceof Enum ? ((Enum) objM1303j).ordinal() : objM1303j.hashCode()) ^ Integer.rotateRight(this.f2999P, 3);
            } else if (objM1295b == null || i34 != 207 || objM1295b.equals(c0702z)) {
                iHashCode = Integer.rotateRight(i28 ^ this.f2999P, 3) ^ Integer.hashCode(i34);
            } else {
                this.f2999P = Integer.rotateRight(Integer.rotateRight(i28 ^ this.f2999P, 3) ^ Integer.hashCode(objM1295b.hashCode()), 3);
            }
            this.f2999P = Integer.rotateRight(iHashCode, 3);
        }
        int i35 = this.f3010k;
        C0738o0 c0738o1 = this.f3008i;
        ArrayList arrayList2 = this.f3017r;
        C0795b c0795b = this.f2995L;
        if (c0738o1 != null) {
            C2610s c2610s = c0738o1.f2980e;
            int i36 = c0738o1.f2977b;
            ArrayList arrayList3 = c0738o1.f2976a;
            if (arrayList3.size() > 0) {
                ArrayList arrayList4 = c0738o1.f2979d;
                i5 = -1;
                th = null;
                HashSet hashSet2 = new HashSet(arrayList4.size());
                int size = arrayList4.size();
                int i37 = 0;
                while (i37 < size) {
                    hashSet2.add(arrayList4.get(i37));
                    i37++;
                    i27 = i27;
                }
                i4 = i27;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int size2 = arrayList4.size();
                int size3 = arrayList3.size();
                int i38 = 0;
                int i39 = 0;
                int i40 = 0;
                while (i38 < size3) {
                    C0692U c0692u = (C0692U) arrayList3.get(i38);
                    if (hashSet2.contains(c0692u)) {
                        c0685q2 = c0685q3;
                        i16 = i38;
                        if (!linkedHashSet.contains(c0692u)) {
                            int i41 = i39;
                            if (i41 < size2) {
                                C0692U c0692u2 = (C0692U) arrayList4.get(i41);
                                if (c0692u2 != c0692u) {
                                    C0679N c0679n = (C0679N) c2610s.m5044e(c0692u2.f2878c);
                                    int i42 = c0679n != null ? c0679n.f2851b : -1;
                                    linkedHashSet.add(c0692u2);
                                    i20 = i40;
                                    if (i42 != i20) {
                                        C0679N c0679n2 = (C0679N) c2610s.m5044e(c0692u2.f2878c);
                                        int i43 = c0679n2 != null ? c0679n2.f2852c : c0692u2.f2879d;
                                        c0738o0 = c0738o1;
                                        int i44 = i42 + i36;
                                        hashSet = hashSet2;
                                        int i45 = i20 + i36;
                                        if (i43 > 0) {
                                            i17 = size2;
                                            int i46 = c0795b.f3199l;
                                            if (i46 > 0) {
                                                i18 = size3;
                                                if (c0795b.f3197j == i44 - i46 && c0795b.f3198k == i45 - i46) {
                                                    c0795b.f3199l = i46 + i43;
                                                }
                                            } else {
                                                i18 = size3;
                                            }
                                            c0795b.m1611c();
                                            c0795b.f3197j = i44;
                                            c0795b.f3198k = i45;
                                            c0795b.f3199l = i43;
                                        } else {
                                            i17 = size2;
                                            i18 = size3;
                                            c0795b.getClass();
                                        }
                                        if (i42 > i20) {
                                            Object[] objArr5 = c2610s.f8940c;
                                            long[] jArr3 = c2610s.f8938a;
                                            int length = jArr3.length - 2;
                                            if (length >= 0) {
                                                int i47 = i43;
                                                int i48 = 0;
                                                while (true) {
                                                    long j5 = jArr3[i48];
                                                    i19 = i36;
                                                    arrayList = arrayList3;
                                                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i49 = 8 - ((~(i48 - length)) >>> 31);
                                                        int i50 = 0;
                                                        while (i50 < i49) {
                                                            if ((j5 & 255) < 128) {
                                                                j4 = j5;
                                                                C0679N c0679n3 = (C0679N) objArr5[(i48 << 3) + i50];
                                                                int i51 = c0679n3.f2851b;
                                                                jArr2 = jArr3;
                                                                if (i42 <= i51 && i51 < i42 + i47) {
                                                                    c0679n3.f2851b = (i51 - i42) + i20;
                                                                } else if (i20 <= i51 && i51 < i42) {
                                                                    c0679n3.f2851b = i51 + i47;
                                                                }
                                                            } else {
                                                                j4 = j5;
                                                                jArr2 = jArr3;
                                                            }
                                                            j5 = j4 >> 8;
                                                            i50++;
                                                            jArr3 = jArr2;
                                                        }
                                                        jArr = jArr3;
                                                        if (i49 == 8) {
                                                        }
                                                    } else {
                                                        jArr = jArr3;
                                                    }
                                                    if (i48 != length) {
                                                        i48++;
                                                        i36 = i19;
                                                        arrayList3 = arrayList;
                                                        jArr3 = jArr;
                                                    }
                                                }
                                            }
                                        } else {
                                            int i52 = i43;
                                            i19 = i36;
                                            arrayList = arrayList3;
                                            if (i20 > i42) {
                                                Object[] objArr6 = c2610s.f8940c;
                                                long[] jArr4 = c2610s.f8938a;
                                                int length2 = jArr4.length - 2;
                                                if (length2 >= 0) {
                                                    int i53 = 0;
                                                    while (true) {
                                                        long j6 = jArr4[i53];
                                                        Object[] objArr7 = objArr6;
                                                        long[] jArr5 = jArr4;
                                                        if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i54 = 8 - ((~(i53 - length2)) >>> 31);
                                                            int i55 = 0;
                                                            while (i55 < i54) {
                                                                if ((j6 & 255) < 128) {
                                                                    i23 = i55;
                                                                    C0679N c0679n4 = (C0679N) objArr7[(i53 << 3) + i55];
                                                                    objArr2 = objArr7;
                                                                    int i56 = c0679n4.f2851b;
                                                                    i24 = i42;
                                                                    if (i42 <= i56 && i56 < i24 + i52) {
                                                                        c0679n4.f2851b = (i56 - i24) + i20;
                                                                    } else if (i24 + 1 <= i56 && i56 < i20) {
                                                                        c0679n4.f2851b = i56 - i52;
                                                                    }
                                                                } else {
                                                                    i23 = i55;
                                                                    i24 = i42;
                                                                    objArr2 = objArr7;
                                                                }
                                                                j6 >>= 8;
                                                                i55 = i23 + 1;
                                                                objArr7 = objArr2;
                                                                i42 = i24;
                                                            }
                                                            i22 = i42;
                                                            objArr = objArr7;
                                                            if (i54 == 8) {
                                                            }
                                                        } else {
                                                            i22 = i42;
                                                            objArr = objArr7;
                                                        }
                                                        if (i53 != length2) {
                                                            i53++;
                                                            jArr4 = jArr5;
                                                            objArr6 = objArr;
                                                            i42 = i22;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        i21 = i16;
                                    } else {
                                        c0738o0 = c0738o1;
                                        hashSet = hashSet2;
                                        i17 = size2;
                                        i18 = size3;
                                    }
                                    i19 = i36;
                                    arrayList = arrayList3;
                                    i21 = i16;
                                } else {
                                    c0738o0 = c0738o1;
                                    hashSet = hashSet2;
                                    i17 = size2;
                                    i18 = size3;
                                    i19 = i36;
                                    arrayList = arrayList3;
                                    i20 = i40;
                                    i21 = i16 + 1;
                                }
                                i39 = i41 + 1;
                                C0679N c0679n5 = (C0679N) c2610s.m5044e(c0692u2.f2878c);
                                int i57 = i20 + (c0679n5 != null ? c0679n5.f2852c : c0692u2.f2879d);
                                i38 = i21;
                                linkedHashSet = linkedHashSet;
                                c0738o1 = c0738o0;
                                hashSet2 = hashSet;
                                size2 = i17;
                                size3 = i18;
                                i36 = i19;
                                arrayList3 = arrayList;
                                i40 = i57;
                                c0685q3 = c0685q2;
                            } else {
                                i39 = i41;
                                c0685q3 = c0685q2;
                                i38 = i16;
                            }
                        }
                    } else {
                        c0685q2 = c0685q3;
                        C0679N c0679n6 = (C0679N) c2610s.m5044e(c0692u.f2878c);
                        int i58 = c0679n6 != null ? c0679n6.f2851b : -1;
                        int i59 = c0692u.f2878c;
                        i16 = i38;
                        c0795b.m1613e(i58 + i36, c0692u.f2879d);
                        c0738o1.m1425a(i59, 0);
                        c0795b.f3193f = (i59 - c0795b.f3188a.f2989F.f2804g) + c0795b.f3193f;
                        this.f2989F.m1304k(i59);
                        m1435G();
                        this.f2989F.m1305l();
                        C0713d.m1396p(arrayList2, i59, this.f2989F.f2799b[(i59 * 5) + 3] + i59);
                    }
                    i38 = i16 + 1;
                    c0685q3 = c0685q2;
                }
                c0685q = c0685q3;
                c0795b.m1611c();
                if (arrayList3.size() > 0) {
                    C0672J0 c0672j2 = this.f2989F;
                    c0795b.f3193f = (c0672j2.f2805h - c0795b.f3188a.f2989F.f2804g) + c0795b.f3193f;
                    c0672j2.m1306m();
                }
            } else {
                c0685q = c0685q3;
                i4 = 2;
                i5 = -1;
                th = null;
            }
        } else {
            c0685q = c0685q3;
            i4 = 2;
            i5 = -1;
            th = null;
        }
        int i60 = this.f3009j;
        while (true) {
            C0672J0 c0672j3 = this.f2989F;
            if (c0672j3.f2808k <= 0 && (i15 = c0672j3.f2804g) != c0672j3.f2805h) {
                m1435G();
                c0795b.m1613e(i60, this.f2989F.m1305l());
                C0713d.m1396p(arrayList2, i15, this.f2989F.f2804g);
                i35 = i35;
            }
        }
        boolean z6 = this.f2998O;
        if (z6) {
            if (z4) {
                C0796c c0796c = this.f2997N;
                C0793E c0793e2 = c0796c.f3201f;
                if (!c0793e2.m1605Z()) {
                    C0713d.m1401u("Cannot end node insertion, there are no pending operations that can be realized.");
                    throw th;
                }
                C0793E c0793e3 = c0796c.f3200e;
                if (c0793e2.m1604Y()) {
                    throw new NoSuchElementException("Cannot pop(), because the stack is empty.");
                }
                AbstractC0791C[] abstractC0791CArr = c0793e2.f3179e;
                int i61 = c0793e2.f3180f - 1;
                c0793e2.f3180f = i61;
                AbstractC0791C abstractC0791C = abstractC0791CArr[i61];
                AbstractC3284h.m5895b(abstractC0791C);
                int i62 = abstractC0791C.f3173a;
                i6 = -2;
                int i63 = abstractC0791C.f3174b;
                c0793e2.f3179e[c0793e2.f3180f] = th;
                c0793e3.m1608c0(abstractC0791C);
                int i64 = c0793e2.f3184j;
                int i65 = c0793e3.f3184j;
                int i66 = i64;
                int i67 = 0;
                while (i67 < i63) {
                    i65--;
                    int i68 = i66 - 1;
                    int i69 = i67;
                    Object[] objArr8 = c0793e3.f3183i;
                    Object[] objArr9 = c0793e2.f3183i;
                    objArr8[i65] = objArr9[i68];
                    objArr9[i68] = th;
                    i67 = i69 + 1;
                    i66 = i68;
                }
                int i70 = c0793e2.f3182h;
                int i71 = c0793e3.f3182h;
                int i72 = i70;
                int i73 = 0;
                while (i73 < i62) {
                    i71--;
                    int i74 = i72 - 1;
                    int i75 = i73;
                    int[] iArr4 = c0793e3.f3181g;
                    int[] iArr5 = c0793e2.f3181g;
                    iArr4[i71] = iArr5[i74];
                    iArr5[i74] = 0;
                    i73 = i75 + 1;
                    i72 = i74;
                }
                c0793e2.f3184j -= i63;
                c0793e2.f3182h -= i62;
                i35 = 1;
            } else {
                i6 = -2;
            }
            C0672J0 c0672j4 = this.f2989F;
            int i76 = c0672j4.f2808k;
            if (i76 <= 0) {
                C0713d.m1377O("Unbalanced begin/end empty");
                throw th;
            }
            c0672j4.f2808k = i76 - 1;
            C0678M0 c0678m3 = this.f2991H;
            int i77 = c0678m3.f2847v;
            c0678m3.m1333i();
            if (this.f2989F.f2808k > 0) {
                c0741q2 = this;
            } else {
                int i78 = (-2) - i77;
                this.f2991H.m1334j();
                this.f2991H.m1330e(true);
                C0710c c0710c = this.f2996M;
                if (this.f2997N.f3200e.m1604Y()) {
                    C0674K0 c0674k0 = this.f2990G;
                    c0795b.m1610b();
                    c0795b.m1612d(false);
                    C0685Q c0685q4 = c0795b.f3191d;
                    C0672J0 c0672j5 = c0795b.f3188a.f2989F;
                    if (c0672j5.f2800c > 0) {
                        int i79 = c0672j5.f2806i;
                        i7 = i78;
                        int i80 = c0685q4.f2863b;
                        if ((i80 > 0 ? c0685q4.f2862a[i80 - 1] : i6) != i79) {
                            if (!c0795b.f3190c && c0795b.f3192e) {
                                c0795b.m1612d(false);
                                c0795b.f3189b.f3187e.m1607b0(C0805l.f3210c);
                                c0795b.f3190c = true;
                            }
                            if (i79 > 0) {
                                C0710c c0710cM1294a = c0672j5.m1294a(i79);
                                c0685q4.m1355b(i79);
                                c0795b.m1612d(false);
                                C0793E c0793e4 = c0795b.f3189b.f3187e;
                                C0804k c0804k = C0804k.f3209c;
                                int i81 = c0804k.f3174b;
                                c0793e4.m1608c0(c0804k);
                                AbstractC3457a.m6024S(c0793e4, 0, c0710cM1294a);
                                int i82 = c0793e4.f3185k;
                                int i83 = c0804k.f3173a;
                                if (i82 != C0793E.m1601V(c0793e4, i83) || c0793e4.f3186l != C0793E.m1601V(c0793e4, i81)) {
                                    int i84 = 1;
                                    StringBuilder sb2 = new StringBuilder();
                                    int i85 = 0;
                                    int i86 = 0;
                                    while (i85 < i83) {
                                        if (((i84 << i85) & c0793e4.f3185k) != 0) {
                                            if (i86 > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(c0804k.mo1573b(i85));
                                            i86++;
                                        }
                                        i85++;
                                        i84 = 1;
                                    }
                                    String string = sb2.toString();
                                    StringBuilder sbM51m2 = AbstractC0025a.m51m(string, "StringBuilder().apply(builderAction).toString()");
                                    int i87 = 0;
                                    int i88 = 0;
                                    while (i87 < i81) {
                                        int i89 = i81;
                                        if (((1 << i87) & c0793e4.f3186l) != 0) {
                                            if (i86 > 0) {
                                                sbM51m2.append(", ");
                                            }
                                            sbM51m2.append(c0804k.mo1574c(i87));
                                            i88++;
                                        }
                                        i87++;
                                        i81 = i89;
                                    }
                                    String string2 = sbM51m2.toString();
                                    AbstractC3284h.m5897d(string2, "StringBuilder().apply(builderAction).toString()");
                                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                                    sb3.append(c0804k);
                                    sb3.append(". Not all arguments were provided. Missing ");
                                    AbstractC0025a.m56r(sb3, i86, " int arguments (", string, ") and ");
                                    AbstractC0025a.m61w(sb3, i88, " object arguments (", string2, ").");
                                    throw th;
                                }
                                c0795b.f3190c = true;
                            }
                        }
                        c0795b.m1611c();
                        c0793e = c0795b.f3189b.f3187e;
                        c0807n = C0807n.f3216c;
                        i8 = c0807n.f3174b;
                        c0793e.m1608c0(c0807n);
                        AbstractC3457a.m6024S(c0793e, 0, c0710c);
                        AbstractC3457a.m6024S(c0793e, 1, c0674k0);
                        i9 = c0793e.f3185k;
                        i10 = c0807n.f3173a;
                        if (i9 == C0793E.m1601V(c0793e, i10) || c0793e.f3186l != C0793E.m1601V(c0793e, i8)) {
                            sb = new StringBuilder();
                            i11 = 0;
                            i12 = 0;
                            while (i11 < i10) {
                                int i90 = i10;
                                if ((c0793e.f3185k & (1 << i11)) == 0) {
                                    if (i12 > 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(c0807n.mo1573b(i11));
                                    i12++;
                                }
                                i11++;
                                i10 = i90;
                            }
                            String string3 = sb.toString();
                            sbM51m = AbstractC0025a.m51m(string3, "StringBuilder().apply(builderAction).toString()");
                            i13 = 0;
                            i14 = 0;
                            while (i13 < i8) {
                                int i91 = i8;
                                if (((1 << i13) & c0793e.f3186l) == 0) {
                                    if (i12 > 0) {
                                        sbM51m.append(", ");
                                    }
                                    sbM51m.append(c0807n.mo1574c(i13));
                                    i14++;
                                }
                                i13++;
                                i8 = i91;
                            }
                            String string4 = sbM51m.toString();
                            AbstractC3284h.m5897d(string4, "StringBuilder().apply(builderAction).toString()");
                            StringBuilder sb4 = new StringBuilder("Error while pushing ");
                            sb4.append(c0807n);
                            sb4.append(". Not all arguments were provided. Missing ");
                            AbstractC0025a.m56r(sb4, i12, " int arguments (", string3, ") and ");
                            AbstractC0025a.m61w(sb4, i14, " object arguments (", string4, ").");
                            throw th;
                        }
                        c0741q2 = this;
                    } else {
                        i7 = i78;
                    }
                    c0795b.m1611c();
                    c0793e = c0795b.f3189b.f3187e;
                    c0807n = C0807n.f3216c;
                    i8 = c0807n.f3174b;
                    c0793e.m1608c0(c0807n);
                    AbstractC3457a.m6024S(c0793e, 0, c0710c);
                    AbstractC3457a.m6024S(c0793e, 1, c0674k0);
                    i9 = c0793e.f3185k;
                    i10 = c0807n.f3173a;
                    if (i9 == C0793E.m1601V(c0793e, i10)) {
                    }
                    sb = new StringBuilder();
                    i11 = 0;
                    i12 = 0;
                    while (i11 < i10) {
                        int i92 = i10;
                        if ((c0793e.f3185k & (1 << i11)) == 0) {
                            if (i12 > 0) {
                                sb.append(", ");
                            }
                            sb.append(c0807n.mo1573b(i11));
                            i12++;
                        }
                        i11++;
                        i10 = i92;
                    }
                    String string5 = sb.toString();
                    sbM51m = AbstractC0025a.m51m(string5, "StringBuilder().apply(builderAction).toString()");
                    i13 = 0;
                    i14 = 0;
                    while (i13 < i8) {
                        int i93 = i8;
                        if (((1 << i13) & c0793e.f3186l) == 0) {
                            if (i12 > 0) {
                                sbM51m.append(", ");
                            }
                            sbM51m.append(c0807n.mo1574c(i13));
                            i14++;
                        }
                        i13++;
                        i8 = i93;
                    }
                    String string6 = sbM51m.toString();
                    AbstractC3284h.m5897d(string6, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb5 = new StringBuilder("Error while pushing ");
                    sb5.append(c0807n);
                    sb5.append(". Not all arguments were provided. Missing ");
                    AbstractC0025a.m56r(sb5, i12, " int arguments (", string5, ") and ");
                    AbstractC0025a.m61w(sb5, i14, " object arguments (", string6, ").");
                    throw th;
                }
                i7 = i78;
                C0674K0 c0674k1 = this.f2990G;
                C0796c c0796c2 = this.f2997N;
                c0795b.m1610b();
                c0795b.m1612d(false);
                C0685Q c0685q5 = c0795b.f3191d;
                C0672J0 c0672j6 = c0795b.f3188a.f2989F;
                if (c0672j6.f2800c > 0) {
                    int i94 = c0672j6.f2806i;
                    int i95 = c0685q5.f2863b;
                    if ((i95 > 0 ? c0685q5.f2862a[i95 - 1] : i6) != i94) {
                        if (!c0795b.f3190c && c0795b.f3192e) {
                            c0795b.m1612d(false);
                            c0795b.f3189b.f3187e.m1607b0(C0805l.f3210c);
                            c0795b.f3190c = true;
                        }
                        if (i94 > 0) {
                            C0710c c0710cM1294a2 = c0672j6.m1294a(i94);
                            c0685q5.m1355b(i94);
                            c0795b.m1612d(false);
                            C0793E c0793e5 = c0795b.f3189b.f3187e;
                            C0804k c0804k2 = C0804k.f3209c;
                            int i96 = c0804k2.f3174b;
                            c0793e5.m1608c0(c0804k2);
                            AbstractC3457a.m6024S(c0793e5, 0, c0710cM1294a2);
                            int i97 = c0793e5.f3185k;
                            int i98 = c0804k2.f3173a;
                            if (i97 != C0793E.m1601V(c0793e5, i98) || c0793e5.f3186l != C0793E.m1601V(c0793e5, i96)) {
                                int i99 = 1;
                                StringBuilder sb6 = new StringBuilder();
                                int i100 = 0;
                                int i101 = 0;
                                while (i100 < i98) {
                                    if (((i99 << i100) & c0793e5.f3185k) != 0) {
                                        if (i101 > 0) {
                                            sb6.append(", ");
                                        }
                                        sb6.append(c0804k2.mo1573b(i100));
                                        i101++;
                                    }
                                    i100++;
                                    i99 = 1;
                                }
                                String string7 = sb6.toString();
                                StringBuilder sbM51m3 = AbstractC0025a.m51m(string7, "StringBuilder().apply(builderAction).toString()");
                                int i102 = 0;
                                int i103 = 0;
                                while (i102 < i96) {
                                    int i104 = i96;
                                    if (((1 << i102) & c0793e5.f3186l) != 0) {
                                        if (i101 > 0) {
                                            sbM51m3.append(", ");
                                        }
                                        sbM51m3.append(c0804k2.mo1574c(i102));
                                        i103++;
                                    }
                                    i102++;
                                    i96 = i104;
                                }
                                String string8 = sbM51m3.toString();
                                AbstractC3284h.m5897d(string8, "StringBuilder().apply(builderAction).toString()");
                                StringBuilder sb7 = new StringBuilder("Error while pushing ");
                                sb7.append(c0804k2);
                                sb7.append(". Not all arguments were provided. Missing ");
                                AbstractC0025a.m56r(sb7, i101, " int arguments (", string7, ") and ");
                                AbstractC0025a.m61w(sb7, i103, " object arguments (", string8, ").");
                                throw th;
                            }
                            c0795b.f3190c = true;
                        }
                    } else {
                        c0796c2 = c0796c2;
                    }
                } else {
                    c0796c2 = c0796c2;
                }
                c0795b.m1611c();
                C0793E c0793e6 = c0795b.f3189b.f3187e;
                C0808o c0808o = C0808o.f3217c;
                int i105 = c0808o.f3174b;
                c0793e6.m1608c0(c0808o);
                AbstractC3457a.m6024S(c0793e6, 0, c0710c);
                AbstractC3457a.m6024S(c0793e6, 1, c0674k1);
                AbstractC3457a.m6024S(c0793e6, i4, c0796c2);
                int i106 = c0793e6.f3185k;
                int i107 = c0808o.f3173a;
                if (i106 != C0793E.m1601V(c0793e6, i107) || c0793e6.f3186l != C0793E.m1601V(c0793e6, i105)) {
                    StringBuilder sb8 = new StringBuilder();
                    int i108 = 0;
                    int i109 = 0;
                    while (i108 < i107) {
                        int i110 = i107;
                        if (((1 << i108) & c0793e6.f3185k) != 0) {
                            if (i109 > 0) {
                                sb8.append(", ");
                            }
                            sb8.append(c0808o.mo1573b(i108));
                            i109++;
                        }
                        i108++;
                        i107 = i110;
                    }
                    String string9 = sb8.toString();
                    StringBuilder sbM51m4 = AbstractC0025a.m51m(string9, "StringBuilder().apply(builderAction).toString()");
                    int i111 = 0;
                    int i112 = 0;
                    while (i111 < i105) {
                        int i113 = i105;
                        if (((1 << i111) & c0793e6.f3186l) != 0) {
                            if (i109 > 0) {
                                sbM51m4.append(", ");
                            }
                            sbM51m4.append(c0808o.mo1574c(i111));
                            i112++;
                        }
                        i111++;
                        i105 = i113;
                    }
                    String string10 = sbM51m4.toString();
                    AbstractC3284h.m5897d(string10, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb9 = new StringBuilder("Error while pushing ");
                    sb9.append(c0808o);
                    sb9.append(". Not all arguments were provided. Missing ");
                    AbstractC0025a.m56r(sb9, i109, " int arguments (", string9, ") and ");
                    AbstractC0025a.m61w(sb9, i112, " object arguments (", string10, ").");
                    throw th;
                }
                c0741q2 = this;
                c0741q2.f2997N = new C0796c();
                c0741q2.f2998O = false;
                if (c0741q2.f3002c.f2813j == 0) {
                    i35 = i35;
                } else {
                    int i114 = i7;
                    c0741q2.m1452Y(i114, 0);
                    i35 = i35;
                    c0741q2.m1453Z(i114, i35);
                }
            }
            c0741q = c0741q2;
        } else {
            z6 = z6;
            if (z4) {
                c0795b.m1609a();
            }
            C0672J0 c0672j7 = this.f2989F;
            int i115 = c0672j7.f2810m - c0672j7.f2809l;
            if (i115 <= 0) {
                i35 = i35;
            } else if (i115 > 0) {
                c0795b.m1612d(false);
                C0685Q c0685q6 = c0795b.f3191d;
                C0672J0 c0672j8 = c0795b.f3188a.f2989F;
                if (c0672j8.f2800c > 0) {
                    int i116 = c0672j8.f2806i;
                    int i117 = c0685q6.f2863b;
                    if ((i117 > 0 ? c0685q6.f2862a[i117 - 1] : -2) != i116) {
                        if (!c0795b.f3190c && c0795b.f3192e) {
                            c0795b.m1612d(false);
                            c0795b.f3189b.f3187e.m1607b0(C0805l.f3210c);
                            c0795b.f3190c = true;
                        }
                        if (i116 > 0) {
                            C0710c c0710cM1294a3 = c0672j8.m1294a(i116);
                            c0685q6.m1355b(i116);
                            c0795b.m1612d(false);
                            C0793E c0793e7 = c0795b.f3189b.f3187e;
                            C0804k c0804k3 = C0804k.f3209c;
                            int i118 = c0804k3.f3174b;
                            c0793e7.m1608c0(c0804k3);
                            AbstractC3457a.m6024S(c0793e7, 0, c0710cM1294a3);
                            int i119 = c0793e7.f3185k;
                            int i120 = c0804k3.f3173a;
                            if (i119 != C0793E.m1601V(c0793e7, i120) || c0793e7.f3186l != C0793E.m1601V(c0793e7, i118)) {
                                int i121 = 1;
                                StringBuilder sb10 = new StringBuilder();
                                int i122 = 0;
                                int i123 = 0;
                                while (i122 < i120) {
                                    if (((i121 << i122) & c0793e7.f3185k) != 0) {
                                        if (i123 > 0) {
                                            sb10.append(", ");
                                        }
                                        sb10.append(c0804k3.mo1573b(i122));
                                        i123++;
                                    }
                                    i122++;
                                    i121 = 1;
                                }
                                String string11 = sb10.toString();
                                StringBuilder sbM51m5 = AbstractC0025a.m51m(string11, "StringBuilder().apply(builderAction).toString()");
                                int i124 = 0;
                                int i125 = 0;
                                while (i124 < i118) {
                                    int i126 = i118;
                                    if (((1 << i124) & c0793e7.f3186l) != 0) {
                                        if (i123 > 0) {
                                            sbM51m5.append(", ");
                                        }
                                        sbM51m5.append(c0804k3.mo1574c(i124));
                                        i125++;
                                    }
                                    i124++;
                                    i118 = i126;
                                }
                                String string12 = sbM51m5.toString();
                                AbstractC3284h.m5897d(string12, "StringBuilder().apply(builderAction).toString()");
                                StringBuilder sb11 = new StringBuilder("Error while pushing ");
                                sb11.append(c0804k3);
                                sb11.append(". Not all arguments were provided. Missing ");
                                AbstractC0025a.m56r(sb11, i123, " int arguments (", string11, ") and ");
                                AbstractC0025a.m61w(sb11, i125, " object arguments (", string12, ").");
                                throw th;
                            }
                            c0795b.f3190c = true;
                        }
                    } else {
                        i35 = i35;
                    }
                } else {
                    i35 = i35;
                }
                C0793E c0793e8 = c0795b.f3189b.f3187e;
                C0817x c0817x = C0817x.f3226c;
                int i127 = c0817x.f3174b;
                c0793e8.m1608c0(c0817x);
                AbstractC3457a.m6023R(c0793e8, 0, i115);
                int i128 = c0793e8.f3185k;
                int i129 = c0817x.f3173a;
                if (i128 != C0793E.m1601V(c0793e8, i129) || c0793e8.f3186l != C0793E.m1601V(c0793e8, i127)) {
                    StringBuilder sb12 = new StringBuilder();
                    int i130 = 0;
                    int i131 = 0;
                    while (i130 < i129) {
                        int i132 = i129;
                        if ((c0793e8.f3185k & (1 << i130)) != 0) {
                            if (i131 > 0) {
                                sb12.append(", ");
                            }
                            sb12.append(c0817x.mo1573b(i130));
                            i131++;
                        }
                        i130++;
                        i129 = i132;
                    }
                    String string13 = sb12.toString();
                    StringBuilder sbM51m6 = AbstractC0025a.m51m(string13, "StringBuilder().apply(builderAction).toString()");
                    int i133 = 0;
                    int i134 = 0;
                    while (i133 < i127) {
                        int i135 = i127;
                        if (((1 << i133) & c0793e8.f3186l) != 0) {
                            if (i131 > 0) {
                                sbM51m6.append(", ");
                            }
                            sbM51m6.append(c0817x.mo1574c(i133));
                            i134++;
                        }
                        i133++;
                        i127 = i135;
                    }
                    String string14 = sbM51m6.toString();
                    AbstractC3284h.m5897d(string14, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb13 = new StringBuilder("Error while pushing ");
                    sb13.append(c0817x);
                    sb13.append(". Not all arguments were provided. Missing ");
                    AbstractC0025a.m56r(sb13, i131, " int arguments (", string13, ") and ");
                    AbstractC0025a.m61w(sb13, i134, " object arguments (", string14, ").");
                    throw th;
                }
            } else {
                i35 = i35;
                c0795b.getClass();
            }
            int i136 = c0795b.f3188a.f2989F.f2806i;
            C0685Q c0685q7 = c0795b.f3191d;
            int i137 = c0685q7.f2863b;
            if ((i137 > 0 ? c0685q7.f2862a[i137 - 1] : i5) > i136) {
                C0713d.m1401u("Missed recording an endGroup");
                throw th;
            }
            if ((i137 > 0 ? c0685q7.f2862a[i137 - 1] : i5) == i136) {
                c0795b.m1612d(false);
                c0685q7.m1354a();
                c0795b.f3189b.f3187e.m1607b0(C0802i.f3207c);
            }
            c0741q = this;
            int i138 = c0741q.f2989F.f2806i;
            int i139 = i35;
            if (i139 != c0741q.m1461d0(i138)) {
                c0741q.m1453Z(i138, i139);
            }
            i35 = z4 ? 1 : i139;
            c0741q.f2989F.m1297d();
            c0795b.m1611c();
        }
        ArrayList arrayList5 = c0741q.f3007h.f3026i;
        C0738o0 c0738o2 = (C0738o0) arrayList5.remove(arrayList5.size() - 1);
        if (c0738o2 != null && !z6) {
            c0738o2.f2978c++;
        }
        c0741q.f3008i = c0738o2;
        c0741q.f3009j = c0685q.m1354a() + i35;
        c0741q.f3011l = c0685q.m1354a();
        c0741q.f3010k = c0685q.m1354a() + i35;
    }

    /* JADX INFO: renamed from: s */
    public final void m1477s() {
        m1476r(false);
        C0752v0 c0752v0M1483y = m1483y();
        if (c0752v0M1483y != null) {
            int i4 = c0752v0M1483y.f3050a;
            if ((i4 & 1) != 0) {
                c0752v0M1483y.f3050a = i4 | 2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0168  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public final C0752v0 m1478t() {
        C0752v0 c0752v0;
        Throwable th;
        C0752v0 c0752v1;
        C0710c c0710cM1294a;
        Object c0750u0;
        C0742q0 c0742q0 = this.f2987D;
        if (c0742q0.f3026i.isEmpty()) {
            c0752v0 = null;
        } else {
            ArrayList arrayList = c0742q0.f3026i;
            c0752v0 = (C0752v0) arrayList.remove(arrayList.size() - 1);
        }
        if (c0752v0 != null) {
            c0752v0.f3050a &= -9;
        }
        if (c0752v0 != null) {
            int i4 = this.f2984A;
            C2615x c2615x = c0752v0.f3055f;
            if (c2615x == null || (c0752v0.f3050a & 16) != 0) {
                th = null;
                c0750u0 = th;
                break;
            }
            Object[] objArr = c2615x.f8967b;
            int[] iArr = c2615x.f8968c;
            long[] jArr = c2615x.f8966a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i5 = 0;
                loop0: while (true) {
                    long j4 = jArr[i5];
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i6 = 8 - ((~(i5 - length)) >>> 31);
                        th = null;
                        for (int i7 = 0; i7 < i6; i7++) {
                            if ((j4 & 255) < 128) {
                                int i8 = (i5 << 3) + i7;
                                Object obj = objArr[i8];
                                if (iArr[i8] != i4) {
                                    c0750u0 = new C0750u0(c0752v0, i4, c2615x);
                                    break loop0;
                                }
                            }
                            j4 >>= 8;
                        }
                        if (i6 == 8) {
                        }
                    } else {
                        th = null;
                    }
                    if (i5 != length) {
                        i5++;
                    }
                }
            } else {
                th = null;
            }
            c0750u0 = th;
            break;
            if (c0750u0 != null) {
                C0793E c0793e = this.f2995L.f3189b.f3187e;
                C0801h c0801h = C0801h.f3206c;
                int i9 = c0801h.f3174b;
                c0793e.m1608c0(c0801h);
                AbstractC3457a.m6024S(c0793e, 0, c0750u0);
                AbstractC3457a.m6024S(c0793e, 1, this.f3006g);
                int i10 = c0793e.f3185k;
                int i11 = c0801h.f3173a;
                if (i10 != C0793E.m1601V(c0793e, i11) || c0793e.f3186l != C0793E.m1601V(c0793e, i9)) {
                    StringBuilder sb = new StringBuilder();
                    int i12 = 0;
                    for (int i13 = 0; i13 < i11; i13++) {
                        if (((1 << i13) & c0793e.f3185k) != 0) {
                            if (i12 > 0) {
                                sb.append(", ");
                            }
                            sb.append(c0801h.mo1573b(i13));
                            i12++;
                        }
                    }
                    String string = sb.toString();
                    StringBuilder sbM51m = AbstractC0025a.m51m(string, "StringBuilder().apply(builderAction).toString()");
                    int i14 = 0;
                    for (int i15 = 0; i15 < i9; i15++) {
                        if (((1 << i15) & c0793e.f3186l) != 0) {
                            if (i12 > 0) {
                                sbM51m.append(", ");
                            }
                            sbM51m.append(c0801h.mo1574c(i15));
                            i14++;
                        }
                    }
                    String string2 = sbM51m.toString();
                    AbstractC3284h.m5897d(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb2 = new StringBuilder("Error while pushing ");
                    sb2.append(c0801h);
                    sb2.append(". Not all arguments were provided. Missing ");
                    AbstractC0025a.m56r(sb2, i12, " int arguments (", string, ") and ");
                    AbstractC0025a.m61w(sb2, i14, " object arguments (", string2, ").");
                    throw th;
                }
            }
        } else {
            th = null;
        }
        if (c0752v0 != null) {
            int i16 = c0752v0.f3050a;
            if ((i16 & 16) == 0 && ((i16 & 1) != 0 || this.f3015p)) {
                if (c0752v0.f3052c == null) {
                    if (this.f2998O) {
                        C0678M0 c0678m0 = this.f2991H;
                        c0710cM1294a = c0678m0.m1327b(c0678m0.f2847v);
                    } else {
                        C0672J0 c0672j0 = this.f2989F;
                        c0710cM1294a = c0672j0.m1294a(c0672j0.f2806i);
                    }
                    c0752v0.f3052c = c0710cM1294a;
                }
                c0752v0.f3050a &= -5;
                c0752v1 = c0752v0;
            } else {
                c0752v1 = th;
            }
        } else {
            c0752v1 = th;
        }
        m1476r(false);
        return c0752v1;
    }

    /* JADX INFO: renamed from: u */
    public final void m1479u() {
        if (this.f3023x && this.f2989F.f2806i == this.f3024y) {
            this.f3024y = -1;
            this.f3023x = false;
        }
        m1476r(false);
    }

    /* JADX INFO: renamed from: v */
    public final void m1480v() {
        m1476r(false);
        this.f3001b.mo1419b();
        m1476r(false);
        C0795b c0795b = this.f2995L;
        if (c0795b.f3190c) {
            c0795b.m1612d(false);
            c0795b.m1612d(false);
            c0795b.f3189b.f3187e.m1607b0(C0802i.f3207c);
            c0795b.f3190c = false;
        }
        c0795b.m1610b();
        if (c0795b.f3191d.f2863b != 0) {
            C0713d.m1401u("Missed recording an endGroup()");
            throw null;
        }
        if (!this.f3007h.f3026i.isEmpty()) {
            C0713d.m1401u("Start/end imbalance");
            throw null;
        }
        m1468j();
        this.f2989F.m1296c();
        this.f3021v = this.f3022w.m1354a() != 0;
    }

    /* JADX INFO: renamed from: w */
    public final void m1481w(boolean z4, C0738o0 c0738o0) {
        this.f3007h.f3026i.add(this.f3008i);
        this.f3008i = c0738o0;
        int i4 = this.f3010k;
        C0685Q c0685q = this.f3012m;
        c0685q.m1355b(i4);
        c0685q.m1355b(this.f3011l);
        c0685q.m1355b(this.f3009j);
        if (z4) {
            this.f3009j = 0;
        }
        this.f3010k = 0;
        this.f3011l = 0;
    }

    /* JADX INFO: renamed from: x */
    public final void m1482x() {
        C0674K0 c0674k0 = new C0674K0();
        if (this.f2985B) {
            c0674k0.m1310c();
        }
        if (this.f3001b.mo1269c()) {
            c0674k0.f2821r = new C2610s();
        }
        this.f2990G = c0674k0;
        C0678M0 c0678m0M1312f = c0674k0.m1312f();
        c0678m0M1312f.m1330e(true);
        this.f2991H = c0678m0M1312f;
    }

    /* JADX INFO: renamed from: y */
    public final C0752v0 m1483y() {
        if (this.f3025z != 0) {
            return null;
        }
        C0742q0 c0742q0 = this.f2987D;
        if (c0742q0.f3026i.isEmpty()) {
            return null;
        }
        ArrayList arrayList = c0742q0.f3026i;
        return (C0752v0) arrayList.get(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: z */
    public final boolean m1484z() {
        if (!m1429A() || this.f3021v) {
            return true;
        }
        C0752v0 c0752v0M1483y = m1483y();
        return (c0752v0M1483y == null || (c0752v0M1483y.f3050a & 4) == 0) ? false : true;
    }
}
