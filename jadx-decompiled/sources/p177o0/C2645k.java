package p177o0;

import p045J0.C0905a;
import p087T.AbstractC1363k;
import p186q0.AbstractC2747L;
import p186q0.InterfaceC2797t;
import p211v3.InterfaceC3207f;

/* JADX INFO: renamed from: o0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C2645k extends AbstractC1363k implements InterfaceC2797t {

    /* JADX INFO: renamed from: v */
    public InterfaceC3207f f9017v;

    public final String toString() {
        return "LayoutModifierImpl(measureBlock=" + this.f9017v + ')';
    }

    @Override // p186q0.InterfaceC2797t
    /* JADX INFO: renamed from: v */
    public final InterfaceC2659y mo139v(AbstractC2747L abstractC2747L, InterfaceC2657w interfaceC2657w, long j4) {
        return (InterfaceC2659y) this.f9017v.mo955c(abstractC2747L, interfaceC2657w, new C0905a(j4));
    }
}
