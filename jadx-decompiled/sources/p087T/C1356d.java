package p087T;

import p045J0.EnumC0914j;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: T.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1356d {

    /* JADX INFO: renamed from: a */
    public final float f4894a;

    /* JADX INFO: renamed from: b */
    public final float f4895b;

    public C1356d(float f, float f4) {
        this.f4894a = f;
        this.f4895b = f4;
    }

    /* JADX INFO: renamed from: a */
    public final long m2412a(long j4, long j5, EnumC0914j enumC0914j) {
        float f = (((int) (j5 >> 32)) - ((int) (j4 >> 32))) / 2.0f;
        float f4 = (((int) (j5 & 4294967295L)) - ((int) (j4 & 4294967295L))) / 2.0f;
        EnumC0914j enumC0914j2 = EnumC0914j.f3546i;
        float f5 = this.f4894a;
        if (enumC0914j != enumC0914j2) {
            f5 *= -1;
        }
        float f6 = 1;
        return AbstractC2686a.m5192d(Math.round((f5 + f6) * f), Math.round((f6 + this.f4895b) * f4));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1356d)) {
            return false;
        }
        C1356d c1356d = (C1356d) obj;
        return Float.compare(this.f4894a, c1356d.f4894a) == 0 && Float.compare(this.f4895b, c1356d.f4895b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4895b) + (Float.hashCode(this.f4894a) * 31);
    }

    public final String toString() {
        return "BiasAlignment(horizontalBias=" + this.f4894a + ", verticalBias=" + this.f4895b + ')';
    }
}
