package p133e3;

import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: e3.q */
/* JADX INFO: loaded from: classes.dex */
public final class C2071q {

    /* JADX INFO: renamed from: a */
    public final String f7163a;

    /* JADX INFO: renamed from: b */
    public final EnumC2049I f7164b;

    /* JADX INFO: renamed from: c */
    public final String f7165c;

    /* JADX INFO: renamed from: d */
    public final String f7166d;

    /* JADX INFO: renamed from: e */
    public final String f7167e;

    /* JADX INFO: renamed from: f */
    public final String f7168f;

    /* JADX INFO: renamed from: g */
    public final String f7169g;

    public C2071q(String str, EnumC2049I enumC2049I, String str2, String str3, String str4, String str5, String str6) {
        this.f7163a = str;
        this.f7164b = enumC2049I;
        this.f7165c = str2;
        this.f7166d = str3;
        this.f7167e = str4;
        this.f7168f = str5;
        this.f7169g = str6;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(C2071q.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C2071q c2071q = (C2071q) obj;
        return AbstractC1541a.m2797C(this.f7163a, c2071q.f7163a) && AbstractC1541a.m2797C(this.f7164b, c2071q.f7164b) && AbstractC1541a.m2797C(this.f7165c, c2071q.f7165c) && AbstractC1541a.m2797C(this.f7166d, c2071q.f7166d) && AbstractC1541a.m2797C(this.f7167e, c2071q.f7167e) && AbstractC1541a.m2797C(this.f7168f, c2071q.f7168f) && AbstractC1541a.m2797C(this.f7169g, c2071q.f7169g);
    }

    public final int hashCode() {
        return AbstractC1541a.m2798D(this.f7169g) + AbstractC1489d.m2661k(AbstractC1489d.m2661k(AbstractC1489d.m2661k(AbstractC1489d.m2661k((AbstractC1541a.m2798D(this.f7164b) + AbstractC1489d.m2661k(C2071q.class.hashCode() * 31, 31, this.f7163a)) * 31, 31, this.f7165c), 31, this.f7166d), 31, this.f7167e), 31, this.f7168f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlatformBillingFlowParams(product=");
        sb.append(this.f7163a);
        sb.append(", replacementMode=");
        sb.append(this.f7164b);
        sb.append(", offerToken=");
        AbstractC0025a.m57s(sb, this.f7165c, ", accountId=", this.f7166d, ", obfuscatedProfileId=");
        AbstractC0025a.m57s(sb, this.f7167e, ", oldProduct=", this.f7168f, ", purchaseToken=");
        return AbstractC1489d.m2667q(sb, this.f7169g, ")");
    }
}
