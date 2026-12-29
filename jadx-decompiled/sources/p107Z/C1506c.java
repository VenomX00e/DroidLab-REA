package p107Z;

import p019D3.AbstractC0388i;

/* JADX INFO: renamed from: Z.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1506c {

    /* JADX INFO: renamed from: a */
    public final long f5254a;

    /* JADX INFO: renamed from: a */
    public static long m2719a(long j4, int i4) {
        return (((long) Float.floatToRawIntBits((i4 & 1) != 0 ? Float.intBitsToFloat((int) (j4 >> 32)) : 0.0f)) << 32) | (((long) Float.floatToRawIntBits((i4 & 2) != 0 ? Float.intBitsToFloat((int) (j4 & 4294967295L)) : 0.0f)) & 4294967295L);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m2720b(long j4, long j5) {
        return j4 == j5;
    }

    /* JADX INFO: renamed from: c */
    public static final float m2721c(long j4) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j4 & 4294967295L));
        return (float) Math.sqrt((fIntBitsToFloat2 * fIntBitsToFloat2) + (fIntBitsToFloat * fIntBitsToFloat));
    }

    /* JADX INFO: renamed from: d */
    public static final float m2722d(long j4) {
        return Float.intBitsToFloat((int) (j4 >> 32));
    }

    /* JADX INFO: renamed from: e */
    public static final float m2723e(long j4) {
        return Float.intBitsToFloat((int) (j4 & 4294967295L));
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m2724f(long j4) {
        long j5 = j4 & 9223372034707292159L;
        return (((~j5) & (j5 - 9187343246269874177L)) & (-9223372034707292160L)) == -9223372034707292160L;
    }

    /* JADX INFO: renamed from: g */
    public static final long m2725g(long j4, long j5) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32)) - Float.intBitsToFloat((int) (j5 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j4 & 4294967295L)) - Float.intBitsToFloat((int) (j5 & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    /* JADX INFO: renamed from: h */
    public static final long m2726h(long j4, long j5) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32)) + Float.intBitsToFloat((int) (j4 >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j5 & 4294967295L)) + Float.intBitsToFloat((int) (j4 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    /* JADX INFO: renamed from: i */
    public static final long m2727i(float f, long j4) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32)) * f;
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j4 & 4294967295L)) * f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    /* JADX INFO: renamed from: j */
    public static String m2728j(long j4) {
        if ((9223372034707292159L & j4) == 9205357640488583168L) {
            return "Offset.Unspecified";
        }
        return "Offset(" + AbstractC0388i.m924W(m2722d(j4)) + ", " + AbstractC0388i.m924W(m2723e(j4)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1506c) {
            return this.f5254a == ((C1506c) obj).f5254a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f5254a);
    }

    public final String toString() {
        return m2728j(this.f5254a);
    }
}
