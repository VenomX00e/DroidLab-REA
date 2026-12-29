package p028F2;

import p106Y2.AbstractC1489d;
import p112a0.C1574r;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: F2.u */
/* JADX INFO: loaded from: classes.dex */
public final class C0541u {

    /* JADX INFO: renamed from: a */
    public final float f2468a;

    /* JADX INFO: renamed from: b */
    public final float f2469b;

    /* JADX INFO: renamed from: c */
    public final float f2470c;

    /* JADX INFO: renamed from: d */
    public final long f2471d;

    /* JADX INFO: renamed from: e */
    public final boolean f2472e;

    /* JADX INFO: renamed from: f */
    public final float f2473f;

    public C0541u(float f, float f4, float f5, long j4, boolean z4, float f6) {
        this.f2468a = f;
        this.f2469b = f4;
        this.f2470c = f5;
        this.f2471d = j4;
        this.f2472e = z4;
        this.f2473f = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0541u)) {
            return false;
        }
        C0541u c0541u = (C0541u) obj;
        return Float.compare(this.f2468a, c0541u.f2468a) == 0 && Float.compare(this.f2469b, c0541u.f2469b) == 0 && Float.compare(this.f2470c, c0541u.f2470c) == 0 && C1574r.m2987c(this.f2471d, c0541u.f2471d) && this.f2472e == c0541u.f2472e && Float.compare(this.f2473f, c0541u.f2473f) == 0;
    }

    public final int hashCode() {
        int iM2658h = AbstractC1489d.m2658h(this.f2470c, AbstractC1489d.m2658h(this.f2469b, Float.hashCode(this.f2468a) * 31, 31), 31);
        int i4 = C1574r.f5404h;
        return Float.hashCode(this.f2473f) + AbstractC1489d.m2662l(AbstractC1489d.m2663m(this.f2471d, iM2658h, 31), 31, this.f2472e);
    }

    public final String toString() {
        String strM2993i = C1574r.m2993i(this.f2471d);
        StringBuilder sbM5505c = AbstractC2864i.m5505c("Fish(lane=", this.f2468a, ", speed=", this.f2469b, ", len=");
        sbM5505c.append(this.f2470c);
        sbM5505c.append(", hue=");
        sbM5505c.append(strM2993i);
        sbM5505c.append(", toRight=");
        sbM5505c.append(this.f2472e);
        sbM5505c.append(", phase=");
        sbM5505c.append(this.f2473f);
        sbM5505c.append(")");
        return sbM5505c.toString();
    }
}
