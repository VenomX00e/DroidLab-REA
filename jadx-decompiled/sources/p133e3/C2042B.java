package p133e3;

import java.util.List;
import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p111a.AbstractC1541a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: e3.B */
/* JADX INFO: loaded from: classes.dex */
public final class C2042B {

    /* JADX INFO: renamed from: a */
    public final String f7065a;

    /* JADX INFO: renamed from: b */
    public final String f7066b;

    /* JADX INFO: renamed from: c */
    public final long f7067c;

    /* JADX INFO: renamed from: d */
    public final String f7068d;

    /* JADX INFO: renamed from: e */
    public final String f7069e;

    /* JADX INFO: renamed from: f */
    public final List f7070f;

    /* JADX INFO: renamed from: g */
    public final boolean f7071g;

    /* JADX INFO: renamed from: h */
    public final String f7072h;

    /* JADX INFO: renamed from: i */
    public final String f7073i;

    /* JADX INFO: renamed from: j */
    public final boolean f7074j;

    /* JADX INFO: renamed from: k */
    public final long f7075k;

    /* JADX INFO: renamed from: l */
    public final EnumC2045E f7076l;

    /* JADX INFO: renamed from: m */
    public final C2066l f7077m;

    /* JADX INFO: renamed from: n */
    public final C2076v f7078n;

    public C2042B(String str, String str2, long j4, String str3, String str4, List list, boolean z4, String str5, String str6, boolean z5, long j5, EnumC2045E enumC2045E, C2066l c2066l, C2076v c2076v) {
        AbstractC3284h.m5898e(str4, "signature");
        AbstractC3284h.m5898e(str5, "originalJson");
        this.f7065a = str;
        this.f7066b = str2;
        this.f7067c = j4;
        this.f7068d = str3;
        this.f7069e = str4;
        this.f7070f = list;
        this.f7071g = z4;
        this.f7072h = str5;
        this.f7073i = str6;
        this.f7074j = z5;
        this.f7075k = j5;
        this.f7076l = enumC2045E;
        this.f7077m = c2066l;
        this.f7078n = c2076v;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(C2042B.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C2042B c2042b = (C2042B) obj;
        return AbstractC1541a.m2797C(this.f7065a, c2042b.f7065a) && AbstractC1541a.m2797C(this.f7066b, c2042b.f7066b) && AbstractC1541a.m2797C(Long.valueOf(this.f7067c), Long.valueOf(c2042b.f7067c)) && AbstractC1541a.m2797C(this.f7068d, c2042b.f7068d) && AbstractC1541a.m2797C(this.f7069e, c2042b.f7069e) && AbstractC1541a.m2797C(this.f7070f, c2042b.f7070f) && AbstractC1541a.m2797C(Boolean.valueOf(this.f7071g), Boolean.valueOf(c2042b.f7071g)) && AbstractC1541a.m2797C(this.f7072h, c2042b.f7072h) && AbstractC1541a.m2797C(this.f7073i, c2042b.f7073i) && AbstractC1541a.m2797C(Boolean.valueOf(this.f7074j), Boolean.valueOf(c2042b.f7074j)) && AbstractC1541a.m2797C(Long.valueOf(this.f7075k), Long.valueOf(c2042b.f7075k)) && AbstractC1541a.m2797C(this.f7076l, c2042b.f7076l) && AbstractC1541a.m2797C(this.f7077m, c2042b.f7077m) && AbstractC1541a.m2797C(this.f7078n, c2042b.f7078n);
    }

    public final int hashCode() {
        return AbstractC1541a.m2798D(this.f7078n) + ((AbstractC1541a.m2798D(this.f7077m) + ((AbstractC1541a.m2798D(this.f7076l) + ((AbstractC1541a.m2798D(Long.valueOf(this.f7075k)) + ((AbstractC1541a.m2798D(Boolean.valueOf(this.f7074j)) + AbstractC1489d.m2661k(AbstractC1489d.m2661k((AbstractC1541a.m2798D(Boolean.valueOf(this.f7071g)) + ((AbstractC1541a.m2798D(this.f7070f) + AbstractC1489d.m2661k(AbstractC1489d.m2661k((AbstractC1541a.m2798D(Long.valueOf(this.f7067c)) + AbstractC1489d.m2661k(AbstractC1489d.m2661k(C2042B.class.hashCode() * 31, 31, this.f7065a), 31, this.f7066b)) * 31, 31, this.f7068d), 31, this.f7069e)) * 31)) * 31, 31, this.f7072h), 31, this.f7073i)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbM52n = AbstractC0025a.m52n("PlatformPurchase(orderId=", this.f7065a, ", packageName=", this.f7066b, ", purchaseTime=");
        sbM52n.append(this.f7067c);
        sbM52n.append(", purchaseToken=");
        sbM52n.append(this.f7068d);
        sbM52n.append(", signature=");
        sbM52n.append(this.f7069e);
        sbM52n.append(", products=");
        sbM52n.append(this.f7070f);
        sbM52n.append(", isAutoRenewing=");
        sbM52n.append(this.f7071g);
        sbM52n.append(", originalJson=");
        sbM52n.append(this.f7072h);
        sbM52n.append(", developerPayload=");
        sbM52n.append(this.f7073i);
        sbM52n.append(", isAcknowledged=");
        sbM52n.append(this.f7074j);
        sbM52n.append(", quantity=");
        sbM52n.append(this.f7075k);
        sbM52n.append(", purchaseState=");
        sbM52n.append(this.f7076l);
        sbM52n.append(", accountIdentifiers=");
        sbM52n.append(this.f7077m);
        sbM52n.append(", pendingPurchaseUpdate=");
        sbM52n.append(this.f7078n);
        sbM52n.append(")");
        return sbM52n.toString();
    }
}
