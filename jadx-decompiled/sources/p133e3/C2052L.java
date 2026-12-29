package p133e3;

import java.util.List;
import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: e3.L */
/* JADX INFO: loaded from: classes.dex */
public final class C2052L {

    /* JADX INFO: renamed from: a */
    public final String f7115a;

    /* JADX INFO: renamed from: b */
    public final String f7116b;

    /* JADX INFO: renamed from: c */
    public final List f7117c;

    public C2052L(String str, String str2, List list) {
        this.f7115a = str;
        this.f7116b = str2;
        this.f7117c = list;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(C2052L.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C2052L c2052l = (C2052L) obj;
        return AbstractC1541a.m2797C(this.f7115a, c2052l.f7115a) && AbstractC1541a.m2797C(this.f7116b, c2052l.f7116b) && AbstractC1541a.m2797C(this.f7117c, c2052l.f7117c);
    }

    public final int hashCode() {
        return AbstractC1541a.m2798D(this.f7117c) + AbstractC1489d.m2661k(AbstractC1489d.m2661k(C2052L.class.hashCode() * 31, 31, this.f7115a), 31, this.f7116b);
    }

    public final String toString() {
        StringBuilder sbM52n = AbstractC0025a.m52n("PlatformUserChoiceDetails(originalExternalTransactionId=", this.f7115a, ", externalTransactionToken=", this.f7116b, ", products=");
        sbM52n.append(this.f7117c);
        sbM52n.append(")");
        return sbM52n.toString();
    }
}
