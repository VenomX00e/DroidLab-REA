package p112a0;

import p035H.C0721g;
import p087T.AbstractC1363k;
import p156j3.C2358u;
import p177o0.AbstractC2624G;
import p177o0.InterfaceC2657w;
import p177o0.InterfaceC2659y;
import p186q0.AbstractC2747L;
import p186q0.InterfaceC2797t;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: a0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1569m extends AbstractC1363k implements InterfaceC2797t {

    /* JADX INFO: renamed from: v */
    public InterfaceC3204c f5391v;

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: r0 */
    public final boolean mo2419r0() {
        return false;
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.f5391v + ')';
    }

    @Override // p186q0.InterfaceC2797t
    /* JADX INFO: renamed from: v */
    public final InterfaceC2659y mo139v(AbstractC2747L abstractC2747L, InterfaceC2657w interfaceC2657w, long j4) {
        AbstractC2624G abstractC2624GMo5123d = interfaceC2657w.mo5123d(j4);
        return abstractC2747L.mo5110p0(abstractC2624GMo5123d.f8985i, abstractC2624GMo5123d.f8986j, C2358u.f8137i, new C0721g(abstractC2624GMo5123d, 5, this));
    }
}
