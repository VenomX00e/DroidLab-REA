package p045J0;

import p005B.AbstractC0025a;

/* JADX INFO: renamed from: J0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0912h {

    /* JADX INFO: renamed from: e */
    public static final C0912h f3540e = new C0912h(0, 0, 0, 0);

    /* JADX INFO: renamed from: a */
    public final int f3541a;

    /* JADX INFO: renamed from: b */
    public final int f3542b;

    /* JADX INFO: renamed from: c */
    public final int f3543c;

    /* JADX INFO: renamed from: d */
    public final int f3544d;

    public C0912h(int i4, int i5, int i6, int i7) {
        this.f3541a = i4;
        this.f3542b = i5;
        this.f3543c = i6;
        this.f3544d = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0912h)) {
            return false;
        }
        C0912h c0912h = (C0912h) obj;
        return this.f3541a == c0912h.f3541a && this.f3542b == c0912h.f3542b && this.f3543c == c0912h.f3543c && this.f3544d == c0912h.f3544d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3544d) + AbstractC0025a.m40b(this.f3543c, AbstractC0025a.m40b(this.f3542b, Integer.hashCode(this.f3541a) * 31, 31), 31);
    }

    public final String toString() {
        return "IntRect.fromLTRB(" + this.f3541a + ", " + this.f3542b + ", " + this.f3543c + ", " + this.f3544d + ')';
    }
}
