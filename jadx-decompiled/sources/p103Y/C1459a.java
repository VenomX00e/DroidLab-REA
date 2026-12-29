package p103Y;

/* JADX INFO: renamed from: Y.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1459a {

    /* JADX INFO: renamed from: a */
    public final int f5112a;

    /* JADX INFO: renamed from: a */
    public static String m2554a(int i4) {
        if (i4 == 1) {
            return "Next";
        }
        if (i4 == 2) {
            return "Previous";
        }
        if (i4 == 3) {
            return "Left";
        }
        if (i4 == 4) {
            return "Right";
        }
        if (i4 == 5) {
            return "Up";
        }
        if (i4 == 6) {
            return "Down";
        }
        if (i4 == 7) {
            return "Enter";
        }
        return i4 == 8 ? "Exit" : "Invalid FocusDirection";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1459a) {
            return this.f5112a == ((C1459a) obj).f5112a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5112a);
    }

    public final String toString() {
        return m2554a(this.f5112a);
    }
}
