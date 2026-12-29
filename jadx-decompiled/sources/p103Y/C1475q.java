package p103Y;

import androidx.compose.p116ui.focus.C1660a;
import p002A1.C0017c;
import p035H.C0751v;
import p035H.C0758y0;
import p044J.C0902d;
import p087T.AbstractC1363k;
import p156j3.AbstractC2350m;
import p176o.C2582A;
import p177o0.AbstractC2639e;
import p181p0.C2678e;
import p181p0.InterfaceC2677d;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2760Z;
import p186q0.AbstractC2779j;
import p186q0.C2736A;
import p186q0.C2788n0;
import p186q0.InterfaceC2764b0;
import p186q0.InterfaceC2772f0;
import p186q0.InterfaceC2775h;
import p191r0.C2974r;
import p216w3.AbstractC3284h;
import p216w3.C3295s;
import p217x.C3319l;

/* JADX INFO: renamed from: Y.q */
/* JADX INFO: loaded from: classes.dex */
public final class C1475q extends AbstractC1363k implements InterfaceC2775h, InterfaceC2764b0, InterfaceC2677d {

    /* JADX INFO: renamed from: v */
    public boolean f5148v;

    /* JADX INFO: renamed from: w */
    public boolean f5149w;

    /* JADX INFO: renamed from: x */
    public EnumC1474p f5150x;

    /* JADX INFO: renamed from: F0 */
    public static final boolean m2598F0(C1475q c1475q) {
        AbstractC1363k abstractC1363k = c1475q.f4902i;
        if (!abstractC1363k.f4914u) {
            AbstractC2350m.m4566D("visitSubtreeIf called on an unattached node");
            throw null;
        }
        C0902d c0902d = new C0902d(new AbstractC1363k[16]);
        AbstractC1363k abstractC1363k2 = abstractC1363k.f4907n;
        if (abstractC1363k2 == null) {
            AbstractC2739D.m5278b(c0902d, abstractC1363k);
        } else {
            c0902d.m1675c(abstractC1363k2);
        }
        loop0: while (c0902d.m1685m()) {
            AbstractC1363k abstractC1363k3 = (AbstractC1363k) c0902d.m1687o(c0902d.f3519k - 1);
            if ((abstractC1363k3.f4905l & 1024) != 0) {
                for (AbstractC1363k abstractC1363k4 = abstractC1363k3; abstractC1363k4 != null; abstractC1363k4 = abstractC1363k4.f4907n) {
                    if ((abstractC1363k4.f4904k & 1024) != 0) {
                        C0902d c0902d2 = null;
                        AbstractC1363k abstractC1363kM5282f = abstractC1363k4;
                        while (abstractC1363kM5282f != null) {
                            if (abstractC1363kM5282f instanceof C1475q) {
                                C1475q c1475q2 = (C1475q) abstractC1363kM5282f;
                                if (c1475q2.f5150x != null) {
                                    int iOrdinal = c1475q2.m2602E0().ordinal();
                                    if (iOrdinal != 0 && iOrdinal != 1 && iOrdinal != 2) {
                                        if (iOrdinal == 3) {
                                            break loop0;
                                        }
                                        throw new C0017c();
                                    }
                                    return true;
                                }
                            } else if ((abstractC1363kM5282f.f4904k & 1024) != 0 && (abstractC1363kM5282f instanceof AbstractC2779j)) {
                                int i4 = 0;
                                for (AbstractC1363k abstractC1363k5 = ((AbstractC2779j) abstractC1363kM5282f).f9542w; abstractC1363k5 != null; abstractC1363k5 = abstractC1363k5.f4907n) {
                                    if ((abstractC1363k5.f4904k & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            abstractC1363kM5282f = abstractC1363k5;
                                        } else {
                                            if (c0902d2 == null) {
                                                c0902d2 = new C0902d(new AbstractC1363k[16]);
                                            }
                                            if (abstractC1363kM5282f != null) {
                                                c0902d2.m1675c(abstractC1363kM5282f);
                                                abstractC1363kM5282f = null;
                                            }
                                            c0902d2.m1675c(abstractC1363k5);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d2);
                        }
                    }
                }
            }
            AbstractC2739D.m5278b(c0902d, abstractC1363k3);
        }
        return false;
    }

    /* JADX INFO: renamed from: G0 */
    public static final boolean m2599G0(C1475q c1475q) {
        C0751v c0751v;
        AbstractC1363k abstractC1363k = c1475q.f4902i;
        if (!abstractC1363k.f4914u) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC1363k abstractC1363k2 = abstractC1363k.f4906m;
        C2736A c2736aM5296t = AbstractC2739D.m5296t(c1475q);
        loop0: while (c2736aM5296t != null) {
            if ((((AbstractC1363k) c2736aM5296t.f9309C.f3046f).f4905l & 1024) != 0) {
                while (abstractC1363k2 != null) {
                    if ((abstractC1363k2.f4904k & 1024) != 0) {
                        AbstractC1363k abstractC1363kM5282f = abstractC1363k2;
                        C0902d c0902d = null;
                        while (abstractC1363kM5282f != null) {
                            if (abstractC1363kM5282f instanceof C1475q) {
                                C1475q c1475q2 = (C1475q) abstractC1363kM5282f;
                                if (c1475q2.f5150x != null) {
                                    int iOrdinal = c1475q2.m2602E0().ordinal();
                                    if (iOrdinal == 0) {
                                        break loop0;
                                    }
                                    if (iOrdinal == 1) {
                                        return true;
                                    }
                                    if (iOrdinal != 2 && iOrdinal != 3) {
                                        throw new C0017c();
                                    }
                                    break loop0;
                                    break loop0;
                                }
                            } else if ((abstractC1363kM5282f.f4904k & 1024) != 0 && (abstractC1363kM5282f instanceof AbstractC2779j)) {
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
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [T.k] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [T.k] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [J.d] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX INFO: renamed from: C0 */
    public final C1468j m2600C0() {
        C0751v c0751v;
        C1468j c1468j = new C1468j();
        c1468j.f5129a = true;
        C1472n c1472n = C1472n.f5141b;
        c1468j.f5130b = c1472n;
        c1468j.f5131c = c1472n;
        c1468j.f5132d = c1472n;
        c1468j.f5133e = c1472n;
        c1468j.f5134f = c1472n;
        c1468j.f5135g = c1472n;
        c1468j.f5136h = c1472n;
        c1468j.f5137i = c1472n;
        c1468j.f5138j = C1466h.f5125l;
        c1468j.f5139k = C1466h.f5126m;
        AbstractC1363k abstractC1363k = this.f4902i;
        if (!abstractC1363k.f4914u) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        C2736A c2736aM5296t = AbstractC2739D.m5296t(this);
        AbstractC1363k abstractC1363k2 = abstractC1363k;
        loop0: while (c2736aM5296t != null) {
            if ((((AbstractC1363k) c2736aM5296t.f9309C.f3046f).f4905l & 3072) != 0) {
                while (abstractC1363k2 != null) {
                    int i4 = abstractC1363k2.f4904k;
                    if ((i4 & 3072) != 0) {
                        if (abstractC1363k2 != abstractC1363k && (i4 & 1024) != 0) {
                            break loop0;
                        }
                        if ((i4 & 2048) != 0) {
                            ?? M5282f = abstractC1363k2;
                            ?? c0902d = 0;
                            while (M5282f != 0) {
                                if (M5282f instanceof InterfaceC1470l) {
                                    ((InterfaceC1470l) M5282f).mo2596G(c1468j);
                                } else if ((M5282f.f4904k & 2048) != 0 && (M5282f instanceof AbstractC2779j)) {
                                    AbstractC1363k abstractC1363k3 = ((AbstractC2779j) M5282f).f9542w;
                                    int i5 = 0;
                                    M5282f = M5282f;
                                    c0902d = c0902d;
                                    while (abstractC1363k3 != null) {
                                        if ((abstractC1363k3.f4904k & 2048) != 0) {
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
        return c1468j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [T.k] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [T.k] */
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
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX INFO: renamed from: D0 */
    public final C3319l m2601D0() {
        C0751v c0751v;
        C2678e c2678e = AbstractC2639e.f9010a;
        AbstractC1363k abstractC1363k = this.f4902i;
        boolean z4 = abstractC1363k.f4914u;
        Object objMo4641i = null;
        if (!z4) {
            AbstractC2350m.m4565C("ModifierLocal accessed from an unattached node");
            throw null;
        }
        if (!z4) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC1363k abstractC1363k2 = abstractC1363k.f4906m;
        C2736A c2736aM5296t = AbstractC2739D.m5296t(this);
        loop0: while (c2736aM5296t != null) {
            if ((((AbstractC1363k) c2736aM5296t.f9309C.f3046f).f4905l & 32) != 0) {
                while (abstractC1363k2 != null) {
                    if ((abstractC1363k2.f4904k & 32) != 0) {
                        ?? M5282f = abstractC1363k2;
                        ?? c0902d = 0;
                        while (M5282f != 0) {
                            if (M5282f instanceof InterfaceC2677d) {
                                InterfaceC2677d interfaceC2677d = (InterfaceC2677d) M5282f;
                                if (interfaceC2677d.mo5137f().mo4640g(c2678e)) {
                                    objMo4641i = interfaceC2677d.mo5137f().mo4641i();
                                    break loop0;
                                }
                            } else if ((M5282f.f4904k & 32) != 0 && (M5282f instanceof AbstractC2779j)) {
                                AbstractC1363k abstractC1363k3 = ((AbstractC2779j) M5282f).f9542w;
                                int i4 = 0;
                                M5282f = M5282f;
                                c0902d = c0902d;
                                while (abstractC1363k3 != null) {
                                    if ((abstractC1363k3.f4904k & 32) != 0) {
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
                            M5282f = AbstractC2739D.m5282f(c0902d);
                        }
                    }
                    abstractC1363k2 = abstractC1363k2.f4906m;
                }
            }
            c2736aM5296t = c2736aM5296t.m5257q();
            abstractC1363k2 = (c2736aM5296t == null || (c0751v = c2736aM5296t.f9309C) == null) ? null : (C2788n0) c0751v.f3045e;
        }
        return (C3319l) objMo4641i;
    }

    /* JADX INFO: renamed from: E0 */
    public final EnumC1474p m2602E0() {
        EnumC1474p enumC1474p;
        C2736A c2736a;
        InterfaceC2772f0 interfaceC2772f0;
        InterfaceC1465g focusOwner;
        AbstractC2760Z abstractC2760Z = this.f4902i.f4909p;
        C1476r c1476r = (abstractC2760Z == null || (c2736a = abstractC2760Z.f9491s) == null || (interfaceC2772f0 = c2736a.f9328q) == null || (focusOwner = ((C2974r) interfaceC2772f0).getFocusOwner()) == null) ? null : ((C1660a) focusOwner).f5817f;
        if (c1476r != null && (enumC1474p = (EnumC1474p) ((C2582A) c1476r.f5152b).m4980e(this)) != null) {
            return enumC1474p;
        }
        EnumC1474p enumC1474p2 = this.f5150x;
        return enumC1474p2 == null ? EnumC1474p.f5146k : enumC1474p2;
    }

    @Override // p186q0.InterfaceC2764b0
    /* JADX INFO: renamed from: H */
    public final void mo2546H() {
        EnumC1474p enumC1474pM2602E0 = m2602E0();
        m2603H0();
        if (enumC1474pM2602E0 != m2602E0()) {
            AbstractC1461c.m2556A(this);
        }
    }

    /* JADX INFO: renamed from: H0 */
    public final void m2603H0() {
        EnumC1474p enumC1474p = this.f5150x;
        if (enumC1474p == null) {
            if (enumC1474p != null) {
                throw new IllegalStateException("Re-initializing focus target node.");
            }
            C1476r c1476rM2559D = AbstractC1461c.m2559D(this);
            try {
                if (c1476rM2559D.f5151a) {
                    C1476r.m2605a(c1476rM2559D);
                }
                c1476rM2559D.f5151a = true;
                m2604I0((m2599G0(this) && m2598F0(this)) ? EnumC1474p.f5145j : EnumC1474p.f5146k);
                C1476r.m2606b(c1476rM2559D);
            } catch (Throwable th) {
                C1476r.m2606b(c1476rM2559D);
                throw th;
            }
        }
        int iOrdinal = m2602E0().ordinal();
        if (iOrdinal == 0 || iOrdinal == 2) {
            C3295s c3295s = new C3295s();
            AbstractC2739D.m5293q(this, new C0758y0(c3295s, 3, this));
            Object obj = c3295s.f11164i;
            if (obj == null) {
                AbstractC3284h.m5903j("focusProperties");
                throw null;
            }
            if (((InterfaceC1467i) obj).mo2594a()) {
                return;
            }
            ((C1660a) ((C2974r) AbstractC2739D.m5297u(this)).getFocusOwner()).m3294a(8, true, true);
        }
    }

    /* JADX INFO: renamed from: I0 */
    public final void m2604I0(EnumC1474p enumC1474p) {
        ((C2582A) AbstractC1461c.m2559D(this).f5152b).m4984i(this, enumC1474p);
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: r0 */
    public final boolean mo2419r0() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002e  */
    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: v0 */
    public final void mo2423v0() {
        int iOrdinal = m2602E0().ordinal();
        if (iOrdinal == 0) {
            ((C1660a) ((C2974r) AbstractC2739D.m5297u(this)).getFocusOwner()).m3294a(8, true, false);
            AbstractC1461c.m2582q(this);
        } else if (iOrdinal == 1) {
            C1476r c1476rM2559D = AbstractC1461c.m2559D(this);
            try {
                if (c1476rM2559D.f5151a) {
                    C1476r.m2605a(c1476rM2559D);
                }
                c1476rM2559D.f5151a = true;
                m2604I0(EnumC1474p.f5146k);
                C1476r.m2606b(c1476rM2559D);
            } catch (Throwable th) {
                C1476r.m2606b(c1476rM2559D);
                throw th;
            }
        } else if (iOrdinal == 2) {
            ((C1660a) ((C2974r) AbstractC2739D.m5297u(this)).getFocusOwner()).m3294a(8, true, false);
            AbstractC1461c.m2582q(this);
        }
        this.f5150x = null;
    }
}
