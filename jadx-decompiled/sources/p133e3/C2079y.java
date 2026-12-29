package p133e3;

import java.util.List;
import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p111a.AbstractC1541a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: e3.y */
/* JADX INFO: loaded from: classes.dex */
public final class C2079y {

    /* JADX INFO: renamed from: a */
    public final String f7202a;

    /* JADX INFO: renamed from: b */
    public final String f7203b;

    /* JADX INFO: renamed from: c */
    public final String f7204c;

    /* JADX INFO: renamed from: d */
    public final EnumC2041A f7205d;

    /* JADX INFO: renamed from: e */
    public final String f7206e;

    /* JADX INFO: renamed from: f */
    public final C2075u f7207f;

    /* JADX INFO: renamed from: g */
    public final List f7208g;

    /* JADX INFO: renamed from: h */
    public final List f7209h;

    public C2079y(String str, String str2, String str3, EnumC2041A enumC2041A, String str4, C2075u c2075u, List list, List list2) {
        AbstractC3284h.m5898e(str, "description");
        AbstractC3284h.m5898e(str2, "name");
        AbstractC3284h.m5898e(str3, "productId");
        AbstractC3284h.m5898e(str4, "title");
        this.f7202a = str;
        this.f7203b = str2;
        this.f7204c = str3;
        this.f7205d = enumC2041A;
        this.f7206e = str4;
        this.f7207f = c2075u;
        this.f7208g = list;
        this.f7209h = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(C2079y.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C2079y c2079y = (C2079y) obj;
        return AbstractC1541a.m2797C(this.f7202a, c2079y.f7202a) && AbstractC1541a.m2797C(this.f7203b, c2079y.f7203b) && AbstractC1541a.m2797C(this.f7204c, c2079y.f7204c) && AbstractC1541a.m2797C(this.f7205d, c2079y.f7205d) && AbstractC1541a.m2797C(this.f7206e, c2079y.f7206e) && AbstractC1541a.m2797C(this.f7207f, c2079y.f7207f) && AbstractC1541a.m2797C(this.f7208g, c2079y.f7208g) && AbstractC1541a.m2797C(this.f7209h, c2079y.f7209h);
    }

    public final int hashCode() {
        return AbstractC1541a.m2798D(this.f7209h) + ((AbstractC1541a.m2798D(this.f7208g) + ((AbstractC1541a.m2798D(this.f7207f) + AbstractC1489d.m2661k((AbstractC1541a.m2798D(this.f7205d) + AbstractC1489d.m2661k(AbstractC1489d.m2661k(AbstractC1489d.m2661k(C2079y.class.hashCode() * 31, 31, this.f7202a), 31, this.f7203b), 31, this.f7204c)) * 31, 31, this.f7206e)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbM52n = AbstractC0025a.m52n("PlatformProductDetails(description=", this.f7202a, ", name=", this.f7203b, ", productId=");
        sbM52n.append(this.f7204c);
        sbM52n.append(", productType=");
        sbM52n.append(this.f7205d);
        sbM52n.append(", title=");
        sbM52n.append(this.f7206e);
        sbM52n.append(", oneTimePurchaseOfferDetails=");
        sbM52n.append(this.f7207f);
        sbM52n.append(", oneTimePurchaseOfferDetailsList=");
        sbM52n.append(this.f7208g);
        sbM52n.append(", subscriptionOfferDetails=");
        sbM52n.append(this.f7209h);
        sbM52n.append(")");
        return sbM52n.toString();
    }
}
