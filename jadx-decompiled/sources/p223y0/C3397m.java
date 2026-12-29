package p223y0;

import p005B.AbstractC0025a;
import p040I0.C0824e;
import p040I0.C0825f;
import p040I0.C0827h;
import p040I0.C0831l;
import p040I0.C0832m;
import p045J0.C0916l;
import p045J0.C0917m;
import p106Y2.AbstractC1489d;
import p111a.AbstractC1541a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: y0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C3397m {

    /* JADX INFO: renamed from: a */
    public final int f11487a;

    /* JADX INFO: renamed from: b */
    public final int f11488b;

    /* JADX INFO: renamed from: c */
    public final long f11489c;

    /* JADX INFO: renamed from: d */
    public final C0831l f11490d;

    /* JADX INFO: renamed from: e */
    public final C3399o f11491e;

    /* JADX INFO: renamed from: f */
    public final C0824e f11492f;

    /* JADX INFO: renamed from: g */
    public final int f11493g;

    /* JADX INFO: renamed from: h */
    public final int f11494h;

    /* JADX INFO: renamed from: i */
    public final C0832m f11495i;

    public C3397m(int i4, int i5, long j4, C0831l c0831l, C3399o c3399o, C0824e c0824e, int i6, int i7, C0832m c0832m) {
        this.f11487a = i4;
        this.f11488b = i5;
        this.f11489c = j4;
        this.f11490d = c0831l;
        this.f11491e = c3399o;
        this.f11492f = c0824e;
        this.f11493g = i6;
        this.f11494h = i7;
        this.f11495i = c0832m;
        if (C0916l.m1722a(j4, C0916l.f3551c) || C0916l.m1724c(j4) >= 0.0f) {
            return;
        }
        throw new IllegalStateException(("lineHeight can't be negative (" + C0916l.m1724c(j4) + ')').toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3397m)) {
            return false;
        }
        C3397m c3397m = (C3397m) obj;
        return this.f11487a == c3397m.f11487a && this.f11488b == c3397m.f11488b && C0916l.m1722a(this.f11489c, c3397m.f11489c) && AbstractC3284h.m5894a(this.f11490d, c3397m.f11490d) && AbstractC3284h.m5894a(this.f11491e, c3397m.f11491e) && AbstractC3284h.m5894a(this.f11492f, c3397m.f11492f) && this.f11493g == c3397m.f11493g && this.f11494h == c3397m.f11494h && AbstractC3284h.m5894a(this.f11495i, c3397m.f11495i);
    }

    public final int hashCode() {
        int iM40b = AbstractC0025a.m40b(this.f11488b, Integer.hashCode(this.f11487a) * 31, 31);
        C0917m[] c0917mArr = C0916l.f3550b;
        int iM2663m = AbstractC1489d.m2663m(this.f11489c, iM40b, 31);
        C0831l c0831l = this.f11490d;
        int iHashCode = (iM2663m + (c0831l != null ? c0831l.hashCode() : 0)) * 31;
        C3399o c3399o = this.f11491e;
        int iHashCode2 = (iHashCode + (c3399o != null ? c3399o.hashCode() : 0)) * 31;
        C0824e c0824e = this.f11492f;
        int iM40b2 = AbstractC0025a.m40b(this.f11494h, AbstractC0025a.m40b(this.f11493g, (iHashCode2 + (c0824e != null ? c0824e.hashCode() : 0)) * 31, 31), 31);
        C0832m c0832m = this.f11495i;
        return iM40b2 + (c0832m != null ? c0832m.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ParagraphStyle(textAlign=");
        sb.append((Object) C0825f.m1618a(this.f11487a));
        sb.append(", textDirection=");
        sb.append((Object) C0827h.m1619a(this.f11488b));
        sb.append(", lineHeight=");
        sb.append((Object) C0916l.m1725d(this.f11489c));
        sb.append(", textIndent=");
        sb.append(this.f11490d);
        sb.append(", platformStyle=");
        sb.append(this.f11491e);
        sb.append(", lineHeightStyle=");
        sb.append(this.f11492f);
        sb.append(", lineBreak=");
        sb.append((Object) AbstractC1541a.m2813T(this.f11493g));
        sb.append(", hyphens=");
        int i4 = this.f11494h;
        if (i4 == 1) {
            str = "Hyphens.None";
        } else if (i4 == 2) {
            str = "Hyphens.Auto";
        } else {
            str = i4 == Integer.MIN_VALUE ? "Hyphens.Unspecified" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", textMotion=");
        sb.append(this.f11495i);
        sb.append(')');
        return sb.toString();
    }
}
