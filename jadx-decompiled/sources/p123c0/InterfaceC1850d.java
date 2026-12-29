package p123c0;

import p008B2.C0039g;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p107Z.C1506c;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p112a0.AbstractC1550I;
import p112a0.AbstractC1570n;
import p112a0.C1563g;
import p112a0.C1565i;
import p112a0.C1567k;
import p112a0.InterfaceC1546E;
import p186q0.C2738C;

/* JADX INFO: renamed from: c0.d */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1850d extends InterfaceC0906b {
    /* JADX INFO: renamed from: A */
    static /* synthetic */ void m3756A(InterfaceC1850d interfaceC1850d, long j4, float f, long j5, C1853g c1853g, int i4) {
        AbstractC1849c abstractC1849c = c1853g;
        if ((i4 & 16) != 0) {
            abstractC1849c = C1852f.f6426b;
        }
        interfaceC1850d.mo3753t(j4, f, j5, abstractC1849c);
    }

    /* JADX INFO: renamed from: B */
    static /* synthetic */ void m3757B(InterfaceC1850d interfaceC1850d, long j4, long j5, long j6, C1853g c1853g, int i4) {
        if ((i4 & 2) != 0) {
            j5 = 0;
        }
        long j7 = j5;
        interfaceC1850d.mo3748Y(j4, j7, (i4 & 4) != 0 ? m3764o0(interfaceC1850d.mo3767c(), j7) : j6, (i4 & 16) != 0 ? C1852f.f6426b : c1853g, (i4 & 64) != 0 ? 3 : 0);
    }

    /* JADX INFO: renamed from: D */
    static /* synthetic */ void m3758D(InterfaceC1850d interfaceC1850d, AbstractC1570n abstractC1570n, long j4, long j5, float f, AbstractC1849c abstractC1849c, int i4) {
        if ((i4 & 2) != 0) {
            j4 = 0;
        }
        long j6 = j4;
        if ((i4 & 4) != 0) {
            j5 = m3764o0(interfaceC1850d.mo3767c(), j6);
        }
        interfaceC1850d.mo3751h0(abstractC1570n, j6, j5, (i4 & 8) != 0 ? 1.0f : f, (i4 & 16) != 0 ? C1852f.f6426b : abstractC1849c);
    }

    /* JADX INFO: renamed from: U */
    static void m3759U(InterfaceC1850d interfaceC1850d, AbstractC1570n abstractC1570n, long j4, long j5, long j6, float f, AbstractC1849c abstractC1849c, int i4) {
        if ((i4 & 2) != 0) {
            j4 = 0;
        }
        long j7 = j4;
        interfaceC1850d.mo3747R(abstractC1570n, j7, (i4 & 4) != 0 ? m3764o0(interfaceC1850d.mo3767c(), j7) : j5, j6, (i4 & 16) != 0 ? 1.0f : f, (i4 & 32) != 0 ? C1852f.f6426b : abstractC1849c);
    }

    /* JADX INFO: renamed from: V */
    static void m3760V(C2738C c2738c, C1563g c1563g, long j4, long j5, float f, C1567k c1567k, int i4) {
        if ((i4 & 16) != 0) {
            j5 = j4;
        }
        if ((i4 & 32) != 0) {
            f = 1.0f;
        }
        C1848b c1848b = c2738c.f9346i;
        c1848b.f6421i.f6419c.mo2943o(c1563g, 0L, j4, j5, c1848b.m3749d(null, C1852f.f6426b, f, c1567k, 3, 1));
    }

    /* JADX INFO: renamed from: l0 */
    static /* synthetic */ void m3762l0(InterfaceC1850d interfaceC1850d, InterfaceC1546E interfaceC1546E, AbstractC1570n abstractC1570n, C1853g c1853g, int i4) {
        AbstractC1849c abstractC1849c = c1853g;
        if ((i4 & 8) != 0) {
            abstractC1849c = C1852f.f6426b;
        }
        interfaceC1850d.mo3752q(interfaceC1546E, abstractC1570n, 1.0f, abstractC1849c, (i4 & 32) != 0 ? 3 : 0);
    }

    /* JADX INFO: renamed from: m */
    static /* synthetic */ void m3763m(InterfaceC1850d interfaceC1850d, C1565i c1565i, long j4, C1853g c1853g, int i4) {
        AbstractC1849c abstractC1849c = c1853g;
        if ((i4 & 8) != 0) {
            abstractC1849c = C1852f.f6426b;
        }
        interfaceC1850d.mo3755z(c1565i, j4, abstractC1849c);
    }

    /* JADX INFO: renamed from: o0 */
    static long m3764o0(long j4, long j5) {
        return AbstractC1541a.m2831k(C1509f.m2739d(j4) - C1506c.m2722d(j5), C1509f.m2737b(j4) - C1506c.m2723e(j5));
    }

    /* JADX INFO: renamed from: u */
    static /* synthetic */ void m3765u(InterfaceC1850d interfaceC1850d, AbstractC1550I abstractC1550I, float f, long j4, float f4, int i4) {
        if ((i4 & 8) != 0) {
            f4 = 1.0f;
        }
        interfaceC1850d.mo3743I(abstractC1550I, f, j4, f4);
    }

    /* JADX INFO: renamed from: F */
    void mo3742F(long j4, long j5, long j6);

    /* JADX INFO: renamed from: I */
    void mo3743I(AbstractC1550I abstractC1550I, float f, long j4, float f4);

    /* JADX INFO: renamed from: J */
    void mo3744J(long j4, float f, float f4, long j5, long j6, C1853g c1853g);

    /* JADX INFO: renamed from: L */
    void mo3745L(long j4, long j5, long j6, long j7, AbstractC1849c abstractC1849c);

    /* JADX INFO: renamed from: N */
    void mo3746N(long j4, long j5, long j6, float f, int i4);

    /* JADX INFO: renamed from: O */
    default long mo3766O() {
        return AbstractC1541a.m2802H(mo3754y().m88F());
    }

    /* JADX INFO: renamed from: R */
    void mo3747R(AbstractC1570n abstractC1570n, long j4, long j5, long j6, float f, AbstractC1849c abstractC1849c);

    /* JADX INFO: renamed from: Y */
    void mo3748Y(long j4, long j5, long j6, AbstractC1849c abstractC1849c, int i4);

    /* JADX INFO: renamed from: c */
    default long mo3767c() {
        return mo3754y().m88F();
    }

    EnumC0914j getLayoutDirection();

    /* JADX INFO: renamed from: h0 */
    void mo3751h0(AbstractC1570n abstractC1570n, long j4, long j5, float f, AbstractC1849c abstractC1849c);

    /* JADX INFO: renamed from: q */
    void mo3752q(InterfaceC1546E interfaceC1546E, AbstractC1570n abstractC1570n, float f, AbstractC1849c abstractC1849c, int i4);

    /* JADX INFO: renamed from: t */
    void mo3753t(long j4, float f, long j5, AbstractC1849c abstractC1849c);

    /* JADX INFO: renamed from: y */
    C0039g mo3754y();

    /* JADX INFO: renamed from: z */
    void mo3755z(InterfaceC1546E interfaceC1546E, long j4, AbstractC1849c abstractC1849c);
}
