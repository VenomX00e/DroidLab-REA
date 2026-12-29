package p186q0;

import p008B2.C0039g;
import p044J.C0902d;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p087T.AbstractC1363k;
import p112a0.AbstractC1550I;
import p112a0.AbstractC1570n;
import p112a0.InterfaceC1546E;
import p112a0.InterfaceC1571o;
import p123c0.AbstractC1849c;
import p123c0.C1847a;
import p123c0.C1848b;
import p123c0.C1853g;
import p123c0.InterfaceC1850d;
import p127d0.C2003b;
import p191r0.C2974r;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: q0.C */
/* JADX INFO: loaded from: classes.dex */
public final class C2738C implements InterfaceC1850d {

    /* JADX INFO: renamed from: i */
    public final C1848b f9346i = new C1848b();

    /* JADX INFO: renamed from: j */
    public InterfaceC2783l f9347j;

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: E */
    public final float mo1701E(long j4) {
        return this.f9346i.mo1701E(j4);
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: F */
    public final void mo3742F(long j4, long j5, long j6) {
        this.f9346i.mo3742F(j4, j5, j6);
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: I */
    public final void mo3743I(AbstractC1550I abstractC1550I, float f, long j4, float f4) {
        this.f9346i.mo3743I(abstractC1550I, f, j4, f4);
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: J */
    public final void mo3744J(long j4, float f, float f4, long j5, long j6, C1853g c1853g) {
        this.f9346i.mo3744J(j4, f, f4, j5, j6, c1853g);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: K */
    public final int mo1702K(float f) {
        return this.f9346i.mo1702K(f);
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: L */
    public final void mo3745L(long j4, long j5, long j6, long j7, AbstractC1849c abstractC1849c) {
        this.f9346i.mo3745L(j4, j5, j6, j7, abstractC1849c);
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: N */
    public final void mo3746N(long j4, long j5, long j6, float f, int i4) {
        this.f9346i.mo3746N(j4, j5, j6, f, i4);
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: O */
    public final long mo3766O() {
        return this.f9346i.mo3766O();
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: R */
    public final void mo3747R(AbstractC1570n abstractC1570n, long j4, long j5, long j6, float f, AbstractC1849c abstractC1849c) {
        this.f9346i.mo3747R(abstractC1570n, j4, j5, j6, f, abstractC1849c);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: S */
    public final long mo1703S(long j4) {
        return this.f9346i.mo1703S(j4);
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: Y */
    public final void mo3748Y(long j4, long j5, long j6, AbstractC1849c abstractC1849c, int i4) {
        this.f9346i.mo3748Y(j4, j5, j6, abstractC1849c, i4);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: Z */
    public final float mo1704Z(long j4) {
        return this.f9346i.mo1704Z(j4);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: a */
    public final float mo1705a() {
        return this.f9346i.mo1705a();
    }

    /* JADX INFO: renamed from: b */
    public final void m5275b() {
        C1848b c1848b = this.f9346i;
        InterfaceC1571o interfaceC1571oM87E = c1848b.f6422j.m87E();
        InterfaceC2777i interfaceC2777i = this.f9347j;
        AbstractC3284h.m5895b(interfaceC2777i);
        AbstractC1363k abstractC1363k = (AbstractC1363k) interfaceC2777i;
        AbstractC1363k abstractC1363kM5282f = abstractC1363k.f4902i.f4907n;
        if (abstractC1363kM5282f != null && (abstractC1363kM5282f.f4905l & 4) != 0) {
            while (true) {
                if (abstractC1363kM5282f != null) {
                    int i4 = abstractC1363kM5282f.f4904k;
                    if ((i4 & 2) == 0) {
                        if ((i4 & 4) != 0) {
                            break;
                        } else {
                            abstractC1363kM5282f = abstractC1363kM5282f.f4907n;
                        }
                    }
                }
                abstractC1363kM5282f = null;
                break;
            }
        } else {
            abstractC1363kM5282f = null;
            break;
        }
        if (abstractC1363kM5282f == null) {
            AbstractC2760Z abstractC2760ZM5294r = AbstractC2739D.m5294r(interfaceC2777i, 4);
            if (abstractC2760ZM5294r.mo5369G0() == abstractC1363k.f4902i) {
                abstractC2760ZM5294r = abstractC2760ZM5294r.f9492t;
                AbstractC3284h.m5895b(abstractC2760ZM5294r);
            }
            abstractC2760ZM5294r.mo5382T0(interfaceC1571oM87E, (C2003b) c1848b.f6422j.f99k);
            return;
        }
        C0902d c0902d = null;
        while (abstractC1363kM5282f != null) {
            if (abstractC1363kM5282f instanceof InterfaceC2783l) {
                InterfaceC2783l interfaceC2783l = (InterfaceC2783l) abstractC1363kM5282f;
                C2003b c2003b = (C2003b) c1848b.f6422j.f99k;
                AbstractC2760Z abstractC2760ZM5294r2 = AbstractC2739D.m5294r(interfaceC2783l, 4);
                long jM6027V = AbstractC3457a.m6027V(abstractC2760ZM5294r2.f8987k);
                C2736A c2736a = abstractC2760ZM5294r2.f9491s;
                c2736a.getClass();
                ((C2974r) AbstractC2739D.m5298v(c2736a)).getSharedDrawScope().m5276d(interfaceC1571oM87E, jM6027V, abstractC2760ZM5294r2, interfaceC2783l, c2003b);
            } else if ((abstractC1363kM5282f.f4904k & 4) != 0 && (abstractC1363kM5282f instanceof AbstractC2779j)) {
                int i5 = 0;
                for (AbstractC1363k abstractC1363k2 = ((AbstractC2779j) abstractC1363kM5282f).f9542w; abstractC1363k2 != null; abstractC1363k2 = abstractC1363k2.f4907n) {
                    if ((abstractC1363k2.f4904k & 4) != 0) {
                        i5++;
                        if (i5 == 1) {
                            abstractC1363kM5282f = abstractC1363k2;
                        } else {
                            if (c0902d == null) {
                                c0902d = new C0902d(new AbstractC1363k[16]);
                            }
                            if (abstractC1363kM5282f != null) {
                                c0902d.m1675c(abstractC1363kM5282f);
                                abstractC1363kM5282f = null;
                            }
                            c0902d.m1675c(abstractC1363k2);
                        }
                    }
                }
                if (i5 == 1) {
                }
            }
            abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d);
        }
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: c */
    public final long mo3767c() {
        return this.f9346i.mo3767c();
    }

    /* JADX INFO: renamed from: d */
    public final void m5276d(InterfaceC1571o interfaceC1571o, long j4, AbstractC2760Z abstractC2760Z, InterfaceC2783l interfaceC2783l, C2003b c2003b) {
        InterfaceC2783l interfaceC2783l2 = this.f9347j;
        this.f9347j = interfaceC2783l;
        EnumC0914j enumC0914j = abstractC2760Z.f9491s.f9336y;
        C1848b c1848b = this.f9346i;
        C0039g c0039g = c1848b.f6422j;
        C1847a c1847a = ((C1848b) c0039g.f100l).f6421i;
        InterfaceC0906b interfaceC0906b = c1847a.f6417a;
        EnumC0914j enumC0914j2 = c1847a.f6418b;
        InterfaceC1571o interfaceC1571oM87E = c0039g.m87E();
        C0039g c0039g2 = c1848b.f6422j;
        long jM88F = c0039g2.m88F();
        C2003b c2003b2 = (C2003b) c0039g2.f99k;
        c0039g2.m99R(abstractC2760Z);
        c0039g2.m100S(enumC0914j);
        c0039g2.m98Q(interfaceC1571o);
        c0039g2.m101T(j4);
        c0039g2.f99k = c2003b;
        interfaceC1571o.mo2940l();
        try {
            interfaceC2783l.mo138b(this);
            interfaceC1571o.mo2939k();
            c0039g2.m99R(interfaceC0906b);
            c0039g2.m100S(enumC0914j2);
            c0039g2.m98Q(interfaceC1571oM87E);
            c0039g2.m101T(jM88F);
            c0039g2.f99k = c2003b2;
            this.f9347j = interfaceC2783l2;
        } catch (Throwable th) {
            interfaceC1571o.mo2939k();
            c0039g2.m99R(interfaceC0906b);
            c0039g2.m100S(enumC0914j2);
            c0039g2.m98Q(interfaceC1571oM87E);
            c0039g2.m101T(jM88F);
            c0039g2.f99k = c2003b2;
            throw th;
        }
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: d0 */
    public final long mo1706d0(float f) {
        return this.f9346i.mo1706d0(f);
    }

    @Override // p123c0.InterfaceC1850d
    public final EnumC0914j getLayoutDirection() {
        return this.f9346i.f6421i.f6418b;
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: h0 */
    public final void mo3751h0(AbstractC1570n abstractC1570n, long j4, long j5, float f, AbstractC1849c abstractC1849c) {
        this.f9346i.mo3751h0(abstractC1570n, j4, j5, f, abstractC1849c);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: k */
    public final float mo1707k() {
        return this.f9346i.mo1707k();
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: k0 */
    public final float mo1708k0(int i4) {
        return this.f9346i.mo1708k0(i4);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: m0 */
    public final float mo1709m0(float f) {
        return f / this.f9346i.mo1705a();
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: p */
    public final long mo1710p(float f) {
        return this.f9346i.mo1710p(f);
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: q */
    public final void mo3752q(InterfaceC1546E interfaceC1546E, AbstractC1570n abstractC1570n, float f, AbstractC1849c abstractC1849c, int i4) {
        this.f9346i.mo3752q(interfaceC1546E, abstractC1570n, f, abstractC1849c, i4);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: r */
    public final float mo1711r(float f) {
        return this.f9346i.mo1705a() * f;
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: t */
    public final void mo3753t(long j4, float f, long j5, AbstractC1849c abstractC1849c) {
        this.f9346i.mo3753t(j4, f, j5, abstractC1849c);
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: y */
    public final C0039g mo3754y() {
        return this.f9346i.f6422j;
    }

    @Override // p123c0.InterfaceC1850d
    /* JADX INFO: renamed from: z */
    public final void mo3755z(InterfaceC1546E interfaceC1546E, long j4, AbstractC1849c abstractC1849c) {
        this.f9346i.mo3755z(interfaceC1546E, j4, abstractC1849c);
    }
}
