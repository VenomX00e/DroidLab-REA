package p180p;

import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: p.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2673a {

    /* JADX INFO: renamed from: a */
    public static final int[] f9075a = new int[0];

    /* JADX INFO: renamed from: b */
    public static final long[] f9076b = new long[0];

    /* JADX INFO: renamed from: c */
    public static final Object[] f9077c = new Object[0];

    /* JADX INFO: renamed from: a */
    public static final int m5132a(int i4, int i5, int[] iArr) {
        AbstractC3284h.m5898e(iArr, "array");
        int i6 = i4 - 1;
        int i7 = 0;
        while (i7 <= i6) {
            int i8 = (i7 + i6) >>> 1;
            int i9 = iArr[i8];
            if (i9 < i5) {
                i7 = i8 + 1;
            } else {
                if (i9 <= i5) {
                    return i8;
                }
                i6 = i8 - 1;
            }
        }
        return ~i7;
    }

    /* JADX INFO: renamed from: b */
    public static final int m5133b(long[] jArr, int i4, long j4) {
        AbstractC3284h.m5898e(jArr, "array");
        int i5 = i4 - 1;
        int i6 = 0;
        while (i6 <= i5) {
            int i7 = (i6 + i5) >>> 1;
            long j5 = jArr[i7];
            if (j5 < j4) {
                i6 = i7 + 1;
            } else {
                if (j5 <= j4) {
                    return i7;
                }
                i5 = i7 - 1;
            }
        }
        return ~i6;
    }

    /* JADX INFO: renamed from: c */
    public static final void m5134c(String str) {
        AbstractC3284h.m5898e(str, "message");
        throw new IllegalArgumentException(str);
    }
}
