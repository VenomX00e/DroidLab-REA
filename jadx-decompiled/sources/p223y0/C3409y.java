package p223y0;

import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: y0.y */
/* JADX INFO: loaded from: classes.dex */
public final class C3409y {

    /* JADX INFO: renamed from: a */
    public final C3405u f11602a;

    /* JADX INFO: renamed from: b */
    public final C3405u f11603b;

    /* JADX INFO: renamed from: c */
    public final C3405u f11604c;

    /* JADX INFO: renamed from: d */
    public final C3405u f11605d;

    public C3409y(C3405u c3405u, C3405u c3405u2, C3405u c3405u3, C3405u c3405u4) {
        this.f11602a = c3405u;
        this.f11603b = c3405u2;
        this.f11604c = c3405u3;
        this.f11605d = c3405u4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C3409y)) {
            return false;
        }
        C3409y c3409y = (C3409y) obj;
        return AbstractC3284h.m5894a(this.f11602a, c3409y.f11602a) && AbstractC3284h.m5894a(this.f11603b, c3409y.f11603b) && AbstractC3284h.m5894a(this.f11604c, c3409y.f11604c) && AbstractC3284h.m5894a(this.f11605d, c3409y.f11605d);
    }

    public final int hashCode() {
        C3405u c3405u = this.f11602a;
        int iHashCode = (c3405u != null ? c3405u.hashCode() : 0) * 31;
        C3405u c3405u2 = this.f11603b;
        int iHashCode2 = (iHashCode + (c3405u2 != null ? c3405u2.hashCode() : 0)) * 31;
        C3405u c3405u3 = this.f11604c;
        int iHashCode3 = (iHashCode2 + (c3405u3 != null ? c3405u3.hashCode() : 0)) * 31;
        C3405u c3405u4 = this.f11605d;
        return iHashCode3 + (c3405u4 != null ? c3405u4.hashCode() : 0);
    }
}
