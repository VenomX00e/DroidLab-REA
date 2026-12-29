package p028F2;

import p106Y2.AbstractC1489d;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: F2.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0530o0 {

    /* JADX INFO: renamed from: a */
    public final float f2434a;

    /* JADX INFO: renamed from: b */
    public final float f2435b;

    /* JADX INFO: renamed from: c */
    public final float f2436c;

    /* JADX INFO: renamed from: d */
    public final float f2437d;

    public C0530o0(float f, float f4, float f5, float f6) {
        this.f2434a = f;
        this.f2435b = f4;
        this.f2436c = f5;
        this.f2437d = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0530o0)) {
            return false;
        }
        C0530o0 c0530o0 = (C0530o0) obj;
        return Float.compare(this.f2434a, c0530o0.f2434a) == 0 && Float.compare(this.f2435b, c0530o0.f2435b) == 0 && Float.compare(this.f2436c, c0530o0.f2436c) == 0 && Float.compare(this.f2437d, c0530o0.f2437d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2437d) + AbstractC1489d.m2658h(this.f2436c, AbstractC1489d.m2658h(this.f2435b, Float.hashCode(this.f2434a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM5505c = AbstractC2864i.m5505c("Star(rFrac=", this.f2434a, ", a0=", this.f2435b, ", size=");
        sbM5505c.append(this.f2436c);
        sbM5505c.append(", alpha=");
        sbM5505c.append(this.f2437d);
        sbM5505c.append(")");
        return sbM5505c.toString();
    }
}
