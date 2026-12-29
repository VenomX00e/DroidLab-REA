package p045J0;

import p050K0.InterfaceC0966a;
import p080R0.AbstractC1312d;
import p106Y2.AbstractC1489d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: J0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0908d implements InterfaceC0906b {

    /* JADX INFO: renamed from: i */
    public final float f3534i;

    /* JADX INFO: renamed from: j */
    public final float f3535j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC0966a f3536k;

    public C0908d(float f, float f4, InterfaceC0966a interfaceC0966a) {
        this.f3534i = f;
        this.f3535j = f4;
        this.f3536k = interfaceC0966a;
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: E */
    public final float mo1701E(long j4) {
        if (C0917m.m1726a(C0916l.m1723b(j4), 4294967296L)) {
            return this.f3536k.mo1721b(C0916l.m1724c(j4));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: a */
    public final float mo1705a() {
        return this.f3534i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0908d)) {
            return false;
        }
        C0908d c0908d = (C0908d) obj;
        return Float.compare(this.f3534i, c0908d.f3534i) == 0 && Float.compare(this.f3535j, c0908d.f3535j) == 0 && AbstractC3284h.m5894a(this.f3536k, c0908d.f3536k);
    }

    public final int hashCode() {
        return this.f3536k.hashCode() + AbstractC1489d.m2658h(this.f3535j, Float.hashCode(this.f3534i) * 31, 31);
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: k */
    public final float mo1707k() {
        return this.f3535j;
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: p */
    public final long mo1710p(float f) {
        return AbstractC1312d.m2357C(this.f3536k.mo1720a(f), 4294967296L);
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.f3534i + ", fontScale=" + this.f3535j + ", converter=" + this.f3536k + ')';
    }
}
