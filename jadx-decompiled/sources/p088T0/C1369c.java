package p088T0;

import android.graphics.Insets;

/* JADX INFO: renamed from: T0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1369c {

    /* JADX INFO: renamed from: e */
    public static final C1369c f4917e = new C1369c(0, 0, 0, 0);

    /* JADX INFO: renamed from: a */
    public final int f4918a;

    /* JADX INFO: renamed from: b */
    public final int f4919b;

    /* JADX INFO: renamed from: c */
    public final int f4920c;

    /* JADX INFO: renamed from: d */
    public final int f4921d;

    public C1369c(int i4, int i5, int i6, int i7) {
        this.f4918a = i4;
        this.f4919b = i5;
        this.f4920c = i6;
        this.f4921d = i7;
    }

    /* JADX INFO: renamed from: a */
    public static C1369c m2434a(int i4, int i5, int i6, int i7) {
        return (i4 == 0 && i5 == 0 && i6 == 0 && i7 == 0) ? f4917e : new C1369c(i4, i5, i6, i7);
    }

    /* JADX INFO: renamed from: b */
    public static C1369c m2435b(Insets insets) {
        return m2434a(insets.left, insets.top, insets.right, insets.bottom);
    }

    /* JADX INFO: renamed from: c */
    public final Insets m2436c() {
        return AbstractC1368b.m2433a(this.f4918a, this.f4919b, this.f4920c, this.f4921d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1369c.class != obj.getClass()) {
            return false;
        }
        C1369c c1369c = (C1369c) obj;
        return this.f4921d == c1369c.f4921d && this.f4918a == c1369c.f4918a && this.f4920c == c1369c.f4920c && this.f4919b == c1369c.f4919b;
    }

    public final int hashCode() {
        return (((((this.f4918a * 31) + this.f4919b) * 31) + this.f4920c) * 31) + this.f4921d;
    }

    public final String toString() {
        return "Insets{left=" + this.f4918a + ", top=" + this.f4919b + ", right=" + this.f4920c + ", bottom=" + this.f4921d + '}';
    }
}
