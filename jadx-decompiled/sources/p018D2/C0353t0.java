package p018D2;

import p005B.AbstractC0025a;

/* JADX INFO: renamed from: D2.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0353t0 {

    /* JADX INFO: renamed from: a */
    public final String f1772a;

    /* JADX INFO: renamed from: b */
    public final String f1773b;

    /* JADX INFO: renamed from: c */
    public final String f1774c;

    /* JADX INFO: renamed from: d */
    public final int f1775d;

    /* JADX INFO: renamed from: e */
    public final float f1776e;

    public C0353t0(String str, String str2, String str3, int i4, float f) {
        this.f1772a = str;
        this.f1773b = str2;
        this.f1774c = str3;
        this.f1775d = i4;
        this.f1776e = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0353t0)) {
            return false;
        }
        C0353t0 c0353t0 = (C0353t0) obj;
        return this.f1772a.equals(c0353t0.f1772a) && this.f1773b.equals(c0353t0.f1773b) && this.f1774c.equals(c0353t0.f1774c) && this.f1775d == c0353t0.f1775d && Float.compare(this.f1776e, c0353t0.f1776e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1776e) + AbstractC0025a.m40b(this.f1775d, AbstractC0025a.m41c(AbstractC0025a.m41c(this.f1772a.hashCode() * 31, 31, this.f1773b), 31, this.f1774c), 31);
    }

    public final String toString() {
        StringBuilder sbM52n = AbstractC0025a.m52n("Spec(featureKey=", this.f1772a, ", configKey=", this.f1773b, ", actionId=");
        sbM52n.append(this.f1774c);
        sbM52n.append(", iconCodePoint=");
        sbM52n.append(this.f1775d);
        sbM52n.append(", defaultY=");
        sbM52n.append(this.f1776e);
        sbM52n.append(")");
        return sbM52n.toString();
    }
}
