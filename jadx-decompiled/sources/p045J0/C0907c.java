package p045J0;

/* JADX INFO: renamed from: J0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0907c implements InterfaceC0906b {

    /* JADX INFO: renamed from: i */
    public final float f3532i;

    /* JADX INFO: renamed from: j */
    public final float f3533j;

    public C0907c(float f, float f4) {
        this.f3532i = f;
        this.f3533j = f4;
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: a */
    public final float mo1705a() {
        return this.f3532i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0907c)) {
            return false;
        }
        C0907c c0907c = (C0907c) obj;
        return Float.compare(this.f3532i, c0907c.f3532i) == 0 && Float.compare(this.f3533j, c0907c.f3533j) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3533j) + (Float.hashCode(this.f3532i) * 31);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: k */
    public final float mo1707k() {
        return this.f3533j;
    }

    public final String toString() {
        return "DensityImpl(density=" + this.f3532i + ", fontScale=" + this.f3533j + ')';
    }
}
