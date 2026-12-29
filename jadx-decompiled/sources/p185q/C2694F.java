package p185q;

import androidx.compose.animation.AbstractC1649b;
import p010C.C0052h;
import p045J0.C0911g;
import p045J0.C0913i;
import p045J0.EnumC0914j;
import p075Q.C1251h;
import p087T.C1353a;
import p087T.C1356d;
import p111a.AbstractC1541a;
import p156j3.C2358u;
import p177o0.AbstractC2624G;
import p177o0.InterfaceC2657w;
import p177o0.InterfaceC2659y;
import p186q0.AbstractC2747L;
import p190r.C2846Y;
import p190r.C2847Z;
import p190r.C2861g0;
import p211v3.InterfaceC3202a;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: q.F */
/* JADX INFO: loaded from: classes.dex */
public final class C2694F extends AbstractC2700L {

    /* JADX INFO: renamed from: A */
    public C2696H f9168A;

    /* JADX INFO: renamed from: B */
    public InterfaceC3202a f9169B;

    /* JADX INFO: renamed from: C */
    public C2733x f9170C;

    /* JADX INFO: renamed from: D */
    public long f9171D = AbstractC1649b.f5746a;

    /* JADX INFO: renamed from: E */
    public C1356d f9172E;

    /* JADX INFO: renamed from: F */
    public final C2693E f9173F;

    /* JADX INFO: renamed from: G */
    public final C2693E f9174G;

    /* JADX INFO: renamed from: v */
    public C2861g0 f9175v;

    /* JADX INFO: renamed from: w */
    public C2847Z f9176w;

    /* JADX INFO: renamed from: x */
    public C2847Z f9177x;

    /* JADX INFO: renamed from: y */
    public C2847Z f9178y;

    /* JADX INFO: renamed from: z */
    public C2695G f9179z;

    public C2694F(C2861g0 c2861g0, C2847Z c2847z, C2847Z c2847z2, C2847Z c2847z3, C2695G c2695g, C2696H c2696h, InterfaceC3202a interfaceC3202a, C2733x c2733x) {
        this.f9175v = c2861g0;
        this.f9176w = c2847z;
        this.f9177x = c2847z2;
        this.f9178y = c2847z3;
        this.f9179z = c2695g;
        this.f9168A = c2696h;
        this.f9169B = interfaceC3202a;
        this.f9170C = c2733x;
        AbstractC1541a.m2824e(0, 0, 15);
        this.f9173F = new C2693E(this, 0);
        this.f9174G = new C2693E(this, 1);
    }

    /* JADX INFO: renamed from: C0 */
    public final C1356d m5215C0() {
        if (this.f9175v.m5495e().m5466a(EnumC2732w.f9290i, EnumC2732w.f9291j)) {
            C2709V c2709v = this.f9168A.f9184a;
            return null;
        }
        C2709V c2709v2 = this.f9168A.f9184a;
        return null;
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: u0 */
    public final void mo2422u0() {
        this.f9171D = AbstractC1649b.f5746a;
    }

    @Override // p186q0.InterfaceC2797t
    /* JADX INFO: renamed from: v */
    public final InterfaceC2659y mo139v(AbstractC2747L abstractC2747L, InterfaceC2657w interfaceC2657w, long j4) {
        long j5;
        long j6;
        C2846Y c2846yM5465a = null;
        if (this.f9175v.m5492b() == this.f9175v.f9784d.getValue()) {
            this.f9172E = null;
        } else if (this.f9172E == null) {
            C1356d c1356dM5215C0 = m5215C0();
            if (c1356dM5215C0 == null) {
                c1356dM5215C0 = C1353a.f4877i;
            }
            this.f9172E = c1356dM5215C0;
        }
        boolean zMo5109o = abstractC2747L.mo5109o();
        C2358u c2358u = C2358u.f8137i;
        if (zMo5109o) {
            AbstractC2624G abstractC2624GMo5123d = interfaceC2657w.mo5123d(j4);
            long jM6040e = AbstractC3457a.m6040e(abstractC2624GMo5123d.f8985i, abstractC2624GMo5123d.f8986j);
            this.f9171D = jM6040e;
            return abstractC2747L.mo5110p0((int) (jM6040e >> 32), (int) (4294967295L & jM6040e), c2358u, new C0052h(abstractC2624GMo5123d, 5));
        }
        if (!((Boolean) this.f9169B.mo135a()).booleanValue()) {
            AbstractC2624G abstractC2624GMo5123d2 = interfaceC2657w.mo5123d(j4);
            return abstractC2747L.mo5110p0(abstractC2624GMo5123d2.f8985i, abstractC2624GMo5123d2.f8986j, c2358u, new C0052h(abstractC2624GMo5123d2, 6));
        }
        C2733x c2733x = this.f9170C;
        C2847Z c2847z = c2733x.f9294a;
        C2847Z c2847z2 = c2733x.f9295b;
        C2861g0 c2861g0 = c2733x.f9296c;
        C2695G c2695g = c2733x.f9297d;
        C2696H c2696h = c2733x.f9298e;
        C2847Z c2847z3 = c2733x.f9299f;
        C2846Y c2846yM5465a2 = c2847z != null ? c2847z.m5465a(new C2734y(c2695g, c2696h, 0), new C2734y(c2695g, c2696h, 1)) : null;
        C2846Y c2846yM5465a3 = c2847z2 != null ? c2847z2.m5465a(new C2734y(c2695g, c2696h, 2), new C2734y(c2695g, c2696h, 3)) : null;
        if (c2861g0.m5492b() == EnumC2732w.f9290i) {
            C2709V c2709v = c2696h.f9184a;
        } else {
            C2709V c2709v2 = c2696h.f9184a;
        }
        C1251h c1251h = new C1251h(c2846yM5465a2, c2846yM5465a3, c2847z3 != null ? c2847z3.m5465a(C2712c.f9222p, new C1251h((Object) null, c2695g, c2696h, 5)) : null, 4);
        AbstractC2624G abstractC2624GMo5123d3 = interfaceC2657w.mo5123d(j4);
        long jM6040e2 = AbstractC3457a.m6040e(abstractC2624GMo5123d3.f8985i, abstractC2624GMo5123d3.f8986j);
        long j7 = !C0913i.m1718a(this.f9171D, AbstractC1649b.f5746a) ? this.f9171D : jM6040e2;
        C2847Z c2847z4 = this.f9176w;
        if (c2847z4 != null) {
            c2846yM5465a = c2847z4.m5465a(this.f9173F, new C2692D(this, j7, 0));
        }
        if (c2846yM5465a != null) {
            jM6040e2 = ((C0913i) c2846yM5465a.getValue()).f3545a;
        }
        long jM2839v = AbstractC1541a.m2839v(j4, jM6040e2);
        C2847Z c2847z5 = this.f9177x;
        long jM2412a = 0;
        long j8 = c2847z5 != null ? ((C0911g) c2847z5.m5465a(C2712c.f9223q, new C2692D(this, j7, 1)).getValue()).f3539a : 0L;
        C2847Z c2847z6 = this.f9178y;
        if (c2847z6 != null) {
            j5 = ((C0911g) c2847z6.m5465a(this.f9174G, new C2692D(this, j7, 2)).getValue()).f3539a;
        } else {
            j5 = 0;
        }
        C1356d c1356d = this.f9172E;
        if (c1356d != null) {
            long j9 = j7;
            j6 = j5;
            jM2412a = c1356d.m2412a(j9, jM2839v, EnumC0914j.f3546i);
        } else {
            j6 = j5;
        }
        return abstractC2747L.mo5110p0((int) (jM2839v >> 32), (int) (jM2839v & 4294967295L), c2358u, new C2691C(abstractC2624GMo5123d3, C0911g.m1716c(jM2412a, j6), j8, c1251h, 0));
    }
}
