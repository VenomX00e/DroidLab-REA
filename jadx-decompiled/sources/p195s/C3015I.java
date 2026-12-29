package p195s;

import p010C.C0051g;
import p014C3.InterfaceC0144e;
import p029F3.AbstractC0624y;
import p035H.C0758y0;
import p103Y.C1475q;
import p103Y.EnumC1474p;
import p103Y.InterfaceC1460b;
import p103Y.InterfaceC1473o;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2760Z;
import p186q0.AbstractC2779j;
import p186q0.InterfaceC2785m;
import p186q0.InterfaceC2786m0;
import p207v.C3177b;
import p207v.C3178c;
import p207v.C3182g;
import p213w0.AbstractC3247h;
import p213w0.AbstractC3258s;
import p213w0.C3240a;
import p213w0.C3248i;
import p213w0.C3255p;
import p213w0.C3259t;
import p216w3.AbstractC3284h;
import p216w3.C3295s;
import p217x.C3327t;

/* JADX INFO: renamed from: s.I */
/* JADX INFO: loaded from: classes.dex */
public final class C3015I extends AbstractC2779j implements InterfaceC1460b, InterfaceC2786m0, InterfaceC2785m, InterfaceC1473o {

    /* JADX INFO: renamed from: A */
    public final C3017K f10356A;

    /* JADX INFO: renamed from: x */
    public EnumC1474p f10357x;

    /* JADX INFO: renamed from: y */
    public final C3013G f10358y;

    /* JADX INFO: renamed from: z */
    public final C3016J f10359z;

    public C3015I(C3182g c3182g) {
        C3013G c3013g = new C3013G();
        c3013g.f10352v = c3182g;
        m5421C0(c3013g);
        this.f10358y = c3013g;
        C3016J c3016j = new C3016J();
        m5421C0(c3016j);
        this.f10359z = c3016j;
        C3017K c3017k = new C3017K();
        m5421C0(c3017k);
        this.f10356A = c3017k;
        m5421C0(new C1475q());
    }

    @Override // p186q0.InterfaceC2786m0
    /* JADX INFO: renamed from: C */
    public final void mo136C(C3248i c3248i) {
        EnumC1474p enumC1474p = this.f10357x;
        boolean z4 = false;
        if (enumC1474p != null && enumC1474p.m2597a()) {
            z4 = true;
        }
        InterfaceC0144e[] interfaceC0144eArr = AbstractC3258s.f11091a;
        C3259t c3259t = C3255p.f11072k;
        InterfaceC0144e interfaceC0144e = AbstractC3258s.f11091a[4];
        c3259t.m5856a(c3248i, Boolean.valueOf(z4));
        c3248i.m5836d(AbstractC3247h.f11024t, new C3240a(null, new C0051g(27, this)));
    }

    /* JADX INFO: renamed from: F0 */
    public final void m5723F0(C3182g c3182g) {
        C3013G c3013g = this.f10358y;
        if (AbstractC3284h.m5894a(c3013g.f10352v, c3182g)) {
            return;
        }
        C3182g c3182g2 = c3013g.f10352v;
        if (c3182g2 != null && c3013g.f10353w != null) {
            c3182g2.m5809b(new C3178c());
        }
        c3013g.f10353w = null;
        c3013g.f10352v = c3182g;
    }

    @Override // p103Y.InterfaceC1460b
    /* JADX INFO: renamed from: i0 */
    public final void mo2555i0(EnumC1474p enumC1474p) {
        C3018L c3018lM5724C0;
        if (AbstractC3284h.m5894a(this.f10357x, enumC1474p)) {
            return;
        }
        boolean zM2597a = enumC1474p.m2597a();
        C3327t c3327t = null;
        if (zM2597a) {
            AbstractC0624y.m1215r(m2418q0(), null, new C3014H(this, null), 3);
        }
        if (this.f4914u) {
            AbstractC2739D.m5291o(this);
        }
        C3013G c3013g = this.f10358y;
        C3182g c3182g = c3013g.f10352v;
        if (c3182g != null) {
            if (zM2597a) {
                if (c3013g.f10353w != null) {
                    c3013g.m5722C0(c3182g, new C3178c());
                    c3013g.f10353w = null;
                }
                C3177b c3177b = new C3177b();
                c3013g.m5722C0(c3182g, c3177b);
                c3013g.f10353w = c3177b;
            } else if (c3013g.f10353w != null) {
                c3013g.m5722C0(c3182g, new C3178c());
                c3013g.f10353w = null;
            }
        }
        C3017K c3017k = this.f10356A;
        if (zM2597a != c3017k.f10363v) {
            if (zM2597a) {
                AbstractC2760Z abstractC2760Z = c3017k.f10364w;
                if (abstractC2760Z != null && abstractC2760Z.mo5369G0().f4914u && (c3018lM5724C0 = c3017k.m5724C0()) != null) {
                    c3018lM5724C0.m5725C0(c3017k.f10364w);
                }
            } else {
                C3018L c3018lM5724C1 = c3017k.m5724C0();
                if (c3018lM5724C1 != null) {
                    c3018lM5724C1.m5725C0(null);
                }
            }
            c3017k.f10363v = zM2597a;
        }
        C3016J c3016j = this.f10359z;
        if (zM2597a) {
            c3016j.getClass();
            C3295s c3295s = new C3295s();
            AbstractC2739D.m5293q(c3016j, new C0758y0(c3295s, 11, c3016j));
            C3327t c3327t2 = (C3327t) c3295s.f11164i;
            if (c3327t2 != null) {
                c3327t2.m5926a();
                c3327t = c3327t2;
            }
            c3016j.f10360v = c3327t;
        } else {
            C3327t c3327t3 = c3016j.f10360v;
            if (c3327t3 != null) {
                c3327t3.m5927b();
            }
            c3016j.f10360v = null;
        }
        c3016j.f10361w = zM2597a;
        this.f10357x = enumC1474p;
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: r0 */
    public final boolean mo2419r0() {
        return false;
    }

    @Override // p186q0.InterfaceC2785m
    /* JADX INFO: renamed from: x */
    public final void mo5073x(AbstractC2760Z abstractC2760Z) {
        this.f10356A.mo5073x(abstractC2760Z);
    }
}
