package p045J0;

/* JADX INFO: renamed from: J0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0918n {

    /* JADX INFO: renamed from: a */
    public final long f3554a;

    /* JADX INFO: renamed from: a */
    public static long m1727a(long j4, float f, float f4, int i4) {
        if ((i4 & 1) != 0) {
            f = Float.intBitsToFloat((int) (j4 >> 32));
        }
        if ((i4 & 2) != 0) {
            f4 = Float.intBitsToFloat((int) (j4 & 4294967295L));
        }
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L);
    }

    /* JADX INFO: renamed from: b */
    public static final float m1728b(long j4) {
        return Float.intBitsToFloat((int) (j4 >> 32));
    }

    /* JADX INFO: renamed from: c */
    public static final float m1729c(long j4) {
        return Float.intBitsToFloat((int) (j4 & 4294967295L));
    }

    /* JADX INFO: renamed from: d */
    public static final long m1730d(long j4, long j5) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32)) - Float.intBitsToFloat((int) (j5 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j4 & 4294967295L)) - Float.intBitsToFloat((int) (j5 & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    /* JADX INFO: renamed from: e */
    public static final long m1731e(long j4, long j5) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32)) + Float.intBitsToFloat((int) (j4 >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j5 & 4294967295L)) + Float.intBitsToFloat((int) (j4 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    /* JADX INFO: renamed from: f */
    public static String m1732f(long j4) {
        return "(" + m1728b(j4) + ", " + m1729c(j4) + ") px/sec";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0918n) {
            return this.f3554a == ((C0918n) obj).f3554a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3554a);
    }

    public final String toString() {
        return m1732f(this.f3554a);
    }
}
