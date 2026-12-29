package p223y0;

import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: y0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C3390f extends AbstractC3392h {

    /* JADX INFO: renamed from: a */
    public final String f11471a;

    /* JADX INFO: renamed from: b */
    public final C3409y f11472b;

    public C3390f(String str, C3409y c3409y) {
        this.f11471a = str;
        this.f11472b = c3409y;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3390f)) {
            return false;
        }
        C3390f c3390f = (C3390f) obj;
        if (!AbstractC3284h.m5894a(this.f11471a, c3390f.f11471a) || !AbstractC3284h.m5894a(this.f11472b, c3390f.f11472b)) {
            return false;
        }
        c3390f.getClass();
        return true;
    }

    public final int hashCode() {
        int iHashCode = this.f11471a.hashCode() * 31;
        C3409y c3409y = this.f11472b;
        return (iHashCode + (c3409y != null ? c3409y.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "LinkAnnotation.Clickable(tag=" + this.f11471a + ')';
    }
}
