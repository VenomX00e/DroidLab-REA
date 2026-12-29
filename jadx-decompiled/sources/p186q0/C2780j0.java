package p186q0;

import p177o0.InterfaceC2659y;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: q0.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2780j0 implements InterfaceC2774g0 {

    /* JADX INFO: renamed from: i */
    public final InterfaceC2659y f9543i;

    /* JADX INFO: renamed from: j */
    public final AbstractC2747L f9544j;

    public C2780j0(InterfaceC2659y interfaceC2659y, AbstractC2747L abstractC2747L) {
        this.f9543i = interfaceC2659y;
        this.f9544j = abstractC2747L;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2780j0)) {
            return false;
        }
        C2780j0 c2780j0 = (C2780j0) obj;
        return AbstractC3284h.m5894a(this.f9543i, c2780j0.f9543i) && AbstractC3284h.m5894a(this.f9544j, c2780j0.f9544j);
    }

    public final int hashCode() {
        return this.f9544j.hashCode() + (this.f9543i.hashCode() * 31);
    }

    @Override // p186q0.InterfaceC2774g0
    /* JADX INFO: renamed from: s */
    public final boolean mo5259s() {
        return this.f9544j.mo5334f0().mo5104C();
    }

    public final String toString() {
        return "PlaceableResult(result=" + this.f9543i + ", placeable=" + this.f9544j + ')';
    }
}
