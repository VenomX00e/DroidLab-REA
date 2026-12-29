package p045J0;

import p019D3.AbstractC0388i;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: J0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0905a {

    /* JADX INFO: renamed from: a */
    public final long f3531a;

    public /* synthetic */ C0905a(long j4) {
        this.f3531a = j4;
    }

    /* JADX INFO: renamed from: a */
    public static long m1690a(long j4, int i4, int i5) {
        int iM1697h = m1697h(j4);
        int iM1696g = m1696g(j4);
        if (i5 < 0 || i4 < 0) {
            AbstractC0388i.m922U("minHeight(" + i5 + ") and minWidth(" + i4 + ") must be >= 0");
            throw null;
        }
        if (iM1697h < i4) {
            AbstractC0388i.m922U("maxWidth(" + iM1697h + ") must be >= minWidth(" + i4 + ')');
            throw null;
        }
        if (iM1696g >= i5) {
            return AbstractC1541a.m2795A(i4, iM1697h, i5, iM1696g);
        }
        AbstractC0388i.m922U("maxHeight(" + iM1696g + ") must be >= minHeight(" + i5 + ')');
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m1691b(long j4, long j5) {
        return j4 == j5;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m1692c(long j4) {
        int i4 = (int) (3 & j4);
        int i5 = (((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1);
        return (((int) (j4 >> (i5 + 46))) & ((1 << (18 - i5)) - 1)) != 0;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m1693d(long j4) {
        int i4 = (int) (3 & j4);
        return (((int) (j4 >> 33)) & ((1 << (((((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1)) + 13)) - 1)) != 0;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m1694e(long j4) {
        int i4 = (int) (3 & j4);
        int i5 = (((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1);
        int i6 = (1 << (18 - i5)) - 1;
        int i7 = ((int) (j4 >> (i5 + 15))) & i6;
        int i8 = ((int) (j4 >> (i5 + 46))) & i6;
        return i7 == (i8 == 0 ? Integer.MAX_VALUE : i8 - 1);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m1695f(long j4) {
        int i4 = (int) (3 & j4);
        int i5 = (1 << (((((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1)) + 13)) - 1;
        int i6 = ((int) (j4 >> 2)) & i5;
        int i7 = ((int) (j4 >> 33)) & i5;
        return i6 == (i7 == 0 ? Integer.MAX_VALUE : i7 - 1);
    }

    /* JADX INFO: renamed from: g */
    public static final int m1696g(long j4) {
        int i4 = (int) (3 & j4);
        int i5 = (((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1);
        int i6 = ((int) (j4 >> (i5 + 46))) & ((1 << (18 - i5)) - 1);
        if (i6 == 0) {
            return Integer.MAX_VALUE;
        }
        return i6 - 1;
    }

    /* JADX INFO: renamed from: h */
    public static final int m1697h(long j4) {
        int i4 = (int) (3 & j4);
        int i5 = (int) (j4 >> 33);
        int i6 = i5 & ((1 << (((((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1)) + 13)) - 1);
        if (i6 == 0) {
            return Integer.MAX_VALUE;
        }
        return i6 - 1;
    }

    /* JADX INFO: renamed from: i */
    public static final int m1698i(long j4) {
        int i4 = (int) (3 & j4);
        int i5 = (((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1);
        return ((int) (j4 >> (i5 + 15))) & ((1 << (18 - i5)) - 1);
    }

    /* JADX INFO: renamed from: j */
    public static final int m1699j(long j4) {
        int i4 = (int) (3 & j4);
        return ((int) (j4 >> 2)) & ((1 << (((((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1)) + 13)) - 1);
    }

    /* JADX INFO: renamed from: k */
    public static String m1700k(long j4) {
        int iM1697h = m1697h(j4);
        String strValueOf = iM1697h == Integer.MAX_VALUE ? "Infinity" : String.valueOf(iM1697h);
        int iM1696g = m1696g(j4);
        return "Constraints(minWidth = " + m1699j(j4) + ", maxWidth = " + strValueOf + ", minHeight = " + m1698i(j4) + ", maxHeight = " + (iM1696g != Integer.MAX_VALUE ? String.valueOf(iM1696g) : "Infinity") + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0905a) {
            return this.f3531a == ((C0905a) obj).f3531a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3531a);
    }

    public final String toString() {
        return m1700k(this.f3531a);
    }
}
