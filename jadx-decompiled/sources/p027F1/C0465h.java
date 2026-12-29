package p027F1;

import java.math.BigInteger;
import p005B.AbstractC0025a;
import p010C.C0051g;
import p024E3.AbstractC0437g;
import p152i3.C2243j;
import p183p2.AbstractC2686a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F1.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0465h implements Comparable {

    /* JADX INFO: renamed from: n */
    public static final C0465h f2189n;

    /* JADX INFO: renamed from: i */
    public final int f2190i;

    /* JADX INFO: renamed from: j */
    public final int f2191j;

    /* JADX INFO: renamed from: k */
    public final int f2192k;

    /* JADX INFO: renamed from: l */
    public final String f2193l;

    /* JADX INFO: renamed from: m */
    public final C2243j f2194m = AbstractC2686a.m5179I(new C0051g(5, this));

    static {
        new C0465h(0, 0, 0, "");
        f2189n = new C0465h(0, 1, 0, "");
        new C0465h(1, 0, 0, "");
    }

    public C0465h(int i4, int i5, int i6, String str) {
        this.f2190i = i4;
        this.f2191j = i5;
        this.f2192k = i6;
        this.f2193l = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C0465h c0465h = (C0465h) obj;
        AbstractC3284h.m5898e(c0465h, "other");
        Object value = this.f2194m.getValue();
        AbstractC3284h.m5897d(value, "<get-bigInteger>(...)");
        Object value2 = c0465h.f2194m.getValue();
        AbstractC3284h.m5897d(value2, "<get-bigInteger>(...)");
        return ((BigInteger) value).compareTo((BigInteger) value2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0465h)) {
            return false;
        }
        C0465h c0465h = (C0465h) obj;
        return this.f2190i == c0465h.f2190i && this.f2191j == c0465h.f2191j && this.f2192k == c0465h.f2192k;
    }

    public final int hashCode() {
        return ((((527 + this.f2190i) * 31) + this.f2191j) * 31) + this.f2192k;
    }

    public final String toString() {
        String str = this.f2193l;
        String strM58t = !AbstractC0437g.m1019r0(str) ? AbstractC0025a.m58t("-", str) : "";
        StringBuilder sb = new StringBuilder();
        sb.append(this.f2190i);
        sb.append('.');
        sb.append(this.f2191j);
        sb.append('.');
        return AbstractC0025a.m50l(sb, this.f2192k, strM58t);
    }
}
