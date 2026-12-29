package p133e3;

import p111a.AbstractC1541a;

/* JADX INFO: renamed from: e3.p */
/* JADX INFO: loaded from: classes.dex */
public final class C2070p {

    /* JADX INFO: renamed from: a */
    public final C2073s f7161a;

    /* JADX INFO: renamed from: b */
    public final String f7162b;

    public C2070p(C2073s c2073s, String str) {
        this.f7161a = c2073s;
        this.f7162b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(C2070p.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C2070p c2070p = (C2070p) obj;
        return AbstractC1541a.m2797C(this.f7161a, c2070p.f7161a) && AbstractC1541a.m2797C(this.f7162b, c2070p.f7162b);
    }

    public final int hashCode() {
        return AbstractC1541a.m2798D(this.f7162b) + ((AbstractC1541a.m2798D(this.f7161a) + (C2070p.class.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PlatformBillingConfigResponse(billingResult=" + this.f7161a + ", countryCode=" + this.f7162b + ")";
    }
}
