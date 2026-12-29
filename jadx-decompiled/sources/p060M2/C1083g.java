package p060M2;

import java.util.List;
import p106Y2.AbstractC1489d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: M2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1083g {

    /* JADX INFO: renamed from: a */
    public final List f4028a;

    /* JADX INFO: renamed from: b */
    public final float f4029b;

    /* JADX INFO: renamed from: d */
    public final float f4031d;

    /* JADX INFO: renamed from: c */
    public final float f4030c = 1.0f;

    /* JADX INFO: renamed from: e */
    public final float f4032e = 0.12f;

    public C1083g(List list, float f, float f4) {
        this.f4028a = list;
        this.f4029b = f;
        this.f4031d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1083g)) {
            return false;
        }
        C1083g c1083g = (C1083g) obj;
        return AbstractC3284h.m5894a(this.f4028a, c1083g.f4028a) && Float.compare(this.f4029b, c1083g.f4029b) == 0 && Float.compare(this.f4030c, c1083g.f4030c) == 0 && Float.compare(this.f4031d, c1083g.f4031d) == 0 && Float.compare(this.f4032e, c1083g.f4032e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4032e) + AbstractC1489d.m2658h(this.f4031d, AbstractC1489d.m2658h(this.f4030c, AbstractC1489d.m2658h(this.f4029b, this.f4028a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        return "EdgeSpec(colors=" + this.f4028a + ", thickness=" + this.f4029b + ", intensity=" + this.f4030c + ", cornerRadius=" + this.f4031d + ", origin=" + this.f4032e + ")";
    }
}
