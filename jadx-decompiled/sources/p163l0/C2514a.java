package p163l0;

/* JADX INFO: renamed from: l0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2514a {

    /* JADX INFO: renamed from: a */
    public long f8719a;

    /* JADX INFO: renamed from: b */
    public float f8720b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2514a)) {
            return false;
        }
        C2514a c2514a = (C2514a) obj;
        return this.f8719a == c2514a.f8719a && Float.compare(this.f8720b, c2514a.f8720b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8720b) + (Long.hashCode(this.f8719a) * 31);
    }

    public final String toString() {
        return "DataPointAtTime(time=" + this.f8719a + ", dataPoint=" + this.f8720b + ')';
    }
}
