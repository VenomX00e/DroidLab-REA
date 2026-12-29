package p009B3;

/* JADX INFO: renamed from: B3.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0041a {

    /* JADX INFO: renamed from: a */
    public final float f105a;

    /* JADX INFO: renamed from: b */
    public final float f106b;

    public C0041a(float f, float f4) {
        this.f105a = f;
        this.f106b = f4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static boolean m127d(Comparable comparable, Comparable comparable2) {
        return ((Number) comparable).floatValue() <= ((Number) comparable2).floatValue();
    }

    /* JADX INFO: renamed from: a */
    public final Comparable m128a() {
        return Float.valueOf(this.f106b);
    }

    /* JADX INFO: renamed from: b */
    public final Comparable m129b() {
        return Float.valueOf(this.f105a);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m130c() {
        return this.f105a > this.f106b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0041a)) {
            return false;
        }
        if (m130c() && ((C0041a) obj).m130c()) {
            return true;
        }
        C0041a c0041a = (C0041a) obj;
        return this.f105a == c0041a.f105a && this.f106b == c0041a.f106b;
    }

    public final int hashCode() {
        if (m130c()) {
            return -1;
        }
        return Float.hashCode(this.f106b) + (Float.hashCode(this.f105a) * 31);
    }

    public final String toString() {
        return this.f105a + ".." + this.f106b;
    }
}
