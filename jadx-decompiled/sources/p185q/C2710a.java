package p185q;

/* JADX INFO: renamed from: q.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2710a {

    /* JADX INFO: renamed from: a */
    public final float f9214a;

    /* JADX INFO: renamed from: b */
    public final float f9215b;

    public C2710a(float f, float f4) {
        this.f9214a = f;
        this.f9215b = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2710a)) {
            return false;
        }
        C2710a c2710a = (C2710a) obj;
        return Float.compare(this.f9214a, c2710a.f9214a) == 0 && Float.compare(this.f9215b, c2710a.f9215b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9215b) + (Float.hashCode(this.f9214a) * 31);
    }

    public final String toString() {
        return "FlingResult(distanceCoefficient=" + this.f9214a + ", velocityCoefficient=" + this.f9215b + ')';
    }
}
