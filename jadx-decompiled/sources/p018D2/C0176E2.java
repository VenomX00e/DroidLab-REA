package p018D2;

import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.E2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0176E2 {

    /* JADX INFO: renamed from: a */
    public final String f500a;

    /* JADX INFO: renamed from: b */
    public final String f501b;

    /* JADX INFO: renamed from: c */
    public final Integer f502c;

    public C0176E2(String str, String str2, Integer num) {
        this.f500a = str;
        this.f501b = str2;
        this.f502c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0176E2)) {
            return false;
        }
        C0176E2 c0176e2 = (C0176E2) obj;
        return AbstractC3284h.m5894a(this.f500a, c0176e2.f500a) && AbstractC3284h.m5894a(this.f501b, c0176e2.f501b) && AbstractC3284h.m5894a(this.f502c, c0176e2.f502c);
    }

    public final int hashCode() {
        int iM41c = AbstractC0025a.m41c(this.f500a.hashCode() * 31, 31, this.f501b);
        Integer num = this.f502c;
        return iM41c + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sbM52n = AbstractC0025a.m52n("ActionItem(id=", this.f500a, ", title=", this.f501b, ", iconCode=");
        sbM52n.append(this.f502c);
        sbM52n.append(")");
        return sbM52n.toString();
    }
}
