package p028F2;

import p106Y2.AbstractC1489d;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: F2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0511f {

    /* JADX INFO: renamed from: a */
    public final float f2368a;

    /* JADX INFO: renamed from: b */
    public final float f2369b;

    /* JADX INFO: renamed from: c */
    public final float f2370c;

    public C0511f(float f, float f4, float f5) {
        this.f2368a = f;
        this.f2369b = f4;
        this.f2370c = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0511f)) {
            return false;
        }
        C0511f c0511f = (C0511f) obj;
        return Float.compare(this.f2368a, c0511f.f2368a) == 0 && Float.compare(this.f2369b, c0511f.f2369b) == 0 && Float.compare(this.f2370c, c0511f.f2370c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2370c) + AbstractC1489d.m2658h(this.f2369b, Float.hashCode(this.f2368a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbM5505c = AbstractC2864i.m5505c("Blade(x=", this.f2368a, ", lean=", this.f2369b, ", len=");
        sbM5505c.append(this.f2370c);
        sbM5505c.append(")");
        return sbM5505c.toString();
    }
}
