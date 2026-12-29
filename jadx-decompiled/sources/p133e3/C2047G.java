package p133e3;

import p106Y2.AbstractC1489d;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: e3.G */
/* JADX INFO: loaded from: classes.dex */
public final class C2047G {

    /* JADX INFO: renamed from: a */
    public final String f7096a;

    /* JADX INFO: renamed from: b */
    public final EnumC2041A f7097b;

    public C2047G(String str, EnumC2041A enumC2041A) {
        this.f7096a = str;
        this.f7097b = enumC2041A;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(C2047G.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C2047G c2047g = (C2047G) obj;
        return AbstractC1541a.m2797C(this.f7096a, c2047g.f7096a) && AbstractC1541a.m2797C(this.f7097b, c2047g.f7097b);
    }

    public final int hashCode() {
        return AbstractC1541a.m2798D(this.f7097b) + AbstractC1489d.m2661k(C2047G.class.hashCode() * 31, 31, this.f7096a);
    }

    public final String toString() {
        return "PlatformQueryProduct(productId=" + this.f7096a + ", productType=" + this.f7097b + ")";
    }
}
