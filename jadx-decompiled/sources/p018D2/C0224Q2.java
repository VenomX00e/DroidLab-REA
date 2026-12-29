package p018D2;

import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.Q2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0224Q2 {

    /* JADX INFO: renamed from: a */
    public final String f800a;

    /* JADX INFO: renamed from: b */
    public final String f801b;

    /* JADX INFO: renamed from: c */
    public final int f802c;

    /* JADX INFO: renamed from: d */
    public final int f803d;

    /* JADX INFO: renamed from: e */
    public final boolean f804e;

    /* JADX INFO: renamed from: f */
    public final int f805f;

    /* JADX INFO: renamed from: g */
    public final long f806g;

    public C0224Q2(int i4, int i5, int i6, String str, String str2, boolean z4) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f800a = str;
        this.f801b = str2;
        this.f802c = i4;
        this.f803d = i5;
        this.f804e = z4;
        this.f805f = i6;
        this.f806g = jCurrentTimeMillis;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0224Q2)) {
            return false;
        }
        C0224Q2 c0224q2 = (C0224Q2) obj;
        return AbstractC3284h.m5894a(this.f800a, c0224q2.f800a) && AbstractC3284h.m5894a(this.f801b, c0224q2.f801b) && this.f802c == c0224q2.f802c && this.f803d == c0224q2.f803d && this.f804e == c0224q2.f804e && this.f805f == c0224q2.f805f && this.f806g == c0224q2.f806g;
    }

    public final int hashCode() {
        return Long.hashCode(this.f806g) + AbstractC0025a.m40b(this.f805f, AbstractC1489d.m2662l(AbstractC0025a.m40b(this.f803d, AbstractC0025a.m40b(this.f802c, AbstractC0025a.m41c(this.f800a.hashCode() * 31, 31, this.f801b), 31), 31), 31, this.f804e), 31);
    }

    public final String toString() {
        StringBuilder sbM52n = AbstractC0025a.m52n("Transfer(key=", this.f800a, ", packageName=", this.f801b, ", progress=");
        sbM52n.append(this.f802c);
        sbM52n.append(", max=");
        sbM52n.append(this.f803d);
        sbM52n.append(", indeterminate=");
        sbM52n.append(this.f804e);
        sbM52n.append(", color=");
        sbM52n.append(this.f805f);
        sbM52n.append(", updatedAt=");
        sbM52n.append(this.f806g);
        sbM52n.append(")");
        return sbM52n.toString();
    }
}
