package p186q0;

import android.os.Build;
import android.view.View;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.LinkedHashMap;
import p010C.C0051g;
import p035H.C0654A0;
import p035H.C0751v;
import p044J.C0902d;
import p045J0.C0907c;
import p045J0.C0911g;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p068O1.C1122A;
import p079R.AbstractC1290h;
import p079R.AbstractC1302t;
import p087T.AbstractC1363k;
import p105Y1.C1485d;
import p107Z.C1505b;
import p107Z.C1506c;
import p107Z.C1507d;
import p107Z.C1509f;
import p110Z2.C1522a;
import p111a.AbstractC1541a;
import p112a0.AbstractC1570n;
import p112a0.AbstractC1580x;
import p112a0.C1549H;
import p112a0.C1555N;
import p112a0.C1574r;
import p112a0.InterfaceC1571o;
import p127d0.C2003b;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2350m;
import p177o0.C2656v;
import p177o0.InterfaceC2644j;
import p177o0.InterfaceC2657w;
import p177o0.InterfaceC2659y;
import p183p2.AbstractC2686a;
import p191r0.AbstractC2905H;
import p191r0.C2898D0;
import p191r0.C2900E0;
import p191r0.C2953g0;
import p191r0.C2959j0;
import p191r0.C2974r;
import p191r0.C2977s0;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: q0.Z */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2760Z extends AbstractC2747L implements InterfaceC2657w, InterfaceC2644j, InterfaceC2774g0 {

    /* JADX INFO: renamed from: L */
    public static final C1549H f9476L;

    /* JADX INFO: renamed from: M */
    public static final C2795r f9477M;

    /* JADX INFO: renamed from: N */
    public static final C2756V f9478N;

    /* JADX INFO: renamed from: O */
    public static final C2756V f9479O;

    /* JADX INFO: renamed from: B */
    public InterfaceC2659y f9481B;

    /* JADX INFO: renamed from: C */
    public LinkedHashMap f9482C;

    /* JADX INFO: renamed from: E */
    public float f9484E;

    /* JADX INFO: renamed from: F */
    public C1505b f9485F;

    /* JADX INFO: renamed from: G */
    public C2795r f9486G;

    /* JADX INFO: renamed from: J */
    public boolean f9489J;

    /* JADX INFO: renamed from: K */
    public InterfaceC2770e0 f9490K;

    /* JADX INFO: renamed from: s */
    public final C2736A f9491s;

    /* JADX INFO: renamed from: t */
    public AbstractC2760Z f9492t;

    /* JADX INFO: renamed from: u */
    public AbstractC2760Z f9493u;

    /* JADX INFO: renamed from: v */
    public boolean f9494v;

    /* JADX INFO: renamed from: w */
    public boolean f9495w;

    /* JADX INFO: renamed from: x */
    public InterfaceC3204c f9496x;

    /* JADX INFO: renamed from: y */
    public InterfaceC0906b f9497y;

    /* JADX INFO: renamed from: z */
    public EnumC0914j f9498z;

    /* JADX INFO: renamed from: A */
    public float f9480A = 0.8f;

    /* JADX INFO: renamed from: D */
    public long f9483D = 0;

    /* JADX INFO: renamed from: H */
    public final C0654A0 f9487H = new C0654A0(7, this);

    /* JADX INFO: renamed from: I */
    public final C2759Y f9488I = new C2759Y(this, 0);

    static {
        C1549H c1549h = new C1549H();
        c1549h.f5341j = 1.0f;
        c1549h.f5342k = 1.0f;
        c1549h.f5343l = 1.0f;
        long j4 = AbstractC1580x.f5411a;
        c1549h.f5344m = j4;
        c1549h.f5345n = j4;
        c1549h.f5347p = 8.0f;
        c1549h.f5348q = C1555N.f5372b;
        c1549h.f5349r = AbstractC1570n.f5392a;
        c1549h.f5351t = 9205357640488583168L;
        c1549h.f5352u = new C0907c(1.0f, 1.0f);
        c1549h.f5353v = EnumC0914j.f3546i;
        f9476L = c1549h;
        f9477M = new C2795r();
        f9478N = new C2756V(0);
        f9479O = new C2756V(1);
    }

    public AbstractC2760Z(C2736A c2736a) {
        this.f9491s = c2736a;
        this.f9497y = c2736a.f9335x;
        this.f9498z = c2736a.f9336y;
    }

    /* JADX INFO: renamed from: A0 */
    public final void m5363A0(InterfaceC1571o interfaceC1571o, C2003b c2003b) {
        InterfaceC1571o interfaceC1571o2;
        C2003b c2003b2;
        AbstractC1363k abstractC1363kM5370H0 = m5370H0(4);
        if (abstractC1363kM5370H0 == null) {
            mo5382T0(interfaceC1571o, c2003b);
            return;
        }
        C2736A c2736a = this.f9491s;
        c2736a.getClass();
        C2738C sharedDrawScope = ((C2974r) AbstractC2739D.m5298v(c2736a)).getSharedDrawScope();
        long jM6027V = AbstractC3457a.m6027V(this.f8987k);
        sharedDrawScope.getClass();
        C0902d c0902d = null;
        while (abstractC1363kM5370H0 != null) {
            if (abstractC1363kM5370H0 instanceof InterfaceC2783l) {
                interfaceC1571o2 = interfaceC1571o;
                c2003b2 = c2003b;
                sharedDrawScope.m5276d(interfaceC1571o2, jM6027V, this, (InterfaceC2783l) abstractC1363kM5370H0, c2003b2);
            } else {
                interfaceC1571o2 = interfaceC1571o;
                c2003b2 = c2003b;
                if ((abstractC1363kM5370H0.f4904k & 4) != 0 && (abstractC1363kM5370H0 instanceof AbstractC2779j)) {
                    int i4 = 0;
                    for (AbstractC1363k abstractC1363k = ((AbstractC2779j) abstractC1363kM5370H0).f9542w; abstractC1363k != null; abstractC1363k = abstractC1363k.f4907n) {
                        if ((abstractC1363k.f4904k & 4) != 0) {
                            i4++;
                            if (i4 == 1) {
                                abstractC1363kM5370H0 = abstractC1363k;
                            } else {
                                if (c0902d == null) {
                                    c0902d = new C0902d(new AbstractC1363k[16]);
                                }
                                if (abstractC1363kM5370H0 != null) {
                                    c0902d.m1675c(abstractC1363kM5370H0);
                                    abstractC1363kM5370H0 = null;
                                }
                                c0902d.m1675c(abstractC1363k);
                            }
                        }
                    }
                    if (i4 == 1) {
                    }
                }
                interfaceC1571o = interfaceC1571o2;
                c2003b = c2003b2;
            }
            abstractC1363kM5370H0 = AbstractC2739D.m5282f(c0902d);
            interfaceC1571o = interfaceC1571o2;
            c2003b = c2003b2;
        }
    }

    /* JADX INFO: renamed from: B0 */
    public abstract void mo5364B0();

    @Override // p177o0.InterfaceC2644j
    /* JADX INFO: renamed from: C */
    public final boolean mo5104C() {
        return mo5369G0().f4914u;
    }

    /* JADX INFO: renamed from: C0 */
    public final AbstractC2760Z m5365C0(AbstractC2760Z abstractC2760Z) {
        C2736A c2736aM5257q = abstractC2760Z.f9491s;
        C2736A c2736a = this.f9491s;
        if (c2736aM5257q == c2736a) {
            AbstractC1363k abstractC1363kMo5369G0 = abstractC2760Z.mo5369G0();
            AbstractC1363k abstractC1363k = mo5369G0().f4902i;
            if (!abstractC1363k.f4914u) {
                AbstractC2350m.m4566D("visitLocalAncestors called on an unattached node");
                throw null;
            }
            for (AbstractC1363k abstractC1363k2 = abstractC1363k.f4906m; abstractC1363k2 != null; abstractC1363k2 = abstractC1363k2.f4906m) {
                if ((abstractC1363k2.f4904k & 2) != 0 && abstractC1363k2 == abstractC1363kMo5369G0) {
                    return abstractC2760Z;
                }
            }
            return this;
        }
        while (c2736aM5257q.f9329r > c2736a.f9329r) {
            c2736aM5257q = c2736aM5257q.m5257q();
            AbstractC3284h.m5895b(c2736aM5257q);
        }
        C2736A c2736aM5257q2 = c2736a;
        while (c2736aM5257q2.f9329r > c2736aM5257q.f9329r) {
            c2736aM5257q2 = c2736aM5257q2.m5257q();
            AbstractC3284h.m5895b(c2736aM5257q2);
        }
        while (c2736aM5257q != c2736aM5257q2) {
            c2736aM5257q = c2736aM5257q.m5257q();
            c2736aM5257q2 = c2736aM5257q2.m5257q();
            if (c2736aM5257q == null || c2736aM5257q2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (c2736aM5257q2 != c2736a) {
            if (c2736aM5257q != abstractC2760Z.f9491s) {
                return (C2793q) c2736aM5257q.f9309C.f3043c;
            }
            return abstractC2760Z;
        }
        return this;
    }

    /* JADX INFO: renamed from: D0 */
    public final long m5366D0(long j4) {
        long j5 = this.f9483D;
        long jM5193e = AbstractC2686a.m5193e(C1506c.m2722d(j4) - ((int) (j5 >> 32)), C1506c.m2723e(j4) - ((int) (j5 & 4294967295L)));
        InterfaceC2770e0 interfaceC2770e0 = this.f9490K;
        return interfaceC2770e0 != null ? interfaceC2770e0.mo5411a(jM5193e, true) : jM5193e;
    }

    /* JADX INFO: renamed from: E0 */
    public abstract AbstractC2748M mo5367E0();

    /* JADX INFO: renamed from: F0 */
    public final long m5368F0() {
        return this.f9497y.mo1703S(this.f9491s.f9337z.mo5431c());
    }

    @Override // p177o0.InterfaceC2644j
    /* JADX INFO: renamed from: G */
    public final long mo5105G() {
        return this.f8987k;
    }

    /* JADX INFO: renamed from: G0 */
    public abstract AbstractC1363k mo5369G0();

    /* JADX INFO: renamed from: H0 */
    public final AbstractC1363k m5370H0(int i4) {
        boolean zM5403h = AbstractC2762a0.m5403h(i4);
        AbstractC1363k abstractC1363kMo5369G0 = mo5369G0();
        if (!zM5403h && (abstractC1363kMo5369G0 = abstractC1363kMo5369G0.f4906m) == null) {
            return null;
        }
        for (AbstractC1363k abstractC1363kM5371I0 = m5371I0(zM5403h); abstractC1363kM5371I0 != null && (abstractC1363kM5371I0.f4905l & i4) != 0; abstractC1363kM5371I0 = abstractC1363kM5371I0.f4907n) {
            if ((abstractC1363kM5371I0.f4904k & i4) != 0) {
                return abstractC1363kM5371I0;
            }
            if (abstractC1363kM5371I0 == abstractC1363kMo5369G0) {
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: I0 */
    public final AbstractC1363k m5371I0(boolean z4) {
        AbstractC1363k abstractC1363kMo5369G0;
        C0751v c0751v = this.f9491s.f9309C;
        if (((AbstractC2760Z) c0751v.f3044d) == this) {
            return (AbstractC1363k) c0751v.f3046f;
        }
        if (!z4) {
            AbstractC2760Z abstractC2760Z = this.f9493u;
            if (abstractC2760Z != null) {
                return abstractC2760Z.mo5369G0();
            }
            return null;
        }
        AbstractC2760Z abstractC2760Z2 = this.f9493u;
        if (abstractC2760Z2 == null || (abstractC1363kMo5369G0 = abstractC2760Z2.mo5369G0()) == null) {
            return null;
        }
        return abstractC1363kMo5369G0.f4907n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11, types: [T.k] */
    /* JADX WARN: Type inference failed for: r13v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [T.k] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [J.d] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [J.d] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX INFO: renamed from: J0 */
    public final void m5372J0(AbstractC1363k abstractC1363k, C2756V c2756v, long j4, C2789o c2789o, boolean z4, boolean z5) {
        if (abstractC1363k == null) {
            mo5374L0(c2756v, j4, c2789o, z4, z5);
            return;
        }
        c2789o.m5427c(abstractC1363k, -1.0f, z5, new C2757W(this, abstractC1363k, c2756v, j4, c2789o, z4, z5));
        AbstractC2760Z abstractC2760Z = abstractC1363k.f4909p;
        if (abstractC2760Z != null) {
            AbstractC1363k abstractC1363kM5371I0 = abstractC2760Z.m5371I0(AbstractC2762a0.m5403h(16));
            if (abstractC1363kM5371I0 != null && abstractC1363kM5371I0.f4914u) {
                AbstractC1363k abstractC1363k2 = abstractC1363kM5371I0.f4902i;
                if (!abstractC1363k2.f4914u) {
                    AbstractC2350m.m4566D("visitLocalDescendants called on an unattached node");
                    throw null;
                }
                if ((abstractC1363k2.f4905l & 16) != 0) {
                    while (abstractC1363k2 != null) {
                        if ((abstractC1363k2.f4904k & 16) != 0) {
                            ?? M5282f = abstractC1363k2;
                            ?? c0902d = 0;
                            while (M5282f != 0) {
                                if (M5282f instanceof InterfaceC2782k0) {
                                    if (((InterfaceC2782k0) M5282f).mo5407P()) {
                                        return;
                                    }
                                } else if ((M5282f.f4904k & 16) != 0 && (M5282f instanceof AbstractC2779j)) {
                                    AbstractC1363k abstractC1363k3 = ((AbstractC2779j) M5282f).f9542w;
                                    int i4 = 0;
                                    c0902d = c0902d;
                                    M5282f = M5282f;
                                    while (abstractC1363k3 != null) {
                                        if ((abstractC1363k3.f4904k & 16) != 0) {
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
                                        c0902d = c0902d;
                                        M5282f = M5282f;
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                M5282f = AbstractC2739D.m5282f(c0902d);
                            }
                        }
                        abstractC1363k2 = abstractC1363k2.f4907n;
                    }
                }
            }
            c2789o.f9556m = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e4, code lost:
    
        if (p186q0.AbstractC2739D.m5284h(r18.m5426b(), p186q0.AbstractC2739D.m5277a(r9, r20)) > 0) goto L55;
     */
    /* JADX INFO: renamed from: K0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5373K0(C2756V c2756v, long j4, C2789o c2789o, boolean z4, boolean z5) {
        InterfaceC2770e0 interfaceC2770e0;
        AbstractC1363k abstractC1363kM5370H0 = m5370H0(c2756v.m5362a());
        if (!AbstractC2686a.m5174D(j4) || ((interfaceC2770e0 = this.f9490K) != null && this.f9495w && !interfaceC2770e0.mo5417g(j4))) {
            if (z4) {
                float fM5393x0 = m5393x0(j4, m5368F0());
                if (Float.isInfinite(fM5393x0) || Float.isNaN(fM5393x0)) {
                    return;
                }
                if (c2789o.f9554k != AbstractC2350m.m4588q(c2789o)) {
                    if (AbstractC2739D.m5284h(c2789o.m5426b(), AbstractC2739D.m5277a(fM5393x0, false)) <= 0) {
                        return;
                    }
                }
                boolean z6 = false;
                if (abstractC1363kM5370H0 == null) {
                    mo5374L0(c2756v, j4, c2789o, z4, false);
                    return;
                } else {
                    c2789o.m5427c(abstractC1363kM5370H0, fM5393x0, false, new C2758X(this, abstractC1363kM5370H0, c2756v, j4, c2789o, z4, z6, fM5393x0, 0));
                    return;
                }
            }
            return;
        }
        if (abstractC1363kM5370H0 == null) {
            mo5374L0(c2756v, j4, c2789o, z4, z5);
            return;
        }
        float fM2722d = C1506c.m2722d(j4);
        float fM2723e = C1506c.m2723e(j4);
        if (fM2722d >= 0.0f && fM2723e >= 0.0f && fM2722d < m5083P() && fM2723e < ((int) (this.f8987k & 4294967295L))) {
            m5372J0(abstractC1363kM5370H0, c2756v, j4, c2789o, z4, z5);
            return;
        }
        float fM5393x1 = !z4 ? Float.POSITIVE_INFINITY : m5393x0(j4, m5368F0());
        if (!Float.isInfinite(fM5393x1) && !Float.isNaN(fM5393x1)) {
            if (c2789o.f9554k != AbstractC2350m.m4588q(c2789o)) {
            }
            c2789o.m5427c(abstractC1363kM5370H0, fM5393x1, z5, new C2758X(this, abstractC1363kM5370H0, c2756v, j4, c2789o, z4, z5, fM5393x1, 0));
            return;
        }
        m5386X0(abstractC1363kM5370H0, c2756v, j4, c2789o, z4, z5, fM5393x1);
    }

    /* JADX INFO: renamed from: L0 */
    public void mo5374L0(C2756V c2756v, long j4, C2789o c2789o, boolean z4, boolean z5) {
        AbstractC2760Z abstractC2760Z = this.f9492t;
        if (abstractC2760Z != null) {
            abstractC2760Z.m5373K0(c2756v, abstractC2760Z.m5366D0(j4), c2789o, z4, z5);
        }
    }

    /* JADX INFO: renamed from: M0 */
    public final void m5375M0() {
        InterfaceC2770e0 interfaceC2770e0 = this.f9490K;
        if (interfaceC2770e0 != null) {
            interfaceC2770e0.invalidate();
            return;
        }
        AbstractC2760Z abstractC2760Z = this.f9493u;
        if (abstractC2760Z != null) {
            abstractC2760Z.m5375M0();
        }
    }

    /* JADX INFO: renamed from: N0 */
    public final boolean m5376N0() {
        if (this.f9490K != null && this.f9480A <= 0.0f) {
            return true;
        }
        AbstractC2760Z abstractC2760Z = this.f9493u;
        if (abstractC2760Z != null) {
            return abstractC2760Z.m5376N0();
        }
        return false;
    }

    /* JADX INFO: renamed from: O0 */
    public final long m5377O0(InterfaceC2644j interfaceC2644j, long j4) {
        AbstractC2760Z abstractC2760Z;
        boolean z4 = interfaceC2644j instanceof C2656v;
        if (z4) {
            ((C2656v) interfaceC2644j).f9062i.f9432s.m5379Q0();
            return ((C2656v) interfaceC2644j).m5122a(this, j4 ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        C2656v c2656v = z4 ? (C2656v) interfaceC2644j : null;
        if (c2656v == null || (abstractC2760Z = c2656v.f9062i.f9432s) == null) {
            AbstractC3284h.m5896c(interfaceC2644j, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
            abstractC2760Z = (AbstractC2760Z) interfaceC2644j;
        }
        abstractC2760Z.m5379Q0();
        AbstractC2760Z abstractC2760ZM5365C0 = m5365C0(abstractC2760Z);
        while (abstractC2760Z != abstractC2760ZM5365C0) {
            j4 = abstractC2760Z.m5387Y0(j4);
            abstractC2760Z = abstractC2760Z.f9493u;
            AbstractC3284h.m5895b(abstractC2760Z);
        }
        return m5391v0(abstractC2760ZM5365C0, j4);
    }

    /* JADX INFO: renamed from: P0 */
    public final long m5378P0(long j4) {
        if (!mo5369G0().f4914u) {
            AbstractC2350m.m4566D("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        m5379Q0();
        for (AbstractC2760Z abstractC2760Z = this; abstractC2760Z != null; abstractC2760Z = abstractC2760Z.f9493u) {
            j4 = abstractC2760Z.m5387Y0(j4);
        }
        return j4;
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m5379Q0() {
        C2744I c2744i = this.f9491s.f9310D;
        int i4 = c2744i.f9400a.f9310D.f9402c;
        if (i4 == 3 || i4 == 4) {
            if (c2744i.f9417r.f9377D) {
                c2744i.m5325e(true);
            } else {
                c2744i.m5324d(true);
            }
        }
        if (i4 == 4) {
            C2742G c2742g = c2744i.f9418s;
            if (c2742g == null || !c2742g.f9356A) {
                c2744i.m5326f(true);
            } else {
                c2744i.m5327g(true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [T.k] */
    /* JADX WARN: Type inference failed for: r7v7, types: [T.k] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX INFO: renamed from: R0 */
    public final void m5380R0() {
        AbstractC1363k abstractC1363kMo5369G0;
        boolean zM5403h = AbstractC2762a0.m5403h(128);
        AbstractC1363k abstractC1363kM5371I0 = m5371I0(zM5403h);
        if (abstractC1363kM5371I0 == null || (abstractC1363kM5371I0.f4902i.f4905l & 128) == 0) {
            return;
        }
        AbstractC1290h abstractC1290hM2330c = AbstractC1302t.m2330c();
        InterfaceC3204c interfaceC3204cMo2270f = abstractC1290hM2330c != null ? abstractC1290hM2330c.mo2270f() : null;
        AbstractC1290h abstractC1290hM2331d = AbstractC1302t.m2331d(abstractC1290hM2330c);
        try {
            if (!zM5403h) {
                abstractC1363kMo5369G0 = mo5369G0().f4906m;
                if (abstractC1363kMo5369G0 == null) {
                }
                AbstractC1302t.m2333f(abstractC1290hM2330c, abstractC1290hM2331d, interfaceC3204cMo2270f);
            }
            abstractC1363kMo5369G0 = mo5369G0();
            for (AbstractC1363k abstractC1363kM5371I1 = m5371I0(zM5403h); abstractC1363kM5371I1 != null && (abstractC1363kM5371I1.f4905l & 128) != 0; abstractC1363kM5371I1 = abstractC1363kM5371I1.f4907n) {
                if ((abstractC1363kM5371I1.f4904k & 128) != 0) {
                    ?? M5282f = abstractC1363kM5371I1;
                    ?? c0902d = 0;
                    while (M5282f != 0) {
                        if (M5282f instanceof InterfaceC2796s) {
                            ((InterfaceC2796s) M5282f).mo5074n(this.f8987k);
                        } else if ((M5282f.f4904k & 128) != 0 && (M5282f instanceof AbstractC2779j)) {
                            AbstractC1363k abstractC1363k = ((AbstractC2779j) M5282f).f9542w;
                            int i4 = 0;
                            M5282f = M5282f;
                            c0902d = c0902d;
                            while (abstractC1363k != null) {
                                if ((abstractC1363k.f4904k & 128) != 0) {
                                    i4++;
                                    c0902d = c0902d;
                                    if (i4 == 1) {
                                        M5282f = abstractC1363k;
                                    } else {
                                        if (c0902d == 0) {
                                            c0902d = new C0902d(new AbstractC1363k[16]);
                                        }
                                        if (M5282f != 0) {
                                            c0902d.m1675c(M5282f);
                                            M5282f = 0;
                                        }
                                        c0902d.m1675c(abstractC1363k);
                                    }
                                }
                                abstractC1363k = abstractC1363k.f4907n;
                                M5282f = M5282f;
                                c0902d = c0902d;
                            }
                            if (i4 == 1) {
                            }
                        }
                        M5282f = AbstractC2739D.m5282f(c0902d);
                    }
                }
                if (abstractC1363kM5371I1 == abstractC1363kMo5369G0) {
                    break;
                }
            }
            AbstractC1302t.m2333f(abstractC1290hM2330c, abstractC1290hM2331d, interfaceC3204cMo2270f);
        } catch (Throwable th) {
            AbstractC1302t.m2333f(abstractC1290hM2330c, abstractC1290hM2331d, interfaceC3204cMo2270f);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [T.k] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [T.k] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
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
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX INFO: renamed from: S0 */
    public final void m5381S0() {
        boolean zM5403h = AbstractC2762a0.m5403h(128);
        AbstractC1363k abstractC1363kMo5369G0 = mo5369G0();
        if (!zM5403h && (abstractC1363kMo5369G0 = abstractC1363kMo5369G0.f4906m) == null) {
            return;
        }
        for (AbstractC1363k abstractC1363kM5371I0 = m5371I0(zM5403h); abstractC1363kM5371I0 != null && (abstractC1363kM5371I0.f4905l & 128) != 0; abstractC1363kM5371I0 = abstractC1363kM5371I0.f4907n) {
            if ((abstractC1363kM5371I0.f4904k & 128) != 0) {
                ?? M5282f = abstractC1363kM5371I0;
                ?? c0902d = 0;
                while (M5282f != 0) {
                    if (M5282f instanceof InterfaceC2796s) {
                        ((InterfaceC2796s) M5282f).mo5408Q(this);
                    } else if ((M5282f.f4904k & 128) != 0 && (M5282f instanceof AbstractC2779j)) {
                        AbstractC1363k abstractC1363k = ((AbstractC2779j) M5282f).f9542w;
                        int i4 = 0;
                        M5282f = M5282f;
                        c0902d = c0902d;
                        while (abstractC1363k != null) {
                            if ((abstractC1363k.f4904k & 128) != 0) {
                                i4++;
                                c0902d = c0902d;
                                if (i4 == 1) {
                                    M5282f = abstractC1363k;
                                } else {
                                    if (c0902d == 0) {
                                        c0902d = new C0902d(new AbstractC1363k[16]);
                                    }
                                    if (M5282f != 0) {
                                        c0902d.m1675c(M5282f);
                                        M5282f = 0;
                                    }
                                    c0902d.m1675c(abstractC1363k);
                                }
                            }
                            abstractC1363k = abstractC1363k.f4907n;
                            M5282f = M5282f;
                            c0902d = c0902d;
                        }
                        if (i4 == 1) {
                        }
                    }
                    M5282f = AbstractC2739D.m5282f(c0902d);
                }
            }
            if (abstractC1363kM5371I0 == abstractC1363kMo5369G0) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: T0 */
    public abstract void mo5382T0(InterfaceC1571o interfaceC1571o, C2003b c2003b);

    /* JADX INFO: renamed from: U0 */
    public final void m5383U0(long j4, float f, InterfaceC3204c interfaceC3204c) {
        m5388Z0(interfaceC3204c, false);
        if (!C0911g.m1714a(this.f9483D, j4)) {
            this.f9483D = j4;
            C2736A c2736a = this.f9491s;
            c2736a.f9310D.f9417r.m5317e0();
            InterfaceC2770e0 interfaceC2770e0 = this.f9490K;
            if (interfaceC2770e0 != null) {
                interfaceC2770e0.mo5415e(j4);
            } else {
                AbstractC2760Z abstractC2760Z = this.f9493u;
                if (abstractC2760Z != null) {
                    abstractC2760Z.m5375M0();
                }
            }
            AbstractC2747L.m5329s0(this);
            InterfaceC2772f0 interfaceC2772f0 = c2736a.f9328q;
            if (interfaceC2772f0 != null) {
                ((C2974r) interfaceC2772f0).m5678x(c2736a);
            }
        }
        this.f9484E = f;
        if (this.f9428o) {
            return;
        }
        m5331b0(new C2780j0(mo5337j0(), this));
    }

    /* JADX INFO: renamed from: V0 */
    public final void m5384V0(C1505b c1505b, boolean z4, boolean z5) {
        InterfaceC2770e0 interfaceC2770e0 = this.f9490K;
        if (interfaceC2770e0 != null) {
            if (this.f9495w) {
                if (z5) {
                    long jM5368F0 = m5368F0();
                    float fM2739d = C1509f.m2739d(jM5368F0) / 2.0f;
                    float fM2737b = C1509f.m2737b(jM5368F0) / 2.0f;
                    long j4 = this.f8987k;
                    c1505b.m2717a(-fM2739d, -fM2737b, ((int) (j4 >> 32)) + fM2739d, ((int) (j4 & 4294967295L)) + fM2737b);
                } else if (z4) {
                    long j5 = this.f8987k;
                    c1505b.m2717a(0.0f, 0.0f, (int) (j5 >> 32), (int) (j5 & 4294967295L));
                }
                if (c1505b.m2718b()) {
                    return;
                }
            }
            interfaceC2770e0.mo5418h(c1505b, false);
        }
        long j6 = this.f9483D;
        float f = (int) (j6 >> 32);
        c1505b.f5250a += f;
        c1505b.f5252c += f;
        float f4 = (int) (j6 & 4294967295L);
        c1505b.f5251b += f4;
        c1505b.f5253d += f4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [T.k] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [T.k] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX INFO: renamed from: W0 */
    public final void m5385W0(InterfaceC2659y interfaceC2659y) {
        AbstractC2760Z abstractC2760Z;
        InterfaceC2659y interfaceC2659y2 = this.f9481B;
        if (interfaceC2659y != interfaceC2659y2) {
            this.f9481B = interfaceC2659y;
            C2736A c2736a = this.f9491s;
            if (interfaceC2659y2 == null || interfaceC2659y.getWidth() != interfaceC2659y2.getWidth() || interfaceC2659y.getHeight() != interfaceC2659y2.getHeight()) {
                int width = interfaceC2659y.getWidth();
                int height = interfaceC2659y.getHeight();
                InterfaceC2770e0 interfaceC2770e0 = this.f9490K;
                if (interfaceC2770e0 != null) {
                    interfaceC2770e0.mo5412b(AbstractC3457a.m6040e(width, height));
                } else if (c2736a.m5228D() && (abstractC2760Z = this.f9493u) != null) {
                    abstractC2760Z.m5375M0();
                }
                m5086W(AbstractC3457a.m6040e(width, height));
                if (this.f9496x != null) {
                    m5389a1(false);
                }
                boolean zM5403h = AbstractC2762a0.m5403h(4);
                AbstractC1363k abstractC1363kMo5369G0 = mo5369G0();
                if (zM5403h || (abstractC1363kMo5369G0 = abstractC1363kMo5369G0.f4906m) != null) {
                    for (AbstractC1363k abstractC1363kM5371I0 = m5371I0(zM5403h); abstractC1363kM5371I0 != null && (abstractC1363kM5371I0.f4905l & 4) != 0; abstractC1363kM5371I0 = abstractC1363kM5371I0.f4907n) {
                        if ((abstractC1363kM5371I0.f4904k & 4) != 0) {
                            ?? M5282f = abstractC1363kM5371I0;
                            ?? c0902d = 0;
                            while (M5282f != 0) {
                                if (M5282f instanceof InterfaceC2783l) {
                                    ((InterfaceC2783l) M5282f).mo2547g0();
                                } else if ((M5282f.f4904k & 4) != 0 && (M5282f instanceof AbstractC2779j)) {
                                    AbstractC1363k abstractC1363k = ((AbstractC2779j) M5282f).f9542w;
                                    int i4 = 0;
                                    M5282f = M5282f;
                                    c0902d = c0902d;
                                    while (abstractC1363k != null) {
                                        if ((abstractC1363k.f4904k & 4) != 0) {
                                            i4++;
                                            c0902d = c0902d;
                                            if (i4 == 1) {
                                                M5282f = abstractC1363k;
                                            } else {
                                                if (c0902d == 0) {
                                                    c0902d = new C0902d(new AbstractC1363k[16]);
                                                }
                                                if (M5282f != 0) {
                                                    c0902d.m1675c(M5282f);
                                                    M5282f = 0;
                                                }
                                                c0902d.m1675c(abstractC1363k);
                                            }
                                        }
                                        abstractC1363k = abstractC1363k.f4907n;
                                        M5282f = M5282f;
                                        c0902d = c0902d;
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                M5282f = AbstractC2739D.m5282f(c0902d);
                            }
                        }
                        if (abstractC1363kM5371I0 == abstractC1363kMo5369G0) {
                            break;
                        }
                    }
                }
                InterfaceC2772f0 interfaceC2772f0 = c2736a.f9328q;
                if (interfaceC2772f0 != null) {
                    ((C2974r) interfaceC2772f0).m5678x(c2736a);
                }
            }
            LinkedHashMap linkedHashMap = this.f9482C;
            if (((linkedHashMap == null || linkedHashMap.isEmpty()) && interfaceC2659y.mo5112b().isEmpty()) || AbstractC3284h.m5894a(interfaceC2659y.mo5112b(), this.f9482C)) {
                return;
            }
            c2736a.f9310D.f9417r.f9374A.m5272f();
            LinkedHashMap linkedHashMap2 = this.f9482C;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.f9482C = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(interfaceC2659y.mo5112b());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T.k] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [T.k] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX INFO: renamed from: X0 */
    public final void m5386X0(AbstractC1363k abstractC1363k, C2756V c2756v, long j4, C2789o c2789o, boolean z4, boolean z5, float f) {
        boolean z6;
        if (abstractC1363k == null) {
            mo5374L0(c2756v, j4, c2789o, z4, z5);
            return;
        }
        switch (c2756v.f9457a) {
            case 0:
                ?? M5282f = abstractC1363k;
                ?? c0902d = 0;
                while (true) {
                    int i4 = 0;
                    if (M5282f == 0) {
                        z6 = false;
                    } else {
                        if (M5282f instanceof InterfaceC2782k0) {
                            if (((InterfaceC2782k0) M5282f).mo5410j0()) {
                                z6 = true;
                            }
                            break;
                        } else if ((M5282f.f4904k & 16) != 0 && (M5282f instanceof AbstractC2779j)) {
                            AbstractC1363k abstractC1363k2 = ((AbstractC2779j) M5282f).f9542w;
                            M5282f = M5282f;
                            c0902d = c0902d;
                            while (abstractC1363k2 != null) {
                                if ((abstractC1363k2.f4904k & 16) != 0) {
                                    i4++;
                                    c0902d = c0902d;
                                    if (i4 == 1) {
                                        M5282f = abstractC1363k2;
                                    } else {
                                        if (c0902d == 0) {
                                            c0902d = new C0902d(new AbstractC1363k[16]);
                                        }
                                        if (M5282f != 0) {
                                            c0902d.m1675c(M5282f);
                                            M5282f = 0;
                                        }
                                        c0902d.m1675c(abstractC1363k2);
                                    }
                                }
                                abstractC1363k2 = abstractC1363k2.f4907n;
                                M5282f = M5282f;
                                c0902d = c0902d;
                            }
                            if (i4 == 1) {
                            }
                        }
                        M5282f = AbstractC2739D.m5282f(c0902d);
                    }
                    break;
                }
                break;
            default:
                z6 = false;
                break;
        }
        if (!z6) {
            m5386X0(AbstractC2739D.m5281e(abstractC1363k, c2756v.m5362a()), c2756v, j4, c2789o, z4, z5, f);
            return;
        }
        C2758X c2758x = new C2758X(this, abstractC1363k, c2756v, j4, c2789o, z4, z5, f, 1);
        if (c2789o.f9554k == AbstractC2350m.m4588q(c2789o)) {
            c2789o.m5427c(abstractC1363k, f, z5, c2758x);
            if (c2789o.f9554k + 1 == AbstractC2350m.m4588q(c2789o)) {
                c2789o.m5428d();
                return;
            }
            return;
        }
        long jM5426b = c2789o.m5426b();
        int i5 = c2789o.f9554k;
        c2789o.f9554k = AbstractC2350m.m4588q(c2789o);
        c2789o.m5427c(abstractC1363k, f, z5, c2758x);
        if (c2789o.f9554k + 1 < AbstractC2350m.m4588q(c2789o) && AbstractC2739D.m5284h(jM5426b, c2789o.m5426b()) > 0) {
            int i6 = c2789o.f9554k + 1;
            int i7 = i5 + 1;
            Object[] objArr = c2789o.f9552i;
            AbstractC2348k.m4533o0(objArr, objArr, i7, i6, c2789o.f9555l);
            long[] jArr = c2789o.f9553j;
            System.arraycopy(jArr, i6, jArr, i7, c2789o.f9555l - i6);
            c2789o.f9554k = ((c2789o.f9555l + i5) - c2789o.f9554k) - 1;
        }
        c2789o.m5428d();
        c2789o.f9554k = i5;
    }

    /* JADX INFO: renamed from: Y0 */
    public final long m5387Y0(long j4) {
        InterfaceC2770e0 interfaceC2770e0 = this.f9490K;
        if (interfaceC2770e0 != null) {
            j4 = interfaceC2770e0.mo5411a(j4, false);
        }
        long j5 = this.f9483D;
        return AbstractC2686a.m5193e(C1506c.m2722d(j4) + ((int) (j5 >> 32)), C1506c.m2723e(j4) + ((int) (j5 & 4294967295L)));
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00af  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cd  */
    /* JADX INFO: renamed from: Z0 */
    public final void m5388Z0(InterfaceC3204c interfaceC3204c, boolean z4) {
        InterfaceC2772f0 interfaceC2772f0;
        Reference referencePoll;
        Object obj;
        C2953g0 c2900e0;
        C2736A c2736a = this.f9491s;
        boolean z5 = (!z4 && this.f9496x == interfaceC3204c && AbstractC3284h.m5894a(this.f9497y, c2736a.f9335x) && this.f9498z == c2736a.f9336y) ? false : true;
        this.f9497y = c2736a.f9335x;
        this.f9498z = c2736a.f9336y;
        boolean zM5227C = c2736a.m5227C();
        C2759Y c2759y = this.f9488I;
        if (!zM5227C || interfaceC3204c == null) {
            this.f9496x = null;
            InterfaceC2770e0 interfaceC2770e0 = this.f9490K;
            if (interfaceC2770e0 != null) {
                interfaceC2770e0.destroy();
                c2736a.f9313G = true;
                c2759y.mo135a();
                if (mo5369G0().f4914u && (interfaceC2772f0 = c2736a.f9328q) != null) {
                    ((C2974r) interfaceC2772f0).m5678x(c2736a);
                }
            }
            this.f9490K = null;
            this.f9489J = false;
            return;
        }
        this.f9496x = interfaceC3204c;
        if (this.f9490K != null) {
            if (z5) {
                m5389a1(true);
                return;
            }
            return;
        }
        C2974r c2974r = (C2974r) AbstractC2739D.m5298v(c2736a);
        C1522a c1522a = c2974r.f10246v0;
        C0902d c0902d = (C0902d) c1522a.f5312j;
        do {
            referencePoll = ((ReferenceQueue) c1522a.f5313k).poll();
            if (referencePoll != null) {
                ((C0902d) c1522a.f5312j).m1686n(referencePoll);
            }
        } while (referencePoll != null);
        do {
            if (!c0902d.m1685m()) {
                obj = null;
                break;
            }
            obj = ((Reference) c0902d.m1687o(c0902d.f3519k - 1)).get();
        } while (obj == null);
        InterfaceC2770e0 c2898d0 = (InterfaceC2770e0) obj;
        C0654A0 c0654a0 = this.f9487H;
        if (c2898d0 != null) {
            c2898d0.mo5413c(c0654a0, c2759y);
        } else if (c2974r.isHardwareAccelerated() && Build.VERSION.SDK_INT != 28) {
            c2898d0 = new C2959j0(c2974r.getGraphicsContext().mo120t(), c2974r.getGraphicsContext(), c2974r, c0654a0, c2759y);
        } else if (c2974r.isHardwareAccelerated() && c2974r.f10211a0) {
            try {
                c2898d0 = new C2977s0(c2974r, c0654a0, c2759y);
            } catch (Throwable unused) {
                c2974r.f10211a0 = false;
                if (c2974r.f10199L == null) {
                    if (!C2898D0.f9921A) {
                        AbstractC2905H.m5578t(new View(c2974r.getContext()));
                    }
                    if (C2898D0.f9922B) {
                        c2900e0 = new C2953g0(c2974r.getContext());
                    } else {
                        c2900e0 = new C2900E0(c2974r.getContext());
                    }
                    c2974r.f10199L = c2900e0;
                    c2974r.addView(c2900e0, -1);
                }
                C2953g0 c2953g0 = c2974r.f10199L;
                AbstractC3284h.m5895b(c2953g0);
                c2898d0 = new C2898D0(c2974r, c2953g0, c0654a0, c2759y);
            }
        } else {
            if (c2974r.f10199L == null) {
                if (!C2898D0.f9921A) {
                    AbstractC2905H.m5578t(new View(c2974r.getContext()));
                }
                if (C2898D0.f9922B) {
                    c2900e0 = new C2953g0(c2974r.getContext());
                } else {
                    c2900e0 = new C2900E0(c2974r.getContext());
                }
                c2974r.f10199L = c2900e0;
                c2974r.addView(c2900e0, -1);
            }
            C2953g0 c2953g1 = c2974r.f10199L;
            AbstractC3284h.m5895b(c2953g1);
            c2898d0 = new C2898D0(c2974r, c2953g1, c0654a0, c2759y);
        }
        c2898d0.mo5412b(this.f8987k);
        c2898d0.mo5415e(this.f9483D);
        this.f9490K = c2898d0;
        m5389a1(true);
        c2736a.f9313G = true;
        c2759y.mo135a();
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: a */
    public final float mo1705a() {
        return this.f9491s.f9335x.mo1705a();
    }

    /* JADX INFO: renamed from: a1 */
    public final void m5389a1(boolean z4) {
        InterfaceC2772f0 interfaceC2772f0;
        InterfaceC2770e0 interfaceC2770e0 = this.f9490K;
        if (interfaceC2770e0 == null) {
            if (this.f9496x == null) {
                return;
            }
            AbstractC2350m.m4566D("null layer with a non-null layerBlock");
            throw null;
        }
        InterfaceC3204c interfaceC3204c = this.f9496x;
        if (interfaceC3204c == null) {
            AbstractC2350m.m4567E("updateLayerParameters requires a non-null layerBlock");
            throw null;
        }
        C1549H c1549h = f9476L;
        c1549h.m2861f(1.0f);
        c1549h.m2862h(1.0f);
        c1549h.m2858b(1.0f);
        long j4 = AbstractC1580x.f5411a;
        if (!C1574r.m2987c(c1549h.f5344m, j4)) {
            c1549h.f5340i |= 64;
            c1549h.f5344m = j4;
        }
        if (!C1574r.m2987c(c1549h.f5345n, j4)) {
            c1549h.f5340i |= 128;
            c1549h.f5345n = j4;
        }
        c1549h.m2860e(0.0f);
        c1549h.m2859d(8.0f);
        c1549h.m2863i(C1555N.f5372b);
        C1485d c1485d = AbstractC1570n.f5392a;
        if (!AbstractC3284h.m5894a(c1549h.f5349r, c1485d)) {
            c1549h.f5340i |= 8192;
            c1549h.f5349r = c1485d;
        }
        if (c1549h.f5350s) {
            c1549h.f5340i |= 16384;
            c1549h.f5350s = false;
        }
        c1549h.f5351t = 9205357640488583168L;
        c1549h.f5354w = null;
        c1549h.f5340i = 0;
        C2736A c2736a = this.f9491s;
        c1549h.f5352u = c2736a.f9335x;
        c1549h.f5353v = c2736a.f9336y;
        c1549h.f5351t = AbstractC3457a.m6027V(this.f8987k);
        ((C2974r) AbstractC2739D.m5298v(c2736a)).getSnapshotObserver().m5420a(this, C2765c.f9506n, new C0051g(24, interfaceC3204c));
        C2795r c2795r = this.f9486G;
        if (c2795r == null) {
            c2795r = new C2795r();
            this.f9486G = c2795r;
        }
        c2795r.f9564a = c1549h.f5341j;
        c2795r.f9565b = c1549h.f5342k;
        c2795r.f9566c = c1549h.f5346o;
        c2795r.f9567d = c1549h.f5347p;
        c2795r.f9568e = c1549h.f5348q;
        interfaceC2770e0.mo5414d(c1549h);
        this.f9495w = c1549h.f5350s;
        this.f9480A = c1549h.f5343l;
        if (!z4 || (interfaceC2772f0 = c2736a.f9328q) == null) {
            return;
        }
        ((C2974r) interfaceC2772f0).m5678x(c2736a);
    }

    @Override // p177o0.InterfaceC2644j
    /* JADX INFO: renamed from: e */
    public final long mo5106e(long j4) {
        long jM5378P0 = m5378P0(j4);
        C2974r c2974r = (C2974r) AbstractC2739D.m5298v(this.f9491s);
        c2974r.m5660B();
        return AbstractC1570n.m2969j(c2974r.f10206S, jM5378P0);
    }

    @Override // p186q0.AbstractC2747L
    /* JADX INFO: renamed from: e0 */
    public final AbstractC2747L mo5333e0() {
        return this.f9492t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [T.k] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [T.k] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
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
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // p177o0.AbstractC2624G, p177o0.InterfaceC2657w
    /* JADX INFO: renamed from: f */
    public final Object mo5088f() {
        C2736A c2736a = this.f9491s;
        if (!c2736a.f9309C.m1494f(64)) {
            return null;
        }
        mo5369G0();
        Object objMo5409f0 = null;
        for (AbstractC1363k abstractC1363k = (C2788n0) c2736a.f9309C.f3045e; abstractC1363k != null; abstractC1363k = abstractC1363k.f4906m) {
            if ((abstractC1363k.f4904k & 64) != 0) {
                ?? M5282f = abstractC1363k;
                ?? c0902d = 0;
                while (M5282f != 0) {
                    if (M5282f instanceof InterfaceC2778i0) {
                        objMo5409f0 = ((InterfaceC2778i0) M5282f).mo5409f0(objMo5409f0);
                    } else if ((M5282f.f4904k & 64) != 0 && (M5282f instanceof AbstractC2779j)) {
                        AbstractC1363k abstractC1363k2 = ((AbstractC2779j) M5282f).f9542w;
                        int i4 = 0;
                        M5282f = M5282f;
                        c0902d = c0902d;
                        while (abstractC1363k2 != null) {
                            if ((abstractC1363k2.f4904k & 64) != 0) {
                                i4++;
                                c0902d = c0902d;
                                if (i4 == 1) {
                                    M5282f = abstractC1363k2;
                                } else {
                                    if (c0902d == 0) {
                                        c0902d = new C0902d(new AbstractC1363k[16]);
                                    }
                                    if (M5282f != 0) {
                                        c0902d.m1675c(M5282f);
                                        M5282f = 0;
                                    }
                                    c0902d.m1675c(abstractC1363k2);
                                }
                            }
                            abstractC1363k2 = abstractC1363k2.f4907n;
                            M5282f = M5282f;
                            c0902d = c0902d;
                        }
                        if (i4 == 1) {
                        }
                    }
                    M5282f = AbstractC2739D.m5282f(c0902d);
                }
            }
        }
        return objMo5409f0;
    }

    @Override // p186q0.AbstractC2747L
    /* JADX INFO: renamed from: f0 */
    public final InterfaceC2644j mo5334f0() {
        return this;
    }

    @Override // p186q0.AbstractC2747L
    /* JADX INFO: renamed from: g0 */
    public final boolean mo5335g0() {
        return this.f9481B != null;
    }

    @Override // p177o0.InterfaceC2660z
    public final EnumC0914j getLayoutDirection() {
        return this.f9491s.f9336y;
    }

    @Override // p177o0.InterfaceC2644j
    /* JADX INFO: renamed from: h */
    public final InterfaceC2644j mo5107h() {
        if (mo5369G0().f4914u) {
            m5379Q0();
            return ((AbstractC2760Z) this.f9491s.f9309C.f3044d).f9493u;
        }
        AbstractC2350m.m4566D("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    @Override // p186q0.AbstractC2747L
    /* JADX INFO: renamed from: i0 */
    public final C2736A mo5336i0() {
        return this.f9491s;
    }

    @Override // p177o0.InterfaceC2644j
    /* JADX INFO: renamed from: j */
    public final C1507d mo5108j(InterfaceC2644j interfaceC2644j, boolean z4) {
        AbstractC2760Z abstractC2760Z;
        if (!mo5369G0().f4914u) {
            AbstractC2350m.m4566D("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        if (!interfaceC2644j.mo5104C()) {
            AbstractC2350m.m4566D("LayoutCoordinates " + interfaceC2644j + " is not attached!");
            throw null;
        }
        C2656v c2656v = interfaceC2644j instanceof C2656v ? (C2656v) interfaceC2644j : null;
        if (c2656v == null || (abstractC2760Z = c2656v.f9062i.f9432s) == null) {
            abstractC2760Z = (AbstractC2760Z) interfaceC2644j;
        }
        abstractC2760Z.m5379Q0();
        AbstractC2760Z abstractC2760ZM5365C0 = m5365C0(abstractC2760Z);
        C1505b c1505b = this.f9485F;
        if (c1505b == null) {
            c1505b = new C1505b();
            c1505b.f5250a = 0.0f;
            c1505b.f5251b = 0.0f;
            c1505b.f5252c = 0.0f;
            c1505b.f5253d = 0.0f;
            this.f9485F = c1505b;
        }
        c1505b.f5250a = 0.0f;
        c1505b.f5251b = 0.0f;
        c1505b.f5252c = (int) (interfaceC2644j.mo5105G() >> 32);
        c1505b.f5253d = (int) (interfaceC2644j.mo5105G() & 4294967295L);
        while (abstractC2760Z != abstractC2760ZM5365C0) {
            abstractC2760Z.m5384V0(c1505b, z4, false);
            if (c1505b.m2718b()) {
                return C1507d.f5255e;
            }
            abstractC2760Z = abstractC2760Z.f9493u;
            AbstractC3284h.m5895b(abstractC2760Z);
        }
        m5390u0(abstractC2760ZM5365C0, c1505b, z4);
        return new C1507d(c1505b.f5250a, c1505b.f5251b, c1505b.f5252c, c1505b.f5253d);
    }

    @Override // p186q0.AbstractC2747L
    /* JADX INFO: renamed from: j0 */
    public final InterfaceC2659y mo5337j0() {
        InterfaceC2659y interfaceC2659y = this.f9481B;
        if (interfaceC2659y != null) {
            return interfaceC2659y;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: k */
    public final float mo1707k() {
        return this.f9491s.f9335x.mo1707k();
    }

    @Override // p186q0.AbstractC2747L
    /* JADX INFO: renamed from: q0 */
    public final AbstractC2747L mo5338q0() {
        return this.f9493u;
    }

    @Override // p186q0.AbstractC2747L
    /* JADX INFO: renamed from: r0 */
    public final long mo5339r0() {
        return this.f9483D;
    }

    @Override // p186q0.InterfaceC2774g0
    /* JADX INFO: renamed from: s */
    public final boolean mo5259s() {
        return (this.f9490K == null || this.f9494v || !this.f9491s.m5227C()) ? false : true;
    }

    @Override // p186q0.AbstractC2747L
    /* JADX INFO: renamed from: t0 */
    public final void mo5340t0() {
        mo5085T(this.f9483D, this.f9484E, this.f9496x);
    }

    /* JADX INFO: renamed from: u0 */
    public final void m5390u0(AbstractC2760Z abstractC2760Z, C1505b c1505b, boolean z4) {
        if (abstractC2760Z == this) {
            return;
        }
        AbstractC2760Z abstractC2760Z2 = this.f9493u;
        if (abstractC2760Z2 != null) {
            abstractC2760Z2.m5390u0(abstractC2760Z, c1505b, z4);
        }
        long j4 = this.f9483D;
        float f = (int) (j4 >> 32);
        c1505b.f5250a -= f;
        c1505b.f5252c -= f;
        float f4 = (int) (j4 & 4294967295L);
        c1505b.f5251b -= f4;
        c1505b.f5253d -= f4;
        InterfaceC2770e0 interfaceC2770e0 = this.f9490K;
        if (interfaceC2770e0 != null) {
            interfaceC2770e0.mo5418h(c1505b, true);
            if (this.f9495w && z4) {
                long j5 = this.f8987k;
                c1505b.m2717a(0.0f, 0.0f, (int) (j5 >> 32), (int) (j5 & 4294967295L));
            }
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final long m5391v0(AbstractC2760Z abstractC2760Z, long j4) {
        if (abstractC2760Z == this) {
            return j4;
        }
        AbstractC2760Z abstractC2760Z2 = this.f9493u;
        return (abstractC2760Z2 == null || AbstractC3284h.m5894a(abstractC2760Z, abstractC2760Z2)) ? m5366D0(j4) : m5366D0(abstractC2760Z2.m5391v0(abstractC2760Z, j4));
    }

    /* JADX INFO: renamed from: w0 */
    public final long m5392w0(long j4) {
        return AbstractC1541a.m2831k(Math.max(0.0f, (C1509f.m2739d(j4) - m5083P()) / 2.0f), Math.max(0.0f, (C1509f.m2737b(j4) - ((int) (this.f8987k & 4294967295L))) / 2.0f));
    }

    /* JADX INFO: renamed from: x0 */
    public final float m5393x0(long j4, long j5) {
        if (m5083P() >= C1509f.m2739d(j5) && ((int) (this.f8987k & 4294967295L)) >= C1509f.m2737b(j5)) {
            return Float.POSITIVE_INFINITY;
        }
        long jM5392w0 = m5392w0(j5);
        float fM2739d = C1509f.m2739d(jM5392w0);
        float fM2737b = C1509f.m2737b(jM5392w0);
        float fM2722d = C1506c.m2722d(j4);
        float fMax = Math.max(0.0f, fM2722d < 0.0f ? -fM2722d : fM2722d - m5083P());
        float fM2723e = C1506c.m2723e(j4);
        long jM5193e = AbstractC2686a.m5193e(fMax, Math.max(0.0f, fM2723e < 0.0f ? -fM2723e : fM2723e - ((int) (this.f8987k & 4294967295L))));
        if ((fM2739d <= 0.0f && fM2737b <= 0.0f) || C1506c.m2722d(jM5193e) > fM2739d || C1506c.m2723e(jM5193e) > fM2737b) {
            return Float.POSITIVE_INFINITY;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jM5193e >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM5193e & 4294967295L));
        return (fIntBitsToFloat2 * fIntBitsToFloat2) + (fIntBitsToFloat * fIntBitsToFloat);
    }

    /* JADX INFO: renamed from: y0 */
    public final void m5394y0(InterfaceC1571o interfaceC1571o, C2003b c2003b) {
        InterfaceC2770e0 interfaceC2770e0 = this.f9490K;
        if (interfaceC2770e0 != null) {
            interfaceC2770e0.mo5419i(interfaceC1571o, c2003b);
            return;
        }
        long j4 = this.f9483D;
        float f = (int) (j4 >> 32);
        float f4 = (int) (j4 & 4294967295L);
        interfaceC1571o.mo2938j(f, f4);
        m5363A0(interfaceC1571o, c2003b);
        interfaceC1571o.mo2938j(-f, -f4);
    }

    /* JADX INFO: renamed from: z0 */
    public final void m5395z0(InterfaceC1571o interfaceC1571o, C1122A c1122a) {
        long j4 = this.f8987k;
        interfaceC1571o.getClass();
        interfaceC1571o.mo2930a(0.5f, 0.5f, ((int) (j4 >> 32)) - 0.5f, ((int) (j4 & 4294967295L)) - 0.5f, c1122a);
    }
}
