package androidx.compose.foundation;

import p087T.AbstractC1363k;
import p106Y2.AbstractC1489d;
import p112a0.AbstractC1550I;
import p112a0.AbstractC1570n;
import p112a0.C1574r;
import p112a0.InterfaceC1552K;
import p186q0.AbstractC2751P;
import p195s.C3048o;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
final class BackgroundElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final long f5747a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1570n f5748b;

    /* JADX INFO: renamed from: c */
    public final float f5749c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC1552K f5750d;

    public BackgroundElement(long j4, AbstractC1550I abstractC1550I, InterfaceC1552K interfaceC1552K, int i4) {
        j4 = (i4 & 1) != 0 ? C1574r.f5403g : j4;
        abstractC1550I = (i4 & 2) != 0 ? null : abstractC1550I;
        this.f5747a = j4;
        this.f5748b = abstractC1550I;
        this.f5749c = 1.0f;
        this.f5750d = interfaceC1552K;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        C3048o c3048o = new C3048o();
        c3048o.f10451v = this.f5747a;
        c3048o.f10452w = this.f5748b;
        c3048o.f10453x = this.f5749c;
        c3048o.f10454y = this.f5750d;
        c3048o.f10455z = 9205357640488583168L;
        return c3048o;
    }

    public final boolean equals(Object obj) {
        BackgroundElement backgroundElement = obj instanceof BackgroundElement ? (BackgroundElement) obj : null;
        return backgroundElement != null && C1574r.m2987c(this.f5747a, backgroundElement.f5747a) && AbstractC3284h.m5894a(this.f5748b, backgroundElement.f5748b) && this.f5749c == backgroundElement.f5749c && AbstractC3284h.m5894a(this.f5750d, backgroundElement.f5750d);
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        C3048o c3048o = (C3048o) abstractC1363k;
        c3048o.f10451v = this.f5747a;
        c3048o.f10452w = this.f5748b;
        c3048o.f10453x = this.f5749c;
        c3048o.f10454y = this.f5750d;
    }

    public final int hashCode() {
        int i4 = C1574r.f5404h;
        int iHashCode = Long.hashCode(this.f5747a) * 31;
        AbstractC1570n abstractC1570n = this.f5748b;
        return this.f5750d.hashCode() + AbstractC1489d.m2658h(this.f5749c, (iHashCode + (abstractC1570n != null ? abstractC1570n.hashCode() : 0)) * 31, 31);
    }
}
