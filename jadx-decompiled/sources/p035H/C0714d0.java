package p035H;

import p176o.C2582A;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: H.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0714d0 {

    /* JADX INFO: renamed from: a */
    public final C2582A f2934a;

    public final boolean equals(Object obj) {
        if (obj instanceof C0714d0) {
            return AbstractC3284h.m5894a(this.f2934a, ((C0714d0) obj).f2934a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2934a.hashCode();
    }

    public final String toString() {
        return "MutableScatterMultiMap(map=" + this.f2934a + ')';
    }
}
