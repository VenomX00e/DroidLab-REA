package p199t;

import p029F3.AbstractC0624y;
import p044J.C0902d;
import p045J0.C0913i;
import p087T.AbstractC1363k;
import p107Z.C1506c;
import p107Z.C1507d;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p158k0.C2387f;
import p177o0.InterfaceC2644j;
import p183p2.AbstractC2686a;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2760Z;
import p186q0.InterfaceC2775h;
import p186q0.InterfaceC2796s;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.k */
/* JADX INFO: loaded from: classes.dex */
public final class C3114k extends AbstractC1363k implements InterfaceC2796s, InterfaceC2775h {

    /* JADX INFO: renamed from: A */
    public C1507d f10684A;

    /* JADX INFO: renamed from: B */
    public boolean f10685B;

    /* JADX INFO: renamed from: D */
    public boolean f10687D;

    /* JADX INFO: renamed from: v */
    public final C3121n0 f10688v;

    /* JADX INFO: renamed from: w */
    public boolean f10689w;

    /* JADX INFO: renamed from: x */
    public InterfaceC3100d f10690x;

    /* JADX INFO: renamed from: z */
    public InterfaceC2644j f10692z;

    /* JADX INFO: renamed from: y */
    public final C2387f f10691y = new C2387f(1);

    /* JADX INFO: renamed from: C */
    public long f10686C = 0;

    public C3114k(C3121n0 c3121n0, boolean z4, InterfaceC3100d interfaceC3100d) {
        this.f10688v = c3121n0;
        this.f10689w = z4;
        this.f10690x = interfaceC3100d;
    }

    /* JADX INFO: renamed from: C0 */
    public static final float m5759C0(C3114k c3114k, InterfaceC3100d interfaceC3100d) {
        C1507d c1507d;
        if (C0913i.m1718a(c3114k.f10686C, 0L)) {
            return 0.0f;
        }
        C0902d c0902d = c3114k.f10691y.f8297a;
        int i4 = c0902d.f3519k;
        if (i4 > 0) {
            int i5 = i4 - 1;
            Object[] objArr = c0902d.f3517i;
            c1507d = null;
            do {
                C1507d c1507d2 = (C1507d) ((C3108h) objArr[i5]).f10657a.mo135a();
                if (c1507d2 != null) {
                    if (Float.compare(C1509f.m2739d(AbstractC1541a.m2831k(c1507d2.m2731c(), c1507d2.m2730b())), C1509f.m2739d(AbstractC3457a.m6027V(c3114k.f10686C))) > 0) {
                        if (c1507d != null) {
                            break;
                        }
                        c1507d = c1507d2;
                        break;
                    }
                    c1507d = c1507d2;
                    i5--;
                } else {
                    i5--;
                }
            } while (i5 >= 0);
        } else {
            c1507d = null;
        }
        if (c1507d == null) {
            C1507d c1507dM5760D0 = c3114k.f10685B ? c3114k.m5760D0() : null;
            if (c1507dM5760D0 == null) {
                return 0.0f;
            }
            c1507d = c1507dM5760D0;
        }
        long jM6027V = AbstractC3457a.m6027V(c3114k.f10686C);
        float f = c1507d.f5256a;
        return interfaceC3100d.mo5752a(f, c1507d.f5258c - f, C1509f.m2739d(jM6027V));
    }

    /* JADX INFO: renamed from: D0 */
    public final C1507d m5760D0() {
        if (this.f4914u) {
            AbstractC2760Z abstractC2760ZM5295s = AbstractC2739D.m5295s(this);
            InterfaceC2644j interfaceC2644j = this.f10692z;
            if (interfaceC2644j != null) {
                if (!interfaceC2644j.mo5104C()) {
                    interfaceC2644j = null;
                }
                if (interfaceC2644j != null) {
                    return abstractC2760ZM5295s.mo5108j(interfaceC2644j, false);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: E0 */
    public final boolean m5761E0(C1507d c1507d, long j4) {
        long jM5763G0 = m5763G0(c1507d, j4);
        return Math.abs(C1506c.m2722d(jM5763G0)) <= 0.5f && Math.abs(C1506c.m2723e(jM5763G0)) <= 0.5f;
    }

    /* JADX INFO: renamed from: F0 */
    public final void m5762F0() {
        InterfaceC3100d interfaceC3100d = this.f10690x;
        if (interfaceC3100d == null) {
            interfaceC3100d = (InterfaceC3100d) AbstractC2739D.m5285i(this, AbstractC3106g.f10636a);
        }
        if (this.f10687D) {
            throw new IllegalStateException("launchAnimation called when previous animation was running");
        }
        AbstractC0624y.m1215r(m2418q0(), null, new C3112j(this, new C3070B0(interfaceC3100d.mo5753b()), interfaceC3100d, null), 1);
    }

    /* JADX INFO: renamed from: G0 */
    public final long m5763G0(C1507d c1507d, long j4) {
        long jM6027V = AbstractC3457a.m6027V(j4);
        InterfaceC3100d interfaceC3100d = this.f10690x;
        if (interfaceC3100d == null) {
            interfaceC3100d = (InterfaceC3100d) AbstractC2739D.m5285i(this, AbstractC3106g.f10636a);
        }
        float f = c1507d.f5256a;
        return AbstractC2686a.m5193e(interfaceC3100d.mo5752a(f, c1507d.f5258c - f, C1509f.m2739d(jM6027V)), 0.0f);
    }

    @Override // p186q0.InterfaceC2796s
    /* JADX INFO: renamed from: n */
    public final void mo5074n(long j4) {
        C1507d c1507dM5760D0;
        long j5 = this.f10686C;
        this.f10686C = j4;
        if (AbstractC3284h.m5900g((int) (j4 >> 32), (int) (j5 >> 32)) < 0 && (c1507dM5760D0 = m5760D0()) != null) {
            C1507d c1507d = this.f10684A;
            if (c1507d == null) {
                c1507d = c1507dM5760D0;
            }
            if (!this.f10687D && !this.f10685B && m5761E0(c1507d, j5) && !m5761E0(c1507dM5760D0, j4)) {
                this.f10685B = true;
                m5762F0();
            }
            this.f10684A = c1507dM5760D0;
        }
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: r0 */
    public final boolean mo2419r0() {
        return false;
    }
}
