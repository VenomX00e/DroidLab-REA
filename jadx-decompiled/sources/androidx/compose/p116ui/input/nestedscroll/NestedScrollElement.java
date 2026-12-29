package androidx.compose.p116ui.input.nestedscroll;

import p008B2.C0039g;
import p010C.C0051g;
import p087T.AbstractC1363k;
import p154j0.C2315f;
import p154j0.InterfaceC2310a;
import p186q0.AbstractC2751P;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
final class NestedScrollElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2310a f5830a;

    public NestedScrollElement(InterfaceC2310a interfaceC2310a) {
        this.f5830a = interfaceC2310a;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        return new C2315f(this.f5830a, null);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof NestedScrollElement) && AbstractC3284h.m5894a(((NestedScrollElement) obj).f5830a, this.f5830a);
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        C2315f c2315f = (C2315f) abstractC1363k;
        c2315f.f8044v = this.f5830a;
        C0039g c0039g = c2315f.f8045w;
        if (((C2315f) c0039g.f98j) == c2315f) {
            c0039g.f98j = null;
        }
        C0039g c0039g2 = new C0039g(27);
        c2315f.f8045w = c0039g2;
        if (c2315f.f4914u) {
            c0039g2.f98j = c2315f;
            c0039g2.f99k = new C0051g(15, c2315f);
            c0039g2.f100l = c2315f.m2418q0();
        }
    }

    public final int hashCode() {
        return this.f5830a.hashCode() * 31;
    }
}
