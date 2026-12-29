package p087T;

import p045J0.EnumC0914j;

/* JADX INFO: renamed from: T.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1354b {

    /* JADX INFO: renamed from: a */
    public final float f4892a;

    public C1354b(float f) {
        this.f4892a = f;
    }

    /* JADX INFO: renamed from: a */
    public final int m2410a(int i4, int i5, EnumC0914j enumC0914j) {
        float f = (i5 - i4) / 2.0f;
        EnumC0914j enumC0914j2 = EnumC0914j.f3546i;
        float f4 = this.f4892a;
        if (enumC0914j != enumC0914j2) {
            f4 *= -1;
        }
        return Math.round((1 + f4) * f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1354b) && Float.compare(this.f4892a, ((C1354b) obj).f4892a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4892a);
    }

    public final String toString() {
        return "Horizontal(bias=" + this.f4892a + ')';
    }
}
