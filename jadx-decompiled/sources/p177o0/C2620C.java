package p177o0;

import p045J0.C0913i;
import p087T.AbstractC1363k;
import p186q0.InterfaceC2796s;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: o0.C */
/* JADX INFO: loaded from: classes.dex */
public final class C2620C extends AbstractC1363k implements InterfaceC2796s {

    /* JADX INFO: renamed from: v */
    public InterfaceC3204c f8981v;

    /* JADX INFO: renamed from: w */
    public long f8982w;

    @Override // p186q0.InterfaceC2796s
    /* JADX INFO: renamed from: n */
    public final void mo5074n(long j4) {
        if (C0913i.m1718a(this.f8982w, j4)) {
            return;
        }
        this.f8981v.mo64h(new C0913i(j4));
        this.f8982w = j4;
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: r0 */
    public final boolean mo2419r0() {
        return true;
    }
}
