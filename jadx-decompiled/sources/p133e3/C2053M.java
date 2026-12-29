package p133e3;

import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p111a.AbstractC1541a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: e3.M */
/* JADX INFO: loaded from: classes.dex */
public final class C2053M {

    /* JADX INFO: renamed from: a */
    public final String f7118a;

    /* JADX INFO: renamed from: b */
    public final String f7119b;

    /* JADX INFO: renamed from: c */
    public final EnumC2041A f7120c;

    public C2053M(String str, String str2, EnumC2041A enumC2041A) {
        AbstractC3284h.m5898e(str, "id");
        this.f7118a = str;
        this.f7119b = str2;
        this.f7120c = enumC2041A;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(C2053M.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C2053M c2053m = (C2053M) obj;
        return AbstractC1541a.m2797C(this.f7118a, c2053m.f7118a) && AbstractC1541a.m2797C(this.f7119b, c2053m.f7119b) && AbstractC1541a.m2797C(this.f7120c, c2053m.f7120c);
    }

    public final int hashCode() {
        return AbstractC1541a.m2798D(this.f7120c) + AbstractC1489d.m2661k(AbstractC1489d.m2661k(C2053M.class.hashCode() * 31, 31, this.f7118a), 31, this.f7119b);
    }

    public final String toString() {
        StringBuilder sbM52n = AbstractC0025a.m52n("PlatformUserChoiceProduct(id=", this.f7118a, ", offerToken=", this.f7119b, ", type=");
        sbM52n.append(this.f7120c);
        sbM52n.append(")");
        return sbM52n.toString();
    }
}
