package p028F2;

import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0507d {

    /* JADX INFO: renamed from: a */
    public final int f2353a;

    /* JADX INFO: renamed from: b */
    public final boolean f2354b;

    /* JADX INFO: renamed from: c */
    public final float f2355c;

    /* JADX INFO: renamed from: d */
    public final float f2356d;

    /* JADX INFO: renamed from: e */
    public final int f2357e;

    /* JADX INFO: renamed from: f */
    public final String f2358f;

    public C0507d(int i4, boolean z4, float f, float f4, int i5, String str) {
        this.f2353a = i4;
        this.f2354b = z4;
        this.f2355c = f;
        this.f2356d = f4;
        this.f2357e = i5;
        this.f2358f = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0507d)) {
            return false;
        }
        C0507d c0507d = (C0507d) obj;
        return this.f2353a == c0507d.f2353a && this.f2354b == c0507d.f2354b && Float.compare(this.f2355c, c0507d.f2355c) == 0 && Float.compare(this.f2356d, c0507d.f2356d) == 0 && this.f2357e == c0507d.f2357e && AbstractC3284h.m5894a(this.f2358f, c0507d.f2358f);
    }

    public final int hashCode() {
        return this.f2358f.hashCode() + AbstractC0025a.m40b(this.f2357e, AbstractC1489d.m2658h(this.f2356d, AbstractC1489d.m2658h(this.f2355c, AbstractC1489d.m2662l(Integer.hashCode(this.f2353a) * 31, 31, this.f2354b), 31), 31), 31);
    }

    public final String toString() {
        return "BatteryState(percent=" + this.f2353a + ", charging=" + this.f2354b + ", watts=" + this.f2355c + ", tempC=" + this.f2356d + ", voltageMv=" + this.f2357e + ", health=" + this.f2358f + ")";
    }
}
