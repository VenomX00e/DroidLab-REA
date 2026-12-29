package p028F2;

import p106Y2.AbstractC1489d;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: F2.z */
/* JADX INFO: loaded from: classes.dex */
public final class C0551z {

    /* JADX INFO: renamed from: a */
    public final float f2504a;

    /* JADX INFO: renamed from: b */
    public final float f2505b;

    /* JADX INFO: renamed from: c */
    public final float f2506c;

    /* JADX INFO: renamed from: d */
    public final float f2507d;

    /* JADX INFO: renamed from: e */
    public final float f2508e;

    /* JADX INFO: renamed from: f */
    public final float f2509f;

    public C0551z(float f, float f4, float f5, float f6, float f7, float f8) {
        this.f2504a = f;
        this.f2505b = f4;
        this.f2506c = f5;
        this.f2507d = f6;
        this.f2508e = f7;
        this.f2509f = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0551z)) {
            return false;
        }
        C0551z c0551z = (C0551z) obj;
        return Float.compare(this.f2504a, c0551z.f2504a) == 0 && Float.compare(this.f2505b, c0551z.f2505b) == 0 && Float.compare(this.f2506c, c0551z.f2506c) == 0 && Float.compare(this.f2507d, c0551z.f2507d) == 0 && Float.compare(this.f2508e, c0551z.f2508e) == 0 && Float.compare(this.f2509f, c0551z.f2509f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2509f) + AbstractC1489d.m2658h(this.f2508e, AbstractC1489d.m2658h(this.f2507d, AbstractC1489d.m2658h(this.f2506c, AbstractC1489d.m2658h(this.f2505b, Float.hashCode(this.f2504a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM5505c = AbstractC2864i.m5505c("Fly(bx=", this.f2504a, ", by=", this.f2505b, ", dx=");
        sbM5505c.append(this.f2506c);
        sbM5505c.append(", dy=");
        sbM5505c.append(this.f2507d);
        sbM5505c.append(", blink=");
        sbM5505c.append(this.f2508e);
        sbM5505c.append(", phase=");
        sbM5505c.append(this.f2509f);
        sbM5505c.append(")");
        return sbM5505c.toString();
    }
}
