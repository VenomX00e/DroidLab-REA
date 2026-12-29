package p028F2;

import java.util.Calendar;
import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F2.W */
/* JADX INFO: loaded from: classes.dex */
public final class C0497W {

    /* JADX INFO: renamed from: a */
    public final Calendar f2324a;

    /* JADX INFO: renamed from: b */
    public final boolean f2325b;

    /* JADX INFO: renamed from: c */
    public final C0507d f2326c;

    /* JADX INFO: renamed from: d */
    public final C0482H0 f2327d;

    /* JADX INFO: renamed from: e */
    public final int f2328e;

    /* JADX INFO: renamed from: f */
    public final boolean f2329f;

    public C0497W(Calendar calendar, boolean z4, C0507d c0507d, C0482H0 c0482h0, int i4, boolean z5) {
        AbstractC3284h.m5898e(c0507d, "battery");
        this.f2324a = calendar;
        this.f2325b = z4;
        this.f2326c = c0507d;
        this.f2327d = c0482h0;
        this.f2328e = i4;
        this.f2329f = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0497W)) {
            return false;
        }
        C0497W c0497w = (C0497W) obj;
        return AbstractC3284h.m5894a(this.f2324a, c0497w.f2324a) && this.f2325b == c0497w.f2325b && AbstractC3284h.m5894a(this.f2326c, c0497w.f2326c) && AbstractC3284h.m5894a(this.f2327d, c0497w.f2327d) && this.f2328e == c0497w.f2328e && this.f2329f == c0497w.f2329f;
    }

    public final int hashCode() {
        int iHashCode = (this.f2326c.hashCode() + AbstractC1489d.m2662l(this.f2324a.hashCode() * 31, 31, this.f2325b)) * 31;
        C0482H0 c0482h0 = this.f2327d;
        return Boolean.hashCode(this.f2329f) + AbstractC0025a.m40b(this.f2328e, (iHashCode + (c0482h0 == null ? 0 : c0482h0.hashCode())) * 31, 31);
    }

    public final String toString() {
        return "StandbyData(now=" + this.f2324a + ", is24=" + this.f2325b + ", battery=" + this.f2326c + ", weather=" + this.f2327d + ", notifCount=" + this.f2328e + ", isPortrait=" + this.f2329f + ")";
    }
}
