package p185q;

import androidx.compose.animation.AbstractC1649b;
import p029F3.AbstractC0624y;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0732l0;
import p045J0.C0913i;
import p111a.AbstractC1541a;
import p156j3.C2358u;
import p177o0.AbstractC2624G;
import p177o0.InterfaceC2657w;
import p177o0.InterfaceC2659y;
import p186q0.AbstractC2747L;
import p190r.AbstractC2873m0;
import p190r.C2852c;
import p190r.C2869k0;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: q.Q */
/* JADX INFO: loaded from: classes.dex */
public final class C2705Q extends AbstractC2700L {

    /* JADX INFO: renamed from: v */
    public C2869k0 f9201v;

    /* JADX INFO: renamed from: y */
    public boolean f9204y;

    /* JADX INFO: renamed from: w */
    public long f9202w = AbstractC1649b.f5746a;

    /* JADX INFO: renamed from: x */
    public long f9203x = AbstractC1541a.m2824e(0, 0, 15);

    /* JADX INFO: renamed from: z */
    public final C0732l0 f9205z = C0713d.m1369G(null, C0702Z.f2914n);

    public C2705Q(C2869k0 c2869k0) {
        this.f9201v = c2869k0;
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: u0 */
    public final void mo2422u0() {
        this.f9202w = AbstractC1649b.f5746a;
        this.f9204y = false;
    }

    @Override // p186q0.InterfaceC2797t
    /* JADX INFO: renamed from: v */
    public final InterfaceC2659y mo139v(AbstractC2747L abstractC2747L, InterfaceC2657w interfaceC2657w, long j4) {
        AbstractC2624G abstractC2624GMo5123d;
        C2702N c2702n;
        long jM2839v;
        C2702N c2702n2;
        if (abstractC2747L.mo5109o()) {
            this.f9203x = j4;
            this.f9204y = true;
            abstractC2624GMo5123d = interfaceC2657w.mo5123d(j4);
        } else {
            abstractC2624GMo5123d = interfaceC2657w.mo5123d(this.f9204y ? this.f9203x : j4);
        }
        AbstractC2624G abstractC2624G = abstractC2624GMo5123d;
        long jM6040e = AbstractC3457a.m6040e(abstractC2624G.f8985i, abstractC2624G.f8986j);
        if (abstractC2747L.mo5109o()) {
            this.f9202w = jM6040e;
            jM2839v = jM6040e;
        } else {
            long j5 = !C0913i.m1718a(this.f9202w, AbstractC1649b.f5746a) ? this.f9202w : jM6040e;
            C0732l0 c0732l0 = this.f9205z;
            C2702N c2702n3 = (C2702N) c0732l0.getValue();
            if (c2702n3 != null) {
                C2852c c2852c = c2702n3.f9190a;
                boolean z4 = (C0913i.m1718a(j5, ((C0913i) c2852c.m5469c()).f3545a) || ((Boolean) c2852c.f9734d.getValue()).booleanValue()) ? false : true;
                if (!C0913i.m1718a(j5, ((C0913i) c2852c.f9735e.getValue()).f3545a) || z4) {
                    c2702n3.f9191b = ((C0913i) c2852c.m5469c()).f3545a;
                    c2702n2 = c2702n3;
                    AbstractC0624y.m1215r(m2418q0(), null, new C2703O(c2702n2, j5, this, null), 3);
                } else {
                    c2702n2 = c2702n3;
                }
                c2702n = c2702n2;
            } else {
                c2702n = new C2702N(new C2852c(new C0913i(j5), AbstractC2873m0.f9844h, new C0913i(AbstractC3457a.m6040e(1, 1))), j5);
            }
            c0732l0.setValue(c2702n);
            jM2839v = AbstractC1541a.m2839v(j4, ((C0913i) c2702n.f9190a.m5469c()).f3545a);
        }
        int i4 = (int) (jM2839v >> 32);
        int i5 = (int) (jM2839v & 4294967295L);
        return abstractC2747L.mo5110p0(i4, i5, C2358u.f8137i, new C2704P(this, jM6040e, i4, i5, abstractC2747L, abstractC2624G));
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: w0 */
    public final void mo2424w0() {
        this.f9205z.setValue(null);
    }
}
