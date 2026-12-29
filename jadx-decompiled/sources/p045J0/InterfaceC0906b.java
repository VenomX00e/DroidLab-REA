package p045J0;

import p050K0.AbstractC0967b;
import p050K0.InterfaceC0966a;
import p080R0.AbstractC1312d;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: J0.b */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0906b {
    /* JADX INFO: renamed from: E */
    default float mo1701E(long j4) {
        float fM1724c;
        float fMo1707k;
        if (!C0917m.m1726a(C0916l.m1723b(j4), 4294967296L)) {
            throw new IllegalStateException("Only Sp can convert to Px");
        }
        float[] fArr = AbstractC0967b.f3714a;
        if (mo1707k() >= 1.03f) {
            InterfaceC0966a interfaceC0966aM1766a = AbstractC0967b.m1766a(mo1707k());
            fM1724c = C0916l.m1724c(j4);
            if (interfaceC0966aM1766a != null) {
                return interfaceC0966aM1766a.mo1721b(fM1724c);
            }
            fMo1707k = mo1707k();
        } else {
            fM1724c = C0916l.m1724c(j4);
            fMo1707k = mo1707k();
        }
        return fMo1707k * fM1724c;
    }

    /* JADX INFO: renamed from: K */
    default int mo1702K(float f) {
        float fMo1711r = mo1711r(f);
        if (Float.isInfinite(fMo1711r)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fMo1711r);
    }

    /* JADX INFO: renamed from: S */
    default long mo1703S(long j4) {
        if (j4 != 9205357640488583168L) {
            return AbstractC1541a.m2831k(mo1711r(Float.intBitsToFloat((int) (j4 >> 32))), mo1711r(Float.intBitsToFloat((int) (j4 & 4294967295L))));
        }
        return 9205357640488583168L;
    }

    /* JADX INFO: renamed from: Z */
    default float mo1704Z(long j4) {
        if (C0917m.m1726a(C0916l.m1723b(j4), 4294967296L)) {
            return mo1711r(mo1701E(j4));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    /* JADX INFO: renamed from: a */
    float mo1705a();

    /* JADX INFO: renamed from: d0 */
    default long mo1706d0(float f) {
        return mo1710p(mo1709m0(f));
    }

    /* JADX INFO: renamed from: k */
    float mo1707k();

    /* JADX INFO: renamed from: k0 */
    default float mo1708k0(int i4) {
        return i4 / mo1705a();
    }

    /* JADX INFO: renamed from: m0 */
    default float mo1709m0(float f) {
        return f / mo1705a();
    }

    /* JADX INFO: renamed from: p */
    default long mo1710p(float f) {
        float[] fArr = AbstractC0967b.f3714a;
        if (mo1707k() < 1.03f) {
            return AbstractC1312d.m2357C(f / mo1707k(), 4294967296L);
        }
        InterfaceC0966a interfaceC0966aM1766a = AbstractC0967b.m1766a(mo1707k());
        return AbstractC1312d.m2357C(interfaceC0966aM1766a != null ? interfaceC0966aM1766a.mo1720a(f) : f / mo1707k(), 4294967296L);
    }

    /* JADX INFO: renamed from: r */
    default float mo1711r(float f) {
        return mo1705a() * f;
    }
}
