package p223y0;

import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: y0.p */
/* JADX INFO: loaded from: classes.dex */
public final class C3400p {

    /* JADX INFO: renamed from: a */
    public final C3399o f11498a;

    public C3400p(C3399o c3399o) {
        this.f11498a = c3399o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3400p)) {
            return false;
        }
        C3400p c3400p = (C3400p) obj;
        if (!AbstractC3284h.m5894a(this.f11498a, c3400p.f11498a)) {
            return false;
        }
        c3400p.getClass();
        return true;
    }

    public final int hashCode() {
        C3399o c3399o = this.f11498a;
        if (c3399o != null) {
            return c3399o.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=null, paragraphSyle=" + this.f11498a + ')';
    }
}
