package p028F2;

import p106Y2.AbstractC1489d;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: F2.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0532p0 {

    /* JADX INFO: renamed from: a */
    public final float f2440a;

    /* JADX INFO: renamed from: b */
    public final float f2441b;

    /* JADX INFO: renamed from: c */
    public final float f2442c;

    /* JADX INFO: renamed from: d */
    public final float f2443d;

    public C0532p0(float f, float f4, float f5, float f6) {
        this.f2440a = f;
        this.f2441b = f4;
        this.f2442c = f5;
        this.f2443d = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0532p0)) {
            return false;
        }
        C0532p0 c0532p0 = (C0532p0) obj;
        return Float.compare(this.f2440a, c0532p0.f2440a) == 0 && Float.compare(this.f2441b, c0532p0.f2441b) == 0 && Float.compare(this.f2442c, c0532p0.f2442c) == 0 && Float.compare(this.f2443d, c0532p0.f2443d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2443d) + AbstractC1489d.m2658h(this.f2442c, AbstractC1489d.m2658h(this.f2441b, Float.hashCode(this.f2440a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM5505c = AbstractC2864i.m5505c("Streak(x=", this.f2440a, ", speed=", this.f2441b, ", len=");
        sbM5505c.append(this.f2442c);
        sbM5505c.append(", phase=");
        sbM5505c.append(this.f2443d);
        sbM5505c.append(")");
        return sbM5505c.toString();
    }
}
