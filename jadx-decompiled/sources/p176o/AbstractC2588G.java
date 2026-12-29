package p176o;

import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: o.G */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2588G {

    /* JADX INFO: renamed from: a */
    public static final long[] f8884a = {-9187201950435737345L, -1};

    static {
        new C2582A(0);
    }

    /* JADX INFO: renamed from: a */
    public static final void m4996a(long[] jArr, int i4) {
        AbstractC3284h.m5898e(jArr, "metadata");
        int i5 = (i4 + 7) >> 3;
        for (int i6 = 0; i6 < i5; i6++) {
            long j4 = jArr[i6] & (-9187201950435737472L);
            jArr[i6] = (-72340172838076674L) & ((~j4) + (j4 >>> 7));
        }
        int length = jArr.length;
        int i7 = length - 1;
        int i8 = length - 2;
        jArr[i8] = (jArr[i8] & 72057594037927935L) | (-72057594037927936L);
        jArr[i7] = jArr[0];
    }

    /* JADX INFO: renamed from: b */
    public static final int m4997b(long[] jArr, int i4, int i5) {
        AbstractC3284h.m5898e(jArr, "metadata");
        while (i4 < i5) {
            if (((jArr[i4 >> 3] >> ((i4 & 7) << 3)) & 255) == 128) {
                return i4;
            }
            i4++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public static final int m4998c(int i4) {
        if (i4 == 7) {
            return 6;
        }
        return i4 - (i4 / 8);
    }

    /* JADX INFO: renamed from: d */
    public static final int m4999d(int i4) {
        if (i4 == 0) {
            return 6;
        }
        return (i4 * 2) + 1;
    }

    /* JADX INFO: renamed from: e */
    public static final int m5000e(int i4) {
        if (i4 > 0) {
            return (-1) >>> Integer.numberOfLeadingZeros(i4);
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public static final int m5001f(int i4) {
        if (i4 == 7) {
            return 8;
        }
        return ((i4 - 1) / 7) + i4;
    }
}
