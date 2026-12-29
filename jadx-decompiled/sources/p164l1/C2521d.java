package p164l1;

import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: l1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2521d {

    /* JADX INFO: renamed from: a */
    public final String f8736a;

    public C2521d(String str) {
        AbstractC3284h.m5898e(str, "name");
        this.f8736a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2521d)) {
            return false;
        }
        return AbstractC3284h.m5894a(this.f8736a, ((C2521d) obj).f8736a);
    }

    public final int hashCode() {
        return this.f8736a.hashCode();
    }

    public final String toString() {
        return this.f8736a;
    }
}
