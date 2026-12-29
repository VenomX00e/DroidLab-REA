package p212w;

import p052K2.C0980f;

/* JADX INFO: renamed from: w.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3220g {

    /* JADX INFO: renamed from: a */
    public static final C3216c f10938a = new C3216c();

    /* JADX INFO: renamed from: b */
    public static final C3217d f10939b = new C3217d();

    /* JADX INFO: renamed from: c */
    public static final C0980f f10940c = new C0980f(2);

    /* JADX INFO: renamed from: d */
    public static final C0980f f10941d;

    static {
        new C0980f(5);
        f10941d = new C0980f(4);
        new C0980f(3);
    }

    /* JADX INFO: renamed from: a */
    public static void m5820a(int i4, int[] iArr, int[] iArr2, boolean z4) {
        int i5 = 0;
        int i6 = 0;
        for (int i7 : iArr) {
            i6 += i7;
        }
        float f = (i4 - i6) / 2;
        if (!z4) {
            int length = iArr.length;
            int i8 = 0;
            while (i5 < length) {
                int i9 = iArr[i5];
                iArr2[i8] = Math.round(f);
                f += i9;
                i5++;
                i8++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i10 = iArr[length2];
            iArr2[length2] = Math.round(f);
            f += i10;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m5821b(int[] iArr, int[] iArr2, boolean z4) {
        int i4 = 0;
        if (!z4) {
            int length = iArr.length;
            int i5 = 0;
            int i6 = 0;
            while (i4 < length) {
                int i7 = iArr[i4];
                iArr2[i5] = i6;
                i6 += i7;
                i4++;
                i5++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i8 = iArr[length2];
            iArr2[length2] = i4;
            i4 += i8;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m5822c(int i4, int[] iArr, int[] iArr2, boolean z4) {
        int i5 = 0;
        int i6 = 0;
        for (int i7 : iArr) {
            i6 += i7;
        }
        int i8 = i4 - i6;
        if (!z4) {
            int length = iArr.length;
            int i9 = 0;
            while (i5 < length) {
                int i10 = iArr[i5];
                iArr2[i9] = i8;
                i8 += i10;
                i5++;
                i9++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i11 = iArr[length2];
            iArr2[length2] = i8;
            i8 += i11;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m5823d(int i4, int[] iArr, int[] iArr2, boolean z4) {
        int i5 = 0;
        int i6 = 0;
        for (int i7 : iArr) {
            i6 += i7;
        }
        float length = iArr.length == 0 ? 0.0f : (i4 - i6) / iArr.length;
        float f = length / 2;
        if (!z4) {
            int length2 = iArr.length;
            int i8 = 0;
            while (i5 < length2) {
                int i9 = iArr[i5];
                iArr2[i8] = Math.round(f);
                f += i9 + length;
                i5++;
                i8++;
            }
            return;
        }
        int length3 = iArr.length;
        while (true) {
            length3--;
            if (-1 >= length3) {
                return;
            }
            int i10 = iArr[length3];
            iArr2[length3] = Math.round(f);
            f += i10 + length;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m5824e(int i4, int[] iArr, int[] iArr2, boolean z4) {
        if (iArr.length == 0) {
            return;
        }
        int i5 = 0;
        int i6 = 0;
        for (int i7 : iArr) {
            i6 += i7;
        }
        float fMax = (i4 - i6) / Math.max(iArr.length - 1, 1);
        float f = (z4 && iArr.length == 1) ? fMax : 0.0f;
        if (z4) {
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i8 = iArr[length];
                iArr2[length] = Math.round(f);
                f += i8 + fMax;
            }
            return;
        }
        int length2 = iArr.length;
        int i9 = 0;
        while (i5 < length2) {
            int i10 = iArr[i5];
            iArr2[i9] = Math.round(f);
            f += i10 + fMax;
            i5++;
            i9++;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m5825f(int i4, int[] iArr, int[] iArr2, boolean z4) {
        int i5 = 0;
        int i6 = 0;
        for (int i7 : iArr) {
            i6 += i7;
        }
        float length = (i4 - i6) / (iArr.length + 1);
        if (z4) {
            float f = length;
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i8 = iArr[length2];
                iArr2[length2] = Math.round(f);
                f += i8 + length;
            }
            return;
        }
        int length3 = iArr.length;
        float f4 = length;
        int i9 = 0;
        while (i5 < length3) {
            int i10 = iArr[i5];
            iArr2[i9] = Math.round(f4);
            f4 += i10 + length;
            i5++;
            i9++;
        }
    }
}
