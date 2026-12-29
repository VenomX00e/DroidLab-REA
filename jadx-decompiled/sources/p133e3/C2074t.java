package p133e3;

import p111a.AbstractC1541a;

/* JADX INFO: renamed from: e3.t */
/* JADX INFO: loaded from: classes.dex */
public final class C2074t {

    /* JADX INFO: renamed from: a */
    public final long f7188a;

    /* JADX INFO: renamed from: b */
    public final long f7189b;

    public C2074t(long j4, long j5) {
        this.f7188a = j4;
        this.f7189b = j5;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(C2074t.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C2074t c2074t = (C2074t) obj;
        return AbstractC1541a.m2797C(Long.valueOf(this.f7188a), Long.valueOf(c2074t.f7188a)) && AbstractC1541a.m2797C(Long.valueOf(this.f7189b), Long.valueOf(c2074t.f7189b));
    }

    public final int hashCode() {
        return AbstractC1541a.m2798D(Long.valueOf(this.f7189b)) + ((AbstractC1541a.m2798D(Long.valueOf(this.f7188a)) + (C2074t.class.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PlatformInstallmentPlanDetails(commitmentPaymentsCount=" + this.f7188a + ", subsequentCommitmentPaymentsCount=" + this.f7189b + ")";
    }
}
