package p186q0;

import p035H.AbstractC0746s0;
import p035H.C0713d;
import p035H.C0751v;
import p044J.C0902d;
import p045J0.C0907c;
import p071P.C1195e;
import p087T.AbstractC1363k;
import p156j3.AbstractC2350m;
import p177o0.C2643i;
import p191r0.C2974r;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: q0.D */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2739D {

    /* JADX INFO: renamed from: a */
    public static final C0907c f9348a = new C0907c(1.0f, 1.0f);

    /* JADX INFO: renamed from: a */
    public static final long m5277a(float f, boolean z4) {
        return ((z4 ? 1L : 0L) & 4294967295L) | (((long) Float.floatToIntBits(f)) << 32);
    }

    /* JADX INFO: renamed from: b */
    public static final void m5278b(C0902d c0902d, AbstractC1363k abstractC1363k) {
        C0902d c0902dM5261u = m5296t(abstractC1363k).m5261u();
        int i4 = c0902dM5261u.f3519k;
        if (i4 > 0) {
            int i5 = i4 - 1;
            Object[] objArr = c0902dM5261u.f3517i;
            do {
                c0902d.m1675c((AbstractC1363k) ((C2736A) objArr[i5]).f9309C.f3046f);
                i5--;
            } while (i5 >= 0);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final int m5279c(AbstractC2747L abstractC2747L, C2643i c2643i) {
        AbstractC2747L abstractC2747LMo5333e0 = abstractC2747L.mo5333e0();
        if (abstractC2747LMo5333e0 == null) {
            AbstractC2350m.m4566D("Child of " + abstractC2747L + " cannot be null when calculating alignment line");
            throw null;
        }
        if (abstractC2747L.mo5337j0().mo5112b().containsKey(c2643i)) {
            Integer num = (Integer) abstractC2747L.mo5337j0().mo5112b().get(c2643i);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int iM5332c0 = abstractC2747LMo5333e0.m5332c0(c2643i);
            if (iM5332c0 != Integer.MIN_VALUE) {
                abstractC2747LMo5333e0.f9427n = true;
                abstractC2747L.f9428o = true;
                abstractC2747L.mo5340t0();
                abstractC2747LMo5333e0.f9427n = false;
                abstractC2747L.f9428o = false;
                return iM5332c0 + ((int) (c2643i instanceof C2643i ? abstractC2747LMo5333e0.mo5339r0() & 4294967295L : abstractC2747LMo5333e0.mo5339r0() >> 32));
            }
        }
        return Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m5280d(C2763b c2763b) {
        C2788n0 c2788n0 = (C2788n0) m5296t(c2763b).f9309C.f3045e;
        AbstractC3284h.m5896c(c2788n0, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
        return c2788n0.f9551v;
    }

    /* JADX INFO: renamed from: e */
    public static final AbstractC1363k m5281e(InterfaceC2777i interfaceC2777i, int i4) {
        AbstractC1363k abstractC1363k = ((AbstractC1363k) interfaceC2777i).f4902i.f4907n;
        if (abstractC1363k == null || (abstractC1363k.f4905l & i4) == 0) {
            return null;
        }
        while (abstractC1363k != null) {
            int i5 = abstractC1363k.f4904k;
            if ((i5 & 2) != 0) {
                return null;
            }
            if ((i5 & i4) != 0) {
                return abstractC1363k;
            }
            abstractC1363k = abstractC1363k.f4907n;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final AbstractC1363k m5282f(C0902d c0902d) {
        if (c0902d == null || c0902d.m1684l()) {
            return null;
        }
        return (AbstractC1363k) c0902d.m1687o(c0902d.f3519k - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static final InterfaceC2797t m5283g(AbstractC1363k abstractC1363k) {
        if ((abstractC1363k.f4904k & 2) != 0) {
            if (abstractC1363k instanceof InterfaceC2797t) {
                return (InterfaceC2797t) abstractC1363k;
            }
            if (abstractC1363k instanceof AbstractC2779j) {
                AbstractC1363k abstractC1363k2 = ((AbstractC2779j) abstractC1363k).f9542w;
                while (abstractC1363k2 != 0) {
                    if (abstractC1363k2 instanceof InterfaceC2797t) {
                        return (InterfaceC2797t) abstractC1363k2;
                    }
                    abstractC1363k2 = (!(abstractC1363k2 instanceof AbstractC2779j) || (abstractC1363k2.f4904k & 2) == 0) ? abstractC1363k2.f4907n : ((AbstractC2779j) abstractC1363k2).f9542w;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static final int m5284h(long j4, long j5) {
        boolean z4 = ((int) (j4 & 4294967295L)) != 0;
        if (z4 != (((int) (4294967295L & j5)) != 0)) {
            return z4 ? -1 : 1;
        }
        return (int) Math.signum(Float.intBitsToFloat((int) (j4 >> 32)) - Float.intBitsToFloat((int) (j5 >> 32)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public static final Object m5285i(InterfaceC2775h interfaceC2775h, AbstractC0746s0 abstractC0746s0) {
        if (!((AbstractC1363k) interfaceC2775h).f4902i.f4914u) {
            AbstractC2350m.m4566D("Cannot read CompositionLocal because the Modifier node is not currently attached.");
            throw null;
        }
        C1195e c1195e = (C1195e) m5296t(interfaceC2775h).f9307A;
        c1195e.getClass();
        return C0713d.m1370H(c1195e, abstractC0746s0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [T.k] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [T.k] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX INFO: renamed from: j */
    public static final InterfaceC2792p0 m5286j(InterfaceC2777i interfaceC2777i, Object obj) {
        C0751v c0751v;
        AbstractC1363k abstractC1363k = ((AbstractC1363k) interfaceC2777i).f4902i;
        if (!abstractC1363k.f4914u) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC1363k abstractC1363k2 = abstractC1363k.f4906m;
        C2736A c2736aM5296t = m5296t(interfaceC2777i);
        while (c2736aM5296t != null) {
            if ((((AbstractC1363k) c2736aM5296t.f9309C.f3046f).f4905l & 262144) != 0) {
                while (abstractC1363k2 != null) {
                    if ((abstractC1363k2.f4904k & 262144) != 0) {
                        ?? M5282f = abstractC1363k2;
                        ?? c0902d = 0;
                        while (M5282f != 0) {
                            if (M5282f instanceof InterfaceC2792p0) {
                                InterfaceC2792p0 interfaceC2792p0 = (InterfaceC2792p0) M5282f;
                                if (obj.equals(interfaceC2792p0.mo2529l())) {
                                    return interfaceC2792p0;
                                }
                            } else if ((M5282f.f4904k & 262144) != 0 && (M5282f instanceof AbstractC2779j)) {
                                AbstractC1363k abstractC1363k3 = ((AbstractC2779j) M5282f).f9542w;
                                int i4 = 0;
                                M5282f = M5282f;
                                c0902d = c0902d;
                                while (abstractC1363k3 != null) {
                                    if ((abstractC1363k3.f4904k & 262144) != 0) {
                                        i4++;
                                        c0902d = c0902d;
                                        if (i4 == 1) {
                                            M5282f = abstractC1363k3;
                                        } else {
                                            if (c0902d == 0) {
                                                c0902d = new C0902d(new AbstractC1363k[16]);
                                            }
                                            if (M5282f != 0) {
                                                c0902d.m1675c(M5282f);
                                                M5282f = 0;
                                            }
                                            c0902d.m1675c(abstractC1363k3);
                                        }
                                    }
                                    abstractC1363k3 = abstractC1363k3.f4907n;
                                    M5282f = M5282f;
                                    c0902d = c0902d;
                                }
                                if (i4 == 1) {
                                }
                            }
                            M5282f = m5282f(c0902d);
                        }
                    }
                    abstractC1363k2 = abstractC1363k2.f4906m;
                }
            }
            c2736aM5296t = c2736aM5296t.m5257q();
            abstractC1363k2 = (c2736aM5296t == null || (c0751v = c2736aM5296t.f9309C) == null) ? null : (C2788n0) c0751v.f3045e;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, q0.i, q0.p0] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [T.k] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [T.k] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX INFO: renamed from: k */
    public static final InterfaceC2792p0 m5287k(InterfaceC2792p0 interfaceC2792p0) {
        C0751v c0751v;
        AbstractC1363k abstractC1363k = ((AbstractC1363k) interfaceC2792p0).f4902i;
        if (!abstractC1363k.f4914u) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC1363k abstractC1363k2 = abstractC1363k.f4906m;
        C2736A c2736aM5296t = m5296t(interfaceC2792p0);
        while (c2736aM5296t != null) {
            if ((((AbstractC1363k) c2736aM5296t.f9309C.f3046f).f4905l & 262144) != 0) {
                while (abstractC1363k2 != null) {
                    if ((abstractC1363k2.f4904k & 262144) != 0) {
                        ?? M5282f = abstractC1363k2;
                        ?? c0902d = 0;
                        while (M5282f != 0) {
                            if (M5282f instanceof InterfaceC2792p0) {
                                InterfaceC2792p0 interfaceC2792p1 = (InterfaceC2792p0) M5282f;
                                if (AbstractC3284h.m5894a(interfaceC2792p0.mo2529l(), interfaceC2792p1.mo2529l()) && interfaceC2792p0.getClass() == interfaceC2792p1.getClass()) {
                                    return interfaceC2792p1;
                                }
                            } else if ((M5282f.f4904k & 262144) != 0 && (M5282f instanceof AbstractC2779j)) {
                                AbstractC1363k abstractC1363k3 = ((AbstractC2779j) M5282f).f9542w;
                                int i4 = 0;
                                M5282f = M5282f;
                                c0902d = c0902d;
                                while (abstractC1363k3 != null) {
                                    if ((abstractC1363k3.f4904k & 262144) != 0) {
                                        i4++;
                                        c0902d = c0902d;
                                        if (i4 == 1) {
                                            M5282f = abstractC1363k3;
                                        } else {
                                            if (c0902d == 0) {
                                                c0902d = new C0902d(new AbstractC1363k[16]);
                                            }
                                            if (M5282f != 0) {
                                                c0902d.m1675c(M5282f);
                                                M5282f = 0;
                                            }
                                            c0902d.m1675c(abstractC1363k3);
                                        }
                                    }
                                    abstractC1363k3 = abstractC1363k3.f4907n;
                                    M5282f = M5282f;
                                    c0902d = c0902d;
                                }
                                if (i4 == 1) {
                                }
                            }
                            M5282f = m5282f(c0902d);
                        }
                    }
                    abstractC1363k2 = abstractC1363k2.f4906m;
                }
            }
            c2736aM5296t = c2736aM5296t.m5257q();
            abstractC1363k2 = (c2736aM5296t == null || (c0751v = c2736aM5296t.f9309C) == null) ? null : (C2788n0) c0751v.f3045e;
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static final int m5288l(int[] iArr) {
        return Math.min(iArr[2] - iArr[0], iArr[3] - iArr[1]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    public static final void m5289m(InterfaceC2783l interfaceC2783l) {
        if (((AbstractC1363k) interfaceC2783l).f4902i.f4914u) {
            m5294r(interfaceC2783l, 1).m5375M0();
        }
    }

    /* JADX INFO: renamed from: n */
    public static final void m5290n(InterfaceC2797t interfaceC2797t) {
        m5296t(interfaceC2797t).m5266z();
    }

    /* JADX INFO: renamed from: o */
    public static final void m5291o(InterfaceC2786m0 interfaceC2786m0) {
        m5296t(interfaceC2786m0).m5225A();
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m5292p(C2736A c2736a) {
        if (c2736a.f9322k == null) {
            return false;
        }
        C2736A c2736aM5257q = c2736a.m5257q();
        return (c2736aM5257q != null ? c2736aM5257q.f9322k : null) == null || c2736a.f9310D.f9401b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    public static final void m5293q(AbstractC1363k abstractC1363k, InterfaceC3202a interfaceC3202a) {
        C2766c0 c2766c0 = abstractC1363k.f4908o;
        if (c2766c0 == null) {
            c2766c0 = new C2766c0((InterfaceC2764b0) abstractC1363k);
            abstractC1363k.f4908o = c2766c0;
        }
        ((C2974r) m5297u(abstractC1363k)).getSnapshotObserver().m5420a(c2766c0, C2765c.f9507o, interfaceC3202a);
    }

    /* JADX INFO: renamed from: r */
    public static final AbstractC2760Z m5294r(InterfaceC2777i interfaceC2777i, int i4) {
        AbstractC2760Z abstractC2760Z = ((AbstractC1363k) interfaceC2777i).f4902i.f4909p;
        AbstractC3284h.m5895b(abstractC2760Z);
        if (abstractC2760Z.mo5369G0() != interfaceC2777i || !AbstractC2762a0.m5403h(i4)) {
            return abstractC2760Z;
        }
        AbstractC2760Z abstractC2760Z2 = abstractC2760Z.f9492t;
        AbstractC3284h.m5895b(abstractC2760Z2);
        return abstractC2760Z2;
    }

    /* JADX INFO: renamed from: s */
    public static final AbstractC2760Z m5295s(InterfaceC2777i interfaceC2777i) {
        if (!((AbstractC1363k) interfaceC2777i).f4902i.f4914u) {
            AbstractC2350m.m4566D("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
            throw null;
        }
        AbstractC2760Z abstractC2760ZM5294r = m5294r(interfaceC2777i, 2);
        if (abstractC2760ZM5294r.mo5369G0().f4914u) {
            return abstractC2760ZM5294r;
        }
        AbstractC2350m.m4566D("LayoutCoordinates is not attached.");
        throw null;
    }

    /* JADX INFO: renamed from: t */
    public static final C2736A m5296t(InterfaceC2777i interfaceC2777i) {
        AbstractC2760Z abstractC2760Z = ((AbstractC1363k) interfaceC2777i).f4902i.f4909p;
        if (abstractC2760Z != null) {
            return abstractC2760Z.f9491s;
        }
        AbstractC2350m.m4567E("Cannot obtain node coordinator. Is the Modifier.Node attached?");
        throw null;
    }

    /* JADX INFO: renamed from: u */
    public static final InterfaceC2772f0 m5297u(InterfaceC2777i interfaceC2777i) {
        InterfaceC2772f0 interfaceC2772f0 = m5296t(interfaceC2777i).f9328q;
        if (interfaceC2772f0 != null) {
            return interfaceC2772f0;
        }
        AbstractC2350m.m4567E("This node does not have an owner.");
        throw null;
    }

    /* JADX INFO: renamed from: v */
    public static final InterfaceC2772f0 m5298v(C2736A c2736a) {
        InterfaceC2772f0 interfaceC2772f0 = c2736a.f9328q;
        if (interfaceC2772f0 != null) {
            return interfaceC2772f0;
        }
        AbstractC2350m.m4567E("LayoutNode should be attached to an owner");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, q0.p0] */
    /* JADX WARN: Type inference failed for: r13v0, types: [v3.c] */
    /* JADX WARN: Type inference failed for: r7v10, types: [T.k] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [T.k] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX INFO: renamed from: w */
    public static final void m5299w(InterfaceC2792p0 interfaceC2792p0, InterfaceC3204c interfaceC3204c) {
        AbstractC1363k abstractC1363k = ((AbstractC1363k) interfaceC2792p0).f4902i;
        if (!abstractC1363k.f4914u) {
            AbstractC2350m.m4566D("visitSubtreeIf called on an unattached node");
            throw null;
        }
        C0902d c0902d = new C0902d(new AbstractC1363k[16]);
        AbstractC1363k abstractC1363k2 = abstractC1363k.f4907n;
        if (abstractC1363k2 == null) {
            m5278b(c0902d, abstractC1363k);
        } else {
            c0902d.m1675c(abstractC1363k2);
        }
        while (c0902d.m1685m()) {
            AbstractC1363k abstractC1363k3 = (AbstractC1363k) c0902d.m1687o(c0902d.f3519k - 1);
            if ((abstractC1363k3.f4905l & 262144) != 0) {
                AbstractC1363k abstractC1363k4 = abstractC1363k3;
                while (true) {
                    if (abstractC1363k4 != null) {
                        if ((abstractC1363k4.f4904k & 262144) != 0) {
                            ?? c0902d2 = 0;
                            ?? M5282f = abstractC1363k4;
                            while (M5282f != 0) {
                                if (M5282f instanceof InterfaceC2792p0) {
                                    InterfaceC2792p0 interfaceC2792p1 = (InterfaceC2792p0) M5282f;
                                    EnumC2790o0 enumC2790o0 = (AbstractC3284h.m5894a(interfaceC2792p0.mo2529l(), interfaceC2792p1.mo2529l()) && interfaceC2792p0.getClass() == interfaceC2792p1.getClass()) ? (EnumC2790o0) interfaceC3204c.mo64h(interfaceC2792p1) : EnumC2790o0.f9557i;
                                    if (enumC2790o0 != EnumC2790o0.f9559k) {
                                        if (enumC2790o0 == EnumC2790o0.f9558j) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((M5282f.f4904k & 262144) != 0 && (M5282f instanceof AbstractC2779j)) {
                                    AbstractC1363k abstractC1363k5 = ((AbstractC2779j) M5282f).f9542w;
                                    int i4 = 0;
                                    M5282f = M5282f;
                                    c0902d2 = c0902d2;
                                    while (abstractC1363k5 != null) {
                                        if ((abstractC1363k5.f4904k & 262144) != 0) {
                                            i4++;
                                            c0902d2 = c0902d2;
                                            if (i4 == 1) {
                                                M5282f = abstractC1363k5;
                                            } else {
                                                if (c0902d2 == 0) {
                                                    c0902d2 = new C0902d(new AbstractC1363k[16]);
                                                }
                                                if (M5282f != 0) {
                                                    c0902d2.m1675c(M5282f);
                                                    M5282f = 0;
                                                }
                                                c0902d2.m1675c(abstractC1363k5);
                                            }
                                        }
                                        abstractC1363k5 = abstractC1363k5.f4907n;
                                        M5282f = M5282f;
                                        c0902d2 = c0902d2;
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                M5282f = m5282f(c0902d2);
                            }
                        }
                        abstractC1363k4 = abstractC1363k4.f4907n;
                    }
                }
            }
            m5278b(c0902d, abstractC1363k3);
        }
    }
}
