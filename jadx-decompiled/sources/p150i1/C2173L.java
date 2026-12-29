package p150i1;

import java.lang.reflect.InvocationTargetException;
import java.util.List;
import p002A1.C0017c;
import p003A2.C0020c;
import p011C0.C0058e;
import p019D3.AbstractC0388i;
import p023E2.C0417j;
import p029F3.AbstractC0624y;
import p029F3.C0601l0;
import p029F3.C0602m;
import p029F3.C0606o;
import p029F3.C0614s;
import p029F3.InterfaceC0574W;
import p029F3.InterfaceC0600l;
import p029F3.InterfaceC0620v;
import p035H.C0721g;
import p038H3.AbstractC0777j;
import p043I3.InterfaceC0879g;
import p065N3.C1112c;
import p105Y1.C1485d;
import p106Y2.C1496k;
import p152i3.C2239f;
import p152i3.C2242i;
import p152i3.C2243j;
import p152i3.C2246m;
import p156j3.AbstractC2349l;
import p159k1.C2412i;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p179o3.AbstractC2672i;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p216w3.C3293q;
import p216w3.C3295s;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.L */
/* JADX INFO: loaded from: classes.dex */
public final class C2173L implements InterfaceC2201h {

    /* JADX INFO: renamed from: i */
    public final C2177P f7498i;

    /* JADX INFO: renamed from: j */
    public final C1485d f7499j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC0620v f7500k;

    /* JADX INFO: renamed from: n */
    public int f7503n;

    /* JADX INFO: renamed from: o */
    public C0601l0 f7504o;

    /* JADX INFO: renamed from: q */
    public final C0417j f7506q;

    /* JADX INFO: renamed from: r */
    public final C2243j f7507r;

    /* JADX INFO: renamed from: s */
    public final C2243j f7508s;

    /* JADX INFO: renamed from: t */
    public final C0417j f7509t;

    /* JADX INFO: renamed from: l */
    public final C0020c f7501l = new C0020c(new C2215s(this, null));

    /* JADX INFO: renamed from: m */
    public final C1112c f7502m = new C1112c();

    /* JADX INFO: renamed from: p */
    public final C1496k f7505p = new C1496k(23);

    public C2173L(C2177P c2177p, List list, C1485d c1485d, InterfaceC0620v interfaceC0620v) {
        this.f7498i = c2177p;
        this.f7499j = c1485d;
        this.f7500k = interfaceC0620v;
        C0417j c0417j = new C0417j();
        c0417j.f2046l = this;
        c0417j.f2044j = new C1112c();
        c0417j.f2045k = AbstractC0624y.m1198a();
        c0417j.f2043i = AbstractC2349l.m4560f0(list);
        this.f7506q = c0417j;
        this.f7507r = AbstractC2686a.m5179I(new C2209m(this, 1));
        this.f7508s = AbstractC2686a.m5179I(new C2209m(this, 0));
        C0058e c0058e = new C0058e(11, this);
        C2170I c2170i = new C2170I(this, null);
        C0417j c0417j2 = new C0417j();
        c0417j2.f2043i = interfaceC0620v;
        c0417j2.f2044j = c2170i;
        c0417j2.f2045k = AbstractC0777j.m1561a(Integer.MAX_VALUE, 6, null);
        c0417j2.f2046l = new C1496k(21);
        InterfaceC0574W interfaceC0574W = (InterfaceC0574W) interfaceC0620v.mo1127h().mo1163s(C0614s.f2590j);
        if (interfaceC0574W != null) {
            interfaceC0574W.mo1116m(new C0721g(c0058e, 7, c0417j2));
        }
        this.f7509t = c0417j2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m4377a(C2173L c2173l, AbstractC2666c abstractC2666c) {
        C2216t c2216t;
        C1112c c1112c;
        if (abstractC2666c instanceof C2216t) {
            c2216t = (C2216t) abstractC2666c;
            int i4 = c2216t.f7640p;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2216t.f7640p = i4 - Integer.MIN_VALUE;
            } else {
                c2216t = new C2216t(c2173l, abstractC2666c);
            }
        } else {
            c2216t = new C2216t(c2173l, abstractC2666c);
        }
        Object obj = c2216t.f7638n;
        int i5 = c2216t.f7640p;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj);
            c1112c = c2173l.f7502m;
            c2216t.f7636l = c2173l;
            c2216t.f7637m = c1112c;
            c2216t.f7640p = 1;
            Object objM1999c = c1112c.m1999c(c2216t);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM1999c == enumC2577a) {
                return enumC2577a;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C1112c c1112c2 = c2216t.f7637m;
            C2173L c2173l2 = c2216t.f7636l;
            AbstractC3457a.m6026U(obj);
            c1112c = c1112c2;
            c2173l = c2173l2;
        }
        try {
            int i6 = c2173l.f7503n - 1;
            c2173l.f7503n = i6;
            if (i6 == 0) {
                C0601l0 c0601l0 = c2173l.f7504o;
                if (c0601l0 != null) {
                    c0601l0.mo1112a(null);
                }
                c2173l.f7504o = null;
            }
            return C2246m.f7694a;
        } finally {
            c1112c.m2001e(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0076, code lost:
    
        if (r9 == r6) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0079, code lost:
    
        r8 = r11;
        r11 = r9;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ba, code lost:
    
        if (r9 == r6) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [o3.i, v3.e] */
    /* JADX WARN: Type inference failed for: r1v9, types: [o3.i, v3.e] */
    /* JADX WARN: Type inference failed for: r9v0, types: [i1.L] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v9, types: [i1.L] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m4378b(C2173L c2173l, C2184X c2184x, AbstractC2666c abstractC2666c) throws IllegalAccessException, InvocationTargetException {
        C2218v c2218v;
        InterfaceC0600l interfaceC0600l;
        C0602m c0602m;
        ?? r9;
        ?? r4;
        InterfaceC2547h interfaceC2547h;
        Object objM4393b;
        ?? r10;
        if (abstractC2666c instanceof C2218v) {
            c2218v = (C2218v) abstractC2666c;
            int i4 = c2218v.f7648q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2218v.f7648q = i4 - Integer.MIN_VALUE;
            } else {
                c2218v = new C2218v(c2173l, abstractC2666c);
            }
        } else {
            c2218v = new C2218v(c2173l, abstractC2666c);
        }
        Object objM6062s = c2218v.f7646o;
        int i5 = c2218v.f7648q;
        boolean z4 = true;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        try {
            if (i5 != 0) {
                try {
                    if (i5 == 1) {
                        interfaceC0600l = (InterfaceC0600l) c2218v.f7643l;
                    } else if (i5 == 2) {
                        C0602m c0602m2 = c2218v.f7645n;
                        C2173L c2173l2 = c2218v.f7644m;
                        C2184X c2184x2 = (C2184X) c2218v.f7643l;
                        AbstractC3457a.m6026U(objM6062s);
                        c0602m = c0602m2;
                        r9 = c2173l2;
                        c2184x = c2184x2;
                    } else {
                        if (i5 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC0600l = (InterfaceC0600l) c2218v.f7643l;
                    }
                    AbstractC3457a.m6026U(objM6062s);
                    r10 = interfaceC0600l;
                } catch (Throwable th) {
                    th = th;
                    objM6062s = AbstractC3457a.m6062s(th);
                    r10 = c2173l;
                }
                Throwable thM4403a = C2242i.m4403a(objM6062s);
                C0602m c0602m3 = (C0602m) r10;
                if (thM4403a == null) {
                    c0602m3.m1150R(objM6062s);
                } else {
                    c0602m3.getClass();
                    c0602m3.m1150R(new C0606o(thM4403a, false));
                }
                return C2246m.f7694a;
            }
            AbstractC3457a.m6026U(objM6062s);
            c0602m = c2184x.f7547b;
            try {
                AbstractC2198f0 abstractC2198f0M2700t = c2173l.f7505p.m2700t();
                if (abstractC2198f0M2700t instanceof C2191c) {
                    ?? r5 = c2184x.f7546a;
                    InterfaceC2547h interfaceC2547h2 = c2184x.f7549d;
                    c2218v.f7643l = c0602m;
                    c2218v.f7648q = 1;
                    try {
                        objM4393b = c2173l.m4382f().m4393b(new C2166E((C2173L) c2173l, interfaceC2547h2, (InterfaceC3206e) r5, (InterfaceC2542c) null), c2218v);
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        c2173l = c0602m;
                        objM6062s = AbstractC3457a.m6062s(th);
                        r10 = c2173l;
                    }
                } else {
                    if (!(abstractC2198f0M2700t instanceof C2185Y)) {
                        z4 = abstractC2198f0M2700t instanceof C2200g0;
                    }
                    if (!z4) {
                        if (abstractC2198f0M2700t instanceof C2183W) {
                            throw ((C2183W) abstractC2198f0M2700t).f7545b;
                        }
                        throw new C0017c();
                    }
                    if (abstractC2198f0M2700t != c2184x.f7548c) {
                        AbstractC3284h.m5896c(abstractC2198f0M2700t, "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$2>");
                        throw ((C2185Y) abstractC2198f0M2700t).f7550b;
                    }
                    c2218v.f7643l = c2184x;
                    c2218v.f7644m = c2173l;
                    c2218v.f7645n = c0602m;
                    c2218v.f7648q = 2;
                    Object objM4383g = c2173l.m4383g(c2218v);
                    r9 = c2173l;
                    if (objM4383g == enumC2577a) {
                    }
                }
                return enumC2577a;
            } catch (Throwable th3) {
                th = th3;
                c2173l = c0602m;
                objM6062s = AbstractC3457a.m6062s(th);
                r10 = c2173l;
            }
            objM4393b = r9.m4382f().m4393b(new C2166E((C2173L) r9, interfaceC2547h, (InterfaceC3206e) r4, (InterfaceC2542c) null), c2218v);
        } catch (Throwable th4) {
            th = th4;
            th = th;
            c2173l = c0602m;
            objM6062s = AbstractC3457a.m6062s(th);
            r10 = c2173l;
        }
        r4 = c2184x.f7546a;
        interfaceC2547h = c2184x.f7549d;
        c2218v.f7643l = c0602m;
        c2218v.f7644m = null;
        c2218v.f7645n = null;
        c2218v.f7648q = 3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m4379c(C2173L c2173l, AbstractC2666c abstractC2666c) {
        C2219w c2219w;
        C1112c c1112c;
        if (abstractC2666c instanceof C2219w) {
            c2219w = (C2219w) abstractC2666c;
            int i4 = c2219w.f7653p;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2219w.f7653p = i4 - Integer.MIN_VALUE;
            } else {
                c2219w = new C2219w(c2173l, abstractC2666c);
            }
        } else {
            c2219w = new C2219w(c2173l, abstractC2666c);
        }
        Object obj = c2219w.f7651n;
        int i5 = c2219w.f7653p;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj);
            c1112c = c2173l.f7502m;
            c2219w.f7649l = c2173l;
            c2219w.f7650m = c1112c;
            c2219w.f7653p = 1;
            Object objM1999c = c1112c.m1999c(c2219w);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM1999c == enumC2577a) {
                return enumC2577a;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C1112c c1112c2 = c2219w.f7650m;
            C2173L c2173l2 = c2219w.f7649l;
            AbstractC3457a.m6026U(obj);
            c1112c = c1112c2;
            c2173l = c2173l2;
        }
        try {
            int i6 = c2173l.f7503n + 1;
            c2173l.f7503n = i6;
            if (i6 == 1) {
                c2173l.f7504o = AbstractC0624y.m1215r(c2173l.f7500k, null, new C2220x(c2173l, null), 3);
            }
            return C2246m.f7694a;
        } finally {
            c1112c.m2001e(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m4380d(C2173L c2173l, boolean z4, InterfaceC2542c interfaceC2542c) throws Throwable {
        C2222z c2222z;
        C2173L c2173l2;
        AbstractC2198f0 abstractC2198f0;
        C2173L c2173l3;
        C2239f c2239f;
        AbstractC2198f0 abstractC2198f1;
        if (interfaceC2542c instanceof C2222z) {
            c2222z = (C2222z) interfaceC2542c;
            int i4 = c2222z.f7666q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2222z.f7666q = i4 - Integer.MIN_VALUE;
            } else {
                c2222z = new C2222z(c2173l, interfaceC2542c);
            }
        } else {
            c2222z = new C2222z(c2173l, interfaceC2542c);
        }
        Object objM4394c = c2222z.f7664o;
        int i5 = c2222z.f7666q;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i5 == 0) {
            AbstractC3457a.m6026U(objM4394c);
            AbstractC2198f0 abstractC2198f0M2700t = c2173l.f7505p.m2700t();
            if (abstractC2198f0M2700t instanceof C2200g0) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            C2196e0 c2196e0M4382f = c2173l.m4382f();
            c2222z.f7661l = c2173l;
            c2222z.f7662m = abstractC2198f0M2700t;
            c2222z.f7663n = z4;
            c2222z.f7666q = 1;
            Integer numM4392a = c2196e0M4382f.m4392a();
            if (numM4392a != enumC2577a) {
                c2173l2 = c2173l;
                abstractC2198f0 = abstractC2198f0M2700t;
                objM4394c = numM4392a;
            }
            return enumC2577a;
        }
        if (i5 != 1) {
            if (i5 == 2) {
                c2173l3 = c2222z.f7661l;
                AbstractC3457a.m6026U(objM4394c);
                c2239f = (C2239f) objM4394c;
                abstractC2198f1 = (AbstractC2198f0) c2239f.f7683i;
                if (((Boolean) c2239f.f7684j).booleanValue()) {
                    c2173l3.f7505p.m2691E(abstractC2198f1);
                }
                return abstractC2198f1;
            }
            if (i5 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2173l3 = c2222z.f7661l;
            AbstractC3457a.m6026U(objM4394c);
            c2239f = (C2239f) objM4394c;
            abstractC2198f1 = (AbstractC2198f0) c2239f.f7683i;
            if (((Boolean) c2239f.f7684j).booleanValue()) {
                c2173l3.f7505p.m2691E(abstractC2198f1);
            }
            return abstractC2198f1;
        }
        z4 = c2222z.f7663n;
        abstractC2198f0 = c2222z.f7662m;
        c2173l2 = c2222z.f7661l;
        AbstractC3457a.m6026U(objM4394c);
        int iIntValue = ((Number) objM4394c).intValue();
        boolean z5 = abstractC2198f0 instanceof C2191c;
        int i6 = z5 ? abstractC2198f0.f7582a : -1;
        if (z5 && iIntValue == i6) {
            return abstractC2198f0;
        }
        if (z4) {
            C2196e0 c2196e0M4382f2 = c2173l2.m4382f();
            C2162A c2162a = new C2162A(c2173l2, null);
            c2222z.f7661l = c2173l2;
            c2222z.f7662m = null;
            c2222z.f7666q = 2;
            objM4394c = c2196e0M4382f2.m4393b(c2162a, c2222z);
            if (objM4394c != enumC2577a) {
                c2173l3 = c2173l2;
                c2239f = (C2239f) objM4394c;
                abstractC2198f1 = (AbstractC2198f0) c2239f.f7683i;
                if (((Boolean) c2239f.f7684j).booleanValue()) {
                    c2173l3.f7505p.m2691E(abstractC2198f1);
                }
                return abstractC2198f1;
            }
        } else {
            C2196e0 c2196e0M4382f3 = c2173l2.m4382f();
            C2163B c2163b = new C2163B(c2173l2, i6, null);
            c2222z.f7661l = c2173l2;
            c2222z.f7662m = null;
            c2222z.f7666q = 3;
            objM4394c = c2196e0M4382f3.m4394c(c2163b, c2222z);
            if (objM4394c != enumC2577a) {
                c2173l3 = c2173l2;
                c2239f = (C2239f) objM4394c;
                abstractC2198f1 = (AbstractC2198f0) c2239f.f7683i;
                if (((Boolean) c2239f.f7684j).booleanValue()) {
                    c2173l3.f7505p.m2691E(abstractC2198f1);
                }
                return abstractC2198f1;
            }
        }
        return enumC2577a;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008a  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e6 A[Catch: b -> 0x00a7, TryCatch #0 {b -> 0x00a7, blocks: (B:36:0x00a2, B:70:0x0141, B:41:0x00b0, B:67:0x0124, B:49:0x00cd, B:57:0x00e6, B:58:0x00ea, B:53:0x00d6, B:64:0x0112), top: B:74:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0100  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x013e, code lost:
    
        if (r11 == r4) goto L69;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m4381e(C2173L c2173l, boolean z4, AbstractC2666c abstractC2666c) {
        C2164C c2164c;
        int iHashCode;
        Integer numM4392a;
        C2173L c2173l2;
        int i4;
        Object obj;
        C2189b c2189b;
        Object objM4393b;
        C3293q c3293q;
        C3295s c3295s;
        if (abstractC2666c instanceof C2164C) {
            c2164c = (C2164C) abstractC2666c;
            int i5 = c2164c.f7463t;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c2164c.f7463t = i5 - Integer.MIN_VALUE;
            } else {
                c2164c = new C2164C(c2173l, abstractC2666c);
            }
        } else {
            c2164c = new C2164C(c2173l, abstractC2666c);
        }
        Object objM4392a = c2164c.f7461r;
        int i6 = c2164c.f7463t;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        try {
            switch (i6) {
                case 0:
                    AbstractC3457a.m6026U(objM4392a);
                    if (!z4) {
                        C2196e0 c2196e0M4382f = c2173l.m4382f();
                        c2164c.f7455l = c2173l;
                        c2164c.f7459p = z4;
                        c2164c.f7463t = 3;
                        objM4392a = c2196e0M4382f.m4392a();
                        if (objM4392a != enumC2577a) {
                            int iIntValue = ((Number) objM4392a).intValue();
                            C2196e0 c2196e0M4382f2 = c2173l.m4382f();
                            C2165D c2165d = new C2165D(c2173l, iIntValue, null);
                            c2164c.f7455l = c2173l;
                            c2164c.f7459p = z4;
                            c2164c.f7463t = 4;
                            objM4392a = c2196e0M4382f2.m4394c(c2165d, c2164c);
                            break;
                        }
                    } else {
                        c2164c.f7455l = c2173l;
                        c2164c.f7459p = z4;
                        c2164c.f7463t = 1;
                        objM4392a = c2173l.m4384h(c2164c);
                        if (objM4392a != enumC2577a) {
                            iHashCode = objM4392a != null ? objM4392a.hashCode() : 0;
                            C2196e0 c2196e0M4382f3 = c2173l.m4382f();
                            c2164c.f7455l = c2173l;
                            c2164c.f7456m = objM4392a;
                            c2164c.f7459p = z4;
                            c2164c.f7460q = iHashCode;
                            c2164c.f7463t = 2;
                            numM4392a = c2196e0M4382f3.m4392a();
                            if (numM4392a != enumC2577a) {
                                int i7 = iHashCode;
                                c2173l2 = c2173l;
                                i4 = i7;
                                obj = objM4392a;
                                objM4392a = numM4392a;
                                return new C2191c(i4, ((Number) objM4392a).intValue(), obj);
                            }
                        }
                    }
                    return enumC2577a;
                case 1:
                    z4 = c2164c.f7459p;
                    c2173l = (C2173L) c2164c.f7455l;
                    AbstractC3457a.m6026U(objM4392a);
                    if (objM4392a != null) {
                    }
                    C2196e0 c2196e0M4382f4 = c2173l.m4382f();
                    c2164c.f7455l = c2173l;
                    c2164c.f7456m = objM4392a;
                    c2164c.f7459p = z4;
                    c2164c.f7460q = iHashCode;
                    c2164c.f7463t = 2;
                    numM4392a = c2196e0M4382f4.m4392a();
                    if (numM4392a != enumC2577a) {
                        int i8 = iHashCode;
                        c2173l2 = c2173l;
                        i4 = i8;
                        obj = objM4392a;
                        objM4392a = numM4392a;
                        return new C2191c(i4, ((Number) objM4392a).intValue(), obj);
                    }
                    return enumC2577a;
                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    i4 = c2164c.f7460q;
                    z4 = c2164c.f7459p;
                    obj = c2164c.f7456m;
                    c2173l2 = (C2173L) c2164c.f7455l;
                    try {
                        AbstractC3457a.m6026U(objM4392a);
                        return new C2191c(i4, ((Number) objM4392a).intValue(), obj);
                    } catch (C2189b e2) {
                        e = e2;
                        c2173l = c2173l2;
                        C3295s c3295s2 = new C3295s();
                        C1485d c1485d = c2173l.f7499j;
                        c2164c.f7455l = c2173l;
                        c2164c.f7456m = e;
                        c2164c.f7457n = c3295s2;
                        c2164c.f7458o = c3295s2;
                        c2164c.f7459p = z4;
                        c2164c.f7463t = 5;
                        throw e;
                    }
                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    z4 = c2164c.f7459p;
                    c2173l = (C2173L) c2164c.f7455l;
                    AbstractC3457a.m6026U(objM4392a);
                    int iIntValue2 = ((Number) objM4392a).intValue();
                    C2196e0 c2196e0M4382f5 = c2173l.m4382f();
                    C2165D c2165d2 = new C2165D(c2173l, iIntValue2, null);
                    c2164c.f7455l = c2173l;
                    c2164c.f7459p = z4;
                    c2164c.f7463t = 4;
                    objM4392a = c2196e0M4382f5.m4394c(c2165d2, c2164c);
                    break;
                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                    boolean z5 = c2164c.f7459p;
                    AbstractC3457a.m6026U(objM4392a);
                    return (C2191c) objM4392a;
                case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    boolean z6 = c2164c.f7459p;
                    C3295s c3295s3 = c2164c.f7458o;
                    C3295s c3295s4 = (C3295s) c2164c.f7457n;
                    C2189b c2189b2 = (C2189b) c2164c.f7456m;
                    C2173L c2173l3 = (C2173L) c2164c.f7455l;
                    AbstractC3457a.m6026U(objM4392a);
                    c3295s3.f11164i = objM4392a;
                    C3293q c3293q2 = new C3293q();
                    try {
                        C2166E c2166e = new C2166E(c3295s4, c2173l3, c3293q2, (InterfaceC2542c) null);
                        c2164c.f7455l = c2189b2;
                        c2164c.f7456m = c3295s4;
                        c2164c.f7457n = c3293q2;
                        c2164c.f7458o = null;
                        c2164c.f7463t = 6;
                        if (z6) {
                            c2173l3.getClass();
                            objM4393b = c2166e.mo64h(c2164c);
                        } else {
                            objM4393b = c2173l3.m4382f().m4393b(new C2217u(c2166e, null), c2164c);
                        }
                        if (objM4393b != enumC2577a) {
                            c3293q = c3293q2;
                            c3295s = c3295s4;
                            Object obj2 = c3295s.f11164i;
                            return new C2191c(obj2 != null ? obj2.hashCode() : 0, c3293q.f11162i, obj2);
                        }
                        return enumC2577a;
                    } catch (Throwable th) {
                        th = th;
                        c2189b = c2189b2;
                        AbstractC0388i.m942n(c2189b, th);
                        throw c2189b;
                    }
                case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                    c3293q = (C3293q) c2164c.f7457n;
                    c3295s = (C3295s) c2164c.f7456m;
                    c2189b = (C2189b) c2164c.f7455l;
                    try {
                        AbstractC3457a.m6026U(objM4392a);
                        Object obj3 = c3295s.f11164i;
                        return new C2191c(obj3 != null ? obj3.hashCode() : 0, c3293q.f11162i, obj3);
                    } catch (Throwable th2) {
                        th = th2;
                        AbstractC0388i.m942n(c2189b, th);
                        throw c2189b;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (C2189b e4) {
            e = e4;
        }
    }

    /* JADX INFO: renamed from: f */
    public final C2196e0 m4382f() {
        return (C2196e0) this.f7508s.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0063, code lost:
    
        if (r3.m981m(r0) == r4) goto L27;
     */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4383g(AbstractC2666c abstractC2666c) throws Throwable {
        C2221y c2221y;
        C2173L c2173l;
        int iIntValue;
        int i4;
        Throwable th;
        C2173L c2173l2;
        if (abstractC2666c instanceof C2221y) {
            c2221y = (C2221y) abstractC2666c;
            int i5 = c2221y.f7660p;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c2221y.f7660p = i5 - Integer.MIN_VALUE;
            } else {
                c2221y = new C2221y(this, abstractC2666c);
            }
        } else {
            c2221y = new C2221y(this, abstractC2666c);
        }
        Object objM4392a = c2221y.f7658n;
        int i6 = c2221y.f7660p;
        Object obj = EnumC2577a.f8847i;
        try {
            if (i6 == 0) {
                AbstractC3457a.m6026U(objM4392a);
                C2196e0 c2196e0M4382f = m4382f();
                c2221y.f7656l = this;
                c2221y.f7660p = 1;
                objM4392a = c2196e0M4382f.m4392a();
                if (objM4392a != obj) {
                    c2173l = this;
                }
                return obj;
            }
            if (i6 != 1) {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i4 = c2221y.f7657m;
                c2173l2 = c2221y.f7656l;
                try {
                    AbstractC3457a.m6026U(objM4392a);
                    return C2246m.f7694a;
                } catch (Throwable th2) {
                    th = th2;
                    c2173l2.f7505p.m2691E(new C2185Y(th, i4));
                    throw th;
                }
            }
            c2173l = c2221y.f7656l;
            AbstractC3457a.m6026U(objM4392a);
            C0417j c0417j = c2173l.f7506q;
            c2221y.f7656l = c2173l;
            c2221y.f7657m = iIntValue;
            c2221y.f7660p = 2;
        } catch (Throwable th3) {
            C2173L c2173l3 = c2173l;
            i4 = iIntValue;
            th = th3;
            c2173l2 = c2173l3;
            c2173l2.f7505p.m2691E(new C2185Y(th, i4));
            throw th;
        }
        iIntValue = ((Number) objM4392a).intValue();
    }

    /* JADX INFO: renamed from: h */
    public final Object m4384h(AbstractC2666c abstractC2666c) {
        return ((C2180T) this.f7507r.getValue()).m4389a(new C2213q(3, (InterfaceC2542c) null), abstractC2666c);
    }

    @Override // p150i1.InterfaceC2201h
    /* JADX INFO: renamed from: i */
    public final Object mo4385i(InterfaceC3206e interfaceC3206e, AbstractC2672i abstractC2672i) {
        InterfaceC2547h interfaceC2547h = abstractC2672i.f9069j;
        AbstractC3284h.m5895b(interfaceC2547h);
        C2206j0 c2206j0 = (C2206j0) interfaceC2547h.mo1163s(C2204i0.f7595i);
        if (c2206j0 != null) {
            c2206j0.m4395d(this);
        }
        return AbstractC0624y.m1196A(new C2206j0(c2206j0, this), new C2169H(this, interfaceC3206e, null), abstractC2672i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m4386j(Object obj, boolean z4, AbstractC2666c abstractC2666c) throws Throwable {
        C2171J c2171j;
        C3293q c3293q;
        if (abstractC2666c instanceof C2171J) {
            c2171j = (C2171J) abstractC2666c;
            int i4 = c2171j.f7490o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2171j.f7490o = i4 - Integer.MIN_VALUE;
            } else {
                c2171j = new C2171J(this, abstractC2666c);
            }
        } else {
            c2171j = new C2171J(this, abstractC2666c);
        }
        Object obj2 = c2171j.f7488m;
        int i5 = c2171j.f7490o;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj2);
            C3293q c3293q2 = new C3293q();
            C2180T c2180t = (C2180T) this.f7507r.getValue();
            C2172K c2172k = new C2172K(c3293q2, this, obj, z4, null);
            c2171j.f7487l = c3293q2;
            c2171j.f7490o = 1;
            Object objM4390b = c2180t.m4390b(c2172k, c2171j);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM4390b == enumC2577a) {
                return enumC2577a;
            }
            c3293q = c3293q2;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3293q = c2171j.f7487l;
            AbstractC3457a.m6026U(obj2);
        }
        return new Integer(c3293q.f11162i);
    }

    @Override // p150i1.InterfaceC2201h
    /* JADX INFO: renamed from: k */
    public final InterfaceC0879g mo4387k() {
        return this.f7501l;
    }
}
