package p133e3;

import p005B.AbstractC0025a;
import p111a.AbstractC1541a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: e3.K */
/* JADX INFO: loaded from: classes.dex */
public final class C2051K {

    /* JADX INFO: renamed from: a */
    public final String f7114a;

    public C2051K(String str) {
        AbstractC3284h.m5898e(str, "productId");
        this.f7114a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(C2051K.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return AbstractC1541a.m2797C(this.f7114a, ((C2051K) obj).f7114a);
    }

    public final int hashCode() {
        return AbstractC1541a.m2798D(this.f7114a) + (C2051K.class.hashCode() * 31);
    }

    public final String toString() {
        return AbstractC0025a.m48j("PlatformUnfetchedProduct(productId=", this.f7114a, ")");
    }
}
