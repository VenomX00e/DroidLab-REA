package androidx.compose.p116ui.graphics;

import p087T.AbstractC1363k;
import p112a0.C1569m;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2751P;
import p186q0.AbstractC2760Z;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
final class BlockGraphicsLayerElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3204c f5820a;

    public BlockGraphicsLayerElement(InterfaceC3204c interfaceC3204c) {
        this.f5820a = interfaceC3204c;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        C1569m c1569m = new C1569m();
        c1569m.f5391v = this.f5820a;
        return c1569m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BlockGraphicsLayerElement) && AbstractC3284h.m5894a(this.f5820a, ((BlockGraphicsLayerElement) obj).f5820a);
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        C1569m c1569m = (C1569m) abstractC1363k;
        c1569m.f5391v = this.f5820a;
        AbstractC2760Z abstractC2760Z = AbstractC2739D.m5294r(c1569m, 2).f9492t;
        if (abstractC2760Z != null) {
            abstractC2760Z.m5388Z0(c1569m.f5391v, true);
        }
    }

    public final int hashCode() {
        return this.f5820a.hashCode();
    }

    public final String toString() {
        return "BlockGraphicsLayerElement(block=" + this.f5820a + ')';
    }
}
