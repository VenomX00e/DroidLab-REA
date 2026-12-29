package p028F2;

import p106Y2.AbstractC1489d;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: F2.U */
/* JADX INFO: loaded from: classes.dex */
public final class C0495U {

    /* JADX INFO: renamed from: a */
    public final float f2316a;

    /* JADX INFO: renamed from: b */
    public final float f2317b;

    /* JADX INFO: renamed from: c */
    public final float f2318c;

    /* JADX INFO: renamed from: d */
    public final float f2319d;

    public C0495U(float f, float f4, float f5, float f6) {
        this.f2316a = f;
        this.f2317b = f4;
        this.f2318c = f5;
        this.f2319d = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0495U)) {
            return false;
        }
        C0495U c0495u = (C0495U) obj;
        return Float.compare(this.f2316a, c0495u.f2316a) == 0 && Float.compare(this.f2317b, c0495u.f2317b) == 0 && Float.compare(this.f2318c, c0495u.f2318c) == 0 && Float.compare(this.f2319d, c0495u.f2319d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2319d) + AbstractC1489d.m2658h(this.f2318c, AbstractC1489d.m2658h(this.f2317b, Float.hashCode(this.f2316a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM5505c = AbstractC2864i.m5505c("Runner(x=", this.f2316a, ", speed=", this.f2317b, ", r=");
        sbM5505c.append(this.f2318c);
        sbM5505c.append(", phase=");
        sbM5505c.append(this.f2319d);
        sbM5505c.append(")");
        return sbM5505c.toString();
    }
}
