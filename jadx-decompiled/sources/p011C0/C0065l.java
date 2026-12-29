package p011C0;

import p106Y2.AbstractC1489d;
import p156j3.AbstractC2350m;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: C0.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0065l implements Comparable {

    /* JADX INFO: renamed from: j */
    public static final C0065l f176j;

    /* JADX INFO: renamed from: k */
    public static final C0065l f177k;

    /* JADX INFO: renamed from: l */
    public static final C0065l f178l;

    /* JADX INFO: renamed from: m */
    public static final C0065l f179m;

    /* JADX INFO: renamed from: n */
    public static final C0065l f180n;

    /* JADX INFO: renamed from: o */
    public static final C0065l f181o;

    /* JADX INFO: renamed from: p */
    public static final C0065l f182p;

    /* JADX INFO: renamed from: q */
    public static final C0065l f183q;

    /* JADX INFO: renamed from: r */
    public static final C0065l f184r;

    /* JADX INFO: renamed from: i */
    public final int f185i;

    static {
        C0065l c0065l = new C0065l(100);
        C0065l c0065l2 = new C0065l(200);
        C0065l c0065l3 = new C0065l(300);
        C0065l c0065l4 = new C0065l(400);
        C0065l c0065l5 = new C0065l(500);
        C0065l c0065l6 = new C0065l(600);
        f176j = c0065l6;
        C0065l c0065l7 = new C0065l(700);
        C0065l c0065l8 = new C0065l(800);
        C0065l c0065l9 = new C0065l(900);
        f177k = c0065l2;
        f178l = c0065l3;
        f179m = c0065l4;
        f180n = c0065l5;
        f181o = c0065l6;
        f182p = c0065l7;
        f183q = c0065l8;
        f184r = c0065l9;
        AbstractC2350m.m4592u(c0065l, c0065l2, c0065l3, c0065l4, c0065l5, c0065l6, c0065l7, c0065l8, c0065l9);
    }

    public C0065l(int i4) {
        this.f185i = i4;
        if (1 > i4 || i4 >= 1001) {
            throw new IllegalArgumentException(AbstractC1489d.m2665o(i4, "Font weight can be in range [1, 1000]. Current value: ").toString());
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return AbstractC3284h.m5900g(this.f185i, ((C0065l) obj).f185i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0065l) {
            return this.f185i == ((C0065l) obj).f185i;
        }
        return false;
    }

    public final int hashCode() {
        return this.f185i;
    }

    public final String toString() {
        return "FontWeight(weight=" + this.f185i + ')';
    }
}
