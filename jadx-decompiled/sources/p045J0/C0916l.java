package p045J0;

import p080R0.AbstractC1312d;

/* JADX INFO: renamed from: J0.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0916l {

    /* JADX INFO: renamed from: b */
    public static final C0917m[] f3550b = {new C0917m(0), new C0917m(4294967296L), new C0917m(8589934592L)};

    /* JADX INFO: renamed from: c */
    public static final long f3551c = AbstractC1312d.m2357C(Float.NaN, 0);

    /* JADX INFO: renamed from: a */
    public final long f3552a;

    /* JADX INFO: renamed from: a */
    public static final boolean m1722a(long j4, long j5) {
        return j4 == j5;
    }

    /* JADX INFO: renamed from: b */
    public static final long m1723b(long j4) {
        return f3550b[(int) ((j4 & 1095216660480L) >>> 32)].f3553a;
    }

    /* JADX INFO: renamed from: c */
    public static final float m1724c(long j4) {
        return Float.intBitsToFloat((int) (j4 & 4294967295L));
    }

    /* JADX INFO: renamed from: d */
    public static String m1725d(long j4) {
        long jM1723b = m1723b(j4);
        if (C0917m.m1726a(jM1723b, 0L)) {
            return "Unspecified";
        }
        if (C0917m.m1726a(jM1723b, 4294967296L)) {
            return m1724c(j4) + ".sp";
        }
        if (!C0917m.m1726a(jM1723b, 8589934592L)) {
            return "Invalid";
        }
        return m1724c(j4) + ".em";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0916l) {
            return this.f3552a == ((C0916l) obj).f3552a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3552a);
    }

    public final String toString() {
        return m1725d(this.f3552a);
    }
}
