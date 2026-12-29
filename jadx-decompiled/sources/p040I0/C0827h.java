package p040I0;

/* JADX INFO: renamed from: I0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0827h {

    /* JADX INFO: renamed from: a */
    public final int f3243a;

    /* JADX INFO: renamed from: a */
    public static String m1619a(int i4) {
        if (i4 == 1) {
            return "Ltr";
        }
        if (i4 == 2) {
            return "Rtl";
        }
        if (i4 == 3) {
            return "Content";
        }
        if (i4 == 4) {
            return "ContentOrLtr";
        }
        if (i4 == 5) {
            return "ContentOrRtl";
        }
        return i4 == Integer.MIN_VALUE ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0827h) {
            return this.f3243a == ((C0827h) obj).f3243a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3243a);
    }

    public final String toString() {
        return m1619a(this.f3243a);
    }
}
