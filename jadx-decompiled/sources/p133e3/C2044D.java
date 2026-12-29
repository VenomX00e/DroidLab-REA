package p133e3;

import java.util.List;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: e3.D */
/* JADX INFO: loaded from: classes.dex */
public final class C2044D {

    /* JADX INFO: renamed from: a */
    public final C2073s f7086a;

    /* JADX INFO: renamed from: b */
    public final List f7087b;

    public C2044D(C2073s c2073s, List list) {
        this.f7086a = c2073s;
        this.f7087b = list;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(C2044D.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C2044D c2044d = (C2044D) obj;
        return AbstractC1541a.m2797C(this.f7086a, c2044d.f7086a) && AbstractC1541a.m2797C(this.f7087b, c2044d.f7087b);
    }

    public final int hashCode() {
        return AbstractC1541a.m2798D(this.f7087b) + ((AbstractC1541a.m2798D(this.f7086a) + (C2044D.class.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PlatformPurchaseHistoryResponse(billingResult=" + this.f7086a + ", purchases=" + this.f7087b + ")";
    }
}
