package p033G2;

import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: G2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0635d {

    /* JADX INFO: renamed from: a */
    public final String f2641a;

    /* JADX INFO: renamed from: b */
    public final String f2642b;

    /* JADX INFO: renamed from: c */
    public final String f2643c;

    /* JADX INFO: renamed from: d */
    public final String f2644d;

    public C0635d(String str, String str2, String str3, String str4) {
        this.f2641a = str;
        this.f2642b = str2;
        this.f2643c = str3;
        this.f2644d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0635d)) {
            return false;
        }
        C0635d c0635d = (C0635d) obj;
        return AbstractC3284h.m5894a(this.f2641a, c0635d.f2641a) && AbstractC3284h.m5894a(this.f2642b, c0635d.f2642b) && AbstractC3284h.m5894a(this.f2643c, c0635d.f2643c) && AbstractC3284h.m5894a(this.f2644d, c0635d.f2644d);
    }

    public final int hashCode() {
        return this.f2644d.hashCode() + AbstractC0025a.m41c(AbstractC0025a.m41c(this.f2641a.hashCode() * 31, 31, this.f2642b), 31, this.f2643c);
    }

    public final String toString() {
        StringBuilder sbM52n = AbstractC0025a.m52n("FxEffectInfo(id=", this.f2641a, ", name=", this.f2642b, ", category=");
        sbM52n.append(this.f2643c);
        sbM52n.append(", description=");
        sbM52n.append(this.f2644d);
        sbM52n.append(")");
        return sbM52n.toString();
    }
}
