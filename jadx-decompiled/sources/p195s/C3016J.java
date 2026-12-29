package p195s;

import p035H.C0758y0;
import p087T.AbstractC1363k;
import p186q0.AbstractC2739D;
import p186q0.InterfaceC2764b0;
import p186q0.InterfaceC2775h;
import p216w3.C3295s;
import p217x.C3327t;

/* JADX INFO: renamed from: s.J */
/* JADX INFO: loaded from: classes.dex */
public final class C3016J extends AbstractC1363k implements InterfaceC2775h, InterfaceC2764b0 {

    /* JADX INFO: renamed from: v */
    public C3327t f10360v;

    /* JADX INFO: renamed from: w */
    public boolean f10361w;

    @Override // p186q0.InterfaceC2764b0
    /* JADX INFO: renamed from: H */
    public final void mo2546H() {
        C3295s c3295s = new C3295s();
        AbstractC2739D.m5293q(this, new C0758y0(c3295s, 11, this));
        C3327t c3327t = (C3327t) c3295s.f11164i;
        if (this.f10361w) {
            C3327t c3327t2 = this.f10360v;
            if (c3327t2 != null) {
                c3327t2.m5927b();
            }
            if (c3327t != null) {
                c3327t.m5926a();
            } else {
                c3327t = null;
            }
            this.f10360v = c3327t;
        }
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: r0 */
    public final boolean mo2419r0() {
        return false;
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: w0 */
    public final void mo2424w0() {
        C3327t c3327t = this.f10360v;
        if (c3327t != null) {
            c3327t.m5927b();
        }
        this.f10360v = null;
    }
}
