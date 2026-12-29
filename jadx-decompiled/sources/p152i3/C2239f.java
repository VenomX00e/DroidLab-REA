package p152i3;

import java.io.Serializable;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: i3.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2239f implements Serializable {

    /* JADX INFO: renamed from: i */
    public final Object f7683i;

    /* JADX INFO: renamed from: j */
    public final Object f7684j;

    public C2239f(Object obj, Object obj2) {
        this.f7683i = obj;
        this.f7684j = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2239f)) {
            return false;
        }
        C2239f c2239f = (C2239f) obj;
        return AbstractC3284h.m5894a(this.f7683i, c2239f.f7683i) && AbstractC3284h.m5894a(this.f7684j, c2239f.f7684j);
    }

    public final int hashCode() {
        Object obj = this.f7683i;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f7684j;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f7683i + ", " + this.f7684j + ')';
    }
}
