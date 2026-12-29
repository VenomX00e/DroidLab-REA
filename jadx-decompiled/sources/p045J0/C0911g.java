package p045J0;

/* JADX INFO: renamed from: J0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0911g {

    /* JADX INFO: renamed from: a */
    public final long f3539a;

    /* JADX INFO: renamed from: a */
    public static final boolean m1714a(long j4, long j5) {
        return j4 == j5;
    }

    /* JADX INFO: renamed from: b */
    public static final long m1715b(long j4, long j5) {
        return (((long) (((int) (j4 >> 32)) - ((int) (j5 >> 32)))) << 32) | (((long) (((int) (j4 & 4294967295L)) - ((int) (j5 & 4294967295L)))) & 4294967295L);
    }

    /* JADX INFO: renamed from: c */
    public static final long m1716c(long j4, long j5) {
        return (((long) (((int) (j4 >> 32)) + ((int) (j5 >> 32)))) << 32) | (((long) (((int) (j4 & 4294967295L)) + ((int) (j5 & 4294967295L)))) & 4294967295L);
    }

    /* JADX INFO: renamed from: d */
    public static String m1717d(long j4) {
        return "(" + ((int) (j4 >> 32)) + ", " + ((int) (j4 & 4294967295L)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0911g) {
            return this.f3539a == ((C0911g) obj).f3539a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3539a);
    }

    public final String toString() {
        return m1717d(this.f3539a);
    }
}
