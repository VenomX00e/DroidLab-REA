package p212w;

import p045J0.C0909e;
import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: w.x */
/* JADX INFO: loaded from: classes.dex */
public final class C3237x {

    /* JADX INFO: renamed from: a */
    public final float f10988a;

    /* JADX INFO: renamed from: b */
    public final float f10989b;

    /* JADX INFO: renamed from: c */
    public final float f10990c;

    /* JADX INFO: renamed from: d */
    public final float f10991d;

    public C3237x(float f, float f4, float f5, float f6) {
        this.f10988a = f;
        this.f10989b = f4;
        this.f10990c = f5;
        this.f10991d = f6;
        if (f < 0.0f) {
            throw new IllegalArgumentException("Start padding must be non-negative");
        }
        if (f4 < 0.0f) {
            throw new IllegalArgumentException("Top padding must be non-negative");
        }
        if (f5 < 0.0f) {
            throw new IllegalArgumentException("End padding must be non-negative");
        }
        if (f6 < 0.0f) {
            throw new IllegalArgumentException("Bottom padding must be non-negative");
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3237x)) {
            return false;
        }
        C3237x c3237x = (C3237x) obj;
        return C0909e.m1712a(this.f10988a, c3237x.f10988a) && C0909e.m1712a(this.f10989b, c3237x.f10989b) && C0909e.m1712a(this.f10990c, c3237x.f10990c) && C0909e.m1712a(this.f10991d, c3237x.f10991d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f10991d) + AbstractC1489d.m2658h(this.f10990c, AbstractC1489d.m2658h(this.f10989b, Float.hashCode(this.f10988a) * 31, 31), 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) C0909e.m1713b(this.f10988a)) + ", top=" + ((Object) C0909e.m1713b(this.f10989b)) + ", end=" + ((Object) C0909e.m1713b(this.f10990c)) + ", bottom=" + ((Object) C0909e.m1713b(this.f10991d)) + ')';
    }
}
