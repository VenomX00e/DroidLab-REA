package p176o;

import p156j3.AbstractC2348k;

/* JADX INFO: renamed from: o.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2599h {

    /* JADX INFO: renamed from: a */
    public static final float[] f8910a;

    static {
        long[] jArr = AbstractC2588G.f8884a;
        int iM5001f = AbstractC2588G.m5001f(0);
        int iMax = iM5001f > 0 ? Math.max(7, AbstractC2588G.m5000e(iM5001f)) : 0;
        if (iMax != 0) {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            AbstractC2348k.m4538t0(jArr);
        }
        int i4 = iMax >> 3;
        long j4 = 255 << ((iMax & 7) << 3);
        jArr[i4] = (jArr[i4] & (~j4)) | j4;
        float[] fArr = new float[iMax];
        f8910a = new float[0];
    }
}
