package p028F2;

import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F2.H0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0482H0 {

    /* JADX INFO: renamed from: a */
    public final int f2253a;

    /* JADX INFO: renamed from: b */
    public final String f2254b;

    /* JADX INFO: renamed from: c */
    public final String f2255c;

    /* JADX INFO: renamed from: d */
    public final int f2256d;

    public C0482H0(int i4, int i5, String str, String str2) {
        AbstractC3284h.m5898e(str, "label");
        AbstractC3284h.m5898e(str2, "emoji");
        this.f2253a = i4;
        this.f2254b = str;
        this.f2255c = str2;
        this.f2256d = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0482H0)) {
            return false;
        }
        C0482H0 c0482h0 = (C0482H0) obj;
        return this.f2253a == c0482h0.f2253a && AbstractC3284h.m5894a(this.f2254b, c0482h0.f2254b) && AbstractC3284h.m5894a(this.f2255c, c0482h0.f2255c) && this.f2256d == c0482h0.f2256d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2256d) + AbstractC0025a.m41c(AbstractC0025a.m41c(Integer.hashCode(this.f2253a) * 31, 31, this.f2254b), 31, this.f2255c);
    }

    public final String toString() {
        return "WeatherUi(tempC=" + this.f2253a + ", label=" + this.f2254b + ", emoji=" + this.f2255c + ", windKmh=" + this.f2256d + ")";
    }
}
