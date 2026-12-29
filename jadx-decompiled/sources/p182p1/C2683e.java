package p182p1;

/* JADX INFO: renamed from: p1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2683e {

    /* JADX INFO: renamed from: a */
    public final long f9101a;

    /* JADX INFO: renamed from: b */
    public final long f9102b;

    public C2683e(long j4, long j5) {
        if (j5 == 0) {
            this.f9101a = 0L;
            this.f9102b = 1L;
        } else {
            this.f9101a = j4;
            this.f9102b = j5;
        }
    }

    public final String toString() {
        return this.f9101a + "/" + this.f9102b;
    }
}
