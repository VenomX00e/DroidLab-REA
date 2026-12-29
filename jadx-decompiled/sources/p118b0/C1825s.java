package p118b0;

/* JADX INFO: renamed from: b0.s */
/* JADX INFO: loaded from: classes.dex */
public final class C1825s {

    /* JADX INFO: renamed from: a */
    public final float f6396a;

    /* JADX INFO: renamed from: b */
    public final float f6397b;

    public C1825s(float f, float f4) {
        this.f6396a = f;
        this.f6397b = f4;
    }

    /* JADX INFO: renamed from: a */
    public final float[] m3705a() {
        float f = this.f6396a;
        float f4 = this.f6397b;
        return new float[]{f / f4, 1.0f, ((1.0f - f) - f4) / f4};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1825s)) {
            return false;
        }
        C1825s c1825s = (C1825s) obj;
        return Float.compare(this.f6396a, c1825s.f6396a) == 0 && Float.compare(this.f6397b, c1825s.f6397b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f6397b) + (Float.hashCode(this.f6396a) * 31);
    }

    public final String toString() {
        return "WhitePoint(x=" + this.f6396a + ", y=" + this.f6397b + ')';
    }
}
