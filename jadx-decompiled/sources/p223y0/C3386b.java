package p223y0;

import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: y0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C3386b {

    /* JADX INFO: renamed from: a */
    public final Object f11454a;

    /* JADX INFO: renamed from: b */
    public final int f11455b;

    /* JADX INFO: renamed from: c */
    public final int f11456c;

    /* JADX INFO: renamed from: d */
    public final String f11457d;

    public C3386b(Object obj, int i4, int i5, String str) {
        this.f11454a = obj;
        this.f11455b = i4;
        this.f11456c = i5;
        this.f11457d = str;
        if (i4 > i5) {
            throw new IllegalArgumentException("Reversed range is not supported");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3386b)) {
            return false;
        }
        C3386b c3386b = (C3386b) obj;
        return AbstractC3284h.m5894a(this.f11454a, c3386b.f11454a) && this.f11455b == c3386b.f11455b && this.f11456c == c3386b.f11456c && AbstractC3284h.m5894a(this.f11457d, c3386b.f11457d);
    }

    public final int hashCode() {
        Object obj = this.f11454a;
        return this.f11457d.hashCode() + AbstractC0025a.m40b(this.f11456c, AbstractC0025a.m40b(this.f11455b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        return "Range(item=" + this.f11454a + ", start=" + this.f11455b + ", end=" + this.f11456c + ", tag=" + this.f11457d + ')';
    }

    public C3386b(int i4, int i5, Object obj) {
        this(obj, i4, i5, "");
    }
}
