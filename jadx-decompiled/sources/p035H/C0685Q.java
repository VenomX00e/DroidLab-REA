package p035H;

import java.util.Arrays;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: H.Q */
/* JADX INFO: loaded from: classes.dex */
public final class C0685Q {

    /* JADX INFO: renamed from: a */
    public int[] f2862a;

    /* JADX INFO: renamed from: b */
    public int f2863b;

    public C0685Q() {
        this.f2862a = new int[10];
    }

    /* JADX INFO: renamed from: a */
    public int m1354a() {
        int[] iArr = this.f2862a;
        int i4 = this.f2863b - 1;
        this.f2863b = i4;
        return iArr[i4];
    }

    /* JADX INFO: renamed from: b */
    public void m1355b(int i4) {
        int i5 = this.f2863b;
        int[] iArr = this.f2862a;
        if (i5 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            AbstractC3284h.m5897d(iArrCopyOf, "copyOf(this, newSize)");
            this.f2862a = iArrCopyOf;
        }
        int[] iArr2 = this.f2862a;
        int i6 = this.f2863b;
        this.f2863b = i6 + 1;
        iArr2[i6] = i4;
    }

    /* JADX INFO: renamed from: c */
    public void m1356c(int i4, int i5, int i6) {
        int i7 = this.f2863b;
        int i8 = i7 + 3;
        int[] iArr = this.f2862a;
        if (i8 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            AbstractC3284h.m5897d(iArrCopyOf, "copyOf(this, newSize)");
            this.f2862a = iArrCopyOf;
        }
        int[] iArr2 = this.f2862a;
        iArr2[i7] = i4 + i6;
        iArr2[i7 + 1] = i5 + i6;
        iArr2[i7 + 2] = i6;
        this.f2863b = i8;
    }

    /* JADX INFO: renamed from: d */
    public void m1357d(int i4, int i5, int i6, int i7) {
        int i8 = this.f2863b;
        int i9 = i8 + 4;
        int[] iArr = this.f2862a;
        if (i9 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            AbstractC3284h.m5897d(iArrCopyOf, "copyOf(this, newSize)");
            this.f2862a = iArrCopyOf;
        }
        int[] iArr2 = this.f2862a;
        iArr2[i8] = i4;
        iArr2[i8 + 1] = i5;
        iArr2[i8 + 2] = i6;
        iArr2[i8 + 3] = i7;
        this.f2863b = i9;
    }

    /* JADX INFO: renamed from: e */
    public void m1358e(int i4, int i5) {
        if (i4 < i5) {
            int i6 = i4 - 3;
            for (int i7 = i4; i7 < i5; i7 += 3) {
                int[] iArr = this.f2862a;
                int i8 = iArr[i7];
                int i9 = iArr[i5];
                if (i8 < i9 || (i8 == i9 && iArr[i7 + 1] <= iArr[i5 + 1])) {
                    i6 += 3;
                    m1359f(i6, i7);
                }
            }
            m1359f(i6 + 3, i5);
            m1358e(i4, i6);
            m1358e(i6 + 6, i5);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m1359f(int i4, int i5) {
        int[] iArr = this.f2862a;
        int i6 = iArr[i4];
        iArr[i4] = iArr[i5];
        iArr[i5] = i6;
        int i7 = i4 + 1;
        int i8 = i5 + 1;
        int i9 = iArr[i7];
        iArr[i7] = iArr[i8];
        iArr[i8] = i9;
        int i10 = i4 + 2;
        int i11 = i5 + 2;
        int i12 = iArr[i10];
        iArr[i10] = iArr[i11];
        iArr[i11] = i12;
    }

    public C0685Q(int i4) {
        this.f2862a = new int[i4];
    }
}
