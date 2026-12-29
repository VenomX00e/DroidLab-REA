package p133e3;

import java.util.List;
import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p111a.AbstractC1541a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: e3.J */
/* JADX INFO: loaded from: classes.dex */
public final class C2050J {

    /* JADX INFO: renamed from: a */
    public final String f7108a;

    /* JADX INFO: renamed from: b */
    public final String f7109b;

    /* JADX INFO: renamed from: c */
    public final String f7110c;

    /* JADX INFO: renamed from: d */
    public final List f7111d;

    /* JADX INFO: renamed from: e */
    public final List f7112e;

    /* JADX INFO: renamed from: f */
    public final C2074t f7113f;

    public C2050J(String str, String str2, String str3, List list, List list2, C2074t c2074t) {
        AbstractC3284h.m5898e(str, "basePlanId");
        AbstractC3284h.m5898e(str3, "offerToken");
        AbstractC3284h.m5898e(list, "offerTags");
        this.f7108a = str;
        this.f7109b = str2;
        this.f7110c = str3;
        this.f7111d = list;
        this.f7112e = list2;
        this.f7113f = c2074t;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(C2050J.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C2050J c2050j = (C2050J) obj;
        return AbstractC1541a.m2797C(this.f7108a, c2050j.f7108a) && AbstractC1541a.m2797C(this.f7109b, c2050j.f7109b) && AbstractC1541a.m2797C(this.f7110c, c2050j.f7110c) && AbstractC1541a.m2797C(this.f7111d, c2050j.f7111d) && AbstractC1541a.m2797C(this.f7112e, c2050j.f7112e) && AbstractC1541a.m2797C(this.f7113f, c2050j.f7113f);
    }

    public final int hashCode() {
        return AbstractC1541a.m2798D(this.f7113f) + ((AbstractC1541a.m2798D(this.f7112e) + ((AbstractC1541a.m2798D(this.f7111d) + AbstractC1489d.m2661k(AbstractC1489d.m2661k(AbstractC1489d.m2661k(C2050J.class.hashCode() * 31, 31, this.f7108a), 31, this.f7109b), 31, this.f7110c)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbM52n = AbstractC0025a.m52n("PlatformSubscriptionOfferDetails(basePlanId=", this.f7108a, ", offerId=", this.f7109b, ", offerToken=");
        sbM52n.append(this.f7110c);
        sbM52n.append(", offerTags=");
        sbM52n.append(this.f7111d);
        sbM52n.append(", pricingPhases=");
        sbM52n.append(this.f7112e);
        sbM52n.append(", installmentPlanDetails=");
        sbM52n.append(this.f7113f);
        sbM52n.append(")");
        return sbM52n.toString();
    }
}
