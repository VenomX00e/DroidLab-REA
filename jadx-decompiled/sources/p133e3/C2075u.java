package p133e3;

import p106Y2.AbstractC1489d;
import p111a.AbstractC1541a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: e3.u */
/* JADX INFO: loaded from: classes.dex */
public final class C2075u {

    /* JADX INFO: renamed from: a */
    public final long f7190a;

    /* JADX INFO: renamed from: b */
    public final String f7191b;

    /* JADX INFO: renamed from: c */
    public final String f7192c;

    public C2075u(long j4, String str, String str2) {
        AbstractC3284h.m5898e(str, "formattedPrice");
        AbstractC3284h.m5898e(str2, "priceCurrencyCode");
        this.f7190a = j4;
        this.f7191b = str;
        this.f7192c = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(C2075u.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C2075u c2075u = (C2075u) obj;
        return AbstractC1541a.m2797C(Long.valueOf(this.f7190a), Long.valueOf(c2075u.f7190a)) && AbstractC1541a.m2797C(this.f7191b, c2075u.f7191b) && AbstractC1541a.m2797C(this.f7192c, c2075u.f7192c);
    }

    public final int hashCode() {
        return AbstractC1541a.m2798D(this.f7192c) + AbstractC1489d.m2661k((AbstractC1541a.m2798D(Long.valueOf(this.f7190a)) + (C2075u.class.hashCode() * 31)) * 31, 31, this.f7191b);
    }

    public final String toString() {
        return "PlatformOneTimePurchaseOfferDetails(priceAmountMicros=" + this.f7190a + ", formattedPrice=" + this.f7191b + ", priceCurrencyCode=" + this.f7192c + ")";
    }
}
