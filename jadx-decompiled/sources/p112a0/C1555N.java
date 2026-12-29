package p112a0;

/* JADX INFO: renamed from: a0.N */
/* JADX INFO: loaded from: classes.dex */
public final class C1555N {

    /* JADX INFO: renamed from: b */
    public static final long f5372b = (((long) Float.floatToRawIntBits(0.5f)) << 32) | (((long) Float.floatToRawIntBits(0.5f)) & 4294967295L);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f5373c = 0;

    /* JADX INFO: renamed from: a */
    public final long f5374a;

    /* JADX INFO: renamed from: a */
    public static final boolean m2865a(long j4, long j5) {
        return j4 == j5;
    }

    /* JADX INFO: renamed from: b */
    public static final float m2866b(long j4) {
        return Float.intBitsToFloat((int) (j4 >> 32));
    }

    /* JADX INFO: renamed from: c */
    public static final float m2867c(long j4) {
        return Float.intBitsToFloat((int) (j4 & 4294967295L));
    }

    /* JADX INFO: renamed from: d */
    public static String m2868d(long j4) {
        return "TransformOrigin(packedValue=" + j4 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1555N) {
            return this.f5374a == ((C1555N) obj).f5374a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f5374a);
    }

    public final String toString() {
        return m2868d(this.f5374a);
    }
}
