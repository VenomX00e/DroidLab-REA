package p223y0;

import p011C0.AbstractC0070q;
import p011C0.C0063j;
import p011C0.C0064k;
import p011C0.C0065l;
import p021E0.C0405b;
import p040I0.C0820a;
import p040I0.C0822c;
import p040I0.C0826g;
import p040I0.C0828i;
import p040I0.C0830k;
import p040I0.InterfaceC0829j;
import p045J0.C0916l;
import p045J0.C0917m;
import p106Y2.AbstractC1489d;
import p112a0.AbstractC1570n;
import p112a0.C1551J;
import p112a0.C1574r;
import p123c0.AbstractC1849c;
import p195s.AbstractC3030Y;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: y0.u */
/* JADX INFO: loaded from: classes.dex */
public final class C3405u {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0829j f11567a;

    /* JADX INFO: renamed from: b */
    public final long f11568b;

    /* JADX INFO: renamed from: c */
    public final C0065l f11569c;

    /* JADX INFO: renamed from: d */
    public final C0063j f11570d;

    /* JADX INFO: renamed from: e */
    public final C0064k f11571e;

    /* JADX INFO: renamed from: f */
    public final AbstractC0070q f11572f;

    /* JADX INFO: renamed from: g */
    public final String f11573g;

    /* JADX INFO: renamed from: h */
    public final long f11574h;

    /* JADX INFO: renamed from: i */
    public final C0820a f11575i;

    /* JADX INFO: renamed from: j */
    public final C0830k f11576j;

    /* JADX INFO: renamed from: k */
    public final C0405b f11577k;

    /* JADX INFO: renamed from: l */
    public final long f11578l;

    /* JADX INFO: renamed from: m */
    public final C0826g f11579m;

    /* JADX INFO: renamed from: n */
    public final C1551J f11580n;

    /* JADX INFO: renamed from: o */
    public final AbstractC1849c f11581o;

    public C3405u(long j4, long j5, C0065l c0065l, C0063j c0063j, C0064k c0064k, AbstractC0070q abstractC0070q, String str, long j6, C0820a c0820a, C0830k c0830k, C0405b c0405b, long j7, C0826g c0826g, C1551J c1551j) {
        this(j4 != 16 ? new C0822c(j4) : C0828i.f3244a, j5, c0065l, c0063j, c0064k, abstractC0070q, str, j6, c0820a, c0830k, c0405b, j7, c0826g, c1551j, (AbstractC1849c) null);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5966a(C3405u c3405u) {
        if (this == c3405u) {
            return true;
        }
        return C0916l.m1722a(this.f11568b, c3405u.f11568b) && AbstractC3284h.m5894a(this.f11569c, c3405u.f11569c) && AbstractC3284h.m5894a(this.f11570d, c3405u.f11570d) && AbstractC3284h.m5894a(this.f11571e, c3405u.f11571e) && AbstractC3284h.m5894a(this.f11572f, c3405u.f11572f) && AbstractC3284h.m5894a(this.f11573g, c3405u.f11573g) && C0916l.m1722a(this.f11574h, c3405u.f11574h) && AbstractC3284h.m5894a(this.f11575i, c3405u.f11575i) && AbstractC3284h.m5894a(this.f11576j, c3405u.f11576j) && AbstractC3284h.m5894a(this.f11577k, c3405u.f11577k) && C1574r.m2987c(this.f11578l, c3405u.f11578l);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5967b(C3405u c3405u) {
        return AbstractC3284h.m5894a(this.f11567a, c3405u.f11567a) && AbstractC3284h.m5894a(this.f11579m, c3405u.f11579m) && AbstractC3284h.m5894a(this.f11580n, c3405u.f11580n) && AbstractC3284h.m5894a(this.f11581o, c3405u.f11581o);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3405u)) {
            return false;
        }
        C3405u c3405u = (C3405u) obj;
        return m5966a(c3405u) && m5967b(c3405u);
    }

    public final int hashCode() {
        InterfaceC0829j interfaceC0829j = this.f11567a;
        long jMo1615b = interfaceC0829j.mo1615b();
        int i4 = C1574r.f5404h;
        int iHashCode = Long.hashCode(jMo1615b) * 31;
        AbstractC1570n abstractC1570nMo1616c = interfaceC0829j.mo1616c();
        int iHashCode2 = (Float.hashCode(interfaceC0829j.mo1614a()) + ((iHashCode + (abstractC1570nMo1616c != null ? abstractC1570nMo1616c.hashCode() : 0)) * 31)) * 31;
        C0917m[] c0917mArr = C0916l.f3550b;
        int iM2663m = AbstractC1489d.m2663m(this.f11568b, iHashCode2, 31);
        C0065l c0065l = this.f11569c;
        int i5 = (iM2663m + (c0065l != null ? c0065l.f185i : 0)) * 31;
        C0063j c0063j = this.f11570d;
        int iHashCode3 = (i5 + (c0063j != null ? Integer.hashCode(c0063j.f174a) : 0)) * 31;
        C0064k c0064k = this.f11571e;
        int iHashCode4 = (iHashCode3 + (c0064k != null ? Integer.hashCode(c0064k.f175a) : 0)) * 31;
        AbstractC0070q abstractC0070q = this.f11572f;
        int iHashCode5 = (iHashCode4 + (abstractC0070q != null ? abstractC0070q.hashCode() : 0)) * 31;
        String str = this.f11573g;
        int iM2663m2 = AbstractC1489d.m2663m(this.f11574h, (iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31);
        C0820a c0820a = this.f11575i;
        int iHashCode6 = (iM2663m2 + (c0820a != null ? Float.hashCode(c0820a.f3229a) : 0)) * 31;
        C0830k c0830k = this.f11576j;
        int iHashCode7 = (iHashCode6 + (c0830k != null ? c0830k.hashCode() : 0)) * 31;
        C0405b c0405b = this.f11577k;
        int iM2663m3 = AbstractC1489d.m2663m(this.f11578l, (iHashCode7 + (c0405b != null ? c0405b.f1966i.hashCode() : 0)) * 31, 31);
        C0826g c0826g = this.f11579m;
        int i6 = (iM2663m3 + (c0826g != null ? c0826g.f3242a : 0)) * 31;
        C1551J c1551j = this.f11580n;
        int iHashCode8 = (i6 + (c1551j != null ? c1551j.hashCode() : 0)) * 961;
        AbstractC1849c abstractC1849c = this.f11581o;
        return iHashCode8 + (abstractC1849c != null ? abstractC1849c.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        InterfaceC0829j interfaceC0829j = this.f11567a;
        sb.append((Object) C1574r.m2993i(interfaceC0829j.mo1615b()));
        sb.append(", brush=");
        sb.append(interfaceC0829j.mo1616c());
        sb.append(", alpha=");
        sb.append(interfaceC0829j.mo1614a());
        sb.append(", fontSize=");
        sb.append((Object) C0916l.m1725d(this.f11568b));
        sb.append(", fontWeight=");
        sb.append(this.f11569c);
        sb.append(", fontStyle=");
        sb.append(this.f11570d);
        sb.append(", fontSynthesis=");
        sb.append(this.f11571e);
        sb.append(", fontFamily=");
        sb.append(this.f11572f);
        sb.append(", fontFeatureSettings=");
        sb.append(this.f11573g);
        sb.append(", letterSpacing=");
        sb.append((Object) C0916l.m1725d(this.f11574h));
        sb.append(", baselineShift=");
        sb.append(this.f11575i);
        sb.append(", textGeometricTransform=");
        sb.append(this.f11576j);
        sb.append(", localeList=");
        sb.append(this.f11577k);
        sb.append(", background=");
        AbstractC3030Y.m5731b(this.f11578l, sb, ", textDecoration=");
        sb.append(this.f11579m);
        sb.append(", shadow=");
        sb.append(this.f11580n);
        sb.append(", platformStyle=null, drawStyle=");
        sb.append(this.f11581o);
        sb.append(')');
        return sb.toString();
    }

    public C3405u(InterfaceC0829j interfaceC0829j, long j4, C0065l c0065l, C0063j c0063j, C0064k c0064k, AbstractC0070q abstractC0070q, String str, long j5, C0820a c0820a, C0830k c0830k, C0405b c0405b, long j6, C0826g c0826g, C1551J c1551j, AbstractC1849c abstractC1849c) {
        this.f11567a = interfaceC0829j;
        this.f11568b = j4;
        this.f11569c = c0065l;
        this.f11570d = c0063j;
        this.f11571e = c0064k;
        this.f11572f = abstractC0070q;
        this.f11573g = str;
        this.f11574h = j5;
        this.f11575i = c0820a;
        this.f11576j = c0830k;
        this.f11577k = c0405b;
        this.f11578l = j6;
        this.f11579m = c0826g;
        this.f11580n = c1551j;
        this.f11581o = abstractC1849c;
    }

    public C3405u(long j4, long j5, C0065l c0065l, C0063j c0063j, C0064k c0064k, AbstractC0070q abstractC0070q, String str, long j6, C0820a c0820a, C0830k c0830k, C0405b c0405b, long j7, C0826g c0826g, C1551J c1551j, int i4) {
        this((i4 & 1) != 0 ? C1574r.f5403g : j4, (i4 & 2) != 0 ? C0916l.f3551c : j5, (i4 & 4) != 0 ? null : c0065l, (i4 & 8) != 0 ? null : c0063j, (i4 & 16) != 0 ? null : c0064k, (i4 & 32) != 0 ? null : abstractC0070q, (i4 & 64) != 0 ? null : str, (i4 & 128) != 0 ? C0916l.f3551c : j6, (i4 & 256) != 0 ? null : c0820a, (i4 & 512) != 0 ? null : c0830k, (i4 & 1024) != 0 ? null : c0405b, (i4 & 2048) != 0 ? C1574r.f5403g : j7, (i4 & 4096) != 0 ? null : c0826g, (i4 & 8192) != 0 ? null : c1551j);
    }
}
