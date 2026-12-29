package p018D2;

import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.j2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0308j2 {

    /* JADX INFO: renamed from: a */
    public final String f1316a;

    /* JADX INFO: renamed from: b */
    public final String f1317b;

    /* JADX INFO: renamed from: c */
    public final String f1318c;

    /* JADX INFO: renamed from: d */
    public final String f1319d;

    public C0308j2(String str, String str2, String str3, String str4) {
        AbstractC3284h.m5898e(str2, "value");
        AbstractC3284h.m5898e(str3, "label");
        this.f1316a = str;
        this.f1317b = str2;
        this.f1318c = str3;
        this.f1319d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0308j2)) {
            return false;
        }
        C0308j2 c0308j2 = (C0308j2) obj;
        return AbstractC3284h.m5894a(this.f1316a, c0308j2.f1316a) && AbstractC3284h.m5894a(this.f1317b, c0308j2.f1317b) && AbstractC3284h.m5894a(this.f1318c, c0308j2.f1318c) && AbstractC3284h.m5894a(this.f1319d, c0308j2.f1319d);
    }

    public final int hashCode() {
        return this.f1319d.hashCode() + AbstractC0025a.m41c(AbstractC0025a.m41c(this.f1316a.hashCode() * 31, 31, this.f1317b), 31, this.f1318c);
    }

    public final String toString() {
        StringBuilder sbM52n = AbstractC0025a.m52n("SideDeckItem(type=", this.f1316a, ", value=", this.f1317b, ", label=");
        sbM52n.append(this.f1318c);
        sbM52n.append(", extra=");
        sbM52n.append(this.f1319d);
        sbM52n.append(")");
        return sbM52n.toString();
    }
}
