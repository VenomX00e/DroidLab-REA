package p190r;

/* JADX INFO: renamed from: r.i */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC2864i {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f9812a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 123, 124, 125, 126, 127, 128, 129, 130, 131, 132, 133, 134, 135, 136, 137, 138};

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m5503a(int i4, int i5) {
        if (i4 != 0) {
            return i4 == i5;
        }
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public static ClassCastException m5504b(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    /* JADX INFO: renamed from: c */
    public static StringBuilder m5505c(String str, float f, String str2, float f4, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(f);
        sb.append(str2);
        sb.append(f4);
        sb.append(str3);
        return sb;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ int m5506d(int i4) {
        if (i4 != 0) {
            return i4 - 1;
        }
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int[] m5507e(int i4) {
        int[] iArr = new int[i4];
        System.arraycopy(f9812a, 0, iArr, 0, i4);
        return iArr;
    }
}
