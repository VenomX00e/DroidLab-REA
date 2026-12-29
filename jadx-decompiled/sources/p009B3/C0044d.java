package p009B3;

/* JADX INFO: renamed from: B3.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0044d extends C0042b {

    /* JADX INFO: renamed from: l */
    public static final C0044d f114l = new C0044d(1, 0, 1);

    public C0044d() {
        super(100000, 999999, 1);
    }

    /* JADX INFO: renamed from: b */
    public final Comparable m131b() {
        return Integer.valueOf(this.f108j);
    }

    /* JADX INFO: renamed from: c */
    public final Comparable m132c() {
        return Integer.valueOf(this.f107i);
    }

    @Override // p009B3.C0042b
    public final boolean equals(Object obj) {
        if (!(obj instanceof C0044d)) {
            return false;
        }
        if (isEmpty() && ((C0044d) obj).isEmpty()) {
            return true;
        }
        C0044d c0044d = (C0044d) obj;
        return this.f107i == c0044d.f107i && this.f108j == c0044d.f108j;
    }

    @Override // p009B3.C0042b
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f107i * 31) + this.f108j;
    }

    @Override // p009B3.C0042b
    public final boolean isEmpty() {
        return this.f107i > this.f108j;
    }

    @Override // p009B3.C0042b
    public final String toString() {
        return this.f107i + ".." + this.f108j;
    }
}
