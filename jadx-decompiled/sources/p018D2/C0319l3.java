package p018D2;

import p106Y2.AbstractC1489d;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: D2.l3 */
/* JADX INFO: loaded from: classes.dex */
public final class C0319l3 {

    /* JADX INFO: renamed from: a */
    public final float f1413a;

    /* JADX INFO: renamed from: b */
    public final float f1414b;

    /* JADX INFO: renamed from: c */
    public final long f1415c;

    public C0319l3(float f, float f4, long j4) {
        this.f1413a = f;
        this.f1414b = f4;
        this.f1415c = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0319l3)) {
            return false;
        }
        C0319l3 c0319l3 = (C0319l3) obj;
        return Float.compare(this.f1413a, c0319l3.f1413a) == 0 && Float.compare(this.f1414b, c0319l3.f1414b) == 0 && this.f1415c == c0319l3.f1415c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1415c) + AbstractC1489d.m2658h(this.f1414b, Float.hashCode(this.f1413a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbM5505c = AbstractC2864i.m5505c("TrailPoint(x=", this.f1413a, ", y=", this.f1414b, ", timestamp=");
        sbM5505c.append(this.f1415c);
        sbM5505c.append(")");
        return sbM5505c.toString();
    }
}
