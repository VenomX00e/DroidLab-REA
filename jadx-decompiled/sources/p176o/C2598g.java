package p176o;

/* JADX INFO: renamed from: o.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2598g {

    /* JADX INFO: renamed from: a */
    public final long f8909a;

    /* JADX INFO: renamed from: a */
    public static long m5017a(float f, float f4) {
        return (((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    /* JADX INFO: renamed from: b */
    public static String m5018b(long j4) {
        return "(" + Float.intBitsToFloat((int) (j4 >> 32)) + ", " + Float.intBitsToFloat((int) (j4 & 4294967295L)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2598g) {
            return this.f8909a == ((C2598g) obj).f8909a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f8909a);
    }

    public final String toString() {
        return m5018b(this.f8909a);
    }
}
