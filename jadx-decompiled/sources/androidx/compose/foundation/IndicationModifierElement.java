package androidx.compose.foundation;

import p087T.AbstractC1363k;
import p186q0.AbstractC2751P;
import p195s.C3007A;
import p195s.C3024S;
import p195s.C3059z;
import p207v.C3182g;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
final class IndicationModifierElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final C3182g f5757a;

    /* JADX INFO: renamed from: b */
    public final C3007A f5758b;

    public IndicationModifierElement(C3182g c3182g, C3007A c3007a) {
        this.f5757a = c3182g;
        this.f5758b = c3007a;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        C3059z c3059z = new C3059z(this.f5757a);
        C3024S c3024s = new C3024S();
        c3024s.f10376x = c3059z;
        c3024s.m5421C0(c3059z);
        return c3024s;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndicationModifierElement)) {
            return false;
        }
        IndicationModifierElement indicationModifierElement = (IndicationModifierElement) obj;
        return AbstractC3284h.m5894a(this.f5757a, indicationModifierElement.f5757a) && AbstractC3284h.m5894a(this.f5758b, indicationModifierElement.f5758b);
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        C3024S c3024s = (C3024S) abstractC1363k;
        C3059z c3059z = new C3059z(this.f5757a);
        c3024s.m5422D0(c3024s.f10376x);
        c3024s.f10376x = c3059z;
        c3024s.m5421C0(c3059z);
    }

    public final int hashCode() {
        int iHashCode = this.f5757a.hashCode() * 31;
        this.f5758b.getClass();
        return iHashCode - 1;
    }
}
