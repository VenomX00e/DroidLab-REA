package p103Y;

import android.view.View;
import androidx.compose.p116ui.focus.C1660a;
import java.util.Arrays;
import p002A1.C0017c;
import p009B3.C0044d;
import p035H.C0667H;
import p035H.C0751v;
import p044J.C0902d;
import p075Q.C1251h;
import p087T.AbstractC1363k;
import p107Z.C1507d;
import p156j3.AbstractC2349l;
import p158k0.C2387f;
import p177o0.AbstractC2639e;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2760Z;
import p186q0.AbstractC2779j;
import p186q0.C2736A;
import p186q0.C2788n0;
import p190r.AbstractC2864i;
import p191r0.C2974r;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.C3295s;
import p217x.C3316i;
import p217x.C3318k;
import p217x.C3319l;
import p222y.C3359d;
import p222y.C3366k;
import p222y.C3368m;

/* JADX INFO: renamed from: Y.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1461c {

    /* JADX INFO: renamed from: a */
    public static final int[] f5113a = new int[2];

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
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [J.d] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [J.d] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX INFO: renamed from: A */
    public static final void m2556A(C1475q c1475q) {
        C0751v c0751v;
        AbstractC1363k abstractC1363k = c1475q.f4902i;
        if (!abstractC1363k.f4914u) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        C2736A c2736aM5296t = AbstractC2739D.m5296t(c1475q);
        AbstractC1363k abstractC1363k2 = abstractC1363k;
        while (c2736aM5296t != null) {
            if ((((AbstractC1363k) c2736aM5296t.f9309C.f3046f).f4905l & 5120) != 0) {
                while (abstractC1363k2 != null) {
                    int i4 = abstractC1363k2.f4904k;
                    if ((i4 & 5120) != 0) {
                        if (abstractC1363k2 != abstractC1363k && (i4 & 1024) != 0) {
                            return;
                        }
                        if ((i4 & 4096) != 0) {
                            ?? M5282f = abstractC1363k2;
                            ?? c0902d = 0;
                            while (M5282f != 0) {
                                if (M5282f instanceof InterfaceC1460b) {
                                    InterfaceC1460b interfaceC1460b = (InterfaceC1460b) M5282f;
                                    interfaceC1460b.mo2555i0(m2580o(interfaceC1460b));
                                } else if ((M5282f.f4904k & 4096) != 0 && (M5282f instanceof AbstractC2779j)) {
                                    AbstractC1363k abstractC1363k3 = ((AbstractC2779j) M5282f).f9542w;
                                    int i5 = 0;
                                    M5282f = M5282f;
                                    c0902d = c0902d;
                                    while (abstractC1363k3 != null) {
                                        if ((abstractC1363k3.f4904k & 4096) != 0) {
                                            i5++;
                                            c0902d = c0902d;
                                            if (i5 == 1) {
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
                                    if (i5 == 1) {
                                    }
                                }
                                M5282f = AbstractC2739D.m5282f(c0902d);
                            }
                        }
                    }
                    abstractC1363k2 = abstractC1363k2.f4906m;
                }
            }
            c2736aM5296t = c2736aM5296t.m5257q();
            abstractC1363k2 = (c2736aM5296t == null || (c0751v = c2736aM5296t.f9309C) == null) ? null : (C2788n0) c0751v.f3045e;
        }
    }

    /* JADX INFO: renamed from: B */
    public static final Boolean m2557B(C1475q c1475q) {
        Boolean boolValueOf;
        C1476r c1476rM2559D = m2559D(c1475q);
        C1477s c1477s = new C1477s(c1475q, 1);
        try {
            if (c1476rM2559D.f5151a) {
                C1476r.m2605a(c1476rM2559D);
            }
            c1476rM2559D.f5151a = true;
            ((C0902d) c1476rM2559D.f5153c).m1675c(c1477s);
            int iM5506d = AbstractC2864i.m5506d(m2588w(c1475q));
            if (iM5506d == 0) {
                boolValueOf = Boolean.valueOf(m2589x(c1475q));
            } else if (iM5506d == 1) {
                boolValueOf = null;
            } else if (iM5506d == 2) {
                boolValueOf = Boolean.TRUE;
            } else {
                if (iM5506d != 3) {
                    throw new C0017c();
                }
                boolValueOf = null;
            }
            C1476r.m2606b(c1476rM2559D);
            return boolValueOf;
        } catch (Throwable th) {
            C1476r.m2606b(c1476rM2559D);
            throw th;
        }
    }

    /* JADX INFO: renamed from: C */
    public static final boolean m2558C(C1475q c1475q, C1475q c1475q2) {
        AbstractC1363k abstractC1363kM5282f;
        AbstractC1363k abstractC1363kM5282f2;
        C0751v c0751v;
        C0751v c0751v2;
        AbstractC1363k abstractC1363k = c1475q2.f4902i;
        if (!abstractC1363k.f4914u) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC1363k abstractC1363k2 = abstractC1363k.f4906m;
        C2736A c2736aM5296t = AbstractC2739D.m5296t(c1475q2);
        loop0: while (true) {
            if (c2736aM5296t == null) {
                abstractC1363kM5282f = null;
                break;
            }
            if ((((AbstractC1363k) c2736aM5296t.f9309C.f3046f).f4905l & 1024) != 0) {
                while (abstractC1363k2 != null) {
                    if ((abstractC1363k2.f4904k & 1024) != 0) {
                        abstractC1363kM5282f = abstractC1363k2;
                        C0902d c0902d = null;
                        while (abstractC1363kM5282f != null) {
                            if (abstractC1363kM5282f instanceof C1475q) {
                                break loop0;
                            }
                            if ((abstractC1363kM5282f.f4904k & 1024) != 0 && (abstractC1363kM5282f instanceof AbstractC2779j)) {
                                int i4 = 0;
                                for (AbstractC1363k abstractC1363k3 = ((AbstractC2779j) abstractC1363kM5282f).f9542w; abstractC1363k3 != null; abstractC1363k3 = abstractC1363k3.f4907n) {
                                    if ((abstractC1363k3.f4904k & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            abstractC1363kM5282f = abstractC1363k3;
                                        } else {
                                            if (c0902d == null) {
                                                c0902d = new C0902d(new AbstractC1363k[16]);
                                            }
                                            if (abstractC1363kM5282f != null) {
                                                c0902d.m1675c(abstractC1363kM5282f);
                                                abstractC1363kM5282f = null;
                                            }
                                            c0902d.m1675c(abstractC1363k3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d);
                        }
                    }
                    abstractC1363k2 = abstractC1363k2.f4906m;
                }
            }
            c2736aM5296t = c2736aM5296t.m5257q();
            abstractC1363k2 = (c2736aM5296t == null || (c0751v2 = c2736aM5296t.f9309C) == null) ? null : (C2788n0) c0751v2.f3045e;
        }
        if (!AbstractC3284h.m5894a(abstractC1363kM5282f, c1475q)) {
            throw new IllegalStateException("Non child node cannot request focus.");
        }
        int iOrdinal = c1475q.m2602E0().ordinal();
        EnumC1474p enumC1474p = EnumC1474p.f5145j;
        if (iOrdinal == 0) {
            m2581p(c1475q2);
            c1475q.m2604I0(enumC1474p);
            return true;
        }
        if (iOrdinal == 1) {
            if (m2579n(c1475q) == null) {
                throw new IllegalArgumentException("ActiveParent with no focused child");
            }
            C1475q c1475qM2579n = m2579n(c1475q);
            if (c1475qM2579n != null ? m2570e(c1475qM2579n, false) : true) {
                m2581p(c1475q2);
                return true;
            }
        } else if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                throw new C0017c();
            }
            AbstractC1363k abstractC1363k4 = c1475q.f4902i;
            if (!abstractC1363k4.f4914u) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            AbstractC1363k abstractC1363k5 = abstractC1363k4.f4906m;
            C2736A c2736aM5296t2 = AbstractC2739D.m5296t(c1475q);
            loop4: while (true) {
                if (c2736aM5296t2 == null) {
                    abstractC1363kM5282f2 = null;
                    break;
                }
                if ((((AbstractC1363k) c2736aM5296t2.f9309C.f3046f).f4905l & 1024) != 0) {
                    while (abstractC1363k5 != null) {
                        if ((abstractC1363k5.f4904k & 1024) != 0) {
                            abstractC1363kM5282f2 = abstractC1363k5;
                            C0902d c0902d2 = null;
                            while (abstractC1363kM5282f2 != null) {
                                if (abstractC1363kM5282f2 instanceof C1475q) {
                                    break loop4;
                                }
                                if ((abstractC1363kM5282f2.f4904k & 1024) != 0 && (abstractC1363kM5282f2 instanceof AbstractC2779j)) {
                                    int i5 = 0;
                                    for (AbstractC1363k abstractC1363k6 = ((AbstractC2779j) abstractC1363kM5282f2).f9542w; abstractC1363k6 != null; abstractC1363k6 = abstractC1363k6.f4907n) {
                                        if ((abstractC1363k6.f4904k & 1024) != 0) {
                                            i5++;
                                            if (i5 == 1) {
                                                abstractC1363kM5282f2 = abstractC1363k6;
                                            } else {
                                                if (c0902d2 == null) {
                                                    c0902d2 = new C0902d(new AbstractC1363k[16]);
                                                }
                                                if (abstractC1363kM5282f2 != null) {
                                                    c0902d2.m1675c(abstractC1363kM5282f2);
                                                    abstractC1363kM5282f2 = null;
                                                }
                                                c0902d2.m1675c(abstractC1363k6);
                                            }
                                        }
                                    }
                                    if (i5 == 1) {
                                    }
                                }
                                abstractC1363kM5282f2 = AbstractC2739D.m5282f(c0902d2);
                            }
                        }
                        abstractC1363k5 = abstractC1363k5.f4906m;
                    }
                }
                c2736aM5296t2 = c2736aM5296t2.m5257q();
                abstractC1363k5 = (c2736aM5296t2 == null || (c0751v = c2736aM5296t2.f9309C) == null) ? null : (C2788n0) c0751v.f3045e;
            }
            C1475q c1475q3 = (C1475q) abstractC1363kM5282f2;
            if (c1475q3 == null && ((Boolean) ((C1660a) ((C2974r) AbstractC2739D.m5297u(c1475q)).getFocusOwner()).f5812a.mo63f(null, null)).booleanValue()) {
                m2581p(c1475q2);
                c1475q.m2604I0(enumC1474p);
                return true;
            }
            if (c1475q3 != null && m2558C(c1475q3, c1475q)) {
                boolean zM2558C = m2558C(c1475q, c1475q2);
                if (c1475q.m2602E0() != enumC1474p) {
                    throw new IllegalStateException("Deactivated node is focused");
                }
                if (zM2558C) {
                    m2556A(c1475q3);
                }
                return zM2558C;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: D */
    public static final C1476r m2559D(C1475q c1475q) {
        return ((C1660a) ((C2974r) AbstractC2739D.m5297u(c1475q)).getFocusOwner()).f5817f;
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object, java.util.Collection] */
    /* JADX INFO: renamed from: E */
    public static final Object m2560E(C1475q c1475q, int i4, InterfaceC3204c interfaceC3204c) {
        Object objMo64h;
        AbstractC1363k abstractC1363kM5282f;
        C3319l c3319lM2601D0;
        C0751v c0751v;
        AbstractC1363k abstractC1363k = c1475q.f4902i;
        if (!abstractC1363k.f4914u) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC1363k abstractC1363k2 = abstractC1363k.f4906m;
        C2736A c2736aM5296t = AbstractC2739D.m5296t(c1475q);
        loop0: while (true) {
            objMo64h = null;
            if (c2736aM5296t == null) {
                abstractC1363kM5282f = null;
                break;
            }
            if ((((AbstractC1363k) c2736aM5296t.f9309C.f3046f).f4905l & 1024) != 0) {
                while (abstractC1363k2 != null) {
                    if ((abstractC1363k2.f4904k & 1024) != 0) {
                        abstractC1363kM5282f = abstractC1363k2;
                        C0902d c0902d = null;
                        while (abstractC1363kM5282f != null) {
                            if (abstractC1363kM5282f instanceof C1475q) {
                                break loop0;
                            }
                            if ((abstractC1363kM5282f.f4904k & 1024) != 0 && (abstractC1363kM5282f instanceof AbstractC2779j)) {
                                int i5 = 0;
                                for (AbstractC1363k abstractC1363k3 = ((AbstractC2779j) abstractC1363kM5282f).f9542w; abstractC1363k3 != null; abstractC1363k3 = abstractC1363k3.f4907n) {
                                    if ((abstractC1363k3.f4904k & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            abstractC1363kM5282f = abstractC1363k3;
                                        } else {
                                            if (c0902d == null) {
                                                c0902d = new C0902d(new AbstractC1363k[16]);
                                            }
                                            if (abstractC1363kM5282f != null) {
                                                c0902d.m1675c(abstractC1363kM5282f);
                                                abstractC1363kM5282f = null;
                                            }
                                            c0902d.m1675c(abstractC1363k3);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d);
                        }
                    }
                    abstractC1363k2 = abstractC1363k2.f4906m;
                }
            }
            c2736aM5296t = c2736aM5296t.m5257q();
            abstractC1363k2 = (c2736aM5296t == null || (c0751v = c2736aM5296t.f9309C) == null) ? null : (C2788n0) c0751v.f3045e;
        }
        C1475q c1475q2 = (C1475q) abstractC1363kM5282f;
        if ((c1475q2 != null && AbstractC3284h.m5894a(c1475q2.m2601D0(), c1475q.m2601D0())) || (c3319lM2601D0 = c1475q.m2601D0()) == null) {
            return null;
        }
        int i6 = 5;
        if (i4 != 5) {
            i6 = 6;
            if (i4 != 6) {
                i6 = 3;
                if (i4 != 3) {
                    i6 = 4;
                    if (i4 != 4) {
                        i6 = 2;
                        if (i4 != 1) {
                            if (i4 != 2) {
                                throw new IllegalStateException("Unsupported direction for beyond bounds layout");
                            }
                            i6 = 1;
                        }
                    }
                }
            }
        }
        C2387f c2387f = c3319lM2601D0.f11219b;
        C3368m c3368m = c3319lM2601D0.f11218a;
        C3359d c3359d = c3368m.f11381a;
        C3359d c3359d2 = c3368m.f11381a;
        if (c3359d.mo5940i() <= 0 || c3359d2.m5939h().f11418a.isEmpty()) {
            return interfaceC3204c.mo64h(C3319l.f11217d);
        }
        int iMin = c3319lM2601D0.m5923f(i6) ? Math.min(c3359d2.mo5940i() - 1, ((C3366k) AbstractC2349l.m4552X(c3359d2.m5939h().f11418a)).f11367a) : Math.max(0, c3359d2.f11291d);
        C3295s c3295s = new C3295s();
        c2387f.getClass();
        C0902d c0902d2 = c2387f.f8297a;
        C3316i c3316i = new C3316i(iMin, iMin);
        c0902d2.m1675c(c3316i);
        c3295s.f11164i = c3316i;
        while (objMo64h == null && c3319lM2601D0.m5922e((C3316i) c3295s.f11164i, i6)) {
            C3316i c3316i2 = (C3316i) c3295s.f11164i;
            int i7 = c3316i2.f11212a;
            int i8 = c3316i2.f11213b;
            if (c3319lM2601D0.m5923f(i6)) {
                i8++;
            } else {
                i7--;
            }
            C3316i c3316i3 = new C3316i(i7, i8);
            c0902d2.m1675c(c3316i3);
            c0902d2.m1686n((C3316i) c3295s.f11164i);
            c3295s.f11164i = c3316i3;
            C2736A c2736a = (C2736A) c3359d2.f11310w.getValue();
            if (c2736a != null) {
                c2736a.m5251k();
            }
            objMo64h = interfaceC3204c.mo64h(new C3318k(c3319lM2601D0, c3295s, i6));
        }
        c0902d2.m1686n((C3316i) c3295s.f11164i);
        C2736A c2736a2 = (C2736A) c3359d2.f11310w.getValue();
        if (c2736a2 != null) {
            c2736a2.m5251k();
        }
        return objMo64h;
    }

    /* JADX INFO: renamed from: F */
    public static final boolean m2561F(int i4, C1251h c1251h, C1475q c1475q, C1507d c1507d) {
        C1475q c1475qM2573h;
        C0902d c0902d = new C0902d(new C1475q[16]);
        AbstractC1363k abstractC1363k = c1475q.f4902i;
        if (!abstractC1363k.f4914u) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        C0902d c0902d2 = new C0902d(new AbstractC1363k[16]);
        AbstractC1363k abstractC1363k2 = abstractC1363k.f4907n;
        if (abstractC1363k2 == null) {
            AbstractC2739D.m5278b(c0902d2, abstractC1363k);
        } else {
            c0902d2.m1675c(abstractC1363k2);
        }
        while (c0902d2.m1685m()) {
            AbstractC1363k abstractC1363kM5282f = (AbstractC1363k) c0902d2.m1687o(c0902d2.f3519k - 1);
            if ((abstractC1363kM5282f.f4905l & 1024) == 0) {
                AbstractC2739D.m5278b(c0902d2, abstractC1363kM5282f);
            } else {
                while (abstractC1363kM5282f != null) {
                    if ((abstractC1363kM5282f.f4904k & 1024) != 0) {
                        C0902d c0902d3 = null;
                        while (abstractC1363kM5282f != null) {
                            if (abstractC1363kM5282f instanceof C1475q) {
                                C1475q c1475q2 = (C1475q) abstractC1363kM5282f;
                                if (c1475q2.f4914u) {
                                    c0902d.m1675c(c1475q2);
                                }
                            } else if ((abstractC1363kM5282f.f4904k & 1024) != 0 && (abstractC1363kM5282f instanceof AbstractC2779j)) {
                                int i5 = 0;
                                for (AbstractC1363k abstractC1363k3 = ((AbstractC2779j) abstractC1363kM5282f).f9542w; abstractC1363k3 != null; abstractC1363k3 = abstractC1363k3.f4907n) {
                                    if ((abstractC1363k3.f4904k & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            abstractC1363kM5282f = abstractC1363k3;
                                        } else {
                                            if (c0902d3 == null) {
                                                c0902d3 = new C0902d(new AbstractC1363k[16]);
                                            }
                                            if (abstractC1363kM5282f != null) {
                                                c0902d3.m1675c(abstractC1363kM5282f);
                                                abstractC1363kM5282f = null;
                                            }
                                            c0902d3.m1675c(abstractC1363k3);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d3);
                        }
                        break;
                    }
                    abstractC1363kM5282f = abstractC1363kM5282f.f4907n;
                }
            }
        }
        while (c0902d.m1685m() && (c1475qM2573h = m2573h(c0902d, c1507d, i4)) != null) {
            if (c1475qM2573h.m2600C0().f5129a) {
                return ((Boolean) c1251h.mo64h(c1475qM2573h)).booleanValue();
            }
            if (m2577l(i4, c1251h, c1475qM2573h, c1507d)) {
                return true;
            }
            c0902d.m1686n(c1475qM2573h);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:160:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x018b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x012a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0132  */
    /* JADX WARN: Code duplicated, block: B:89:0x013e A[ADDED_TO_REGION, LOOP:6: B:89:0x013e->B:117:0x018b, LOOP_START, PHI: r1
      0x013e: PHI (r1v15 T.k) = (r1v9 T.k), (r1v16 T.k) binds: [B:88:0x013c, B:117:0x018b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:90:0x0140  */
    /* JADX WARN: Code duplicated, block: B:92:0x0146  */
    /* JADX WARN: Code duplicated, block: B:94:0x014a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0150  */
    /* JADX INFO: renamed from: G */
    public static final boolean m2562G(C1475q c1475q, C1475q c1475q2, int i4, C1251h c1251h) {
        AbstractC1363k abstractC1363k;
        AbstractC1363k abstractC1363k2;
        C2736A c2736aM5296t;
        AbstractC1363k abstractC1363k3;
        C0751v c0751v;
        AbstractC1363k abstractC1363kM5282f;
        C0902d c0902d;
        if (c1475q.m2602E0() != EnumC1474p.f5145j) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.");
        }
        Object[] objArrCopyOf = new C1475q[16];
        AbstractC1363k abstractC1363k4 = c1475q.f4902i;
        if (!abstractC1363k4.f4914u) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        C0902d c0902d2 = new C0902d(new AbstractC1363k[16]);
        AbstractC1363k abstractC1363k5 = abstractC1363k4.f4907n;
        if (abstractC1363k5 == null) {
            AbstractC2739D.m5278b(c0902d2, abstractC1363k4);
        } else {
            c0902d2.m1675c(abstractC1363k5);
        }
        int i5 = 0;
        while (c0902d2.m1685m()) {
            AbstractC1363k abstractC1363kM5282f2 = (AbstractC1363k) c0902d2.m1687o(c0902d2.f3519k - 1);
            if ((abstractC1363kM5282f2.f4905l & 1024) == 0) {
                AbstractC2739D.m5278b(c0902d2, abstractC1363kM5282f2);
            } else {
                while (abstractC1363kM5282f2 != null) {
                    if ((abstractC1363kM5282f2.f4904k & 1024) != 0) {
                        C0902d c0902d3 = null;
                        while (abstractC1363kM5282f2 != null) {
                            if (abstractC1363kM5282f2 instanceof C1475q) {
                                C1475q c1475q3 = (C1475q) abstractC1363kM5282f2;
                                int i6 = i5 + 1;
                                if (objArrCopyOf.length < i6) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i6, objArrCopyOf.length * 2));
                                    AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
                                }
                                objArrCopyOf[i5] = c1475q3;
                                i5 = i6;
                            } else if ((abstractC1363kM5282f2.f4904k & 1024) != 0 && (abstractC1363kM5282f2 instanceof AbstractC2779j)) {
                                int i7 = 0;
                                for (AbstractC1363k abstractC1363k6 = ((AbstractC2779j) abstractC1363kM5282f2).f9542w; abstractC1363k6 != null; abstractC1363k6 = abstractC1363k6.f4907n) {
                                    if ((abstractC1363k6.f4904k & 1024) != 0) {
                                        i7++;
                                        if (i7 == 1) {
                                            abstractC1363kM5282f2 = abstractC1363k6;
                                        } else {
                                            if (c0902d3 == null) {
                                                c0902d3 = new C0902d(new AbstractC1363k[16]);
                                            }
                                            if (abstractC1363kM5282f2 != null) {
                                                c0902d3.m1675c(abstractC1363kM5282f2);
                                                abstractC1363kM5282f2 = null;
                                            }
                                            c0902d3.m1675c(abstractC1363k6);
                                        }
                                    }
                                }
                                if (i7 == 1) {
                                }
                            }
                            abstractC1363kM5282f2 = AbstractC2739D.m5282f(c0902d3);
                        }
                        break;
                    }
                    abstractC1363kM5282f2 = abstractC1363kM5282f2.f4907n;
                }
            }
        }
        AbstractC3284h.m5898e(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i5, C1478t.f5156a);
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("This function should only be used for 1-D focus search");
            }
            int i8 = new C0044d(0, i5 - 1, 1).f108j;
            if (i8 >= 0) {
                boolean z4 = false;
                while (true) {
                    if (z4) {
                        C1475q c1475q4 = (C1475q) objArrCopyOf[i8];
                        if (m2585t(c1475q4) && m2566a(c1475q4, c1251h)) {
                            return true;
                        }
                    }
                    if (AbstractC3284h.m5894a(objArrCopyOf[i8], c1475q2)) {
                        z4 = true;
                    }
                    if (i8 == 0) {
                        break;
                    }
                    i8--;
                }
            }
            if (i4 != 1) {
                abstractC1363k = c1475q.f4902i;
                if (abstractC1363k.f4914u) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                abstractC1363k2 = abstractC1363k.f4906m;
                c2736aM5296t = AbstractC2739D.m5296t(c1475q);
                while (c2736aM5296t != null) {
                    if ((((AbstractC1363k) c2736aM5296t.f9309C.f3046f).f4905l & 1024) != 0) {
                        while (abstractC1363k2 != null) {
                            if ((abstractC1363k2.f4904k & 1024) != 0) {
                                abstractC1363kM5282f = abstractC1363k2;
                                c0902d = null;
                                while (abstractC1363kM5282f != null) {
                                    if (abstractC1363kM5282f instanceof C1475q) {
                                        abstractC1363k3 = abstractC1363kM5282f;
                                        if (abstractC1363k3 != null) {
                                            return ((Boolean) c1251h.mo64h(c1475q)).booleanValue();
                                        }
                                    } else {
                                        if ((abstractC1363kM5282f.f4904k & 1024) == 0) {
                                        }
                                        abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d);
                                    }
                                }
                            }
                            abstractC1363k2 = abstractC1363k2.f4906m;
                        }
                    }
                    c2736aM5296t = c2736aM5296t.m5257q();
                    if (c2736aM5296t != null) {
                    }
                }
                abstractC1363k3 = null;
                if (abstractC1363k3 != null) {
                    return ((Boolean) c1251h.mo64h(c1475q)).booleanValue();
                }
            }
            return false;
        }
        int i9 = new C0044d(0, i5 - 1, 1).f108j;
        if (i9 >= 0) {
            boolean z5 = false;
            int i10 = 0;
            while (true) {
                if (z5) {
                    C1475q c1475q5 = (C1475q) objArrCopyOf[i10];
                    if (m2585t(c1475q5) && m2576k(c1475q5, c1251h)) {
                        return true;
                    }
                }
                if (AbstractC3284h.m5894a(objArrCopyOf[i10], c1475q2)) {
                    z5 = true;
                }
                if (i10 == i9) {
                    break;
                }
                i10++;
            }
        }
        if (i4 != 1 && c1475q.m2600C0().f5129a) {
            abstractC1363k = c1475q.f4902i;
            if (abstractC1363k.f4914u) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            abstractC1363k2 = abstractC1363k.f4906m;
            c2736aM5296t = AbstractC2739D.m5296t(c1475q);
            while (c2736aM5296t != null) {
                if ((((AbstractC1363k) c2736aM5296t.f9309C.f3046f).f4905l & 1024) != 0) {
                    while (abstractC1363k2 != null) {
                        if ((abstractC1363k2.f4904k & 1024) != 0) {
                            abstractC1363kM5282f = abstractC1363k2;
                            c0902d = null;
                            while (abstractC1363kM5282f != null) {
                                if (abstractC1363kM5282f instanceof C1475q) {
                                    abstractC1363k3 = abstractC1363kM5282f;
                                    if (abstractC1363k3 != null) {
                                        return ((Boolean) c1251h.mo64h(c1475q)).booleanValue();
                                    }
                                } else {
                                    if ((abstractC1363kM5282f.f4904k & 1024) == 0 && (abstractC1363kM5282f instanceof AbstractC2779j)) {
                                        int i11 = 0;
                                        for (AbstractC1363k abstractC1363k7 = ((AbstractC2779j) abstractC1363kM5282f).f9542w; abstractC1363k7 != null; abstractC1363k7 = abstractC1363k7.f4907n) {
                                            if ((abstractC1363k7.f4904k & 1024) != 0) {
                                                i11++;
                                                if (i11 == 1) {
                                                    abstractC1363kM5282f = abstractC1363k7;
                                                } else {
                                                    if (c0902d == null) {
                                                        c0902d = new C0902d(new AbstractC1363k[16]);
                                                    }
                                                    if (abstractC1363kM5282f != null) {
                                                        c0902d.m1675c(abstractC1363kM5282f);
                                                        abstractC1363kM5282f = null;
                                                    }
                                                    c0902d.m1675c(abstractC1363k7);
                                                }
                                            }
                                        }
                                        if (i11 == 1) {
                                        }
                                    }
                                    abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d);
                                }
                            }
                        }
                        abstractC1363k2 = abstractC1363k2.f4906m;
                    }
                }
                c2736aM5296t = c2736aM5296t.m5257q();
                abstractC1363k2 = (c2736aM5296t != null || (c0751v = c2736aM5296t.f9309C) == null) ? null : (C2788n0) c0751v.f3045e;
            }
            abstractC1363k3 = null;
            if (abstractC1363k3 != null) {
                return ((Boolean) c1251h.mo64h(c1475q)).booleanValue();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: H */
    public static final Integer m2563H(int i4) {
        if (i4 == 5) {
            return 33;
        }
        if (i4 == 6) {
            return 130;
        }
        if (i4 == 3) {
            return 17;
        }
        if (i4 == 4) {
            return 66;
        }
        if (i4 == 1) {
            return 2;
        }
        return i4 == 2 ? 1 : null;
    }

    /* JADX INFO: renamed from: I */
    public static final C1459a m2564I(int i4) {
        if (i4 == 1) {
            return new C1459a(2);
        }
        if (i4 == 2) {
            return new C1459a(1);
        }
        if (i4 == 17) {
            return new C1459a(3);
        }
        if (i4 == 33) {
            return new C1459a(5);
        }
        if (i4 == 66) {
            return new C1459a(4);
        }
        if (i4 != 130) {
            return null;
        }
        return new C1459a(6);
    }

    /* JADX INFO: renamed from: J */
    public static final Boolean m2565J(int i4, C1251h c1251h, C1475q c1475q, C1507d c1507d) {
        int iOrdinal = c1475q.m2602E0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                C1475q c1475qM2579n = m2579n(c1475q);
                if (c1475qM2579n == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild");
                }
                int iOrdinal2 = c1475qM2579n.m2602E0().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        Boolean boolM2565J = m2565J(i4, c1251h, c1475qM2579n, c1507d);
                        if (!AbstractC3284h.m5894a(boolM2565J, Boolean.FALSE)) {
                            return boolM2565J;
                        }
                        if (c1507d == null) {
                            if (c1475qM2579n.m2602E0() != EnumC1474p.f5145j) {
                                throw new IllegalStateException("Searching for active node in inactive hierarchy");
                            }
                            C1475q c1475qM2572g = m2572g(c1475qM2579n);
                            if (c1475qM2572g == null) {
                                throw new IllegalStateException("ActiveParent must have a focusedChild");
                            }
                            c1507d = m2575j(c1475qM2572g);
                        }
                        return Boolean.valueOf(m2577l(i4, c1251h, c1475q, c1507d));
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            throw new C0017c();
                        }
                        throw new IllegalStateException("ActiveParent must have a focusedChild");
                    }
                }
                if (c1507d == null) {
                    c1507d = m2575j(c1475qM2579n);
                }
                return Boolean.valueOf(m2577l(i4, c1251h, c1475q, c1507d));
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new C0017c();
                }
                if (c1475q.m2600C0().f5129a) {
                    return (Boolean) c1251h.mo64h(c1475q);
                }
                return c1507d == null ? Boolean.valueOf(m2574i(c1475q, i4, c1251h)) : Boolean.valueOf(m2561F(i4, c1251h, c1475q, c1507d));
            }
        }
        return Boolean.valueOf(m2574i(c1475q, i4, c1251h));
    }

    /* JADX WARN: Code duplicated, block: B:38:0x007c A[RETURN] */
    /* JADX INFO: renamed from: a */
    public static final boolean m2566a(C1475q c1475q, C1251h c1251h) {
        int iOrdinal = c1475q.m2602E0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                C1475q c1475qM2579n = m2579n(c1475q);
                if (c1475qM2579n == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild");
                }
                int iOrdinal2 = c1475qM2579n.m2602E0().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        if (m2566a(c1475qM2579n, c1251h) || m2578m(c1475q, c1475qM2579n, 2, c1251h) || (c1475qM2579n.m2600C0().f5129a && ((Boolean) c1251h.mo64h(c1475qM2579n)).booleanValue())) {
                            return true;
                        }
                        return false;
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            throw new C0017c();
                        }
                        throw new IllegalStateException("ActiveParent must have a focusedChild");
                    }
                }
                return m2578m(c1475q, c1475qM2579n, 2, c1251h);
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new C0017c();
                }
                if (!m2590y(c1475q, c1251h)) {
                    if (!(c1475q.m2600C0().f5129a ? ((Boolean) c1251h.mo64h(c1475q)).booleanValue() : false)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return m2590y(c1475q, c1251h);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m2567b(C1507d c1507d, C1507d c1507d2, C1507d c1507d3, int i4) {
        float f;
        float f4;
        boolean zM2568c = m2568c(i4, c1507d3, c1507d);
        float f5 = c1507d3.f5257b;
        float f6 = c1507d3.f5259d;
        float f7 = c1507d3.f5256a;
        float f8 = c1507d3.f5258c;
        float f9 = c1507d.f5259d;
        float f10 = c1507d.f5257b;
        float f11 = c1507d.f5258c;
        float f12 = c1507d.f5256a;
        if (zM2568c || !m2568c(i4, c1507d2, c1507d)) {
            return false;
        }
        if (i4 == 3) {
            if (f12 < f8) {
                return true;
            }
        } else if (i4 == 4) {
            if (f11 > f7) {
                return true;
            }
        } else if (i4 == 5) {
            if (f10 < f6) {
                return true;
            }
        } else {
            if (i4 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            if (f9 > f5) {
                return true;
            }
        }
        if (i4 == 3 || i4 == 4) {
            return true;
        }
        if (i4 == 3) {
            f = f12 - c1507d2.f5258c;
        } else if (i4 == 4) {
            f = c1507d2.f5256a - f11;
        } else if (i4 == 5) {
            f = f10 - c1507d2.f5259d;
        } else {
            if (i4 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f = c1507d2.f5257b - f9;
        }
        float fMax = Math.max(0.0f, f);
        if (i4 == 3) {
            f4 = f12 - f7;
        } else if (i4 == 4) {
            f4 = f8 - f11;
        } else if (i4 == 5) {
            f4 = f10 - f5;
        } else {
            if (i4 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f4 = f6 - f9;
        }
        return fMax < Math.max(1.0f, f4);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m2568c(int i4, C1507d c1507d, C1507d c1507d2) {
        if (i4 == 3 || i4 == 4) {
            return c1507d.f5259d > c1507d2.f5257b && c1507d.f5257b < c1507d2.f5259d;
        }
        if (i4 == 5 || i4 == 6) {
            return c1507d.f5258c > c1507d2.f5256a && c1507d.f5256a < c1507d2.f5258c;
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    /* JADX INFO: renamed from: d */
    public static final C1507d m2569d(View view) {
        int[] iArr = f5113a;
        view.getLocationInWindow(iArr);
        float f = iArr[0];
        return new C1507d(f, iArr[1], view.getWidth() + f, iArr[1] + view.getHeight());
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m2570e(C1475q c1475q, boolean z4) {
        int iOrdinal = c1475q.m2602E0().ordinal();
        EnumC1474p enumC1474p = EnumC1474p.f5146k;
        if (iOrdinal == 0) {
            c1475q.m2604I0(enumC1474p);
            m2556A(c1475q);
            return true;
        }
        if (iOrdinal == 1) {
            C1475q c1475qM2579n = m2579n(c1475q);
            if (!(c1475qM2579n != null ? m2570e(c1475qM2579n, z4) : true)) {
                return false;
            }
            c1475q.m2604I0(enumC1474p);
            m2556A(c1475q);
            return true;
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return true;
            }
            throw new C0017c();
        }
        if (z4) {
            c1475q.m2604I0(enumC1474p);
            m2556A(c1475q);
        }
        return z4;
    }

    /* JADX INFO: renamed from: f */
    public static final void m2571f(C1475q c1475q, C0902d c0902d) {
        AbstractC1363k abstractC1363k = c1475q.f4902i;
        if (!abstractC1363k.f4914u) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        C0902d c0902d2 = new C0902d(new AbstractC1363k[16]);
        AbstractC1363k abstractC1363k2 = abstractC1363k.f4907n;
        if (abstractC1363k2 == null) {
            AbstractC2739D.m5278b(c0902d2, abstractC1363k);
        } else {
            c0902d2.m1675c(abstractC1363k2);
        }
        while (c0902d2.m1685m()) {
            AbstractC1363k abstractC1363kM5282f = (AbstractC1363k) c0902d2.m1687o(c0902d2.f3519k - 1);
            if ((abstractC1363kM5282f.f4905l & 1024) == 0) {
                AbstractC2739D.m5278b(c0902d2, abstractC1363kM5282f);
            } else {
                while (abstractC1363kM5282f != null) {
                    if ((abstractC1363kM5282f.f4904k & 1024) != 0) {
                        C0902d c0902d3 = null;
                        while (abstractC1363kM5282f != null) {
                            if (abstractC1363kM5282f instanceof C1475q) {
                                C1475q c1475q2 = (C1475q) abstractC1363kM5282f;
                                if (c1475q2.f4914u && !AbstractC2739D.m5296t(c1475q2).f9317K) {
                                    if (c1475q2.m2600C0().f5129a) {
                                        c0902d.m1675c(c1475q2);
                                    } else {
                                        m2571f(c1475q2, c0902d);
                                    }
                                }
                            } else if ((abstractC1363kM5282f.f4904k & 1024) != 0 && (abstractC1363kM5282f instanceof AbstractC2779j)) {
                                int i4 = 0;
                                for (AbstractC1363k abstractC1363k3 = ((AbstractC2779j) abstractC1363kM5282f).f9542w; abstractC1363k3 != null; abstractC1363k3 = abstractC1363k3.f4907n) {
                                    if ((abstractC1363k3.f4904k & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            abstractC1363kM5282f = abstractC1363k3;
                                        } else {
                                            if (c0902d3 == null) {
                                                c0902d3 = new C0902d(new AbstractC1363k[16]);
                                            }
                                            if (abstractC1363kM5282f != null) {
                                                c0902d3.m1675c(abstractC1363kM5282f);
                                                abstractC1363kM5282f = null;
                                            }
                                            c0902d3.m1675c(abstractC1363k3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d3);
                        }
                        break;
                    }
                    abstractC1363kM5282f = abstractC1363kM5282f.f4907n;
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static final C1475q m2572g(C1475q c1475q) {
        int iOrdinal = c1475q.m2602E0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                AbstractC1363k abstractC1363k = c1475q.f4902i;
                if (!abstractC1363k.f4914u) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                C0902d c0902d = new C0902d(new AbstractC1363k[16]);
                AbstractC1363k abstractC1363k2 = abstractC1363k.f4907n;
                if (abstractC1363k2 == null) {
                    AbstractC2739D.m5278b(c0902d, abstractC1363k);
                } else {
                    c0902d.m1675c(abstractC1363k2);
                }
                while (c0902d.m1685m()) {
                    AbstractC1363k abstractC1363kM5282f = (AbstractC1363k) c0902d.m1687o(c0902d.f3519k - 1);
                    if ((abstractC1363kM5282f.f4905l & 1024) == 0) {
                        AbstractC2739D.m5278b(c0902d, abstractC1363kM5282f);
                    } else {
                        while (abstractC1363kM5282f != null) {
                            if ((abstractC1363kM5282f.f4904k & 1024) != 0) {
                                C0902d c0902d2 = null;
                                while (abstractC1363kM5282f != null) {
                                    if (abstractC1363kM5282f instanceof C1475q) {
                                        C1475q c1475qM2572g = m2572g((C1475q) abstractC1363kM5282f);
                                        if (c1475qM2572g != null) {
                                            return c1475qM2572g;
                                        }
                                    } else if ((abstractC1363kM5282f.f4904k & 1024) != 0 && (abstractC1363kM5282f instanceof AbstractC2779j)) {
                                        int i4 = 0;
                                        for (AbstractC1363k abstractC1363k3 = ((AbstractC2779j) abstractC1363kM5282f).f9542w; abstractC1363k3 != null; abstractC1363k3 = abstractC1363k3.f4907n) {
                                            if ((abstractC1363k3.f4904k & 1024) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    abstractC1363kM5282f = abstractC1363k3;
                                                } else {
                                                    if (c0902d2 == null) {
                                                        c0902d2 = new C0902d(new AbstractC1363k[16]);
                                                    }
                                                    if (abstractC1363kM5282f != null) {
                                                        c0902d2.m1675c(abstractC1363kM5282f);
                                                        abstractC1363kM5282f = null;
                                                    }
                                                    c0902d2.m1675c(abstractC1363k3);
                                                }
                                            }
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d2);
                                }
                                break;
                            }
                            abstractC1363kM5282f = abstractC1363kM5282f.f4907n;
                        }
                    }
                }
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new C0017c();
                }
            }
            return null;
        }
        return c1475q;
    }

    /* JADX INFO: renamed from: h */
    public static final C1475q m2573h(C0902d c0902d, C1507d c1507d, int i4) {
        C1507d c1507dM2732d;
        if (i4 == 3) {
            c1507dM2732d = c1507d.m2732d(c1507d.m2731c() + 1, 0.0f);
        } else if (i4 == 4) {
            c1507dM2732d = c1507d.m2732d(-(c1507d.m2731c() + 1), 0.0f);
        } else if (i4 == 5) {
            c1507dM2732d = c1507d.m2732d(0.0f, c1507d.m2730b() + 1);
        } else {
            if (i4 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            c1507dM2732d = c1507d.m2732d(0.0f, -(c1507d.m2730b() + 1));
        }
        int i5 = c0902d.f3519k;
        C1475q c1475q = null;
        if (i5 > 0) {
            Object[] objArr = c0902d.f3517i;
            int i6 = 0;
            do {
                C1475q c1475q2 = (C1475q) objArr[i6];
                if (m2585t(c1475q2)) {
                    C1507d c1507dM2575j = m2575j(c1475q2);
                    if (m2583r(i4, c1507dM2575j, c1507d) && (!m2583r(i4, c1507dM2732d, c1507d) || m2567b(c1507d, c1507dM2575j, c1507dM2732d, i4) || (!m2567b(c1507d, c1507dM2732d, c1507dM2575j, i4) && m2584s(i4, c1507d, c1507dM2575j) < m2584s(i4, c1507d, c1507dM2732d)))) {
                        c1475q = c1475q2;
                        c1507dM2732d = c1507dM2575j;
                    }
                }
                i6++;
            } while (i6 < i5);
        }
        return c1475q;
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m2574i(C1475q c1475q, int i4, InterfaceC3204c interfaceC3204c) {
        C1507d c1507d;
        C0902d c0902d = new C0902d(new C1475q[16]);
        m2571f(c1475q, c0902d);
        if (c0902d.f3519k <= 1) {
            C1475q c1475q2 = (C1475q) (c0902d.m1684l() ? null : c0902d.f3517i[0]);
            if (c1475q2 != null) {
                return ((Boolean) interfaceC3204c.mo64h(c1475q2)).booleanValue();
            }
        } else {
            if (i4 == 7) {
                i4 = 4;
            }
            if (i4 == 4 || i4 == 6) {
                C1507d c1507dM2575j = m2575j(c1475q);
                float f = c1507dM2575j.f5256a;
                float f4 = c1507dM2575j.f5257b;
                c1507d = new C1507d(f, f4, f, f4);
            } else {
                if (i4 != 3 && i4 != 5) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                C1507d c1507dM2575j2 = m2575j(c1475q);
                float f5 = c1507dM2575j2.f5258c;
                float f6 = c1507dM2575j2.f5259d;
                c1507d = new C1507d(f5, f6, f5, f6);
            }
            C1475q c1475qM2573h = m2573h(c0902d, c1507d, i4);
            if (c1475qM2573h != null) {
                return ((Boolean) interfaceC3204c.mo64h(c1475qM2573h)).booleanValue();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public static final C1507d m2575j(C1475q c1475q) {
        AbstractC2760Z abstractC2760Z = c1475q.f4909p;
        return abstractC2760Z != null ? AbstractC2639e.m5101f(abstractC2760Z).mo5108j(abstractC2760Z, false) : C1507d.f5255e;
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m2576k(C1475q c1475q, C1251h c1251h) {
        int iOrdinal = c1475q.m2602E0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                C1475q c1475qM2579n = m2579n(c1475q);
                if (c1475qM2579n != null) {
                    return m2576k(c1475qM2579n, c1251h) || m2578m(c1475q, c1475qM2579n, 1, c1251h);
                }
                throw new IllegalStateException("ActiveParent must have a focusedChild");
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return c1475q.m2600C0().f5129a ? ((Boolean) c1251h.mo64h(c1475q)).booleanValue() : m2591z(c1475q, c1251h);
                }
                throw new C0017c();
            }
        }
        return m2591z(c1475q, c1251h);
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m2577l(int i4, C1251h c1251h, C1475q c1475q, C1507d c1507d) {
        if (m2561F(i4, c1251h, c1475q, c1507d)) {
            return true;
        }
        Boolean bool = (Boolean) m2560E(c1475q, i4, new C0667H(c1475q, c1507d, i4, c1251h, 2));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m2578m(C1475q c1475q, C1475q c1475q2, int i4, C1251h c1251h) {
        if (m2562G(c1475q, c1475q2, i4, c1251h)) {
            return true;
        }
        Boolean bool = (Boolean) m2560E(c1475q, i4, new C0667H(c1475q, c1475q2, i4, c1251h, 1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public static final C1475q m2579n(C1475q c1475q) {
        int iOrdinal;
        AbstractC1363k abstractC1363k = c1475q.f4902i;
        boolean z4 = abstractC1363k.f4914u;
        if (z4) {
            if (!z4) {
                throw new IllegalStateException("visitChildren called on an unattached node");
            }
            C0902d c0902d = new C0902d(new AbstractC1363k[16]);
            AbstractC1363k abstractC1363k2 = abstractC1363k.f4907n;
            if (abstractC1363k2 == null) {
                AbstractC2739D.m5278b(c0902d, abstractC1363k);
            } else {
                c0902d.m1675c(abstractC1363k2);
            }
            while (c0902d.m1685m()) {
                AbstractC1363k abstractC1363kM5282f = (AbstractC1363k) c0902d.m1687o(c0902d.f3519k - 1);
                if ((abstractC1363kM5282f.f4905l & 1024) == 0) {
                    AbstractC2739D.m5278b(c0902d, abstractC1363kM5282f);
                } else {
                    while (abstractC1363kM5282f != null) {
                        if ((abstractC1363kM5282f.f4904k & 1024) != 0) {
                            C0902d c0902d2 = null;
                            while (abstractC1363kM5282f != null) {
                                if (abstractC1363kM5282f instanceof C1475q) {
                                    C1475q c1475q2 = (C1475q) abstractC1363kM5282f;
                                    if (c1475q2.f4902i.f4914u && ((iOrdinal = c1475q2.m2602E0().ordinal()) == 0 || iOrdinal == 1 || iOrdinal == 2)) {
                                        return c1475q2;
                                    }
                                } else if ((abstractC1363kM5282f.f4904k & 1024) != 0 && (abstractC1363kM5282f instanceof AbstractC2779j)) {
                                    int i4 = 0;
                                    for (AbstractC1363k abstractC1363k3 = ((AbstractC2779j) abstractC1363kM5282f).f9542w; abstractC1363k3 != null; abstractC1363k3 = abstractC1363k3.f4907n) {
                                        if ((abstractC1363k3.f4904k & 1024) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                abstractC1363kM5282f = abstractC1363k3;
                                            } else {
                                                if (c0902d2 == null) {
                                                    c0902d2 = new C0902d(new AbstractC1363k[16]);
                                                }
                                                if (abstractC1363kM5282f != null) {
                                                    c0902d2.m1675c(abstractC1363kM5282f);
                                                    abstractC1363kM5282f = null;
                                                }
                                                c0902d2.m1675c(abstractC1363k3);
                                            }
                                        }
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d2);
                            }
                            break;
                        }
                        abstractC1363kM5282f = abstractC1363kM5282f.f4907n;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o */
    public static final EnumC1474p m2580o(InterfaceC1460b interfaceC1460b) {
        AbstractC1363k abstractC1363k = (AbstractC1363k) interfaceC1460b;
        AbstractC1363k abstractC1363kM5282f = abstractC1363k.f4902i;
        C0902d c0902d = null;
        while (true) {
            int i4 = 0;
            if (abstractC1363kM5282f == null) {
                AbstractC1363k abstractC1363k2 = abstractC1363k.f4902i;
                if (!abstractC1363k2.f4914u) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                C0902d c0902d2 = new C0902d(new AbstractC1363k[16]);
                AbstractC1363k abstractC1363k3 = abstractC1363k2.f4907n;
                if (abstractC1363k3 == null) {
                    AbstractC2739D.m5278b(c0902d2, abstractC1363k2);
                } else {
                    c0902d2.m1675c(abstractC1363k3);
                }
                while (c0902d2.m1685m()) {
                    AbstractC1363k abstractC1363kM5282f2 = (AbstractC1363k) c0902d2.m1687o(c0902d2.f3519k - 1);
                    if ((abstractC1363kM5282f2.f4905l & 1024) == 0) {
                        AbstractC2739D.m5278b(c0902d2, abstractC1363kM5282f2);
                    } else {
                        while (abstractC1363kM5282f2 != null) {
                            if ((abstractC1363kM5282f2.f4904k & 1024) != 0) {
                                C0902d c0902d3 = null;
                                while (abstractC1363kM5282f2 != null) {
                                    if (abstractC1363kM5282f2 instanceof C1475q) {
                                        EnumC1474p enumC1474pM2602E0 = ((C1475q) abstractC1363kM5282f2).m2602E0();
                                        int iOrdinal = enumC1474pM2602E0.ordinal();
                                        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                                            return enumC1474pM2602E0;
                                        }
                                    } else if ((abstractC1363kM5282f2.f4904k & 1024) != 0 && (abstractC1363kM5282f2 instanceof AbstractC2779j)) {
                                        int i5 = 0;
                                        for (AbstractC1363k abstractC1363k4 = ((AbstractC2779j) abstractC1363kM5282f2).f9542w; abstractC1363k4 != null; abstractC1363k4 = abstractC1363k4.f4907n) {
                                            if ((abstractC1363k4.f4904k & 1024) != 0) {
                                                i5++;
                                                if (i5 == 1) {
                                                    abstractC1363kM5282f2 = abstractC1363k4;
                                                } else {
                                                    if (c0902d3 == null) {
                                                        c0902d3 = new C0902d(new AbstractC1363k[16]);
                                                    }
                                                    if (abstractC1363kM5282f2 != null) {
                                                        c0902d3.m1675c(abstractC1363kM5282f2);
                                                        abstractC1363kM5282f2 = null;
                                                    }
                                                    c0902d3.m1675c(abstractC1363k4);
                                                }
                                            }
                                        }
                                        if (i5 == 1) {
                                        }
                                    }
                                    abstractC1363kM5282f2 = AbstractC2739D.m5282f(c0902d3);
                                }
                                break;
                            }
                            abstractC1363kM5282f2 = abstractC1363kM5282f2.f4907n;
                        }
                    }
                }
                return EnumC1474p.f5146k;
            }
            if (abstractC1363kM5282f instanceof C1475q) {
                EnumC1474p enumC1474pM2602E1 = ((C1475q) abstractC1363kM5282f).m2602E0();
                int iOrdinal2 = enumC1474pM2602E1.ordinal();
                if (iOrdinal2 == 0 || iOrdinal2 == 1 || iOrdinal2 == 2) {
                    return enumC1474pM2602E1;
                }
            } else if ((abstractC1363kM5282f.f4904k & 1024) != 0 && (abstractC1363kM5282f instanceof AbstractC2779j)) {
                for (AbstractC1363k abstractC1363k5 = ((AbstractC2779j) abstractC1363kM5282f).f9542w; abstractC1363k5 != null; abstractC1363k5 = abstractC1363k5.f4907n) {
                    if ((abstractC1363k5.f4904k & 1024) != 0) {
                        i4++;
                        if (i4 == 1) {
                            abstractC1363kM5282f = abstractC1363k5;
                        } else {
                            if (c0902d == null) {
                                c0902d = new C0902d(new AbstractC1363k[16]);
                            }
                            if (abstractC1363kM5282f != null) {
                                c0902d.m1675c(abstractC1363kM5282f);
                                abstractC1363kM5282f = null;
                            }
                            c0902d.m1675c(abstractC1363k5);
                        }
                    }
                }
                if (i4 == 1) {
                }
            }
            abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d);
        }
    }

    /* JADX INFO: renamed from: p */
    public static final void m2581p(C1475q c1475q) {
        AbstractC2739D.m5293q(c1475q, new C1477s(c1475q, 0));
        int iOrdinal = c1475q.m2602E0().ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            c1475q.m2604I0(EnumC1474p.f5144i);
        }
    }

    /* JADX INFO: renamed from: q */
    public static final void m2582q(C1475q c1475q) {
        C1463e c1463e = ((C1660a) ((C2974r) AbstractC2739D.m5297u(c1475q)).getFocusOwner()).f5816e;
        c1463e.m2593b(c1463e.f5117c, c1475q);
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m2583r(int i4, C1507d c1507d, C1507d c1507d2) {
        float f = c1507d.f5257b;
        float f4 = c1507d.f5259d;
        float f5 = c1507d.f5256a;
        float f6 = c1507d.f5258c;
        if (i4 == 3) {
            float f7 = c1507d2.f5258c;
            float f8 = c1507d2.f5256a;
            return (f7 > f6 || f8 >= f6) && f8 > f5;
        }
        if (i4 == 4) {
            float f9 = c1507d2.f5256a;
            float f10 = c1507d2.f5258c;
            return (f9 < f5 || f10 <= f5) && f10 < f6;
        }
        if (i4 == 5) {
            float f11 = c1507d2.f5259d;
            float f12 = c1507d2.f5257b;
            return (f11 > f4 || f12 >= f4) && f12 > f;
        }
        if (i4 != 6) {
            throw new IllegalStateException("This function should only be used for 2-D focus search");
        }
        float f13 = c1507d2.f5257b;
        float f14 = c1507d2.f5259d;
        return (f13 < f || f14 <= f) && f14 < f4;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX INFO: renamed from: s */
    public static final long m2584s(int i4, C1507d c1507d, C1507d c1507d2) {
        float f;
        float f4;
        float f5;
        float fM2730b;
        float fM2730b2;
        float f6 = c1507d2.f5257b;
        float f7 = c1507d2.f5256a;
        if (i4 != 3) {
            if (i4 == 4) {
                f = f7 - c1507d.f5258c;
            } else if (i4 == 5) {
                f4 = c1507d.f5257b;
                f5 = c1507d2.f5259d;
            } else {
                if (i4 != 6) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                f = f6 - c1507d.f5259d;
            }
            long jAbs = (long) Math.abs(Math.max(0.0f, f));
            if (i4 != 3 || i4 == 4) {
                float f8 = 2;
                fM2730b = (c1507d.m2730b() / f8) + c1507d.f5257b;
                fM2730b2 = (c1507d2.m2730b() / f8) + f6;
            } else {
                if (i4 != 5 && i4 != 6) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                float f9 = 2;
                fM2730b = (c1507d.m2731c() / f9) + c1507d.f5256a;
                fM2730b2 = (c1507d2.m2731c() / f9) + f7;
            }
            long jAbs2 = (long) Math.abs(fM2730b - fM2730b2);
            return (jAbs2 * jAbs2) + (((long) 13) * jAbs * jAbs);
        }
        f4 = c1507d.f5256a;
        f5 = c1507d2.f5258c;
        f = f4 - f5;
        long jAbs3 = (long) Math.abs(Math.max(0.0f, f));
        if (i4 != 3) {
            float f10 = 2;
            fM2730b = (c1507d.m2730b() / f10) + c1507d.f5257b;
            fM2730b2 = (c1507d2.m2730b() / f10) + f6;
        } else {
            if (i4 != 5) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            float f11 = 2;
            fM2730b = (c1507d.m2731c() / f11) + c1507d.f5256a;
            fM2730b2 = (c1507d2.m2731c() / f11) + f7;
        }
        long jAbs4 = (long) Math.abs(fM2730b - fM2730b2);
        return (jAbs4 * jAbs4) + (((long) 13) * jAbs3 * jAbs3);
    }

    /* JADX INFO: renamed from: t */
    public static final boolean m2585t(C1475q c1475q) {
        C2736A c2736a;
        AbstractC2760Z abstractC2760Z;
        C2736A c2736a2;
        AbstractC2760Z abstractC2760Z2 = c1475q.f4909p;
        return (abstractC2760Z2 == null || (c2736a = abstractC2760Z2.f9491s) == null || !c2736a.m5228D() || (abstractC2760Z = c1475q.f4909p) == null || (c2736a2 = abstractC2760Z.f9491s) == null || !c2736a2.m5227C()) ? false : true;
    }

    /* JADX INFO: renamed from: u */
    public static final int m2586u(C1475q c1475q) {
        int iOrdinal = c1475q.m2602E0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                C1475q c1475qM2579n = m2579n(c1475q);
                if (c1475qM2579n == null) {
                    throw new IllegalArgumentException("ActiveParent with no focused child");
                }
                int iM2586u = m2586u(c1475qM2579n);
                if (iM2586u == 1) {
                    iM2586u = 0;
                }
                if (iM2586u != 0) {
                    return iM2586u;
                }
                if (!c1475q.f5148v) {
                    c1475q.f5148v = true;
                    try {
                        c1475q.m2600C0().f5139k.getClass();
                        C1472n c1472n = C1472n.f5141b;
                        return 1;
                    } finally {
                        c1475q.f5148v = false;
                    }
                }
            } else {
                if (iOrdinal == 2) {
                    return 2;
                }
                if (iOrdinal != 3) {
                    throw new C0017c();
                }
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: v */
    public static final void m2587v(C1475q c1475q) {
        if (c1475q.f5149w) {
            return;
        }
        c1475q.f5149w = true;
        try {
            c1475q.m2600C0().f5138j.getClass();
            C1472n c1472n = C1472n.f5141b;
        } finally {
            c1475q.f5149w = false;
        }
    }

    /* JADX INFO: renamed from: w */
    public static final int m2588w(C1475q c1475q) {
        AbstractC1363k abstractC1363k;
        C0751v c0751v;
        int iOrdinal = c1475q.m2602E0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                C1475q c1475qM2579n = m2579n(c1475q);
                if (c1475qM2579n != null) {
                    return m2586u(c1475qM2579n);
                }
                throw new IllegalArgumentException("ActiveParent with no focused child");
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new C0017c();
                }
                AbstractC1363k abstractC1363k2 = c1475q.f4902i;
                if (!abstractC1363k2.f4914u) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                AbstractC1363k abstractC1363k3 = abstractC1363k2.f4906m;
                C2736A c2736aM5296t = AbstractC2739D.m5296t(c1475q);
                loop0: while (true) {
                    abstractC1363k = null;
                    if (c2736aM5296t == null) {
                        break;
                    }
                    if ((((AbstractC1363k) c2736aM5296t.f9309C.f3046f).f4905l & 1024) != 0) {
                        while (abstractC1363k3 != null) {
                            if ((abstractC1363k3.f4904k & 1024) != 0) {
                                AbstractC1363k abstractC1363kM5282f = abstractC1363k3;
                                C0902d c0902d = null;
                                while (abstractC1363kM5282f != null) {
                                    if (abstractC1363kM5282f instanceof C1475q) {
                                        abstractC1363k = abstractC1363kM5282f;
                                        break loop0;
                                    }
                                    if ((abstractC1363kM5282f.f4904k & 1024) != 0 && (abstractC1363kM5282f instanceof AbstractC2779j)) {
                                        int i4 = 0;
                                        for (AbstractC1363k abstractC1363k4 = ((AbstractC2779j) abstractC1363kM5282f).f9542w; abstractC1363k4 != null; abstractC1363k4 = abstractC1363k4.f4907n) {
                                            if ((abstractC1363k4.f4904k & 1024) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    abstractC1363kM5282f = abstractC1363k4;
                                                } else {
                                                    if (c0902d == null) {
                                                        c0902d = new C0902d(new AbstractC1363k[16]);
                                                    }
                                                    if (abstractC1363kM5282f != null) {
                                                        c0902d.m1675c(abstractC1363kM5282f);
                                                        abstractC1363kM5282f = null;
                                                    }
                                                    c0902d.m1675c(abstractC1363k4);
                                                }
                                            }
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d);
                                }
                            }
                            abstractC1363k3 = abstractC1363k3.f4906m;
                        }
                    }
                    c2736aM5296t = c2736aM5296t.m5257q();
                    abstractC1363k3 = (c2736aM5296t == null || (c0751v = c2736aM5296t.f9309C) == null) ? null : (C2788n0) c0751v.f3045e;
                }
                C1475q c1475q2 = (C1475q) abstractC1363k;
                if (c1475q2 != null) {
                    int iOrdinal2 = c1475q2.m2602E0().ordinal();
                    if (iOrdinal2 == 0) {
                        m2587v(c1475q2);
                        return 1;
                    }
                    if (iOrdinal2 == 1) {
                        return m2588w(c1475q2);
                    }
                    if (iOrdinal2 == 2) {
                        return 2;
                    }
                    if (iOrdinal2 != 3) {
                        throw new C0017c();
                    }
                    int iM2588w = m2588w(c1475q2);
                    int i5 = iM2588w != 1 ? iM2588w : 0;
                    if (i5 != 0) {
                        return i5;
                    }
                    m2587v(c1475q2);
                    return 1;
                }
            }
        }
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00c8  */
    /* JADX INFO: renamed from: x */
    public static final boolean m2589x(C1475q c1475q) {
        AbstractC1363k abstractC1363kM5282f;
        C0751v c0751v;
        int iOrdinal = c1475q.m2602E0().ordinal();
        boolean zM2558C = true;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                C1475q c1475qM2579n = m2579n(c1475q);
                if (c1475qM2579n != null ? m2570e(c1475qM2579n, false) : true) {
                    m2581p(c1475q);
                } else {
                    zM2558C = false;
                }
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new C0017c();
                }
                AbstractC1363k abstractC1363k = c1475q.f4902i;
                if (!abstractC1363k.f4914u) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                AbstractC1363k abstractC1363k2 = abstractC1363k.f4906m;
                C2736A c2736aM5296t = AbstractC2739D.m5296t(c1475q);
                loop0: while (true) {
                    if (c2736aM5296t == null) {
                        abstractC1363kM5282f = null;
                        break;
                    }
                    if ((((AbstractC1363k) c2736aM5296t.f9309C.f3046f).f4905l & 1024) != 0) {
                        while (abstractC1363k2 != null) {
                            if ((abstractC1363k2.f4904k & 1024) != 0) {
                                abstractC1363kM5282f = abstractC1363k2;
                                C0902d c0902d = null;
                                while (abstractC1363kM5282f != null) {
                                    if (abstractC1363kM5282f instanceof C1475q) {
                                        break loop0;
                                    }
                                    if ((abstractC1363kM5282f.f4904k & 1024) != 0 && (abstractC1363kM5282f instanceof AbstractC2779j)) {
                                        int i4 = 0;
                                        for (AbstractC1363k abstractC1363k3 = ((AbstractC2779j) abstractC1363kM5282f).f9542w; abstractC1363k3 != null; abstractC1363k3 = abstractC1363k3.f4907n) {
                                            if ((abstractC1363k3.f4904k & 1024) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    abstractC1363kM5282f = abstractC1363k3;
                                                } else {
                                                    if (c0902d == null) {
                                                        c0902d = new C0902d(new AbstractC1363k[16]);
                                                    }
                                                    if (abstractC1363kM5282f != null) {
                                                        c0902d.m1675c(abstractC1363kM5282f);
                                                        abstractC1363kM5282f = null;
                                                    }
                                                    c0902d.m1675c(abstractC1363k3);
                                                }
                                            }
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d);
                                }
                            }
                            abstractC1363k2 = abstractC1363k2.f4906m;
                        }
                    }
                    c2736aM5296t = c2736aM5296t.m5257q();
                    abstractC1363k2 = (c2736aM5296t == null || (c0751v = c2736aM5296t.f9309C) == null) ? null : (C2788n0) c0751v.f3045e;
                }
                C1475q c1475q2 = (C1475q) abstractC1363kM5282f;
                if (c1475q2 != null) {
                    EnumC1474p enumC1474pM2602E0 = c1475q2.m2602E0();
                    zM2558C = m2558C(c1475q2, c1475q);
                    if (zM2558C && enumC1474pM2602E0 != c1475q2.m2602E0()) {
                        m2556A(c1475q2);
                    }
                } else if (((Boolean) ((C1660a) ((C2974r) AbstractC2739D.m5297u(c1475q)).getFocusOwner()).f5812a.mo63f(null, null)).booleanValue()) {
                    m2581p(c1475q);
                } else {
                    zM2558C = false;
                }
            }
        }
        if (zM2558C) {
            m2556A(c1475q);
        }
        return zM2558C;
    }

    /* JADX INFO: renamed from: y */
    public static final boolean m2590y(C1475q c1475q, C1251h c1251h) {
        Object[] objArrCopyOf = new C1475q[16];
        AbstractC1363k abstractC1363k = c1475q.f4902i;
        if (!abstractC1363k.f4914u) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        C0902d c0902d = new C0902d(new AbstractC1363k[16]);
        AbstractC1363k abstractC1363k2 = abstractC1363k.f4907n;
        if (abstractC1363k2 == null) {
            AbstractC2739D.m5278b(c0902d, abstractC1363k);
        } else {
            c0902d.m1675c(abstractC1363k2);
        }
        int i4 = 0;
        while (c0902d.m1685m()) {
            AbstractC1363k abstractC1363kM5282f = (AbstractC1363k) c0902d.m1687o(c0902d.f3519k - 1);
            if ((abstractC1363kM5282f.f4905l & 1024) == 0) {
                AbstractC2739D.m5278b(c0902d, abstractC1363kM5282f);
            } else {
                while (abstractC1363kM5282f != null) {
                    if ((abstractC1363kM5282f.f4904k & 1024) != 0) {
                        C0902d c0902d2 = null;
                        while (abstractC1363kM5282f != null) {
                            if (abstractC1363kM5282f instanceof C1475q) {
                                C1475q c1475q2 = (C1475q) abstractC1363kM5282f;
                                int i5 = i4 + 1;
                                if (objArrCopyOf.length < i5) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i5, objArrCopyOf.length * 2));
                                    AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
                                }
                                objArrCopyOf[i4] = c1475q2;
                                i4 = i5;
                            } else if ((abstractC1363kM5282f.f4904k & 1024) != 0 && (abstractC1363kM5282f instanceof AbstractC2779j)) {
                                int i6 = 0;
                                for (AbstractC1363k abstractC1363k3 = ((AbstractC2779j) abstractC1363kM5282f).f9542w; abstractC1363k3 != null; abstractC1363k3 = abstractC1363k3.f4907n) {
                                    if ((abstractC1363k3.f4904k & 1024) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            abstractC1363kM5282f = abstractC1363k3;
                                        } else {
                                            if (c0902d2 == null) {
                                                c0902d2 = new C0902d(new AbstractC1363k[16]);
                                            }
                                            if (abstractC1363kM5282f != null) {
                                                c0902d2.m1675c(abstractC1363kM5282f);
                                                abstractC1363kM5282f = null;
                                            }
                                            c0902d2.m1675c(abstractC1363k3);
                                        }
                                    }
                                }
                                if (i6 == 1) {
                                }
                            }
                            abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d2);
                        }
                        break;
                    }
                    abstractC1363kM5282f = abstractC1363kM5282f.f4907n;
                }
            }
        }
        AbstractC3284h.m5898e(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i4, C1478t.f5156a);
        if (i4 > 0) {
            int i7 = i4 - 1;
            do {
                C1475q c1475q3 = (C1475q) objArrCopyOf[i7];
                if (m2585t(c1475q3) && m2566a(c1475q3, c1251h)) {
                    return true;
                }
                i7--;
            } while (i7 >= 0);
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    public static final boolean m2591z(C1475q c1475q, C1251h c1251h) {
        Object[] objArrCopyOf = new C1475q[16];
        AbstractC1363k abstractC1363k = c1475q.f4902i;
        if (!abstractC1363k.f4914u) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        C0902d c0902d = new C0902d(new AbstractC1363k[16]);
        AbstractC1363k abstractC1363k2 = abstractC1363k.f4907n;
        if (abstractC1363k2 == null) {
            AbstractC2739D.m5278b(c0902d, abstractC1363k);
        } else {
            c0902d.m1675c(abstractC1363k2);
        }
        int i4 = 0;
        while (c0902d.m1685m()) {
            AbstractC1363k abstractC1363kM5282f = (AbstractC1363k) c0902d.m1687o(c0902d.f3519k - 1);
            if ((abstractC1363kM5282f.f4905l & 1024) == 0) {
                AbstractC2739D.m5278b(c0902d, abstractC1363kM5282f);
            } else {
                while (abstractC1363kM5282f != null) {
                    if ((abstractC1363kM5282f.f4904k & 1024) != 0) {
                        C0902d c0902d2 = null;
                        while (abstractC1363kM5282f != null) {
                            if (abstractC1363kM5282f instanceof C1475q) {
                                C1475q c1475q2 = (C1475q) abstractC1363kM5282f;
                                int i5 = i4 + 1;
                                if (objArrCopyOf.length < i5) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i5, objArrCopyOf.length * 2));
                                    AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
                                }
                                objArrCopyOf[i4] = c1475q2;
                                i4 = i5;
                            } else if ((abstractC1363kM5282f.f4904k & 1024) != 0 && (abstractC1363kM5282f instanceof AbstractC2779j)) {
                                int i6 = 0;
                                for (AbstractC1363k abstractC1363k3 = ((AbstractC2779j) abstractC1363kM5282f).f9542w; abstractC1363k3 != null; abstractC1363k3 = abstractC1363k3.f4907n) {
                                    if ((abstractC1363k3.f4904k & 1024) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            abstractC1363kM5282f = abstractC1363k3;
                                        } else {
                                            if (c0902d2 == null) {
                                                c0902d2 = new C0902d(new AbstractC1363k[16]);
                                            }
                                            if (abstractC1363kM5282f != null) {
                                                c0902d2.m1675c(abstractC1363kM5282f);
                                                abstractC1363kM5282f = null;
                                            }
                                            c0902d2.m1675c(abstractC1363k3);
                                        }
                                    }
                                }
                                if (i6 == 1) {
                                }
                            }
                            abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d2);
                        }
                        break;
                    }
                    abstractC1363kM5282f = abstractC1363kM5282f.f4907n;
                }
            }
        }
        AbstractC3284h.m5898e(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i4, C1478t.f5156a);
        if (i4 > 0) {
            int i7 = 0;
            do {
                C1475q c1475q3 = (C1475q) objArrCopyOf[i7];
                if (m2585t(c1475q3) && m2576k(c1475q3, c1251h)) {
                    return true;
                }
                i7++;
            } while (i7 < i4);
        }
        return false;
    }
}
