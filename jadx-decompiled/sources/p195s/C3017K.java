package p195s;

import p087T.AbstractC1363k;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2760Z;
import p186q0.InterfaceC2785m;
import p186q0.InterfaceC2792p0;

/* JADX INFO: renamed from: s.K */
/* JADX INFO: loaded from: classes.dex */
public final class C3017K extends AbstractC1363k implements InterfaceC2792p0, InterfaceC2785m {

    /* JADX INFO: renamed from: x */
    public static final C3029X f10362x = new C3029X(4);

    /* JADX INFO: renamed from: v */
    public boolean f10363v;

    /* JADX INFO: renamed from: w */
    public AbstractC2760Z f10364w;

    /* JADX INFO: renamed from: C0 */
    public final C3018L m5724C0() {
        if (!this.f4914u) {
            return null;
        }
        InterfaceC2792p0 interfaceC2792p0M5286j = AbstractC2739D.m5286j(this, C3018L.f10365w);
        if (interfaceC2792p0M5286j instanceof C3018L) {
            return (C3018L) interfaceC2792p0M5286j;
        }
        return null;
    }

    @Override // p186q0.InterfaceC2792p0
    /* JADX INFO: renamed from: l */
    public final Object mo2529l() {
        return f10362x;
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: r0 */
    public final boolean mo2419r0() {
        return false;
    }

    @Override // p186q0.InterfaceC2785m
    /* JADX INFO: renamed from: x */
    public final void mo5073x(AbstractC2760Z abstractC2760Z) {
        C3018L c3018lM5724C0;
        this.f10364w = abstractC2760Z;
        if (this.f10363v) {
            if (!abstractC2760Z.mo5369G0().f4914u) {
                C3018L c3018lM5724C1 = m5724C0();
                if (c3018lM5724C1 != null) {
                    c3018lM5724C1.m5725C0(null);
                    return;
                }
                return;
            }
            AbstractC2760Z abstractC2760Z2 = this.f10364w;
            if (abstractC2760Z2 == null || !abstractC2760Z2.mo5369G0().f4914u || (c3018lM5724C0 = m5724C0()) == null) {
                return;
            }
            c3018lM5724C0.m5725C0(this.f10364w);
        }
    }
}
