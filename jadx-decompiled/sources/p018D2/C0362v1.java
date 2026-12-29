package p018D2;

import p106Y2.AbstractC1489d;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: D2.v1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0362v1 {

    /* JADX INFO: renamed from: a */
    public final float f1816a;

    /* JADX INFO: renamed from: b */
    public final float f1817b;

    /* JADX INFO: renamed from: c */
    public final float f1818c;

    /* JADX INFO: renamed from: d */
    public final double f1819d;

    public C0362v1(float f, float f4, float f5, double d3) {
        this.f1816a = f;
        this.f1817b = f4;
        this.f1818c = f5;
        this.f1819d = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0362v1)) {
            return false;
        }
        C0362v1 c0362v1 = (C0362v1) obj;
        return Float.compare(this.f1816a, c0362v1.f1816a) == 0 && Float.compare(this.f1817b, c0362v1.f1817b) == 0 && Float.compare(this.f1818c, c0362v1.f1818c) == 0 && Double.compare(this.f1819d, c0362v1.f1819d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f1819d) + AbstractC1489d.m2658h(this.f1818c, AbstractC1489d.m2658h(this.f1817b, Float.hashCode(this.f1816a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM5505c = AbstractC2864i.m5505c("FingerVector(dx=", this.f1816a, ", dy=", this.f1817b, ", dist=");
        sbM5505c.append(this.f1818c);
        sbM5505c.append(", angle=");
        sbM5505c.append(this.f1819d);
        sbM5505c.append(")");
        return sbM5505c.toString();
    }
}
