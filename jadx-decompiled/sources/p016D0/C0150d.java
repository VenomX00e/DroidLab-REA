package p016D0;

import p011C0.C0072s;
import p075Q.AbstractC1258o;
import p106Y2.AbstractC1489d;
import p156j3.AbstractC2350m;
import p216w3.AbstractC3284h;
import p223y0.C3387c;
import p223y0.C3410z;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0150d {

    /* JADX INFO: renamed from: a */
    public final C3387c f411a;

    /* JADX INFO: renamed from: b */
    public final long f412b;

    /* JADX INFO: renamed from: c */
    public final C3410z f413c;

    static {
        C0072s c0072s = AbstractC1258o.f4595a;
    }

    public C0150d(C3387c c3387c, long j4) {
        this.f411a = c3387c;
        int length = c3387c.f11458i.length();
        int i4 = C3410z.f11607c;
        int i5 = (int) (j4 >> 32);
        int iM6059p = AbstractC3457a.m6059p(i5, 0, length);
        int i6 = (int) (4294967295L & j4);
        int iM6059p2 = AbstractC3457a.m6059p(i6, 0, length);
        this.f412b = (iM6059p == i5 && iM6059p2 == i6) ? j4 : AbstractC2350m.m4574c(iM6059p, iM6059p2);
        this.f413c = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0150d)) {
            return false;
        }
        C0150d c0150d = (C0150d) obj;
        long j4 = c0150d.f412b;
        int i4 = C3410z.f11607c;
        return this.f412b == j4 && AbstractC3284h.m5894a(this.f413c, c0150d.f413c) && AbstractC3284h.m5894a(this.f411a, c0150d.f411a);
    }

    public final int hashCode() {
        int iHashCode = this.f411a.hashCode() * 31;
        int i4 = C3410z.f11607c;
        int iM2663m = AbstractC1489d.m2663m(this.f412b, iHashCode, 31);
        C3410z c3410z = this.f413c;
        return iM2663m + (c3410z != null ? Long.hashCode(c3410z.f11608a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.f411a) + "', selection=" + ((Object) C3410z.m5974a(this.f412b)) + ", composition=" + this.f413c + ')';
    }
}
