package p118b0;

import p112a0.AbstractC1570n;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: b0.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1818l extends AbstractC1809c {

    /* JADX INFO: renamed from: d */
    public static final float[] f6362d;

    /* JADX INFO: renamed from: e */
    public static final float[] f6363e;

    /* JADX INFO: renamed from: f */
    public static final float[] f6364f;

    /* JADX INFO: renamed from: g */
    public static final float[] f6365g;

    static {
        float[] fArrM3703h = AbstractC1816j.m3703h(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, AbstractC1816j.m3698c(C1807a.f6317b.f6318a, new float[]{0.964212f, 1.0f, 0.8251883f}, new float[]{0.95042855f, 1.0f, 1.0889004f}));
        f6362d = fArrM3703h;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        f6363e = fArr;
        f6364f = AbstractC1816j.m3702g(fArrM3703h);
        f6365g = AbstractC1816j.m3702g(fArr);
    }

    @Override // p118b0.AbstractC1809c
    /* JADX INFO: renamed from: a */
    public final float mo3689a(int i4) {
        return i4 == 0 ? 1.0f : 0.5f;
    }

    @Override // p118b0.AbstractC1809c
    /* JADX INFO: renamed from: b */
    public final float mo3690b(int i4) {
        return i4 == 0 ? 0.0f : -0.5f;
    }

    @Override // p118b0.AbstractC1809c
    /* JADX INFO: renamed from: d */
    public final long mo3692d(float f, float f4, float f5) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (f4 < -0.5f) {
            f4 = -0.5f;
        }
        if (f4 > 0.5f) {
            f4 = 0.5f;
        }
        if (f5 < -0.5f) {
            f5 = -0.5f;
        }
        float f6 = f5 <= 0.5f ? f5 : 0.5f;
        float[] fArr = f6365g;
        float f7 = (fArr[6] * f6) + (fArr[3] * f4) + (fArr[0] * f);
        float f8 = (fArr[7] * f6) + (fArr[4] * f4) + (fArr[1] * f);
        float f9 = (fArr[8] * f6) + (fArr[5] * f4) + (fArr[2] * f);
        float f10 = f7 * f7 * f7;
        float f11 = f8 * f8 * f8;
        float f12 = f9 * f9 * f9;
        float[] fArr2 = f6364f;
        return (((long) Float.floatToRawIntBits((fArr2[7] * f12) + (fArr2[4] * f11) + (fArr2[1] * f10))) & 4294967295L) | (((long) Float.floatToRawIntBits((fArr2[6] * f12) + ((fArr2[3] * f11) + (fArr2[0] * f10)))) << 32);
    }

    @Override // p118b0.AbstractC1809c
    /* JADX INFO: renamed from: e */
    public final float mo3693e(float f, float f4, float f5) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (f4 < -0.5f) {
            f4 = -0.5f;
        }
        if (f4 > 0.5f) {
            f4 = 0.5f;
        }
        if (f5 < -0.5f) {
            f5 = -0.5f;
        }
        float f6 = f5 <= 0.5f ? f5 : 0.5f;
        float[] fArr = f6365g;
        float f7 = (fArr[6] * f6) + (fArr[3] * f4) + (fArr[0] * f);
        float f8 = (fArr[7] * f6) + (fArr[4] * f4) + (fArr[1] * f);
        float f9 = (fArr[8] * f6) + (fArr[5] * f4) + (fArr[2] * f);
        float f10 = f7 * f7 * f7;
        float f11 = f8 * f8 * f8;
        float f12 = f9 * f9 * f9;
        float[] fArr2 = f6364f;
        return (fArr2[8] * f12) + (fArr2[5] * f11) + (fArr2[2] * f10);
    }

    @Override // p118b0.AbstractC1809c
    /* JADX INFO: renamed from: f */
    public final long mo3694f(float f, float f4, float f5, float f6, AbstractC1809c abstractC1809c) {
        float[] fArr = f6362d;
        float f7 = (fArr[6] * f5) + (fArr[3] * f4) + (fArr[0] * f);
        float f8 = (fArr[7] * f5) + (fArr[4] * f4) + (fArr[1] * f);
        float f9 = (fArr[8] * f5) + (fArr[5] * f4) + (fArr[2] * f);
        float fM6007B = AbstractC3457a.m6007B(f7);
        float fM6007B2 = AbstractC3457a.m6007B(f8);
        float fM6007B3 = AbstractC3457a.m6007B(f9);
        float[] fArr2 = f6363e;
        return AbstractC1570n.m2961a((fArr2[6] * fM6007B3) + (fArr2[3] * fM6007B2) + (fArr2[0] * fM6007B), (fArr2[7] * fM6007B3) + (fArr2[4] * fM6007B2) + (fArr2[1] * fM6007B), (fArr2[8] * fM6007B3) + (fArr2[5] * fM6007B2) + (fArr2[2] * fM6007B), f6, abstractC1809c);
    }
}
