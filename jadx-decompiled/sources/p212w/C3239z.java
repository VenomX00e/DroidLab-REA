package p212w;

import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: w.z */
/* JADX INFO: loaded from: classes.dex */
public final class C3239z {

    /* JADX INFO: renamed from: a */
    public float f10992a;

    /* JADX INFO: renamed from: b */
    public boolean f10993b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3239z)) {
            return false;
        }
        C3239z c3239z = (C3239z) obj;
        return Float.compare(this.f10992a, c3239z.f10992a) == 0 && this.f10993b == c3239z.f10993b;
    }

    public final int hashCode() {
        return AbstractC1489d.m2662l(Float.hashCode(this.f10992a) * 31, 961, this.f10993b);
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.f10992a + ", fill=" + this.f10993b + ", crossAxisAlignment=null, flowLayoutData=null)";
    }
}
