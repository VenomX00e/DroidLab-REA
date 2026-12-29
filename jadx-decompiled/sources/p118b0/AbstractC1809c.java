package p118b0;

import p106Y2.AbstractC1489d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: b0.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1809c {

    /* JADX INFO: renamed from: a */
    public final String f6324a;

    /* JADX INFO: renamed from: b */
    public final long f6325b;

    /* JADX INFO: renamed from: c */
    public final int f6326c;

    public AbstractC1809c(long j4, String str, int i4) {
        this.f6324a = str;
        this.f6325b = j4;
        this.f6326c = i4;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i4 < -1 || i4 > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract float mo3689a(int i4);

    /* JADX INFO: renamed from: b */
    public abstract float mo3690b(int i4);

    /* JADX INFO: renamed from: c */
    public boolean mo3691c() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public abstract long mo3692d(float f, float f4, float f5);

    /* JADX INFO: renamed from: e */
    public abstract float mo3693e(float f, float f4, float f5);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC1809c abstractC1809c = (AbstractC1809c) obj;
        if (this.f6326c == abstractC1809c.f6326c && AbstractC3284h.m5894a(this.f6324a, abstractC1809c.f6324a)) {
            return AbstractC1808b.m3688a(this.f6325b, abstractC1809c.f6325b);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public abstract long mo3694f(float f, float f4, float f5, float f6, AbstractC1809c abstractC1809c);

    public int hashCode() {
        int iHashCode = this.f6324a.hashCode() * 31;
        int i4 = AbstractC1808b.f6323e;
        return AbstractC1489d.m2663m(this.f6325b, iHashCode, 31) + this.f6326c;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f6324a);
        sb.append(" (id=");
        sb.append(this.f6326c);
        sb.append(", model=");
        long j4 = AbstractC1808b.f6319a;
        long j5 = this.f6325b;
        if (AbstractC1808b.m3688a(j5, j4)) {
            str = "Rgb";
        } else if (AbstractC1808b.m3688a(j5, AbstractC1808b.f6320b)) {
            str = "Xyz";
        } else if (AbstractC1808b.m3688a(j5, AbstractC1808b.f6321c)) {
            str = "Lab";
        } else {
            str = AbstractC1808b.m3688a(j5, AbstractC1808b.f6322d) ? "Cmyk" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }
}
