package p133e3;

import p111a.AbstractC1541a;

/* JADX INFO: renamed from: e3.m */
/* JADX INFO: loaded from: classes.dex */
public final class C2067m {

    /* JADX INFO: renamed from: a */
    public final C2073s f7153a;

    /* JADX INFO: renamed from: b */
    public final String f7154b;

    public C2067m(C2073s c2073s, String str) {
        this.f7153a = c2073s;
        this.f7154b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(C2067m.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C2067m c2067m = (C2067m) obj;
        return AbstractC1541a.m2797C(this.f7153a, c2067m.f7153a) && AbstractC1541a.m2797C(this.f7154b, c2067m.f7154b);
    }

    public final int hashCode() {
        return AbstractC1541a.m2798D(this.f7154b) + ((AbstractC1541a.m2798D(this.f7153a) + (C2067m.class.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PlatformAlternativeBillingOnlyReportingDetailsResponse(billingResult=" + this.f7153a + ", externalTransactionToken=" + this.f7154b + ")";
    }
}
