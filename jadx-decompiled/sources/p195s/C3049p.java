package p195s;

import p112a0.C1560d;
import p112a0.C1563g;
import p112a0.C1565i;
import p123c0.C1848b;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: s.p */
/* JADX INFO: loaded from: classes.dex */
public final class C3049p {

    /* JADX INFO: renamed from: a */
    public C1563g f10456a = null;

    /* JADX INFO: renamed from: b */
    public C1560d f10457b = null;

    /* JADX INFO: renamed from: c */
    public C1848b f10458c = null;

    /* JADX INFO: renamed from: d */
    public C1565i f10459d = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3049p)) {
            return false;
        }
        C3049p c3049p = (C3049p) obj;
        return AbstractC3284h.m5894a(this.f10456a, c3049p.f10456a) && AbstractC3284h.m5894a(this.f10457b, c3049p.f10457b) && AbstractC3284h.m5894a(this.f10458c, c3049p.f10458c) && AbstractC3284h.m5894a(this.f10459d, c3049p.f10459d);
    }

    public final int hashCode() {
        C1563g c1563g = this.f10456a;
        int iHashCode = (c1563g == null ? 0 : c1563g.hashCode()) * 31;
        C1560d c1560d = this.f10457b;
        int iHashCode2 = (iHashCode + (c1560d == null ? 0 : c1560d.hashCode())) * 31;
        C1848b c1848b = this.f10458c;
        int iHashCode3 = (iHashCode2 + (c1848b == null ? 0 : c1848b.hashCode())) * 31;
        C1565i c1565i = this.f10459d;
        return iHashCode3 + (c1565i != null ? c1565i.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.f10456a + ", canvas=" + this.f10457b + ", canvasDrawScope=" + this.f10458c + ", borderPath=" + this.f10459d + ')';
    }
}
