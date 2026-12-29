package androidx.compose.foundation.lazy.layout;

import p087T.AbstractC1363k;
import p186q0.AbstractC2751P;
import p216w3.AbstractC3284h;
import p217x.C3307I;
import p217x.C3330w;

/* JADX INFO: loaded from: classes.dex */
final class TraversablePrefetchStateModifierElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final C3330w f5794a;

    public TraversablePrefetchStateModifierElement(C3330w c3330w) {
        this.f5794a = c3330w;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        C3307I c3307i = new C3307I();
        c3307i.f11192v = this.f5794a;
        return c3307i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TraversablePrefetchStateModifierElement) && AbstractC3284h.m5894a(this.f5794a, ((TraversablePrefetchStateModifierElement) obj).f5794a);
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        ((C3307I) abstractC1363k).f11192v = this.f5794a;
    }

    public final int hashCode() {
        return this.f5794a.hashCode();
    }

    public final String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.f5794a + ')';
    }
}
