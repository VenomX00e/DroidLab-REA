package androidx.compose.p116ui.draw;

import p087T.AbstractC1363k;
import p101X.C1448d;
import p186q0.AbstractC2751P;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
final class DrawBehindElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3204c f5806a;

    public DrawBehindElement(InterfaceC3204c interfaceC3204c) {
        this.f5806a = interfaceC3204c;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        C1448d c1448d = new C1448d();
        c1448d.f5086v = this.f5806a;
        return c1448d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawBehindElement) && AbstractC3284h.m5894a(this.f5806a, ((DrawBehindElement) obj).f5806a);
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        ((C1448d) abstractC1363k).f5086v = this.f5806a;
    }

    public final int hashCode() {
        return this.f5806a.hashCode();
    }

    public final String toString() {
        return "DrawBehindElement(onDraw=" + this.f5806a + ')';
    }
}
