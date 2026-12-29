package p133e3;

import java.util.List;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: e3.v */
/* JADX INFO: loaded from: classes.dex */
public final class C2076v {

    /* JADX INFO: renamed from: a */
    public final List f7193a;

    /* JADX INFO: renamed from: b */
    public final String f7194b;

    public C2076v(String str, List list) {
        this.f7193a = list;
        this.f7194b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(C2076v.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C2076v c2076v = (C2076v) obj;
        return AbstractC1541a.m2797C(this.f7193a, c2076v.f7193a) && AbstractC1541a.m2797C(this.f7194b, c2076v.f7194b);
    }

    public final int hashCode() {
        return AbstractC1541a.m2798D(this.f7194b) + ((AbstractC1541a.m2798D(this.f7193a) + (C2076v.class.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PlatformPendingPurchaseUpdate(products=" + this.f7193a + ", purchaseToken=" + this.f7194b + ")";
    }
}
