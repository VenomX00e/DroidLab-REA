package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1700e0 {

    /* JADX INFO: renamed from: f */
    public static final C1700e0 f5971f = new C1700e0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f5972a;

    /* JADX INFO: renamed from: b */
    public int[] f5973b;

    /* JADX INFO: renamed from: c */
    public Object[] f5974c;

    /* JADX INFO: renamed from: d */
    public int f5975d = -1;

    /* JADX INFO: renamed from: e */
    public boolean f5976e;

    public C1700e0(int i4, int[] iArr, Object[] objArr, boolean z4) {
        this.f5972a = i4;
        this.f5973b = iArr;
        this.f5974c = objArr;
        this.f5976e = z4;
    }

    /* JADX INFO: renamed from: a */
    public final void m3420a(int i4) {
        int[] iArr = this.f5973b;
        if (i4 > iArr.length) {
            int i5 = this.f5972a;
            int i6 = (i5 / 2) + i5;
            if (i6 >= i4) {
                i4 = i6;
            }
            if (i4 < 8) {
                i4 = 8;
            }
            this.f5973b = Arrays.copyOf(iArr, i4);
            this.f5974c = Arrays.copyOf(this.f5974c, i4);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m3421b() {
        int iM3512q0;
        int iM3514s0;
        int iM3512q1;
        int i4 = this.f5975d;
        if (i4 != -1) {
            return i4;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < this.f5972a; i6++) {
            int i7 = this.f5973b[i6];
            int i8 = i7 >>> 3;
            int i9 = i7 & 7;
            if (i9 != 0) {
                if (i9 == 1) {
                    ((Long) this.f5974c[i6]).getClass();
                    iM3512q1 = C1713l.m3512q0(i8) + 8;
                } else if (i9 == 2) {
                    iM3512q1 = C1713l.m3510o0(i8, (C1703g) this.f5974c[i6]);
                } else if (i9 == 3) {
                    iM3512q0 = C1713l.m3512q0(i8) * 2;
                    iM3514s0 = ((C1700e0) this.f5974c[i6]).m3421b();
                } else {
                    if (i9 != 5) {
                        throw new IllegalStateException(C1736z.m3562b());
                    }
                    ((Integer) this.f5974c[i6]).getClass();
                    iM3512q1 = C1713l.m3512q0(i8) + 4;
                }
                i5 = iM3512q1 + i5;
            } else {
                long jLongValue = ((Long) this.f5974c[i6]).longValue();
                iM3512q0 = C1713l.m3512q0(i8);
                iM3514s0 = C1713l.m3514s0(jLongValue);
            }
            i5 = iM3514s0 + iM3512q0 + i5;
        }
        this.f5975d = i5;
        return i5;
    }

    /* JADX INFO: renamed from: c */
    public final void m3422c(int i4, Object obj) {
        if (!this.f5976e) {
            throw new UnsupportedOperationException();
        }
        m3420a(this.f5972a + 1);
        int[] iArr = this.f5973b;
        int i5 = this.f5972a;
        iArr[i5] = i4;
        this.f5974c[i5] = obj;
        this.f5972a = i5 + 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m3423d(C1671F c1671f) {
        if (this.f5972a == 0) {
            return;
        }
        c1671f.getClass();
        C1713l c1713l = (C1713l) c1671f.f5904a;
        for (int i4 = 0; i4 < this.f5972a; i4++) {
            int i5 = this.f5973b[i4];
            Object obj = this.f5974c[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 == 0) {
                c1713l.m3527M0(((Long) obj).longValue(), i6);
            } else if (i7 == 1) {
                c1713l.m3517C0(((Long) obj).longValue(), i6);
            } else if (i7 == 2) {
                c1713l.m3539y0(i6, (C1703g) obj);
            } else if (i7 == 3) {
                c1713l.m3524J0(i6, 3);
                ((C1700e0) obj).m3423d(c1671f);
                c1713l.m3524J0(i6, 4);
            } else {
                if (i7 != 5) {
                    throw new RuntimeException(C1736z.m3562b());
                }
                c1713l.m3515A0(i6, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1700e0)) {
            return false;
        }
        C1700e0 c1700e0 = (C1700e0) obj;
        int i4 = this.f5972a;
        if (i4 == c1700e0.f5972a) {
            int[] iArr = this.f5973b;
            int[] iArr2 = c1700e0.f5973b;
            for (int i5 = 0; i5 < i4; i5++) {
                if (iArr[i5] == iArr2[i5]) {
                }
            }
            Object[] objArr = this.f5974c;
            Object[] objArr2 = c1700e0.f5974c;
            int i6 = this.f5972a;
            for (int i7 = 0; i7 < i6; i7++) {
                if (objArr[i7].equals(objArr2[i7])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i4 = this.f5972a;
        int i5 = (527 + i4) * 31;
        int[] iArr = this.f5973b;
        int iHashCode = 17;
        int i6 = 17;
        for (int i7 = 0; i7 < i4; i7++) {
            i6 = (i6 * 31) + iArr[i7];
        }
        int i8 = (i5 + i6) * 31;
        Object[] objArr = this.f5974c;
        int i9 = this.f5972a;
        for (int i10 = 0; i10 < i9; i10++) {
            iHashCode = (iHashCode * 31) + objArr[i10].hashCode();
        }
        return i8 + iHashCode;
    }
}
