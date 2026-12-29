package p158k0;

/* JADX INFO: renamed from: k0.l */
/* JADX INFO: loaded from: classes.dex */
public final class C2393l {

    /* JADX INFO: renamed from: a */
    public final long f8306a;

    /* JADX INFO: renamed from: a */
    public static final boolean m4709a(long j4, long j5) {
        return j4 == j5;
    }

    /* JADX INFO: renamed from: b */
    public static String m4710b(long j4) {
        return "PointerId(value=" + j4 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2393l) {
            return this.f8306a == ((C2393l) obj).f8306a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f8306a);
    }

    public final String toString() {
        return m4710b(this.f8306a);
    }
}
