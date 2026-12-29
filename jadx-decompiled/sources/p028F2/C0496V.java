package p028F2;

import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p107Z.C1506c;

/* JADX INFO: renamed from: F2.V */
/* JADX INFO: loaded from: classes.dex */
public final class C0496V {

    /* JADX INFO: renamed from: a */
    public final long f2320a;

    /* JADX INFO: renamed from: b */
    public final long f2321b;

    /* JADX INFO: renamed from: c */
    public final int f2322c;

    /* JADX INFO: renamed from: d */
    public final float f2323d;

    public C0496V(long j4, long j5, int i4, float f) {
        this.f2320a = j4;
        this.f2321b = j5;
        this.f2322c = i4;
        this.f2323d = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0496V)) {
            return false;
        }
        C0496V c0496v = (C0496V) obj;
        return C1506c.m2720b(this.f2320a, c0496v.f2320a) && C1506c.m2720b(this.f2321b, c0496v.f2321b) && this.f2322c == c0496v.f2322c && Float.compare(this.f2323d, c0496v.f2323d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2323d) + AbstractC0025a.m40b(this.f2322c, AbstractC1489d.m2663m(this.f2321b, Long.hashCode(this.f2320a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM52n = AbstractC0025a.m52n("Seg(a=", C1506c.m2728j(this.f2320a), ", b=", C1506c.m2728j(this.f2321b), ", depth=");
        sbM52n.append(this.f2322c);
        sbM52n.append(", w=");
        sbM52n.append(this.f2323d);
        sbM52n.append(")");
        return sbM52n.toString();
    }
}
