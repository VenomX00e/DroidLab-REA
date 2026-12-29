package androidx.compose.foundation.layout;

import p045J0.C0905a;
import p045J0.InterfaceC0906b;
import p087T.C1356d;
import p087T.InterfaceC1364l;
import p177o0.InterfaceC2632O;
import p212w.InterfaceC3229p;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1655b implements InterfaceC3229p {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0906b f5787a;

    /* JADX INFO: renamed from: b */
    public final long f5788b;

    public C1655b(InterfaceC2632O interfaceC2632O, long j4) {
        this.f5787a = interfaceC2632O;
        this.f5788b = j4;
    }

    @Override // p212w.InterfaceC3229p
    /* JADX INFO: renamed from: a */
    public final InterfaceC1364l mo3279a(C1356d c1356d) {
        return new BoxChildDataElement(c1356d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1655b)) {
            return false;
        }
        C1655b c1655b = (C1655b) obj;
        return AbstractC3284h.m5894a(this.f5787a, c1655b.f5787a) && C0905a.m1691b(this.f5788b, c1655b.f5788b);
    }

    public final int hashCode() {
        return Long.hashCode(this.f5788b) + (this.f5787a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.f5787a + ", constraints=" + ((Object) C0905a.m1700k(this.f5788b)) + ')';
    }
}
