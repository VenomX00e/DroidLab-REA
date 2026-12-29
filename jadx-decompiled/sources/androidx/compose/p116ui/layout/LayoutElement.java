package androidx.compose.p116ui.layout;

import p087T.AbstractC1363k;
import p177o0.C2645k;
import p186q0.AbstractC2751P;
import p211v3.InterfaceC3207f;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
final class LayoutElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3207f f5834a;

    public LayoutElement(InterfaceC3207f interfaceC3207f) {
        this.f5834a = interfaceC3207f;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        C2645k c2645k = new C2645k();
        c2645k.f9017v = this.f5834a;
        return c2645k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutElement) && AbstractC3284h.m5894a(this.f5834a, ((LayoutElement) obj).f5834a);
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        ((C2645k) abstractC1363k).f9017v = this.f5834a;
    }

    public final int hashCode() {
        return this.f5834a.hashCode();
    }

    public final String toString() {
        return "LayoutElement(measure=" + this.f5834a + ')';
    }
}
