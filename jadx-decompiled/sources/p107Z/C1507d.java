package p107Z;

import p019D3.AbstractC0388i;
import p106Y2.AbstractC1489d;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: Z.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1507d {

    /* JADX INFO: renamed from: e */
    public static final C1507d f5255e = new C1507d(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: a */
    public final float f5256a;

    /* JADX INFO: renamed from: b */
    public final float f5257b;

    /* JADX INFO: renamed from: c */
    public final float f5258c;

    /* JADX INFO: renamed from: d */
    public final float f5259d;

    public C1507d(float f, float f4, float f5, float f6) {
        this.f5256a = f;
        this.f5257b = f4;
        this.f5258c = f5;
        this.f5259d = f6;
    }

    /* JADX INFO: renamed from: a */
    public final long m2729a() {
        return AbstractC2686a.m5193e((m2731c() / 2.0f) + this.f5256a, (m2730b() / 2.0f) + this.f5257b);
    }

    /* JADX INFO: renamed from: b */
    public final float m2730b() {
        return this.f5259d - this.f5257b;
    }

    /* JADX INFO: renamed from: c */
    public final float m2731c() {
        return this.f5258c - this.f5256a;
    }

    /* JADX INFO: renamed from: d */
    public final C1507d m2732d(float f, float f4) {
        return new C1507d(this.f5256a + f, this.f5257b + f4, this.f5258c + f, this.f5259d + f4);
    }

    /* JADX INFO: renamed from: e */
    public final C1507d m2733e(long j4) {
        return new C1507d(C1506c.m2722d(j4) + this.f5256a, C1506c.m2723e(j4) + this.f5257b, C1506c.m2722d(j4) + this.f5258c, C1506c.m2723e(j4) + this.f5259d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1507d)) {
            return false;
        }
        C1507d c1507d = (C1507d) obj;
        return Float.compare(this.f5256a, c1507d.f5256a) == 0 && Float.compare(this.f5257b, c1507d.f5257b) == 0 && Float.compare(this.f5258c, c1507d.f5258c) == 0 && Float.compare(this.f5259d, c1507d.f5259d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5259d) + AbstractC1489d.m2658h(this.f5258c, AbstractC1489d.m2658h(this.f5257b, Float.hashCode(this.f5256a) * 31, 31), 31);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + AbstractC0388i.m924W(this.f5256a) + ", " + AbstractC0388i.m924W(this.f5257b) + ", " + AbstractC0388i.m924W(this.f5258c) + ", " + AbstractC0388i.m924W(this.f5259d) + ')';
    }
}
