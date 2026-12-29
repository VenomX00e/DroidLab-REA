package p011C0;

/* JADX INFO: renamed from: C0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0064k {

    /* JADX INFO: renamed from: a */
    public final int f175a;

    public final boolean equals(Object obj) {
        if (obj instanceof C0064k) {
            return this.f175a == ((C0064k) obj).f175a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f175a);
    }

    public final String toString() {
        int i4 = this.f175a;
        if (i4 == 0) {
            return "None";
        }
        if (i4 == 1) {
            return "All";
        }
        if (i4 == 2) {
            return "Weight";
        }
        return i4 == 3 ? "Style" : "Invalid";
    }
}
