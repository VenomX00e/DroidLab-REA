package p028F2;

import p106Y2.AbstractC1489d;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: F2.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0521k {

    /* JADX INFO: renamed from: a */
    public final float f2399a;

    /* JADX INFO: renamed from: b */
    public final float f2400b;

    /* JADX INFO: renamed from: c */
    public final float f2401c;

    /* JADX INFO: renamed from: d */
    public final float f2402d;

    public C0521k(float f, float f4, float f5, float f6) {
        this.f2399a = f;
        this.f2400b = f4;
        this.f2401c = f5;
        this.f2402d = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0521k)) {
            return false;
        }
        C0521k c0521k = (C0521k) obj;
        return Float.compare(this.f2399a, c0521k.f2399a) == 0 && Float.compare(this.f2400b, c0521k.f2400b) == 0 && Float.compare(this.f2401c, c0521k.f2401c) == 0 && Float.compare(this.f2402d, c0521k.f2402d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2402d) + AbstractC1489d.m2658h(this.f2401c, AbstractC1489d.m2658h(this.f2400b, Float.hashCode(this.f2399a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM5505c = AbstractC2864i.m5505c("Bubble(fx=", this.f2399a, ", speed=", this.f2400b, ", r=");
        sbM5505c.append(this.f2401c);
        sbM5505c.append(", phase=");
        sbM5505c.append(this.f2402d);
        sbM5505c.append(")");
        return sbM5505c.toString();
    }
}
