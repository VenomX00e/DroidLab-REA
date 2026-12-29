package p223y0;

import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: y0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C3391g extends AbstractC3392h {

    /* JADX INFO: renamed from: a */
    public final String f11473a;

    /* JADX INFO: renamed from: b */
    public final C3409y f11474b;

    public C3391g(String str, C3409y c3409y) {
        this.f11473a = str;
        this.f11474b = c3409y;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3391g)) {
            return false;
        }
        C3391g c3391g = (C3391g) obj;
        if (!AbstractC3284h.m5894a(this.f11473a, c3391g.f11473a) || !AbstractC3284h.m5894a(this.f11474b, c3391g.f11474b)) {
            return false;
        }
        c3391g.getClass();
        return true;
    }

    public final int hashCode() {
        int iHashCode = this.f11473a.hashCode() * 31;
        C3409y c3409y = this.f11474b;
        return (iHashCode + (c3409y != null ? c3409y.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "LinkAnnotation.Url(url=" + this.f11473a + ')';
    }
}
