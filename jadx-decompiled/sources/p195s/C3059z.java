package p195s;

import p029F3.AbstractC0624y;
import p087T.AbstractC1363k;
import p112a0.C1574r;
import p123c0.C1848b;
import p123c0.InterfaceC1850d;
import p186q0.C2738C;
import p186q0.InterfaceC2783l;
import p207v.C3182g;

/* JADX INFO: renamed from: s.z */
/* JADX INFO: loaded from: classes.dex */
public final class C3059z extends AbstractC1363k implements InterfaceC2783l {

    /* JADX INFO: renamed from: v */
    public final C3182g f10505v;

    /* JADX INFO: renamed from: w */
    public boolean f10506w;

    /* JADX INFO: renamed from: x */
    public boolean f10507x;

    /* JADX INFO: renamed from: y */
    public boolean f10508y;

    public C3059z(C3182g c3182g) {
        this.f10505v = c3182g;
    }

    @Override // p186q0.InterfaceC2783l
    /* JADX INFO: renamed from: b */
    public final void mo138b(C2738C c2738c) {
        c2738c.m5275b();
        C1848b c1848b = c2738c.f9346i;
        if (this.f10506w) {
            InterfaceC1850d.m3757B(c2738c, C1574r.m2986b(0.3f, C1574r.f5398b), 0L, c1848b.mo3767c(), null, 122);
        } else if (this.f10507x || this.f10508y) {
            InterfaceC1850d.m3757B(c2738c, C1574r.m2986b(0.1f, C1574r.f5398b), 0L, c1848b.mo3767c(), null, 122);
        }
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: u0 */
    public final void mo2422u0() {
        AbstractC0624y.m1215r(m2418q0(), null, new C3058y(this, null), 3);
    }
}
