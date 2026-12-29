package p101X;

import p010C.C0052h;
import p045J0.C0905a;
import p087T.AbstractC1363k;
import p087T.C1356d;
import p106Y2.C1496k;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p123c0.C1848b;
import p134f0.C2081a;
import p156j3.C2358u;
import p177o0.AbstractC2624G;
import p177o0.AbstractC2639e;
import p177o0.C2618A;
import p177o0.InterfaceC2657w;
import p177o0.InterfaceC2659y;
import p186q0.AbstractC2747L;
import p186q0.C2738C;
import p186q0.InterfaceC2783l;
import p186q0.InterfaceC2797t;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: X.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1451g extends AbstractC1363k implements InterfaceC2797t, InterfaceC2783l {

    /* JADX INFO: renamed from: v */
    public C2081a f5089v;

    /* JADX INFO: renamed from: w */
    public boolean f5090w;

    /* JADX INFO: renamed from: x */
    public C1356d f5091x;

    /* JADX INFO: renamed from: y */
    public C2618A f5092y;

    /* JADX INFO: renamed from: z */
    public float f5093z;

    /* JADX INFO: renamed from: C0 */
    public static boolean m2550C0(long j4) {
        if (C1509f.m2736a(j4, 9205357640488583168L)) {
            return false;
        }
        float fM2737b = C1509f.m2737b(j4);
        return (Float.isInfinite(fM2737b) || Float.isNaN(fM2737b)) ? false : true;
    }

    /* JADX INFO: renamed from: D0 */
    public static boolean m2551D0(long j4) {
        if (C1509f.m2736a(j4, 9205357640488583168L)) {
            return false;
        }
        float fM2739d = C1509f.m2739d(j4);
        return (Float.isInfinite(fM2739d) || Float.isNaN(fM2739d)) ? false : true;
    }

    @Override // p186q0.InterfaceC2783l
    /* JADX INFO: renamed from: b */
    public final void mo138b(C2738C c2738c) {
        C1848b c1848b = c2738c.f9346i;
        long jM6027V = AbstractC3457a.m6027V(this.f5089v.f7217e);
        long jM2831k = AbstractC1541a.m2831k(m2551D0(jM6027V) ? C1509f.m2739d(jM6027V) : C1509f.m2739d(c1848b.mo3767c()), m2550C0(jM6027V) ? C1509f.m2737b(jM6027V) : C1509f.m2737b(c1848b.mo3767c()));
        long jM5103h = (C1509f.m2739d(c1848b.mo3767c()) == 0.0f || C1509f.m2737b(c1848b.mo3767c()) == 0.0f) ? 0L : AbstractC2639e.m5103h(jM2831k, this.f5092y.m5072a(jM2831k, c1848b.mo3767c()));
        long jM2412a = this.f5091x.m2412a(AbstractC3457a.m6040e(Math.round(C1509f.m2739d(jM5103h)), Math.round(C1509f.m2737b(jM5103h))), AbstractC3457a.m6040e(Math.round(C1509f.m2739d(c1848b.mo3767c())), Math.round(C1509f.m2737b(c1848b.mo3767c()))), c2738c.getLayoutDirection());
        float f = (int) (jM2412a >> 32);
        float f4 = (int) (jM2412a & 4294967295L);
        ((C1496k) c1848b.f6422j.f98j).m2690D(f, f4);
        try {
            this.f5089v.m4304a(c2738c, jM5103h, this.f5093z);
            ((C1496k) c1848b.f6422j.f98j).m2690D(-f, -f4);
            c2738c.m5275b();
        } catch (Throwable th) {
            ((C1496k) c1848b.f6422j.f98j).m2690D(-f, -f4);
            throw th;
        }
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: r0 */
    public final boolean mo2419r0() {
        return false;
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.f5089v + ", sizeToIntrinsics=" + this.f5090w + ", alignment=" + this.f5091x + ", alpha=" + this.f5093z + ", colorFilter=null)";
    }

    @Override // p186q0.InterfaceC2797t
    /* JADX INFO: renamed from: v */
    public final InterfaceC2659y mo139v(AbstractC2747L abstractC2747L, InterfaceC2657w interfaceC2657w, long j4) {
        long jM1690a;
        boolean z4 = false;
        boolean z5 = C0905a.m1693d(j4) && C0905a.m1692c(j4);
        if (C0905a.m1695f(j4) && C0905a.m1694e(j4)) {
            z4 = true;
        }
        if (((!this.f5090w || AbstractC3457a.m6027V(this.f5089v.f7217e) == 9205357640488583168L) && z5) || z4) {
            jM1690a = C0905a.m1690a(j4, C0905a.m1697h(j4), C0905a.m1696g(j4));
        } else {
            long jM6027V = AbstractC3457a.m6027V(this.f5089v.f7217e);
            long jM2831k = AbstractC1541a.m2831k(AbstractC1541a.m2841x(j4, m2551D0(jM6027V) ? Math.round(C1509f.m2739d(jM6027V)) : C0905a.m1699j(j4)), AbstractC1541a.m2840w(j4, m2550C0(jM6027V) ? Math.round(C1509f.m2737b(jM6027V)) : C0905a.m1698i(j4)));
            if (this.f5090w && AbstractC3457a.m6027V(this.f5089v.f7217e) != 9205357640488583168L) {
                long jM2831k2 = AbstractC1541a.m2831k(!m2551D0(AbstractC3457a.m6027V(this.f5089v.f7217e)) ? C1509f.m2739d(jM2831k) : C1509f.m2739d(AbstractC3457a.m6027V(this.f5089v.f7217e)), !m2550C0(AbstractC3457a.m6027V(this.f5089v.f7217e)) ? C1509f.m2737b(jM2831k) : C1509f.m2737b(AbstractC3457a.m6027V(this.f5089v.f7217e)));
                jM2831k = (C1509f.m2739d(jM2831k) == 0.0f || C1509f.m2737b(jM2831k) == 0.0f) ? 0L : AbstractC2639e.m5103h(jM2831k2, this.f5092y.m5072a(jM2831k2, jM2831k));
            }
            jM1690a = C0905a.m1690a(j4, AbstractC1541a.m2841x(j4, Math.round(C1509f.m2739d(jM2831k))), AbstractC1541a.m2840w(j4, Math.round(C1509f.m2737b(jM2831k))));
        }
        AbstractC2624G abstractC2624GMo5123d = interfaceC2657w.mo5123d(jM1690a);
        return abstractC2747L.mo5110p0(abstractC2624GMo5123d.f8985i, abstractC2624GMo5123d.f8986j, C2358u.f8137i, new C0052h(abstractC2624GMo5123d, 2));
    }
}
