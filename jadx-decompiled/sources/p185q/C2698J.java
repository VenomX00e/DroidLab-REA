package p185q;

import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: q.J */
/* JADX INFO: loaded from: classes.dex */
public final class C2698J {

    /* JADX INFO: renamed from: a */
    public final float f9186a;

    /* JADX INFO: renamed from: b */
    public final float f9187b;

    /* JADX INFO: renamed from: c */
    public final long f9188c;

    public C2698J(float f, float f4, long j4) {
        this.f9186a = f;
        this.f9187b = f4;
        this.f9188c = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2698J)) {
            return false;
        }
        C2698J c2698j = (C2698J) obj;
        return Float.compare(this.f9186a, c2698j.f9186a) == 0 && Float.compare(this.f9187b, c2698j.f9187b) == 0 && this.f9188c == c2698j.f9188c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f9188c) + AbstractC1489d.m2658h(this.f9187b, Float.hashCode(this.f9186a) * 31, 31);
    }

    public final String toString() {
        return "FlingInfo(initialVelocity=" + this.f9186a + ", distance=" + this.f9187b + ", duration=" + this.f9188c + ')';
    }
}
