package p027F1;

import android.graphics.Rect;
import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0459b {

    /* JADX INFO: renamed from: a */
    public final int f2173a;

    /* JADX INFO: renamed from: b */
    public final int f2174b;

    /* JADX INFO: renamed from: c */
    public final int f2175c;

    /* JADX INFO: renamed from: d */
    public final int f2176d;

    public C0459b(Rect rect) {
        int i4 = rect.left;
        int i5 = rect.top;
        int i6 = rect.right;
        int i7 = rect.bottom;
        this.f2173a = i4;
        this.f2174b = i5;
        this.f2175c = i6;
        this.f2176d = i7;
        if (i4 > i6) {
            throw new IllegalArgumentException(AbstractC0025a.m45g(i4, i6, "Left must be less than or equal to right, left: ", ", right: ").toString());
        }
        if (i5 > i7) {
            throw new IllegalArgumentException(AbstractC0025a.m45g(i5, i7, "top must be less than or equal to bottom, top: ", ", bottom: ").toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public final Rect m1050a() {
        return new Rect(this.f2173a, this.f2174b, this.f2175c, this.f2176d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C0459b.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type androidx.window.core.Bounds");
        C0459b c0459b = (C0459b) obj;
        return this.f2173a == c0459b.f2173a && this.f2174b == c0459b.f2174b && this.f2175c == c0459b.f2175c && this.f2176d == c0459b.f2176d;
    }

    public final int hashCode() {
        return (((((this.f2173a * 31) + this.f2174b) * 31) + this.f2175c) * 31) + this.f2176d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C0459b.class.getSimpleName());
        sb.append(" { [");
        sb.append(this.f2173a);
        sb.append(',');
        sb.append(this.f2174b);
        sb.append(',');
        sb.append(this.f2175c);
        sb.append(',');
        return AbstractC0025a.m50l(sb, this.f2176d, "] }");
    }
}
