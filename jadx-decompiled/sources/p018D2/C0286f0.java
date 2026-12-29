package p018D2;

import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0286f0 {

    /* JADX INFO: renamed from: a */
    public final String f1148a;

    /* JADX INFO: renamed from: b */
    public final String f1149b;

    /* JADX INFO: renamed from: c */
    public final long f1150c;

    /* JADX INFO: renamed from: d */
    public final boolean f1151d;

    public C0286f0(String str, String str2, long j4, boolean z4) {
        AbstractC3284h.m5898e(str2, "text");
        this.f1148a = str;
        this.f1149b = str2;
        this.f1150c = j4;
        this.f1151d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0286f0)) {
            return false;
        }
        C0286f0 c0286f0 = (C0286f0) obj;
        return AbstractC3284h.m5894a(this.f1148a, c0286f0.f1148a) && AbstractC3284h.m5894a(this.f1149b, c0286f0.f1149b) && this.f1150c == c0286f0.f1150c && this.f1151d == c0286f0.f1151d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f1151d) + AbstractC1489d.m2663m(this.f1150c, AbstractC0025a.m41c(this.f1148a.hashCode() * 31, 31, this.f1149b), 31);
    }

    public final String toString() {
        StringBuilder sbM52n = AbstractC0025a.m52n("Entry(id=", this.f1148a, ", text=", this.f1149b, ", copiedAt=");
        sbM52n.append(this.f1150c);
        sbM52n.append(", isPinned=");
        sbM52n.append(this.f1151d);
        sbM52n.append(")");
        return sbM52n.toString();
    }
}
