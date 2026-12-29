package p185q;

import p106Y2.AbstractC1489d;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: q.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2711b {

    /* JADX INFO: renamed from: a */
    public static final float[] f9216a;

    static {
        float f;
        float fM2673w;
        float f4;
        float f5;
        float f6;
        float f7;
        float fM2673w2;
        float f8;
        float f9;
        float f10;
        float[] fArr = new float[101];
        f9216a = fArr;
        float[] fArr2 = new float[101];
        float f11 = 0.0f;
        int i4 = 0;
        float f12 = 0.0f;
        while (true) {
            float f13 = 1.0f;
            if (i4 >= 100) {
                fArr2[100] = 1.0f;
                fArr[100] = 1.0f;
                return;
            }
            float f14 = i4 / 100;
            float f15 = 1.0f;
            while (true) {
                f = 2.0f;
                fM2673w = AbstractC1489d.m2673w(f15, f11, 2.0f, f11);
                f4 = f13 - fM2673w;
                f5 = fM2673w * 3.0f * f4;
                f6 = fM2673w * fM2673w * fM2673w;
                float fM2674x = AbstractC1489d.m2674x(fM2673w, 0.35000002f, f4 * 0.175f, f5) + f6;
                f7 = f13;
                if (Math.abs(fM2674x - f14) < 1.0E-5d) {
                    break;
                }
                if (fM2674x > f14) {
                    f15 = fM2673w;
                } else {
                    f11 = fM2673w;
                }
                f13 = f7;
            }
            float f16 = 0.5f;
            fArr[i4] = (((f4 * 0.5f) + fM2673w) * f5) + f6;
            float f17 = f7;
            while (true) {
                fM2673w2 = AbstractC1489d.m2673w(f17, f12, f, f12);
                f8 = f7 - fM2673w2;
                f9 = fM2673w2 * 3.0f * f8;
                f10 = fM2673w2 * fM2673w2 * fM2673w2;
                float fM2674x2 = AbstractC1489d.m2674x(f8, f16, fM2673w2, f9) + f10;
                if (Math.abs(fM2674x2 - f14) >= 1.0E-5d) {
                    if (fM2674x2 > f14) {
                        f17 = fM2673w2;
                    } else {
                        f12 = fM2673w2;
                    }
                    f16 = 0.5f;
                    f = 2.0f;
                }
            }
            fArr2[i4] = (((fM2673w2 * 0.35000002f) + (f8 * 0.175f)) * f9) + f10;
            i4++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C2710a m5219a(float f) {
        float f4 = 0.0f;
        float f5 = 1.0f;
        float fM6058o = AbstractC3457a.m6058o(f, 0.0f, 1.0f);
        float f6 = 100;
        int i4 = (int) (f6 * fM6058o);
        if (i4 < 100) {
            float f7 = i4 / f6;
            int i5 = i4 + 1;
            float f8 = i5 / f6;
            float[] fArr = f9216a;
            float f9 = fArr[i4];
            float f10 = (fArr[i5] - f9) / (f8 - f7);
            float fM2672v = AbstractC1489d.m2672v(fM6058o, f7, f10, f9);
            f4 = f10;
            f5 = fM2672v;
        }
        return new C2710a(f5, f4);
    }
}
