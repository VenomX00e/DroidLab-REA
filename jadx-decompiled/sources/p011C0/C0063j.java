package p011C0;

/* JADX INFO: renamed from: C0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0063j {

    /* JADX INFO: renamed from: a */
    public final int f174a;

    public final boolean equals(Object obj) {
        if (obj instanceof C0063j) {
            return this.f174a == ((C0063j) obj).f174a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f174a);
    }

    public final String toString() {
        int i4 = this.f174a;
        if (i4 == 0) {
            return "Normal";
        }
        return i4 == 1 ? "Italic" : "Invalid";
    }
}
