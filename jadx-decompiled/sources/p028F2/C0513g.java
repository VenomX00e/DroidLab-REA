package p028F2;

import p106Y2.AbstractC1489d;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: F2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0513g {

    /* JADX INFO: renamed from: a */
    public final float f2374a;

    /* JADX INFO: renamed from: b */
    public final float f2375b;

    /* JADX INFO: renamed from: c */
    public final float f2376c;

    public C0513g(float f, float f4, float f5) {
        this.f2374a = f;
        this.f2375b = f4;
        this.f2376c = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0513g)) {
            return false;
        }
        C0513g c0513g = (C0513g) obj;
        return Float.compare(this.f2374a, c0513g.f2374a) == 0 && Float.compare(this.f2375b, c0513g.f2375b) == 0 && Float.compare(this.f2376c, c0513g.f2376c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2376c) + AbstractC1489d.m2658h(this.f2375b, Float.hashCode(this.f2374a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbM5505c = AbstractC2864i.m5505c("Bloom(x=", this.f2374a, ", y=", this.f2375b, ", born=");
        sbM5505c.append(this.f2376c);
        sbM5505c.append(")");
        return sbM5505c.toString();
    }
}
