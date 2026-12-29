package p186q0;

import android.graphics.Paint;
import p035H.C0751v;
import p044J.C0902d;
import p068O1.C1122A;
import p087T.AbstractC1363k;
import p112a0.AbstractC1570n;
import p112a0.C1574r;
import p112a0.InterfaceC1571o;
import p127d0.C2003b;
import p177o0.AbstractC2624G;
import p177o0.C2643i;
import p183p2.AbstractC2686a;
import p191r0.C2974r;
import p211v3.InterfaceC3204c;
import p213w0.C3248i;

/* JADX INFO: renamed from: q0.q */
/* JADX INFO: loaded from: classes.dex */
public final class C2793q extends AbstractC2760Z {

    /* JADX INFO: renamed from: R */
    public static final C1122A f9561R;

    /* JADX INFO: renamed from: P */
    public final C2788n0 f9562P;

    /* JADX INFO: renamed from: Q */
    public C2791p f9563Q;

    static {
        C1122A c1122aM2963c = AbstractC1570n.m2963c();
        c1122aM2963c.m2008e(C1574r.f5400d);
        ((Paint) c1122aM2963c.f4139b).setStrokeWidth(1.0f);
        c1122aM2963c.m2013j(1);
        f9561R = c1122aM2963c;
    }

    public C2793q(C2736A c2736a) {
        super(c2736a);
        C2788n0 c2788n0 = new C2788n0();
        c2788n0.f4905l = 0;
        this.f9562P = c2788n0;
        c2788n0.f4909p = this;
        this.f9563Q = c2736a.f9322k != null ? new C2791p(this) : null;
    }

    @Override // p186q0.AbstractC2760Z
    /* JADX INFO: renamed from: B0 */
    public final void mo5364B0() {
        if (this.f9563Q == null) {
            this.f9563Q = new C2791p(this);
        }
    }

    @Override // p186q0.AbstractC2760Z
    /* JADX INFO: renamed from: E0 */
    public final AbstractC2748M mo5367E0() {
        return this.f9563Q;
    }

    @Override // p186q0.AbstractC2760Z
    /* JADX INFO: renamed from: G0 */
    public final AbstractC1363k mo5369G0() {
        return this.f9562P;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00b9 A[PHI: r9
      0x00b9: PHI (r9v3 q0.o) = (r9v2 q0.o), (r9v4 q0.o), (r9v4 q0.o), (r9v4 q0.o) binds: [B:37:0x006f, B:43:0x00a5, B:45:0x00ae, B:48:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x00be A[LOOP:0: B:36:0x0067->B:52:0x00be, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x00c1 A[SYNTHETIC] */
    @Override // p186q0.AbstractC2760Z
    /* JADX INFO: renamed from: L0 */
    public final void mo5374L0(C2756V c2756v, long j4, C2789o c2789o, boolean z4, boolean z5) {
        boolean z6;
        boolean z7;
        InterfaceC2770e0 interfaceC2770e0;
        long j5 = j4;
        C2789o c2789o2 = c2789o;
        int i4 = c2756v.f9457a;
        boolean z8 = false;
        C2736A c2736a = this.f9491s;
        switch (i4) {
            case 0:
                z6 = true;
                break;
            default:
                C3248i c3248iM5254n = c2736a.m5254n();
                z6 = !(c3248iM5254n != null && c3248iM5254n.f11033k);
                break;
        }
        if (z6) {
            if (AbstractC2686a.m5174D(j5) && ((interfaceC2770e0 = this.f9490K) == null || !this.f9495w || interfaceC2770e0.mo5417g(j5))) {
                z7 = z5;
            } else {
                if (z4) {
                    float fM5393x0 = m5393x0(j5, m5368F0());
                    if (!Float.isInfinite(fM5393x0) && !Float.isNaN(fM5393x0)) {
                        z7 = false;
                    }
                }
                z7 = z5;
            }
            z8 = true;
        } else {
            z7 = z5;
        }
        if (z8) {
            int i5 = c2789o2.f9554k;
            C0902d c0902dM5260t = c2736a.m5260t();
            int i6 = c0902dM5260t.f3519k;
            if (i6 > 0) {
                Object[] objArr = c0902dM5260t.f3517i;
                int i7 = i6 - 1;
                while (true) {
                    C2736A c2736a2 = (C2736A) objArr[i7];
                    if (c2736a2.m5228D()) {
                        switch (c2756v.f9457a) {
                            case 0:
                                c2736a2.m5262v(j5, c2789o2, z4, z7);
                                break;
                            default:
                                C0751v c0751v = c2736a2.f9309C;
                                ((AbstractC2760Z) c0751v.f3044d).m5373K0(AbstractC2760Z.f9479O, ((AbstractC2760Z) c0751v.f3044d).m5366D0(j5), c2789o2, true, z7);
                                c2789o2 = c2789o;
                                break;
                        }
                        long jM5426b = c2789o2.m5426b();
                        if (Float.intBitsToFloat((int) (jM5426b >> 32)) >= 0.0f || ((int) (jM5426b & 4294967295L)) == 0) {
                            i7--;
                            if (i7 >= 0) {
                                j5 = j4;
                            }
                        } else if (c2789o2.f9556m) {
                            c2789o2.f9554k = c2789o2.f9555l - 1;
                            i7--;
                            if (i7 >= 0) {
                                j5 = j4;
                            }
                        }
                    } else {
                        i7--;
                        if (i7 >= 0) {
                            j5 = j4;
                        }
                    }
                }
            }
            c2789o2.f9554k = i5;
        }
    }

    @Override // p177o0.AbstractC2624G
    /* JADX INFO: renamed from: T */
    public final void mo5085T(long j4, float f, InterfaceC3204c interfaceC3204c) {
        m5383U0(j4, f, interfaceC3204c);
        if (this.f9427n) {
            return;
        }
        m5381S0();
        this.f9491s.f9310D.f9417r.m5318f0();
    }

    @Override // p186q0.AbstractC2760Z
    /* JADX INFO: renamed from: T0 */
    public final void mo5382T0(InterfaceC1571o interfaceC1571o, C2003b c2003b) {
        C2736A c2736a = this.f9491s;
        InterfaceC2772f0 interfaceC2772f0M5298v = AbstractC2739D.m5298v(c2736a);
        C0902d c0902dM5260t = c2736a.m5260t();
        int i4 = c0902dM5260t.f3519k;
        if (i4 > 0) {
            Object[] objArr = c0902dM5260t.f3517i;
            int i5 = 0;
            do {
                C2736A c2736a2 = (C2736A) objArr[i5];
                if (c2736a2.m5228D()) {
                    c2736a2.m5250j(interfaceC1571o, c2003b);
                }
                i5++;
            } while (i5 < i4);
        }
        if (((C2974r) interfaceC2772f0M5298v).getShowLayoutBounds()) {
            m5395z0(interfaceC1571o, f9561R);
        }
    }

    @Override // p186q0.AbstractC2747L
    /* JADX INFO: renamed from: a0 */
    public final int mo5330a0(C2643i c2643i) {
        C2791p c2791p = this.f9563Q;
        if (c2791p != null) {
            return c2791p.mo5330a0(c2643i);
        }
        C2743H c2743h = this.f9491s.f9310D.f9417r;
        C2737B c2737b = c2743h.f9374A;
        C2744I c2744i = c2743h.f9386M;
        if (c2744i.f9402c == 1) {
            c2737b.f9341d = true;
            if (c2737b.f9339b) {
                c2744i.f9404e = true;
                c2744i.f9405f = true;
            }
        } else {
            c2737b.f9342e = true;
        }
        c2743h.mo5309i().f9428o = true;
        c2743h.mo5311n();
        c2743h.mo5309i().f9428o = false;
        Integer num = (Integer) c2737b.f9344g.get(c2643i);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // p177o0.InterfaceC2657w
    /* JADX INFO: renamed from: d */
    public final AbstractC2624G mo5123d(long j4) {
        m5087X(j4);
        C2736A c2736a = this.f9491s;
        C0902d c0902dM5261u = c2736a.m5261u();
        int i4 = c0902dM5261u.f3519k;
        if (i4 > 0) {
            Object[] objArr = c0902dM5261u.f3517i;
            int i5 = 0;
            do {
                ((C2736A) objArr[i5]).f9310D.f9417r.f9392s = 3;
                i5++;
            } while (i5 < i4);
        }
        m5385W0(c2736a.f9334w.mo65a(this, c2736a.f9310D.f9417r.m5314a0(), j4));
        m5380R0();
        return this;
    }
}
