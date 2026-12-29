package p018D2;

import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.Z2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0259Z2 {

    /* JADX INFO: renamed from: a */
    public final String f1024a;

    /* JADX INFO: renamed from: b */
    public final String f1025b;

    /* JADX INFO: renamed from: c */
    public final String f1026c;

    /* JADX INFO: renamed from: d */
    public final String f1027d;

    public C0259Z2(String str, String str2, String str3, String str4) {
        AbstractC3284h.m5898e(str2, "value");
        AbstractC3284h.m5898e(str3, "label");
        this.f1024a = str;
        this.f1025b = str2;
        this.f1026c = str3;
        this.f1027d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0259Z2)) {
            return false;
        }
        C0259Z2 c0259z2 = (C0259Z2) obj;
        return AbstractC3284h.m5894a(this.f1024a, c0259z2.f1024a) && AbstractC3284h.m5894a(this.f1025b, c0259z2.f1025b) && AbstractC3284h.m5894a(this.f1026c, c0259z2.f1026c) && AbstractC3284h.m5894a(this.f1027d, c0259z2.f1027d);
    }

    public final int hashCode() {
        return this.f1027d.hashCode() + AbstractC0025a.m41c(AbstractC0025a.m41c(this.f1024a.hashCode() * 31, 31, this.f1025b), 31, this.f1026c);
    }

    public final String toString() {
        StringBuilder sbM52n = AbstractC0025a.m52n("TaskbarItem(type=", this.f1024a, ", value=", this.f1025b, ", label=");
        sbM52n.append(this.f1026c);
        sbM52n.append(", extra=");
        sbM52n.append(this.f1027d);
        sbM52n.append(")");
        return sbM52n.toString();
    }
}
