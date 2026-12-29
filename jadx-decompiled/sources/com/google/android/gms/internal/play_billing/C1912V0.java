package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.V0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1912V0 {

    /* JADX INFO: renamed from: f */
    public static final C1912V0 f6620f = new C1912V0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f6621a;

    /* JADX INFO: renamed from: b */
    public int[] f6622b;

    /* JADX INFO: renamed from: c */
    public Object[] f6623c;

    /* JADX INFO: renamed from: d */
    public int f6624d = -1;

    /* JADX INFO: renamed from: e */
    public boolean f6625e;

    public C1912V0(int i4, int[] iArr, Object[] objArr, boolean z4) {
        this.f6621a = i4;
        this.f6622b = iArr;
        this.f6623c = objArr;
        this.f6625e = z4;
    }

    /* JADX INFO: renamed from: b */
    public static C1912V0 m3904b() {
        return new C1912V0(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: a */
    public final int m3905a() {
        int iM4017W;
        int iM4018X;
        int iM4017W2;
        int i4 = this.f6624d;
        if (i4 != -1) {
            return i4;
        }
        int iM2660j = 0;
        for (int i5 = 0; i5 < this.f6621a; i5++) {
            int i6 = this.f6622b[i5];
            int i7 = i6 >>> 3;
            int i8 = i6 & 7;
            if (i8 != 0) {
                if (i8 != 1) {
                    if (i8 == 2) {
                        int i9 = i7 << 3;
                        C1961n0 c1961n0 = (C1961n0) this.f6623c[i5];
                        int iM4017W3 = C1964o0.m4017W(i9);
                        int iMo4000d = c1961n0.mo4000d();
                        iM2660j = AbstractC1489d.m2660j(iMo4000d, iMo4000d, iM4017W3, iM2660j);
                    } else if (i8 == 3) {
                        int iM4017W4 = C1964o0.m4017W(i7 << 3);
                        iM4017W = iM4017W4 + iM4017W4;
                        iM4018X = ((C1912V0) this.f6623c[i5]).m3905a();
                    } else {
                        if (i8 != 5) {
                            throw new IllegalStateException(new C1864B0());
                        }
                        ((Integer) this.f6623c[i5]).getClass();
                        iM4017W2 = C1964o0.m4017W(i7 << 3) + 4;
                    }
                } else {
                    ((Long) this.f6623c[i5]).getClass();
                    iM4017W2 = C1964o0.m4017W(i7 << 3) + 8;
                }
                iM2660j = iM4017W2 + iM2660j;
            } else {
                int i10 = i7 << 3;
                long jLongValue = ((Long) this.f6623c[i5]).longValue();
                iM4017W = C1964o0.m4017W(i10);
                iM4018X = C1964o0.m4018X(jLongValue);
            }
            iM2660j = iM4018X + iM4017W + iM2660j;
        }
        this.f6624d = iM2660j;
        return iM2660j;
    }

    /* JADX INFO: renamed from: c */
    public final void m3906c(int i4, Object obj) {
        if (!this.f6625e) {
            throw new UnsupportedOperationException();
        }
        m3908e(this.f6621a + 1);
        int[] iArr = this.f6622b;
        int i5 = this.f6621a;
        iArr[i5] = i4;
        this.f6623c[i5] = obj;
        this.f6621a = i5 + 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m3907d(C1879G0 c1879g0) {
        if (this.f6621a != 0) {
            for (int i4 = 0; i4 < this.f6621a; i4++) {
                int i5 = this.f6622b[i4];
                Object obj = this.f6623c[i4];
                int i6 = i5 & 7;
                int i7 = i5 >>> 3;
                if (i6 == 0) {
                    ((C1964o0) c1879g0.f6544a).m4031k0(((Long) obj).longValue(), i7);
                } else if (i6 == 1) {
                    ((C1964o0) c1879g0.f6544a).m4023c0(((Long) obj).longValue(), i7);
                } else if (i6 == 2) {
                    ((C1964o0) c1879g0.f6544a).m4020Z(i7, (C1961n0) obj);
                } else if (i6 == 3) {
                    ((C1964o0) c1879g0.f6544a).m4028h0(i7, 3);
                    ((C1912V0) obj).m3907d(c1879g0);
                    ((C1964o0) c1879g0.f6544a).m4028h0(i7, 4);
                } else {
                    if (i6 != 5) {
                        throw new RuntimeException(new C1864B0());
                    }
                    ((C1964o0) c1879g0.f6544a).m4021a0(i7, ((Integer) obj).intValue());
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3908e(int i4) {
        int[] iArr = this.f6622b;
        if (i4 > iArr.length) {
            int i5 = this.f6621a;
            int i6 = (i5 / 2) + i5;
            if (i6 >= i4) {
                i4 = i6;
            }
            if (i4 < 8) {
                i4 = 8;
            }
            this.f6622b = Arrays.copyOf(iArr, i4);
            this.f6623c = Arrays.copyOf(this.f6623c, i4);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1912V0)) {
            return false;
        }
        C1912V0 c1912v0 = (C1912V0) obj;
        int i4 = this.f6621a;
        if (i4 == c1912v0.f6621a) {
            int[] iArr = this.f6622b;
            int[] iArr2 = c1912v0.f6622b;
            for (int i5 = 0; i5 < i4; i5++) {
                if (iArr[i5] == iArr2[i5]) {
                }
            }
            Object[] objArr = this.f6623c;
            Object[] objArr2 = c1912v0.f6623c;
            int i6 = this.f6621a;
            for (int i7 = 0; i7 < i6; i7++) {
                if (objArr[i7].equals(objArr2[i7])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i4 = this.f6621a;
        int i5 = i4 + 527;
        int[] iArr = this.f6622b;
        int iHashCode = 17;
        int i6 = 17;
        for (int i7 = 0; i7 < i4; i7++) {
            i6 = (i6 * 31) + iArr[i7];
        }
        int i8 = ((i5 * 31) + i6) * 31;
        Object[] objArr = this.f6623c;
        int i9 = this.f6621a;
        for (int i10 = 0; i10 < i9; i10++) {
            iHashCode = (iHashCode * 31) + objArr[i10].hashCode();
        }
        return i8 + iHashCode;
    }
}
