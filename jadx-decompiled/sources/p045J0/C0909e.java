package p045J0;

/* JADX INFO: renamed from: J0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0909e implements Comparable {

    /* JADX INFO: renamed from: i */
    public final float f3537i;

    /* JADX INFO: renamed from: a */
    public static final boolean m1712a(float f, float f4) {
        return Float.compare(f, f4) == 0;
    }

    /* JADX INFO: renamed from: b */
    public static String m1713b(float f) {
        if (Float.isNaN(f)) {
            return "Dp.Unspecified";
        }
        return f + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Float.compare(this.f3537i, ((C0909e) obj).f3537i);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0909e) {
            return Float.compare(this.f3537i, ((C0909e) obj).f3537i) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3537i);
    }

    public final String toString() {
        return m1713b(this.f3537i);
    }
}
