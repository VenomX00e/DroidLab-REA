package p045J0;

/* JADX INFO: renamed from: J0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0917m {

    /* JADX INFO: renamed from: a */
    public final long f3553a;

    /* JADX INFO: renamed from: a */
    public static final boolean m1726a(long j4, long j5) {
        return j4 == j5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0917m) {
            return this.f3553a == ((C0917m) obj).f3553a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3553a);
    }

    public final String toString() {
        long j4 = this.f3553a;
        if (m1726a(j4, 0L)) {
            return "Unspecified";
        }
        if (m1726a(j4, 4294967296L)) {
            return "Sp";
        }
        return m1726a(j4, 8589934592L) ? "Em" : "Invalid";
    }
}
