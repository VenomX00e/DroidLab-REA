package p045J0;

/* JADX INFO: renamed from: J0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0913i {

    /* JADX INFO: renamed from: a */
    public final long f3545a;

    /* JADX INFO: renamed from: a */
    public static final boolean m1718a(long j4, long j5) {
        return j4 == j5;
    }

    /* JADX INFO: renamed from: b */
    public static String m1719b(long j4) {
        return ((int) (j4 >> 32)) + " x " + ((int) (j4 & 4294967295L));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0913i) {
            return this.f3545a == ((C0913i) obj).f3545a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3545a);
    }

    public final String toString() {
        return m1719b(this.f3545a);
    }
}
