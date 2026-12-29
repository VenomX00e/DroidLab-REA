package p033G2;

import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: G2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0638g {

    /* JADX INFO: renamed from: a */
    public final String f2661a;

    /* JADX INFO: renamed from: b */
    public final String f2662b;

    /* JADX INFO: renamed from: c */
    public final String f2663c;

    /* JADX INFO: renamed from: d */
    public final String f2664d;

    /* JADX INFO: renamed from: e */
    public final String f2665e;

    /* JADX INFO: renamed from: f */
    public final long f2666f;

    /* JADX INFO: renamed from: g */
    public final String f2667g;

    public C0638g(String str, String str2, String str3, String str4, String str5, long j4, String str6) {
        this.f2661a = str;
        this.f2662b = str2;
        this.f2663c = str3;
        this.f2664d = str4;
        this.f2665e = str5;
        this.f2666f = j4;
        this.f2667g = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0638g)) {
            return false;
        }
        C0638g c0638g = (C0638g) obj;
        return AbstractC3284h.m5894a(this.f2661a, c0638g.f2661a) && AbstractC3284h.m5894a(this.f2662b, c0638g.f2662b) && AbstractC3284h.m5894a(this.f2663c, c0638g.f2663c) && AbstractC3284h.m5894a(this.f2664d, c0638g.f2664d) && AbstractC3284h.m5894a(this.f2665e, c0638g.f2665e) && this.f2666f == c0638g.f2666f && AbstractC3284h.m5894a(this.f2667g, c0638g.f2667g);
    }

    public final int hashCode() {
        return this.f2667g.hashCode() + AbstractC1489d.m2663m(this.f2666f, AbstractC0025a.m41c(AbstractC0025a.m41c(AbstractC0025a.m41c(AbstractC0025a.m41c(this.f2661a.hashCode() * 31, 31, this.f2662b), 31, this.f2663c), 31, this.f2664d), 31, this.f2665e), 31);
    }

    public final String toString() {
        StringBuilder sbM52n = AbstractC0025a.m52n("FxPreset(id=", this.f2661a, ", name=", this.f2662b, ", effectId=");
        AbstractC0025a.m57s(sbM52n, this.f2663c, ", sound=", this.f2664d, ", haptic=");
        sbM52n.append(this.f2665e);
        sbM52n.append(", durationMs=");
        sbM52n.append(this.f2666f);
        sbM52n.append(", focusPoint=");
        sbM52n.append(this.f2667g);
        sbM52n.append(")");
        return sbM52n.toString();
    }
}
