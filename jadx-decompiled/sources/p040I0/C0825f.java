package p040I0;

/* JADX INFO: renamed from: I0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0825f {

    /* JADX INFO: renamed from: a */
    public final int f3239a;

    /* JADX INFO: renamed from: a */
    public static String m1618a(int i4) {
        if (i4 == 1) {
            return "Left";
        }
        if (i4 == 2) {
            return "Right";
        }
        if (i4 == 3) {
            return "Center";
        }
        if (i4 == 4) {
            return "Justify";
        }
        if (i4 == 5) {
            return "Start";
        }
        if (i4 == 6) {
            return "End";
        }
        return i4 == Integer.MIN_VALUE ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0825f) {
            return this.f3239a == ((C0825f) obj).f3239a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3239a);
    }

    public final String toString() {
        return m1618a(this.f3239a);
    }
}
