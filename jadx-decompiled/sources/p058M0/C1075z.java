package p058M0;

import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: M0.z */
/* JADX INFO: loaded from: classes.dex */
public final class C1075z {

    /* JADX INFO: renamed from: a */
    public final int f3988a = 262152;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1075z) {
            return this.f3988a == ((C1075z) obj).f3988a;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + AbstractC1489d.m2662l(AbstractC1489d.m2662l(AbstractC1489d.m2662l(AbstractC1489d.m2662l(this.f3988a * 31, 31, true), 31, true), 31, true), 31, true);
    }
}
