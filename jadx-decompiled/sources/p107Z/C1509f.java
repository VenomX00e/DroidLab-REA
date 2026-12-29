package p107Z;

import p019D3.AbstractC0388i;

/* JADX INFO: renamed from: Z.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1509f {

    /* JADX INFO: renamed from: a */
    public final long f5268a;

    /* JADX INFO: renamed from: a */
    public static final boolean m2736a(long j4, long j5) {
        return j4 == j5;
    }

    /* JADX INFO: renamed from: b */
    public static final float m2737b(long j4) {
        if (j4 != 9205357640488583168L) {
            return Float.intBitsToFloat((int) (j4 & 4294967295L));
        }
        throw new IllegalStateException("Size is unspecified");
    }

    /* JADX INFO: renamed from: c */
    public static final float m2738c(long j4) {
        if (j4 != 9205357640488583168L) {
            return Math.min(Float.intBitsToFloat((int) ((j4 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j4 & 2147483647L)));
        }
        throw new IllegalStateException("Size is unspecified");
    }

    /* JADX INFO: renamed from: d */
    public static final float m2739d(long j4) {
        if (j4 != 9205357640488583168L) {
            return Float.intBitsToFloat((int) (j4 >> 32));
        }
        throw new IllegalStateException("Size is unspecified");
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m2740e(long j4) {
        if (j4 == 9205357640488583168L) {
            throw new IllegalStateException("Size is unspecified");
        }
        long j5 = j4 & (~((((-9223372034707292160L) & j4) >>> 31) * ((long) (-1))));
        return ((j5 & 4294967295L) & (j5 >>> 32)) == 0;
    }

    /* JADX INFO: renamed from: f */
    public static String m2741f(long j4) {
        if (j4 == 9205357640488583168L) {
            return "Size.Unspecified";
        }
        return "Size(" + AbstractC0388i.m924W(m2739d(j4)) + ", " + AbstractC0388i.m924W(m2737b(j4)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1509f) {
            return this.f5268a == ((C1509f) obj).f5268a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f5268a);
    }

    public final String toString() {
        return m2741f(this.f5268a);
    }
}
