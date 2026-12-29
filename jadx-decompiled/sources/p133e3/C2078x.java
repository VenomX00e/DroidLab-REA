package p133e3;

import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p111a.AbstractC1541a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: e3.x */
/* JADX INFO: loaded from: classes.dex */
public final class C2078x {

    /* JADX INFO: renamed from: a */
    public final long f7196a;

    /* JADX INFO: renamed from: b */
    public final EnumC2048H f7197b;

    /* JADX INFO: renamed from: c */
    public final long f7198c;

    /* JADX INFO: renamed from: d */
    public final String f7199d;

    /* JADX INFO: renamed from: e */
    public final String f7200e;

    /* JADX INFO: renamed from: f */
    public final String f7201f;

    public C2078x(long j4, EnumC2048H enumC2048H, long j5, String str, String str2, String str3) {
        AbstractC3284h.m5898e(str, "billingPeriod");
        AbstractC3284h.m5898e(str2, "formattedPrice");
        AbstractC3284h.m5898e(str3, "priceCurrencyCode");
        this.f7196a = j4;
        this.f7197b = enumC2048H;
        this.f7198c = j5;
        this.f7199d = str;
        this.f7200e = str2;
        this.f7201f = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(C2078x.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C2078x c2078x = (C2078x) obj;
        return AbstractC1541a.m2797C(Long.valueOf(this.f7196a), Long.valueOf(c2078x.f7196a)) && AbstractC1541a.m2797C(this.f7197b, c2078x.f7197b) && AbstractC1541a.m2797C(Long.valueOf(this.f7198c), Long.valueOf(c2078x.f7198c)) && AbstractC1541a.m2797C(this.f7199d, c2078x.f7199d) && AbstractC1541a.m2797C(this.f7200e, c2078x.f7200e) && AbstractC1541a.m2797C(this.f7201f, c2078x.f7201f);
    }

    public final int hashCode() {
        return AbstractC1541a.m2798D(this.f7201f) + AbstractC1489d.m2661k(AbstractC1489d.m2661k((AbstractC1541a.m2798D(Long.valueOf(this.f7198c)) + ((AbstractC1541a.m2798D(this.f7197b) + ((AbstractC1541a.m2798D(Long.valueOf(this.f7196a)) + (C2078x.class.hashCode() * 31)) * 31)) * 31)) * 31, 31, this.f7199d), 31, this.f7200e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlatformPricingPhase(billingCycleCount=");
        sb.append(this.f7196a);
        sb.append(", recurrenceMode=");
        sb.append(this.f7197b);
        sb.append(", priceAmountMicros=");
        sb.append(this.f7198c);
        sb.append(", billingPeriod=");
        AbstractC0025a.m57s(sb, this.f7199d, ", formattedPrice=", this.f7200e, ", priceCurrencyCode=");
        return AbstractC1489d.m2667q(sb, this.f7201f, ")");
    }
}
