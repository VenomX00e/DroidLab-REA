package p133e3;

import java.util.List;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: e3.z */
/* JADX INFO: loaded from: classes.dex */
public final class C2080z {

    /* JADX INFO: renamed from: a */
    public final C2073s f7210a;

    /* JADX INFO: renamed from: b */
    public final List f7211b;

    /* JADX INFO: renamed from: c */
    public final List f7212c;

    public C2080z(C2073s c2073s, List list, List list2) {
        this.f7210a = c2073s;
        this.f7211b = list;
        this.f7212c = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(C2080z.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C2080z c2080z = (C2080z) obj;
        return AbstractC1541a.m2797C(this.f7210a, c2080z.f7210a) && AbstractC1541a.m2797C(this.f7211b, c2080z.f7211b) && AbstractC1541a.m2797C(this.f7212c, c2080z.f7212c);
    }

    public final int hashCode() {
        return AbstractC1541a.m2798D(this.f7212c) + ((AbstractC1541a.m2798D(this.f7211b) + ((AbstractC1541a.m2798D(this.f7210a) + (C2080z.class.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PlatformProductDetailsResponse(billingResult=" + this.f7210a + ", productDetails=" + this.f7211b + ", unfetchedProductList=" + this.f7212c + ")";
    }
}
