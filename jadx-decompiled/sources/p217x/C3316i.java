package p217x;

/* JADX INFO: renamed from: x.i */
/* JADX INFO: loaded from: classes.dex */
public final class C3316i {

    /* JADX INFO: renamed from: a */
    public final int f11212a;

    /* JADX INFO: renamed from: b */
    public final int f11213b;

    public C3316i(int i4, int i5) {
        this.f11212a = i4;
        this.f11213b = i5;
        if (i4 < 0) {
            throw new IllegalArgumentException("negative start index");
        }
        if (i5 < i4) {
            throw new IllegalArgumentException("end index greater than start");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3316i)) {
            return false;
        }
        C3316i c3316i = (C3316i) obj;
        return this.f11212a == c3316i.f11212a && this.f11213b == c3316i.f11213b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f11213b) + (Integer.hashCode(this.f11212a) * 31);
    }

    public final String toString() {
        return "Interval(start=" + this.f11212a + ", end=" + this.f11213b + ')';
    }
}
