package p195s;

import p002A1.C0017c;
import p045J0.EnumC0914j;
import p087T.AbstractC1363k;
import p107Z.AbstractC1504a;
import p107Z.C1507d;
import p107Z.C1508e;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p112a0.AbstractC1545D;
import p112a0.AbstractC1570n;
import p112a0.C1542A;
import p112a0.C1543B;
import p112a0.C1544C;
import p112a0.C1565i;
import p112a0.C1574r;
import p112a0.InterfaceC1546E;
import p112a0.InterfaceC1552K;
import p123c0.C1848b;
import p123c0.C1852f;
import p123c0.InterfaceC1850d;
import p183p2.AbstractC2686a;
import p186q0.AbstractC2739D;
import p186q0.C2738C;
import p186q0.C2740E;
import p186q0.InterfaceC2764b0;
import p186q0.InterfaceC2783l;
import p216w3.AbstractC3284h;
import p216w3.C3295s;

/* JADX INFO: renamed from: s.o */
/* JADX INFO: loaded from: classes.dex */
public final class C3048o extends AbstractC1363k implements InterfaceC2783l, InterfaceC2764b0 {

    /* JADX INFO: renamed from: A */
    public EnumC0914j f10448A;

    /* JADX INFO: renamed from: B */
    public AbstractC1545D f10449B;

    /* JADX INFO: renamed from: C */
    public InterfaceC1552K f10450C;

    /* JADX INFO: renamed from: v */
    public long f10451v;

    /* JADX INFO: renamed from: w */
    public AbstractC1570n f10452w;

    /* JADX INFO: renamed from: x */
    public float f10453x;

    /* JADX INFO: renamed from: y */
    public InterfaceC1552K f10454y;

    /* JADX INFO: renamed from: z */
    public long f10455z;

    @Override // p186q0.InterfaceC2764b0
    /* JADX INFO: renamed from: H */
    public final void mo2546H() {
        this.f10455z = 9205357640488583168L;
        this.f10448A = null;
        this.f10449B = null;
        this.f10450C = null;
        AbstractC2739D.m5289m(this);
    }

    @Override // p186q0.InterfaceC2783l
    /* JADX INFO: renamed from: b */
    public final void mo138b(C2738C c2738c) {
        C1852f c1852f;
        AbstractC1570n abstractC1570n;
        InterfaceC1546E interfaceC1546E;
        C1848b c1848b = c2738c.f9346i;
        if (this.f10454y == AbstractC1570n.f5392a) {
            if (!C1574r.m2987c(this.f10451v, C1574r.f5403g)) {
                InterfaceC1850d.m3757B(c2738c, this.f10451v, 0L, 0L, null, 126);
            }
            AbstractC1570n abstractC1570n2 = this.f10452w;
            if (abstractC1570n2 != null) {
                InterfaceC1850d.m3758D(c2738c, abstractC1570n2, 0L, 0L, this.f10453x, null, 118);
            }
        } else {
            C3295s c3295s = new C3295s();
            if (C1509f.m2736a(c1848b.mo3767c(), this.f10455z) && c2738c.getLayoutDirection() == this.f10448A && AbstractC3284h.m5894a(this.f10450C, this.f10454y)) {
                AbstractC1545D abstractC1545D = this.f10449B;
                AbstractC3284h.m5895b(abstractC1545D);
                c3295s.f11164i = abstractC1545D;
            } else {
                AbstractC2739D.m5293q(this, new C2740E(c3295s, this, c2738c, 3));
            }
            this.f10449B = (AbstractC1545D) c3295s.f11164i;
            this.f10455z = c1848b.mo3767c();
            this.f10448A = c2738c.getLayoutDirection();
            this.f10450C = this.f10454y;
            Object obj = c3295s.f11164i;
            AbstractC3284h.m5895b(obj);
            AbstractC1545D abstractC1545D2 = (AbstractC1545D) obj;
            boolean zM2987c = C1574r.m2987c(this.f10451v, C1574r.f5403g);
            C1852f c1852f2 = C1852f.f6426b;
            if (zM2987c) {
                c1852f = c1852f2;
            } else {
                long j4 = this.f10451v;
                if (abstractC1545D2 instanceof C1543B) {
                    C1507d c1507d = ((C1543B) abstractC1545D2).f5334a;
                    c1852f = c1852f2;
                    c2738c.mo3748Y(j4, AbstractC2686a.m5193e(c1507d.f5256a, c1507d.f5257b), AbstractC1541a.m2831k(c1507d.m2731c(), c1507d.m2730b()), c1852f, 3);
                } else {
                    c1852f = c1852f2;
                    if (abstractC1545D2 instanceof C1544C) {
                        C1544C c1544c = (C1544C) abstractC1545D2;
                        C1565i c1565i = c1544c.f5336b;
                        if (c1565i != null) {
                            c2738c.mo3755z(c1565i, j4, c1852f);
                        } else {
                            C1508e c1508e = c1544c.f5335a;
                            float fM2714b = AbstractC1504a.m2714b(c1508e.f5267h);
                            c2738c.mo3745L(j4, AbstractC2686a.m5193e(c1508e.f5260a, c1508e.f5261b), AbstractC1541a.m2831k(c1508e.m2735b(), c1508e.m2734a()), AbstractC1541a.m2825f(fM2714b, fM2714b), c1852f);
                            c1852f = c1852f;
                        }
                    } else {
                        if (!(abstractC1545D2 instanceof C1542A)) {
                            throw new C0017c();
                        }
                        c2738c.mo3755z(((C1542A) abstractC1545D2).f5333a, j4, c1852f);
                    }
                }
            }
            AbstractC1570n abstractC1570n3 = this.f10452w;
            if (abstractC1570n3 != null) {
                float f = this.f10453x;
                if (abstractC1545D2 instanceof C1543B) {
                    C1507d c1507d2 = ((C1543B) abstractC1545D2).f5334a;
                    c2738c.mo3751h0(abstractC1570n3, AbstractC2686a.m5193e(c1507d2.f5256a, c1507d2.f5257b), AbstractC1541a.m2831k(c1507d2.m2731c(), c1507d2.m2730b()), f, c1852f);
                } else {
                    if (abstractC1545D2 instanceof C1544C) {
                        C1544C c1544c2 = (C1544C) abstractC1545D2;
                        abstractC1570n = abstractC1570n3;
                        interfaceC1546E = c1544c2.f5336b;
                        if (interfaceC1546E == null) {
                            C1508e c1508e2 = c1544c2.f5335a;
                            float fM2714b2 = AbstractC1504a.m2714b(c1508e2.f5267h);
                            c2738c.mo3747R(abstractC1570n, AbstractC2686a.m5193e(c1508e2.f5260a, c1508e2.f5261b), AbstractC1541a.m2831k(c1508e2.m2735b(), c1508e2.m2734a()), AbstractC1541a.m2825f(fM2714b2, fM2714b2), f, c1852f);
                        }
                    } else {
                        if (!(abstractC1545D2 instanceof C1542A)) {
                            throw new C0017c();
                        }
                        abstractC1570n = abstractC1570n3;
                        interfaceC1546E = ((C1542A) abstractC1545D2).f5333a;
                    }
                    c2738c.mo3752q(interfaceC1546E, abstractC1570n, f, c1852f, 3);
                }
            }
        }
        c2738c.m5275b();
    }
}
