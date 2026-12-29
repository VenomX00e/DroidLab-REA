package p217x;

import p014C3.InterfaceC0144e;
import p087T.AbstractC1363k;
import p186q0.InterfaceC2786m0;
import p211v3.InterfaceC3202a;
import p213w0.AbstractC3247h;
import p213w0.AbstractC3258s;
import p213w0.C3240a;
import p213w0.C3241b;
import p213w0.C3246g;
import p213w0.C3248i;
import p213w0.C3255p;
import p213w0.C3257r;
import p213w0.C3259t;
import p216w3.AbstractC3284h;
import p222y.C3359d;
import p222y.C3365j;

/* JADX INFO: renamed from: x.B */
/* JADX INFO: loaded from: classes.dex */
public final class C3300B extends AbstractC1363k implements InterfaceC2786m0 {

    /* JADX INFO: renamed from: A */
    public C3333z f11169A;

    /* JADX INFO: renamed from: v */
    public InterfaceC3202a f11170v;

    /* JADX INFO: renamed from: w */
    public C3365j f11171w;

    /* JADX INFO: renamed from: x */
    public boolean f11172x;

    /* JADX INFO: renamed from: y */
    public C3246g f11173y;

    /* JADX INFO: renamed from: z */
    public final C3333z f11174z = new C3333z(this, 0);

    public C3300B(InterfaceC3202a interfaceC3202a, C3365j c3365j, boolean z4) {
        this.f11170v = interfaceC3202a;
        this.f11171w = c3365j;
        this.f11172x = z4;
        m5913C0();
    }

    @Override // p186q0.InterfaceC2786m0
    /* JADX INFO: renamed from: C */
    public final void mo136C(C3248i c3248i) {
        InterfaceC0144e[] interfaceC0144eArr = AbstractC3258s.f11091a;
        C3259t c3259t = C3255p.f11073l;
        InterfaceC0144e[] interfaceC0144eArr2 = AbstractC3258s.f11091a;
        InterfaceC0144e interfaceC0144e = interfaceC0144eArr2[6];
        c3259t.m5856a(c3248i, Boolean.TRUE);
        c3248i.m5836d(C3255p.f11059C, this.f11174z);
        C3246g c3246g = this.f11173y;
        if (c3246g == null) {
            AbstractC3284h.m5903j("scrollAxisRange");
            throw null;
        }
        C3259t c3259t2 = C3255p.f11076o;
        InterfaceC0144e interfaceC0144e2 = interfaceC0144eArr2[10];
        c3259t2.m5856a(c3248i, c3246g);
        C3333z c3333z = this.f11169A;
        if (c3333z != null) {
            c3248i.m5836d(AbstractC3247h.f11010f, new C3240a(null, c3333z));
        }
        int i4 = 0;
        c3248i.m5836d(AbstractC3247h.f11030z, new C3240a(null, new C3257r(i4, new C3332y(this, i4))));
        C3365j c3365j = this.f11171w;
        C3359d c3359d = c3365j.f11365a;
        C3241b c3241b = c3365j.f11366b ? new C3241b(c3359d.mo5940i(), 1) : new C3241b(1, c3359d.mo5940i());
        C3259t c3259t3 = C3255p.f11067f;
        InterfaceC0144e interfaceC0144e3 = interfaceC0144eArr2[20];
        c3259t3.m5856a(c3248i, c3241b);
    }

    /* JADX INFO: renamed from: C0 */
    public final void m5913C0() {
        this.f11173y = new C3246g(new C3332y(this, 1), new C3332y(this, 2));
        this.f11169A = this.f11172x ? new C3333z(this, 1) : null;
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: r0 */
    public final boolean mo2419r0() {
        return false;
    }
}
