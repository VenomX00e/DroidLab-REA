package p013C2;

import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: C2.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0107d0 {

    /* JADX INFO: renamed from: a */
    public final int f304a;

    /* JADX INFO: renamed from: b */
    public final int f305b;

    /* JADX INFO: renamed from: c */
    public final float f306c;

    /* JADX INFO: renamed from: d */
    public final long f307d;

    /* JADX INFO: renamed from: e */
    public final int f308e;

    /* JADX INFO: renamed from: f */
    public final int f309f;

    /* JADX INFO: renamed from: g */
    public final int f310g;

    /* JADX INFO: renamed from: h */
    public final Integer f311h;

    public C0107d0(int i4, int i5, float f, long j4, int i6, int i7, int i8, Integer num) {
        this.f304a = i4;
        this.f305b = i5;
        this.f306c = f;
        this.f307d = j4;
        this.f308e = i6;
        this.f309f = i7;
        this.f310g = i8;
        this.f311h = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0107d0)) {
            return false;
        }
        C0107d0 c0107d0 = (C0107d0) obj;
        return this.f304a == c0107d0.f304a && this.f305b == c0107d0.f305b && Float.compare(this.f306c, c0107d0.f306c) == 0 && this.f307d == c0107d0.f307d && this.f308e == c0107d0.f308e && this.f309f == c0107d0.f309f && this.f310g == c0107d0.f310g && AbstractC3284h.m5894a(this.f311h, c0107d0.f311h);
    }

    public final int hashCode() {
        int iM40b = AbstractC0025a.m40b(this.f310g, AbstractC0025a.m40b(this.f309f, AbstractC0025a.m40b(this.f308e, AbstractC1489d.m2663m(this.f307d, AbstractC1489d.m2658h(this.f306c, AbstractC0025a.m40b(this.f305b, Integer.hashCode(this.f304a) * 31, 31), 31), 31), 31), 31), 31);
        Integer num = this.f311h;
        return iM40b + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "Snapshot(brightnessMode=" + this.f304a + ", brightness=" + this.f305b + ", autoBrightnessAdjustment=" + this.f306c + ", screenTimeout=" + this.f307d + ", autoRotate=" + this.f308e + ", mediaVolume=" + this.f309f + ", ringVolume=" + this.f310g + ", ringerMode=" + this.f311h + ")";
    }
}
