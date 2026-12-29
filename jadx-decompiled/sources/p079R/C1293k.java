package p079R;

import p156j3.AbstractC2348k;

/* JADX INFO: renamed from: R.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1293k {

    /* JADX INFO: renamed from: a */
    public int f4683a;

    /* JADX INFO: renamed from: b */
    public int f4684b;

    /* JADX INFO: renamed from: c */
    public Object f4685c;

    /* JADX INFO: renamed from: d */
    public Object f4686d;

    /* JADX INFO: renamed from: e */
    public Object f4687e;

    /* JADX INFO: renamed from: a */
    public int m2294a(int i4) {
        int i5 = this.f4683a + 1;
        int[] iArr = (int[]) this.f4685c;
        int length = iArr.length;
        if (i5 > length) {
            int i6 = length * 2;
            int[] iArr2 = new int[i6];
            int[] iArr3 = new int[i6];
            AbstractC2348k.m4534p0(0, 0, 14, iArr, iArr2);
            AbstractC2348k.m4534p0(0, 0, 14, (int[]) this.f4686d, iArr3);
            this.f4685c = iArr2;
            this.f4686d = iArr3;
        }
        int i7 = this.f4683a;
        this.f4683a = i7 + 1;
        int length2 = ((int[]) this.f4687e).length;
        if (this.f4684b >= length2) {
            int i8 = length2 * 2;
            int[] iArr4 = new int[i8];
            int i9 = 0;
            while (i9 < i8) {
                int i10 = i9 + 1;
                iArr4[i9] = i10;
                i9 = i10;
            }
            AbstractC2348k.m4534p0(0, 0, 14, (int[]) this.f4687e, iArr4);
            this.f4687e = iArr4;
        }
        int i11 = this.f4684b;
        int[] iArr5 = (int[]) this.f4687e;
        this.f4684b = iArr5[i11];
        int[] iArr6 = (int[]) this.f4685c;
        iArr6[i7] = i4;
        ((int[]) this.f4686d)[i7] = i11;
        iArr5[i11] = i7;
        int i12 = iArr6[i7];
        while (i7 > 0) {
            int i13 = ((i7 + 1) >> 1) - 1;
            if (iArr6[i13] <= i12) {
                break;
            }
            m2296c(i13, i7);
            i7 = i13;
        }
        return i11;
    }

    /* JADX INFO: renamed from: b */
    public void m2295b(int i4) {
        int i5 = this.f4684b;
        if (i4 < 0 || i4 >= i5) {
            throw new IllegalArgumentException(("lineIndex(" + i4 + ") is out of bounds [0, " + i5 + ')').toString());
        }
    }

    /* JADX INFO: renamed from: c */
    public void m2296c(int i4, int i5) {
        int[] iArr = (int[]) this.f4685c;
        int[] iArr2 = (int[]) this.f4686d;
        int[] iArr3 = (int[]) this.f4687e;
        int i6 = iArr[i4];
        iArr[i4] = iArr[i5];
        iArr[i5] = i6;
        int i7 = iArr2[i4];
        iArr2[i4] = iArr2[i5];
        iArr2[i5] = i7;
        iArr3[iArr2[i4]] = i4;
        iArr3[iArr2[i5]] = i5;
    }
}
