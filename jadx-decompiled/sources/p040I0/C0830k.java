package p040I0;

/* JADX INFO: renamed from: I0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0830k {

    /* JADX INFO: renamed from: c */
    public static final C0830k f3245c = new C0830k(1.0f, 0.0f);

    /* JADX INFO: renamed from: a */
    public final float f3246a;

    /* JADX INFO: renamed from: b */
    public final float f3247b;

    public C0830k(float f, float f4) {
        this.f3246a = f;
        this.f3247b = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0830k)) {
            return false;
        }
        C0830k c0830k = (C0830k) obj;
        return this.f3246a == c0830k.f3246a && this.f3247b == c0830k.f3247b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3247b) + (Float.hashCode(this.f3246a) * 31);
    }

    public final String toString() {
        return "TextGeometricTransform(scaleX=" + this.f3246a + ", skewX=" + this.f3247b + ')';
    }
}
