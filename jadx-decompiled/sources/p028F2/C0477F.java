package p028F2;

import p106Y2.AbstractC1489d;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: F2.F */
/* JADX INFO: loaded from: classes.dex */
public final class C0477F {

    /* JADX INFO: renamed from: a */
    public final float f2233a;

    /* JADX INFO: renamed from: b */
    public final float f2234b;

    /* JADX INFO: renamed from: c */
    public final float f2235c;

    /* JADX INFO: renamed from: d */
    public final float f2236d;

    public C0477F(float f, float f4, float f5, float f6) {
        this.f2233a = f;
        this.f2234b = f4;
        this.f2235c = f5;
        this.f2236d = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0477F)) {
            return false;
        }
        C0477F c0477f = (C0477F) obj;
        return Float.compare(this.f2233a, c0477f.f2233a) == 0 && Float.compare(this.f2234b, c0477f.f2234b) == 0 && Float.compare(this.f2235c, c0477f.f2235c) == 0 && Float.compare(this.f2236d, c0477f.f2236d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2236d) + AbstractC1489d.m2658h(this.f2235c, AbstractC1489d.m2658h(this.f2234b, Float.hashCode(this.f2233a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM5505c = AbstractC2864i.m5505c("Lantern(x=", this.f2233a, ", speed=", this.f2234b, ", w=");
        sbM5505c.append(this.f2235c);
        sbM5505c.append(", phase=");
        sbM5505c.append(this.f2236d);
        sbM5505c.append(")");
        return sbM5505c.toString();
    }
}
