package p112a0;

/* JADX INFO: renamed from: a0.y */
/* JADX INFO: loaded from: classes.dex */
public final class C1581y {

    /* JADX INFO: renamed from: a */
    public final int f5412a;

    public final boolean equals(Object obj) {
        if (obj instanceof C1581y) {
            return this.f5412a == ((C1581y) obj).f5412a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5412a);
    }

    public final String toString() {
        int i4 = this.f5412a;
        if (i4 == 0) {
            return "Argb8888";
        }
        if (i4 == 1) {
            return "Alpha8";
        }
        if (i4 == 2) {
            return "Rgb565";
        }
        if (i4 == 3) {
            return "F16";
        }
        return i4 == 4 ? "Gpu" : "Unknown";
    }
}
