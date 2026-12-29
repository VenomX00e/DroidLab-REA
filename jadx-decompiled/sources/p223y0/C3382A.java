package p223y0;

import p011C0.AbstractC0070q;
import p011C0.C0063j;
import p011C0.C0065l;
import p040I0.C0825f;
import p040I0.C0827h;
import p045J0.C0916l;
import p111a.AbstractC1541a;
import p112a0.C1551J;
import p112a0.C1574r;
import p195s.AbstractC3030Y;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: y0.A */
/* JADX INFO: loaded from: classes.dex */
public final class C3382A {

    /* JADX INFO: renamed from: d */
    public static final C3382A f11442d = new C3382A((C1551J) null, 16777215);

    /* JADX INFO: renamed from: a */
    public final C3405u f11443a;

    /* JADX INFO: renamed from: b */
    public final C3397m f11444b;

    /* JADX INFO: renamed from: c */
    public final C3400p f11445c;

    public C3382A(C3405u c3405u, C3397m c3397m, C3400p c3400p) {
        this.f11443a = c3405u;
        this.f11444b = c3397m;
        this.f11445c = c3400p;
    }

    /* JADX INFO: renamed from: b */
    public static C3382A m5955b(C3382A c3382a, long j4, long j5, C0065l c0065l, C0063j c0063j, AbstractC0070q abstractC0070q, long j6, int i4, long j7, int i5) {
        long j8 = (i5 & 2) != 0 ? C0916l.f3551c : j5;
        C0065l c0065l2 = (i5 & 4) != 0 ? null : c0065l;
        C0063j c0063j2 = (i5 & 8) != 0 ? null : c0063j;
        AbstractC0070q abstractC0070q2 = (i5 & 32) != 0 ? null : abstractC0070q;
        long j9 = (i5 & 128) != 0 ? C0916l.f3551c : j6;
        long j10 = C1574r.f5403g;
        int i6 = (32768 & i5) != 0 ? Integer.MIN_VALUE : i4;
        long j11 = (i5 & 131072) != 0 ? C0916l.f3551c : j7;
        C3405u c3405uM5968a = AbstractC3406v.m5968a(c3382a.f11443a, j4, null, Float.NaN, j8, c0065l2, c0063j2, null, abstractC0070q2, null, j9, null, null, null, j10, null, null, null);
        C3397m c3397mM5964a = AbstractC3398n.m5964a(c3382a.f11444b, i6, Integer.MIN_VALUE, j11, null, null, null, 0, Integer.MIN_VALUE, null);
        return (c3382a.f11443a == c3405uM5968a && c3382a.f11444b == c3397mM5964a) ? c3382a : new C3382A(c3405uM5968a, c3397mM5964a);
    }

    /* JADX INFO: renamed from: a */
    public final long m5956a() {
        return this.f11443a.f11567a.mo1615b();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3382A)) {
            return false;
        }
        C3382A c3382a = (C3382A) obj;
        return AbstractC3284h.m5894a(this.f11443a, c3382a.f11443a) && AbstractC3284h.m5894a(this.f11444b, c3382a.f11444b) && AbstractC3284h.m5894a(this.f11445c, c3382a.f11445c);
    }

    public final int hashCode() {
        int iHashCode = (this.f11444b.hashCode() + (this.f11443a.hashCode() * 31)) * 31;
        C3400p c3400p = this.f11445c;
        return iHashCode + (c3400p != null ? c3400p.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append((Object) C1574r.m2993i(m5956a()));
        sb.append(", brush=");
        C3405u c3405u = this.f11443a;
        sb.append(c3405u.f11567a.mo1616c());
        sb.append(", alpha=");
        sb.append(c3405u.f11567a.mo1614a());
        sb.append(", fontSize=");
        sb.append((Object) C0916l.m1725d(c3405u.f11568b));
        sb.append(", fontWeight=");
        sb.append(c3405u.f11569c);
        sb.append(", fontStyle=");
        sb.append(c3405u.f11570d);
        sb.append(", fontSynthesis=");
        sb.append(c3405u.f11571e);
        sb.append(", fontFamily=");
        sb.append(c3405u.f11572f);
        sb.append(", fontFeatureSettings=");
        sb.append(c3405u.f11573g);
        sb.append(", letterSpacing=");
        sb.append((Object) C0916l.m1725d(c3405u.f11574h));
        sb.append(", baselineShift=");
        sb.append(c3405u.f11575i);
        sb.append(", textGeometricTransform=");
        sb.append(c3405u.f11576j);
        sb.append(", localeList=");
        sb.append(c3405u.f11577k);
        sb.append(", background=");
        AbstractC3030Y.m5731b(c3405u.f11578l, sb, ", textDecoration=");
        sb.append(c3405u.f11579m);
        sb.append(", shadow=");
        sb.append(c3405u.f11580n);
        sb.append(", drawStyle=");
        sb.append(c3405u.f11581o);
        sb.append(", textAlign=");
        C3397m c3397m = this.f11444b;
        sb.append((Object) C0825f.m1618a(c3397m.f11487a));
        sb.append(", textDirection=");
        sb.append((Object) C0827h.m1619a(c3397m.f11488b));
        sb.append(", lineHeight=");
        sb.append((Object) C0916l.m1725d(c3397m.f11489c));
        sb.append(", textIndent=");
        sb.append(c3397m.f11490d);
        sb.append(", platformStyle=");
        sb.append(this.f11445c);
        sb.append(", lineHeightStyle=");
        sb.append(c3397m.f11492f);
        sb.append(", lineBreak=");
        sb.append((Object) AbstractC1541a.m2813T(c3397m.f11493g));
        sb.append(", hyphens=");
        int i4 = c3397m.f11494h;
        if (i4 == 1) {
            str = "Hyphens.None";
        } else if (i4 == 2) {
            str = "Hyphens.Auto";
        } else {
            str = i4 == Integer.MIN_VALUE ? "Hyphens.Unspecified" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", textMotion=");
        sb.append(c3397m.f11495i);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C3382A(C3405u c3405u, C3397m c3397m) {
        c3405u.getClass();
        C3399o c3399o = c3397m.f11491e;
        this(c3405u, c3397m, c3399o == null ? null : new C3400p(c3399o));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C3382A(C1551J c1551j, int i4) {
        long j4 = C1574r.f5403g;
        long j5 = C0916l.f3551c;
        this(new C3405u(j4, j5, null, null, null, null, null, j5, null, null, null, j4, null, (i4 & 8192) != 0 ? null : c1551j), new C3397m(Integer.MIN_VALUE, Integer.MIN_VALUE, j5, null, null, null, 0, Integer.MIN_VALUE, null), null);
    }
}
