package p035H;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p005B.AbstractC0025a;
import p008B2.C0039g;
import p029F3.AbstractC0624y;
import p029F3.C0576Y;
import p029F3.C0614s;
import p029F3.InterfaceC0574W;
import p039I.C0793E;
import p039I.C0815v;
import p043I3.C0870Q;
import p044J.C0902d;
import p053K3.C0983c;
import p057M.C1046m;
import p068O1.C1125D;
import p071P.C1192b;
import p071P.C1194d;
import p071P.C1195e;
import p156j3.AbstractC2348k;
import p156j3.C2357t;
import p159k1.C2412i;
import p171m3.C2548i;
import p171m3.InterfaceC2547h;
import p176o.AbstractC2589H;
import p176o.C2585D;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3298v;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: H.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0713d {

    /* JADX INFO: renamed from: a */
    public static final C0720f0 f2926a = new C0720f0("provider");

    /* JADX INFO: renamed from: b */
    public static final C0720f0 f2927b = new C0720f0("provider");

    /* JADX INFO: renamed from: c */
    public static final C0720f0 f2928c = new C0720f0("compositionLocalMap");

    /* JADX INFO: renamed from: d */
    public static final C0720f0 f2929d = new C0720f0("providers");

    /* JADX INFO: renamed from: e */
    public static final C0720f0 f2930e = new C0720f0("reference");

    /* JADX INFO: renamed from: f */
    public static final C0743r f2931f = new C0743r(0);

    /* JADX INFO: renamed from: g */
    public static final Object f2932g = new Object();

    /* JADX INFO: renamed from: h */
    public static final C0675L f2933h = new C0675L();

    /* JADX INFO: renamed from: A */
    public static final int m1363A(int i4, List list) {
        int size = list.size() - 1;
        int i5 = 0;
        while (i5 <= size) {
            int i6 = (i5 + size) >>> 1;
            int iM5900g = AbstractC3284h.m5900g(((C0688S) list.get(i6)).f2866b, i4);
            if (iM5900g < 0) {
                i5 = i6 + 1;
            } else {
                if (iM5900g <= 0) {
                    return i6;
                }
                size = i6 - 1;
            }
        }
        return -(i5 + 1);
    }

    /* JADX INFO: renamed from: B */
    public static final InterfaceC0705a0 m1364B(InterfaceC2547h interfaceC2547h) {
        InterfaceC0705a0 interfaceC0705a0 = (InterfaceC0705a0) interfaceC2547h.mo1163s(C0702Z.f2910j);
        if (interfaceC0705a0 != null) {
            return interfaceC0705a0;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }

    /* JADX INFO: renamed from: C */
    public static final void m1365C(C0741q c0741q, InterfaceC3206e interfaceC3206e) {
        AbstractC3284h.m5896c(interfaceC3206e, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>");
        AbstractC3298v.m5910d(2, interfaceC3206e);
        interfaceC3206e.mo63f(c0741q, 1);
    }

    /* JADX INFO: renamed from: D */
    public static List m1366D(C0678M0 c0678m0, int i4, C0678M0 c0678m1, boolean z4, boolean z5, boolean z6) {
        List list;
        boolean z7;
        C0710c c0710cM1322I;
        int iM1341q = c0678m0.m1341q(i4);
        int i5 = i4 + iM1341q;
        int iM1331f = c0678m0.m1331f(c0678m0.f2827b, c0678m0.m1340p(i4));
        int iM1331f2 = c0678m0.m1331f(c0678m0.f2827b, c0678m0.m1340p(i5));
        int i6 = iM1331f2 - iM1331f;
        boolean z8 = i4 >= 0 && (c0678m0.f2827b[(c0678m0.m1340p(i4) * 5) + 1] & 201326592) != 0;
        c0678m1.m1342r(iM1341q);
        c0678m1.m1343s(i6, c0678m1.f2845t);
        if (c0678m0.f2832g < i5) {
            c0678m0.m1345u(i5);
        }
        if (c0678m0.f2836k < iM1331f2) {
            c0678m0.m1346v(iM1331f2, i5);
        }
        int[] iArr = c0678m1.f2827b;
        int i7 = c0678m1.f2845t;
        int i8 = i7 * 5;
        AbstractC2348k.m4532n0(i8, i4 * 5, i5 * 5, c0678m0.f2827b, iArr);
        Object[] objArr = c0678m1.f2828c;
        int i9 = c0678m1.f2834i;
        AbstractC2348k.m4533o0(c0678m0.f2828c, objArr, i9, iM1331f, iM1331f2);
        int i10 = c0678m1.f2847v;
        iArr[i8 + 2] = i10;
        int i11 = i7 - i4;
        int i12 = i7 + iM1341q;
        int iM1331f3 = i9 - c0678m1.m1331f(iArr, i7);
        int i13 = c0678m1.f2838m;
        int i14 = c0678m1.f2837l;
        int length = objArr.length;
        boolean z9 = z8;
        int i15 = i13;
        int i16 = i7;
        while (i16 < i12) {
            if (i16 != i7) {
                int i17 = (i16 * 5) + 2;
                iArr[i17] = iArr[i17] + i11;
            }
            int i18 = i11;
            iArr[(i16 * 5) + 4] = C0678M0.m1313h(c0678m1.m1331f(iArr, i16) + iM1331f3, i15 < i16 ? 0 : c0678m1.f2836k, i14, length);
            if (i16 == i15) {
                i15++;
            }
            i16++;
            i12 = i12;
            i11 = i18;
        }
        int i19 = i11;
        int i20 = i12;
        c0678m1.f2838m = i15;
        int iM1393m = m1393m(c0678m0.f2829d, i4, c0678m0.m1338n());
        int iM1393m2 = m1393m(c0678m0.f2829d, i5, c0678m0.m1338n());
        if (iM1393m < iM1393m2) {
            ArrayList arrayList = c0678m0.f2829d;
            ArrayList arrayList2 = new ArrayList(iM1393m2 - iM1393m);
            for (int i21 = iM1393m; i21 < iM1393m2; i21++) {
                C0710c c0710c = (C0710c) arrayList.get(i21);
                c0710c.f2924a += i19;
                arrayList2.add(c0710c);
            }
            c0678m1.f2829d.addAll(m1393m(c0678m1.f2829d, c0678m1.f2845t, c0678m1.m1338n()), arrayList2);
            arrayList.subList(iM1393m, iM1393m2).clear();
            list = arrayList2;
        } else {
            list = C2357t.f8136i;
        }
        if (!list.isEmpty()) {
            HashMap map = c0678m0.f2830e;
            HashMap map2 = c0678m1.f2830e;
            if (map != null && map2 != null) {
                int size = list.size();
                for (int i22 = 0; i22 < size; i22++) {
                }
            }
        }
        int i23 = c0678m1.f2847v;
        HashMap map3 = c0678m1.f2830e;
        if (map3 != null && (c0710cM1322I = c0678m1.m1322I(i10)) != null) {
        }
        int iM1348x = c0678m0.m1348x(c0678m0.f2827b, i4);
        if (!z6) {
            z7 = false;
        } else if (z4) {
            boolean z10 = iM1348x >= 0;
            if (z10) {
                c0678m0.m1320G();
                c0678m0.m1326a(iM1348x - c0678m0.f2845t);
                c0678m0.m1320G();
            }
            c0678m0.m1326a(i4 - c0678m0.f2845t);
            boolean zM1314A = c0678m0.m1314A();
            if (z10) {
                c0678m0.m1317D();
                c0678m0.m1333i();
                c0678m0.m1317D();
                c0678m0.m1333i();
            }
            z7 = zM1314A;
        } else {
            boolean zM1315B = c0678m0.m1315B(i4, iM1341q);
            c0678m0.m1316C(iM1331f, i6, i4 - 1);
            z7 = zM1315B;
        }
        if (z7) {
            m1401u("Unexpectedly removed anchors");
            throw null;
        }
        c0678m1.f2840o += m1392l(iArr, i7) ? 1 : m1394n(iArr, i7);
        if (z5) {
            c0678m1.f2845t = i20;
            c0678m1.f2834i = i9 + i6;
        }
        if (z9) {
            c0678m1.m1324K(i10);
        }
        return list;
    }

    /* JADX INFO: renamed from: E */
    public static final C0724h0 m1367E(float f) {
        int i4 = AbstractC0707b.f2923b;
        return new C0724h0(f);
    }

    /* JADX INFO: renamed from: F */
    public static final C0726i0 m1368F(int i4) {
        int i5 = AbstractC0707b.f2923b;
        return new C0726i0(i4);
    }

    /* JADX INFO: renamed from: G */
    public static final C0732l0 m1369G(Object obj, InterfaceC0687R0 interfaceC0687R0) {
        int i4 = AbstractC0707b.f2923b;
        return new C0732l0(obj, interfaceC0687R0);
    }

    /* JADX INFO: renamed from: H */
    public static final Object m1370H(InterfaceC0740p0 interfaceC0740p0, AbstractC0746s0 abstractC0746s0) {
        AbstractC3284h.m5896c(abstractC0746s0, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        C1195e c1195e = (C1195e) interfaceC0740p0;
        Object objMo1259b = c1195e.get(abstractC0746s0);
        if (objMo1259b == null) {
            objMo1259b = abstractC0746s0.mo1259b();
        }
        return ((InterfaceC0715d1) objMo1259b).mo1260a(c1195e);
    }

    /* JADX INFO: renamed from: I */
    public static final C0737o m1371I(C0741q c0741q) {
        C0741q c0741q2;
        c0741q.m1444Q(206, f2930e);
        if (c0741q.f2998O) {
            C0678M0 c0678m0 = c0741q.f2991H;
            int i4 = c0678m0.f2847v;
            int iM1340p = c0678m0.m1340p(i4);
            int[] iArr = c0678m0.f2827b;
            int i5 = (iM1340p * 5) + 1;
            int i6 = iArr[i5];
            if ((i6 & 134217728) == 0) {
                iArr[i5] = i6 | 134217728;
                if (!m1387g(iArr, iM1340p)) {
                    c0678m0.m1324K(c0678m0.m1348x(c0678m0.f2827b, i4));
                }
            }
        }
        Object objM1431C = c0741q.m1431C();
        C0735n c0735n = objM1431C instanceof C0735n ? (C0735n) objM1431C : null;
        if (c0735n == null) {
            c0741q2 = c0741q;
            c0735n = new C0735n(new C0737o(c0741q2, c0741q.f2999P, c0741q.f3015p, c0741q.f2985B, c0741q.f3006g.f3072x));
            c0741q2.m1459c0(c0735n);
        } else {
            c0741q2 = c0741q;
        }
        C0737o c0737o = c0735n.f2965i;
        c0737o.f2974f.setValue(c0741q2.m1472n());
        c0741q2.m1476r(false);
        return c0737o;
    }

    /* JADX INFO: renamed from: J */
    public static final InterfaceC0717e0 m1372J(Object obj, C0741q c0741q) {
        Object objM1438J = c0741q.m1438J();
        if (objM1438J == C0733m.f2959a) {
            objM1438J = m1369G(obj, C0702Z.f2914n);
            c0741q.m1457b0(objM1438J);
        }
        InterfaceC0717e0 interfaceC0717e0 = (InterfaceC0717e0) objM1438J;
        interfaceC0717e0.setValue(obj);
        return interfaceC0717e0;
    }

    /* JADX INFO: renamed from: K */
    public static final void m1373K(C0678M0 c0678m0, C0751v c0751v) {
        int iM1339o;
        int[] iArr = c0678m0.f2827b;
        int i4 = c0678m0.f2845t;
        int iM1331f = c0678m0.m1331f(iArr, c0678m0.m1340p(c0678m0.m1341q(i4) + i4));
        for (int iM1331f2 = c0678m0.m1331f(c0678m0.f2827b, c0678m0.m1340p(c0678m0.f2845t)); iM1331f2 < iM1331f; iM1331f2++) {
            Object obj = c0678m0.f2828c[c0678m0.m1332g(iM1331f2)];
            int iM1328c = -1;
            if (obj instanceof InterfaceC0729k) {
                int iM1339o2 = c0678m0.m1339o() - iM1331f2;
                InterfaceC0729k interfaceC0729k = (InterfaceC0729k) obj;
                C2585D c2585d = (C2585D) c0751v.f3047g;
                if (c2585d == null) {
                    int i5 = AbstractC2589H.f8885a;
                    c2585d = new C2585D();
                    c0751v.f3047g = c2585d;
                }
                c2585d.f8878b[c2585d.m4988d(interfaceC0729k)] = interfaceC0729k;
                c0751v.m1496h(interfaceC0729k, iM1339o2, -1, -1);
            }
            if (obj instanceof C0666G0) {
                int iM1339o3 = c0678m0.m1339o() - iM1331f2;
                C0666G0 c0666g0 = (C0666G0) obj;
                C0710c c0710c = c0666g0.f2784b;
                if (c0710c == null || !c0710c.m1362a()) {
                    iM1339o = -1;
                } else {
                    iM1328c = c0678m0.m1328c(c0710c);
                    iM1339o = c0678m0.m1339o() - c0678m0.m1331f(c0678m0.f2827b, c0678m0.m1340p(c0678m0.m1341q(iM1328c) + iM1328c));
                }
                c0751v.m1496h(c0666g0.f2783a, iM1339o3, iM1328c, iM1339o);
            }
            if (obj instanceof C0752v0) {
                ((C0752v0) obj).m1503d();
            }
        }
        c0678m0.m1314A();
    }

    /* JADX INFO: renamed from: L */
    public static final void m1374L(boolean z4) {
        if (z4) {
            return;
        }
        m1401u("Check failed");
        throw null;
    }

    /* JADX INFO: renamed from: M */
    public static final int m1375M(ArrayList arrayList, int i4, int i5) {
        int size = arrayList.size() - 1;
        int i6 = 0;
        while (i6 <= size) {
            int i7 = (i6 + size) >>> 1;
            int i8 = ((C0710c) arrayList.get(i7)).f2924a;
            if (i8 < 0) {
                i8 += i5;
            }
            int iM5900g = AbstractC3284h.m5900g(i8, i4);
            if (iM5900g < 0) {
                i6 = i7 + 1;
            } else {
                if (iM5900g <= 0) {
                    return i7;
                }
                size = i7 - 1;
            }
        }
        return -(i6 + 1);
    }

    /* JADX INFO: renamed from: N */
    public static final void m1376N(C0741q c0741q, Object obj, InterfaceC3206e interfaceC3206e) {
        if (c0741q.f2998O || !AbstractC3284h.m5894a(c0741q.m1438J(), obj)) {
            c0741q.m1457b0(obj);
            c0741q.m1456b(obj, interfaceC3206e);
        }
    }

    /* JADX INFO: renamed from: O */
    public static final void m1377O(String str) {
        throw new IllegalArgumentException(str);
    }

    /* JADX INFO: renamed from: P */
    public static final void m1378P(String str) {
        throw new IllegalStateException(str);
    }

    /* JADX INFO: renamed from: Q */
    public static final int m1379Q(int i4) {
        int i5 = 306783378 & i4;
        int i6 = 613566756 & i4;
        return (i4 & (-920350135)) | (i6 >> 1) | i5 | ((i5 << 1) & i6);
    }

    /* JADX INFO: renamed from: R */
    public static final C1195e m1380R(C0748t0[] c0748t0Arr, InterfaceC0740p0 interfaceC0740p0, InterfaceC0740p0 interfaceC0740p1) {
        C1194d c1194d = new C1194d(C1195e.f4449l);
        for (C0748t0 c0748t0 : c0748t0Arr) {
            AbstractC0746s0 abstractC0746s0 = c0748t0.f3031a;
            if (c0748t0.f3036f || !((C1195e) interfaceC0740p0).containsKey(abstractC0746s0)) {
                c1194d.put(abstractC0746s0, abstractC0746s0.m1487c(c0748t0, (InterfaceC0715d1) ((C1195e) interfaceC0740p1).get(abstractC0746s0)));
            }
        }
        return c1194d.m2135a();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:18:0x005a  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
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
    /* JADX INFO: renamed from: a */
    public static final void m1381a(C0748t0 c0748t0, C1192b c1192b, C0741q c0741q, int i4) {
        InterfaceC0715d1 interfaceC0715d1;
        InterfaceC0740p0 c1195e;
        boolean z4;
        InterfaceC0740p0 interfaceC0740p0;
        C0752v0 c0752v0M1478t;
        InterfaceC0740p0 interfaceC0740p1;
        C1195e c1195e2;
        C1125D c1125dM1927u;
        InterfaceC0740p0 c1195e3;
        c0741q.m1447T(-1350970552);
        C0685Q c0685q = c0741q.f3022w;
        InterfaceC0740p0 interfaceC0740p0M1472n = c0741q.m1472n();
        c0741q.m1444Q(201, f2927b);
        Object objM1438J = c0741q.m1438J();
        if (AbstractC3284h.m5894a(objM1438J, C0733m.f2959a)) {
            interfaceC0715d1 = null;
        } else {
            AbstractC3284h.m5896c(objM1438J, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            interfaceC0715d1 = (InterfaceC0715d1) objM1438J;
        }
        AbstractC0746s0 abstractC0746s0 = c0748t0.f3031a;
        Object objM1487c = abstractC0746s0.m1487c(c0748t0, interfaceC0715d1);
        boolean zEquals = objM1487c.equals(interfaceC0715d1);
        if (!zEquals) {
            c0741q.m1457b0(objM1487c);
        }
        if (!c0741q.f2998O) {
            C0672J0 c0672j0 = c0741q.f2989F;
            Object objM1295b = c0672j0.m1295b(c0672j0.f2799b, c0672j0.f2804g);
            AbstractC3284h.m5896c(objM1295b, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC0740p0 interfaceC0740p2 = (InterfaceC0740p0) objM1295b;
            if (!(c0741q.m1429A() && zEquals) && (c0748t0.f3036f || !((C1195e) interfaceC0740p0M1472n).containsKey(abstractC0746s0))) {
                C1195e c1195e4 = (C1195e) interfaceC0740p0M1472n;
                C1125D c1125dM1927u2 = c1195e4.f3887i.m1927u(abstractC0746s0.hashCode(), 0, abstractC0746s0, objM1487c);
                c1195e = c1195e4;
                if (c1125dM1927u2 != null) {
                    c1195e = new C1195e((C1046m) c1125dM1927u2.f4149b, c1195e4.f3888j + c1125dM1927u2.f4148a);
                }
            } else {
                c1195e = interfaceC0740p2;
            }
            interfaceC0740p1 = c1195e;
            if (c0741q.f3023x || interfaceC0740p2 != c1195e) {
                z4 = true;
                interfaceC0740p0 = c1195e;
            }
            if (z4 && !c0741q.f2998O) {
                c0741q.m1436H(interfaceC0740p0);
            }
            c0685q.m1355b(c0741q.f3021v ? 1 : 0);
            c0741q.f3021v = z4;
            c0741q.f2993J = interfaceC0740p0;
            c0741q.m1443P(202, 0, f2928c, interfaceC0740p0);
            c1192b.mo63f(c0741q, Integer.valueOf((i4 >> 3) & 14));
            c0741q.m1476r(false);
            c0741q.m1476r(false);
            c0741q.f3021v = c0685q.m1354a() != 0;
            c0741q.f2993J = null;
            c0752v0M1478t = c0741q.m1478t();
            if (c0752v0M1478t != null) {
                c0752v0M1478t.f3053d = new C0755x(i4, 1, c0748t0, c1192b);
            }
        }
        if (c0748t0.f3036f) {
            c1195e2 = (C1195e) interfaceC0740p0M1472n;
            c1125dM1927u = c1195e2.f3887i.m1927u(abstractC0746s0.hashCode(), 0, abstractC0746s0, objM1487c);
            c1195e3 = c1195e2;
            if (c1125dM1927u != null) {
                c1195e3 = new C1195e((C1046m) c1125dM1927u.f4149b, c1195e2.f3888j + c1125dM1927u.f4148a);
            }
        } else {
            boolean zContainsKey = ((C1195e) interfaceC0740p0M1472n).containsKey(abstractC0746s0);
            c1195e3 = interfaceC0740p0M1472n;
            if (!zContainsKey) {
                c1195e2 = (C1195e) interfaceC0740p0M1472n;
                c1125dM1927u = c1195e2.f3887i.m1927u(abstractC0746s0.hashCode(), 0, abstractC0746s0, objM1487c);
                c1195e3 = c1195e2;
                if (c1125dM1927u != null) {
                    c1195e3 = new C1195e((C1046m) c1125dM1927u.f4149b, c1195e2.f3888j + c1125dM1927u.f4148a);
                }
            }
        }
        c0741q.f2992I = true;
        interfaceC0740p1 = c1195e3;
        z4 = false;
        interfaceC0740p0 = interfaceC0740p1;
        if (z4) {
            c0741q.m1436H(interfaceC0740p0);
        }
        c0685q.m1355b(c0741q.f3021v ? 1 : 0);
        c0741q.f3021v = z4;
        c0741q.f2993J = interfaceC0740p0;
        c0741q.m1443P(202, 0, f2928c, interfaceC0740p0);
        c1192b.mo63f(c0741q, Integer.valueOf((i4 >> 3) & 14));
        c0741q.m1476r(false);
        c0741q.m1476r(false);
        c0741q.f3021v = c0685q.m1354a() != 0;
        c0741q.f2993J = null;
        c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0755x(i4, 1, c0748t0, c1192b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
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
    /* JADX INFO: renamed from: b */
    public static final void m1382b(C0748t0[] c0748t0Arr, InterfaceC3206e interfaceC3206e, C0741q c0741q, int i4) {
        InterfaceC0740p0 interfaceC0740p0M1455a0;
        boolean z4;
        C0752v0 c0752v0M1478t;
        c0741q.m1447T(-1390796515);
        C0685Q c0685q = c0741q.f3022w;
        InterfaceC0740p0 interfaceC0740p0M1472n = c0741q.m1472n();
        c0741q.m1444Q(201, f2927b);
        if (c0741q.f2998O) {
            interfaceC0740p0M1455a0 = c0741q.m1455a0(interfaceC0740p0M1472n, m1380R(c0748t0Arr, interfaceC0740p0M1472n, C1195e.f4449l));
            c0741q.f2992I = true;
        } else {
            C0672J0 c0672j0 = c0741q.f2989F;
            Object objM1300g = c0672j0.m1300g(c0672j0.f2804g, 0);
            AbstractC3284h.m5896c(objM1300g, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC0740p0 interfaceC0740p0 = (InterfaceC0740p0) objM1300g;
            C0672J0 c0672j1 = c0741q.f2989F;
            Object objM1300g2 = c0672j1.m1300g(c0672j1.f2804g, 1);
            AbstractC3284h.m5896c(objM1300g2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC0740p0 interfaceC0740p1 = (InterfaceC0740p0) objM1300g2;
            C1195e c1195eM1380R = m1380R(c0748t0Arr, interfaceC0740p0M1472n, interfaceC0740p1);
            if (!c0741q.m1429A() || c0741q.f3023x || !interfaceC0740p1.equals(c1195eM1380R)) {
                interfaceC0740p0M1455a0 = c0741q.m1455a0(interfaceC0740p0M1472n, c1195eM1380R);
                if (c0741q.f3023x || !AbstractC3284h.m5894a(interfaceC0740p0M1455a0, interfaceC0740p0)) {
                    z4 = true;
                }
                if (z4 && !c0741q.f2998O) {
                    c0741q.m1436H(interfaceC0740p0M1455a0);
                }
                c0685q.m1355b(c0741q.f3021v ? 1 : 0);
                c0741q.f3021v = z4;
                c0741q.f2993J = interfaceC0740p0M1455a0;
                c0741q.m1443P(202, 0, f2928c, interfaceC0740p0M1455a0);
                interfaceC3206e.mo63f(c0741q, Integer.valueOf((i4 >> 3) & 14));
                c0741q.m1476r(false);
                c0741q.m1476r(false);
                c0741q.f3021v = c0685q.m1354a() != 0;
                c0741q.f2993J = null;
                c0752v0M1478t = c0741q.m1478t();
                if (c0752v0M1478t != null) {
                    c0752v0M1478t.f3053d = new C0755x(i4, 0, c0748t0Arr, interfaceC3206e);
                }
            }
            c0741q.f3010k = c0741q.f2989F.m1305l() + c0741q.f3010k;
            interfaceC0740p0M1455a0 = interfaceC0740p0;
        }
        z4 = false;
        if (z4) {
            c0741q.m1436H(interfaceC0740p0M1455a0);
        }
        c0685q.m1355b(c0741q.f3021v ? 1 : 0);
        c0741q.f3021v = z4;
        c0741q.f2993J = interfaceC0740p0M1455a0;
        c0741q.m1443P(202, 0, f2928c, interfaceC0740p0M1455a0);
        interfaceC3206e.mo63f(c0741q, Integer.valueOf((i4 >> 3) & 14));
        c0741q.m1476r(false);
        c0741q.m1476r(false);
        c0741q.f3021v = c0685q.m1354a() != 0;
        c0741q.f2993J = null;
        c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0755x(i4, 0, c0748t0Arr, interfaceC3206e);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m1383c(Object obj, InterfaceC3204c interfaceC3204c, C0741q c0741q) {
        boolean zM1465g = c0741q.m1465g(obj);
        Object objM1438J = c0741q.m1438J();
        if (zM1465g || objM1438J == C0733m.f2959a) {
            objM1438J = new C0671J(interfaceC3204c);
            c0741q.m1457b0(objM1438J);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m1384d(C0741q c0741q, Object obj, InterfaceC3206e interfaceC3206e) {
        InterfaceC2547h interfaceC2547hMo1273h = c0741q.f3001b.mo1273h();
        boolean zM1465g = c0741q.m1465g(obj);
        Object objM1438J = c0741q.m1438J();
        if (zM1465g || objM1438J == C0733m.f2959a) {
            objM1438J = new C0696W(interfaceC2547hMo1273h, interfaceC3206e);
            c0741q.m1457b0(objM1438J);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m1385e(Object obj, Object obj2, InterfaceC3206e interfaceC3206e, C0741q c0741q) {
        InterfaceC2547h interfaceC2547hMo1273h = c0741q.f3001b.mo1273h();
        boolean zM1465g = c0741q.m1465g(obj) | c0741q.m1465g(obj2);
        Object objM1438J = c0741q.m1438J();
        if (zM1465g || objM1438J == C0733m.f2959a) {
            objM1438J = new C0696W(interfaceC2547hMo1273h, interfaceC3206e);
            c0741q.m1457b0(objM1438J);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m1386f(InterfaceC3202a interfaceC3202a, C0741q c0741q) {
        C0793E c0793e = c0741q.f2995L.f3189b.f3187e;
        C0815v c0815v = C0815v.f3224c;
        int i4 = c0815v.f3174b;
        c0793e.m1608c0(c0815v);
        AbstractC3457a.m6024S(c0793e, 0, interfaceC3202a);
        int i5 = c0793e.f3185k;
        int i6 = c0815v.f3173a;
        if (i5 == C0793E.m1601V(c0793e, i6) && c0793e.f3186l == C0793E.m1601V(c0793e, i4)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            if (((1 << i8) & c0793e.f3185k) != 0) {
                if (i7 > 0) {
                    sb.append(", ");
                }
                sb.append(c0815v.mo1573b(i8));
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
                sbM51m.append(c0815v.mo1574c(i10));
                i9++;
            }
        }
        String string2 = sbM51m.toString();
        AbstractC3284h.m5897d(string2, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder("Error while pushing ");
        sb2.append(c0815v);
        sb2.append(". Not all arguments were provided. Missing ");
        AbstractC0025a.m56r(sb2, i7, " int arguments (", string, ") and ");
        AbstractC0025a.m61w(sb2, i9, " object arguments (", string2, ").");
        throw null;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m1387g(int[] iArr, int i4) {
        return (iArr[(i4 * 5) + 1] & 67108864) != 0;
    }

    /* JADX INFO: renamed from: h */
    public static final int m1388h(int[] iArr, int i4) {
        return iArr[(i4 * 5) + 4];
    }

    /* JADX INFO: renamed from: i */
    public static final int m1389i(int[] iArr, int i4) {
        return iArr[(i4 * 5) + 3];
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m1390j(int[] iArr, int i4) {
        return (iArr[(i4 * 5) + 1] & 268435456) != 0;
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m1391k(int[] iArr, int i4) {
        return (iArr[(i4 * 5) + 1] & 536870912) != 0;
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m1392l(int[] iArr, int i4) {
        return (iArr[(i4 * 5) + 1] & 1073741824) != 0;
    }

    /* JADX INFO: renamed from: m */
    public static final int m1393m(ArrayList arrayList, int i4, int i5) {
        int iM1375M = m1375M(arrayList, i4, i5);
        return iM1375M >= 0 ? iM1375M : -(iM1375M + 1);
    }

    /* JADX INFO: renamed from: n */
    public static final int m1394n(int[] iArr, int i4) {
        return iArr[(i4 * 5) + 1] & 67108863;
    }

    /* JADX INFO: renamed from: o */
    public static final int m1395o(int[] iArr, int i4) {
        return iArr[(i4 * 5) + 2];
    }

    /* JADX INFO: renamed from: p */
    public static final void m1396p(ArrayList arrayList, int i4, int i5) {
        int iM1363A = m1363A(i4, arrayList);
        if (iM1363A < 0) {
            iM1363A = -(iM1363A + 1);
        }
        while (iM1363A < arrayList.size() && ((C0688S) arrayList.get(iM1363A)).f2866b < i5) {
            arrayList.remove(iM1363A);
        }
    }

    /* JADX INFO: renamed from: q */
    public static final int m1397q(int[] iArr, int i4) {
        int i5 = i4 * 5;
        int i6 = iArr[i5 + 4];
        int i7 = 1;
        switch (iArr[i5 + 1] >> 28) {
            case 0:
                i7 = 0;
                break;
            case 1:
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                i7 = 2;
                break;
            default:
                i7 = 3;
                break;
        }
        return i7 + i6;
    }

    /* JADX INFO: renamed from: r */
    public static final void m1398r(int i4, int i5, int[] iArr) {
        m1374L(i5 >= 0);
        iArr[(i4 * 5) + 3] = i5;
    }

    /* JADX INFO: renamed from: s */
    public static final void m1399s(int i4, int i5, int[] iArr) {
        m1374L(i5 >= 0 && i5 < 67108863);
        int i6 = (i4 * 5) + 1;
        iArr[i6] = i5 | (iArr[i6] & (-67108864));
    }

    /* JADX INFO: renamed from: t */
    public static final InterfaceC0717e0 m1400t(C0870Q c0870q, C0741q c0741q) {
        Object value = c0870q.getValue();
        C2548i c2548i = C2548i.f8781i;
        boolean zM1467i = c0741q.m1467i(c2548i) | c0741q.m1467i(c0870q);
        Object objM1438J = c0741q.m1438J();
        Object obj = C0733m.f2959a;
        if (zM1467i || objM1438J == obj) {
            objM1438J = new C0699X0(c2548i, c0870q, null);
            c0741q.m1457b0(objM1438J);
        }
        InterfaceC3206e interfaceC3206e = (InterfaceC3206e) objM1438J;
        Object objM1438J2 = c0741q.m1438J();
        if (objM1438J2 == obj) {
            objM1438J2 = m1369G(value, C0702Z.f2914n);
            c0741q.m1457b0(objM1438J2);
        }
        InterfaceC0717e0 interfaceC0717e0 = (InterfaceC0717e0) objM1438J2;
        boolean zM1467i2 = c0741q.m1467i(interfaceC3206e);
        Object objM1438J3 = c0741q.m1438J();
        if (zM1467i2 || objM1438J3 == obj) {
            objM1438J3 = new C0693U0(interfaceC3206e, interfaceC0717e0, null);
            c0741q.m1457b0(objM1438J3);
        }
        m1385e(c0870q, c2548i, (InterfaceC3206e) objM1438J3, c0741q);
        return interfaceC0717e0;
    }

    /* JADX INFO: renamed from: u */
    public static final void m1401u(String str) {
        throw new C0731l(AbstractC0025a.m48j("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    /* JADX INFO: renamed from: v */
    public static final void m1402v(String str) {
        throw new C0731l(AbstractC0025a.m48j("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    /* JADX INFO: renamed from: w */
    public static final C0983c m1403w(C0741q c0741q) {
        C0614s c0614s = C0614s.f2590j;
        InterfaceC2547h interfaceC2547hMo1273h = c0741q.f3001b.mo1273h();
        return AbstractC0624y.m1199b(interfaceC2547hMo1273h.mo1162o(new C0576Y((InterfaceC0574W) interfaceC2547hMo1273h.mo1163s(c0614s))).mo1162o(C2548i.f8781i));
    }

    /* JADX INFO: renamed from: x */
    public static final long m1404x() {
        return Thread.currentThread().getId();
    }

    /* JADX INFO: renamed from: y */
    public static final void m1405y(C0678M0 c0678m0, C0751v c0751v) {
        int i4;
        int iM1328c;
        int iM1339o;
        int i5 = c0678m0.f2845t;
        int i6 = c0678m0.f2846u;
        while (i5 < i6) {
            Object objM1347w = c0678m0.m1347w(i5);
            if (objM1347w instanceof InterfaceC0729k) {
                c0751v.m1496h((InterfaceC0729k) objM1347w, c0678m0.m1339o() - c0678m0.m1318E(c0678m0.f2827b, c0678m0.m1340p(i5)), -1, -1);
            }
            int iM1318E = c0678m0.m1318E(c0678m0.f2827b, c0678m0.m1340p(i5));
            int i7 = i5 + 1;
            int iM1331f = c0678m0.m1331f(c0678m0.f2827b, c0678m0.m1340p(i7));
            int i8 = iM1318E;
            while (i8 < iM1331f) {
                int i9 = i8 - iM1318E;
                Object obj = c0678m0.f2828c[c0678m0.m1332g(i8)];
                boolean z4 = obj instanceof C0666G0;
                C0702Z c0702z = C0733m.f2959a;
                if (z4) {
                    C0666G0 c0666g0 = (C0666G0) obj;
                    InterfaceC0664F0 interfaceC0664F0 = c0666g0.f2783a;
                    if (interfaceC0664F0 instanceof C0735n) {
                        i4 = i6;
                    } else {
                        int iM1332g = c0678m0.m1332g(c0678m0.m1319F(i5, i9));
                        Object[] objArr = c0678m0.f2828c;
                        i4 = i6;
                        Object obj2 = objArr[iM1332g];
                        objArr[iM1332g] = c0702z;
                        if (obj != obj2) {
                            m1401u("Slot table is out of sync");
                            throw null;
                        }
                        int iM1339o2 = c0678m0.m1339o() - i9;
                        C0710c c0710c = c0666g0.f2784b;
                        if (c0710c == null || !c0710c.m1362a()) {
                            iM1328c = -1;
                            iM1339o = -1;
                        } else {
                            iM1328c = c0678m0.m1328c(c0710c);
                            iM1339o = c0678m0.m1339o() - c0678m0.m1331f(c0678m0.f2827b, c0678m0.m1340p(c0678m0.m1341q(iM1328c) + iM1328c));
                        }
                        c0751v.m1496h(interfaceC0664F0, iM1339o2, iM1328c, iM1339o);
                    }
                } else {
                    i4 = i6;
                    if (obj instanceof C0752v0) {
                        int iM1332g2 = c0678m0.m1332g(c0678m0.m1319F(i5, i9));
                        Object[] objArr2 = c0678m0.f2828c;
                        Object obj3 = objArr2[iM1332g2];
                        objArr2[iM1332g2] = c0702z;
                        if (obj != obj3) {
                            m1401u("Slot table is out of sync");
                            throw null;
                        }
                        ((C0752v0) obj).m1503d();
                    } else {
                        continue;
                    }
                }
                i8++;
                i6 = i4;
            }
            i5 = i7;
        }
    }

    /* JADX INFO: renamed from: z */
    public static final C0902d m1406z() {
        C0039g c0039g = AbstractC0689S0.f2869b;
        C0902d c0902d = (C0902d) c0039g.get();
        if (c0902d != null) {
            return c0902d;
        }
        C0902d c0902d2 = new C0902d(new C0739p[0]);
        c0039g.m96O(c0902d2);
        return c0902d2;
    }
}
