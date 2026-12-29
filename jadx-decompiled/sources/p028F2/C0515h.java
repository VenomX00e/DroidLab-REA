package p028F2;

import p106Y2.AbstractC1489d;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: F2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0515h {

    /* JADX INFO: renamed from: a */
    public final float f2382a;

    /* JADX INFO: renamed from: b */
    public final float f2383b;

    /* JADX INFO: renamed from: c */
    public final float f2384c;

    /* JADX INFO: renamed from: d */
    public final boolean f2385d;

    public C0515h(float f, float f4, float f5, boolean z4) {
        this.f2382a = f;
        this.f2383b = f4;
        this.f2384c = f5;
        this.f2385d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0515h)) {
            return false;
        }
        C0515h c0515h = (C0515h) obj;
        return Float.compare(this.f2382a, c0515h.f2382a) == 0 && Float.compare(this.f2383b, c0515h.f2383b) == 0 && Float.compare(this.f2384c, c0515h.f2384c) == 0 && this.f2385d == c0515h.f2385d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2385d) + AbstractC1489d.m2658h(this.f2384c, AbstractC1489d.m2658h(this.f2383b, Float.hashCode(this.f2382a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM5505c = AbstractC2864i.m5505c("Bokeh(x=", this.f2382a, ", y=", this.f2383b, ", r=");
        sbM5505c.append(this.f2384c);
        sbM5505c.append(", warm=");
        sbM5505c.append(this.f2385d);
        sbM5505c.append(")");
        return sbM5505c.toString();
    }
}
