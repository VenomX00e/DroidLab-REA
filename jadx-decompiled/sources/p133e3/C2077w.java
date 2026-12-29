package p133e3;

import p111a.AbstractC1541a;

/* JADX INFO: renamed from: e3.w */
/* JADX INFO: loaded from: classes.dex */
public final class C2077w {

    /* JADX INFO: renamed from: a */
    public final boolean f7195a;

    public C2077w(boolean z4) {
        this.f7195a = z4;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(C2077w.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return AbstractC1541a.m2797C(Boolean.valueOf(this.f7195a), Boolean.valueOf(((C2077w) obj).f7195a));
    }

    public final int hashCode() {
        return AbstractC1541a.m2798D(Boolean.valueOf(this.f7195a)) + (C2077w.class.hashCode() * 31);
    }

    public final String toString() {
        return "PlatformPendingPurchasesParams(enablePrepaidPlans=" + this.f7195a + ")";
    }
}
