package p045J0;

/* JADX INFO: renamed from: J0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0910f {

    /* JADX INFO: renamed from: a */
    public final long f3538a;

    public final boolean equals(Object obj) {
        if (obj instanceof C0910f) {
            return this.f3538a == ((C0910f) obj).f3538a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3538a);
    }

    public final String toString() {
        long j4 = this.f3538a;
        if (j4 == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        return "(" + ((Object) C0909e.m1713b(Float.intBitsToFloat((int) (j4 >> 32)))) + ", " + ((Object) C0909e.m1713b(Float.intBitsToFloat((int) (j4 & 4294967295L)))) + ')';
    }
}
