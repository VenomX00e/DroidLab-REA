package p133e3;

import java.util.List;
import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: e3.C */
/* JADX INFO: loaded from: classes.dex */
public final class C2043C {

    /* JADX INFO: renamed from: a */
    public final long f7079a;

    /* JADX INFO: renamed from: b */
    public final long f7080b;

    /* JADX INFO: renamed from: c */
    public final String f7081c;

    /* JADX INFO: renamed from: d */
    public final String f7082d;

    /* JADX INFO: renamed from: e */
    public final String f7083e;

    /* JADX INFO: renamed from: f */
    public final String f7084f;

    /* JADX INFO: renamed from: g */
    public final List f7085g;

    public C2043C(long j4, long j5, String str, String str2, String str3, String str4, List list) {
        this.f7079a = j4;
        this.f7080b = j5;
        this.f7081c = str;
        this.f7082d = str2;
        this.f7083e = str3;
        this.f7084f = str4;
        this.f7085g = list;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(C2043C.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C2043C c2043c = (C2043C) obj;
        return AbstractC1541a.m2797C(Long.valueOf(this.f7079a), Long.valueOf(c2043c.f7079a)) && AbstractC1541a.m2797C(Long.valueOf(this.f7080b), Long.valueOf(c2043c.f7080b)) && AbstractC1541a.m2797C(this.f7081c, c2043c.f7081c) && AbstractC1541a.m2797C(this.f7082d, c2043c.f7082d) && AbstractC1541a.m2797C(this.f7083e, c2043c.f7083e) && AbstractC1541a.m2797C(this.f7084f, c2043c.f7084f) && AbstractC1541a.m2797C(this.f7085g, c2043c.f7085g);
    }

    public final int hashCode() {
        return AbstractC1541a.m2798D(this.f7085g) + AbstractC1489d.m2661k(AbstractC1489d.m2661k(AbstractC1489d.m2661k(AbstractC1489d.m2661k((AbstractC1541a.m2798D(Long.valueOf(this.f7080b)) + ((AbstractC1541a.m2798D(Long.valueOf(this.f7079a)) + (C2043C.class.hashCode() * 31)) * 31)) * 31, 31, this.f7081c), 31, this.f7082d), 31, this.f7083e), 31, this.f7084f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlatformPurchaseHistoryRecord(quantity=");
        sb.append(this.f7079a);
        sb.append(", purchaseTime=");
        sb.append(this.f7080b);
        sb.append(", developerPayload=");
        sb.append(this.f7081c);
        AbstractC0025a.m57s(sb, ", originalJson=", this.f7082d, ", purchaseToken=", this.f7083e);
        sb.append(", signature=");
        sb.append(this.f7084f);
        sb.append(", products=");
        sb.append(this.f7085g);
        sb.append(")");
        return sb.toString();
    }
}
