package p133e3;

import java.util.List;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: e3.F */
/* JADX INFO: loaded from: classes.dex */
public final class C2046F {

    /* JADX INFO: renamed from: a */
    public final C2073s f7094a;

    /* JADX INFO: renamed from: b */
    public final List f7095b;

    public C2046F(C2073s c2073s, List list) {
        this.f7094a = c2073s;
        this.f7095b = list;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(C2046F.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C2046F c2046f = (C2046F) obj;
        return AbstractC1541a.m2797C(this.f7094a, c2046f.f7094a) && AbstractC1541a.m2797C(this.f7095b, c2046f.f7095b);
    }

    public final int hashCode() {
        return AbstractC1541a.m2798D(this.f7095b) + ((AbstractC1541a.m2798D(this.f7094a) + (C2046F.class.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PlatformPurchasesResponse(billingResult=" + this.f7094a + ", purchases=" + this.f7095b + ")";
    }
}
