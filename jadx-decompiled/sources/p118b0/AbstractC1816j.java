package p118b0;

import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: b0.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1816j {

    /* JADX INFO: renamed from: a */
    public static final C1825s f6356a = new C1825s(0.31006f, 0.31616f);

    /* JADX INFO: renamed from: b */
    public static final C1825s f6357b = new C1825s(0.34567f, 0.3585f);

    /* JADX INFO: renamed from: c */
    public static final C1825s f6358c = new C1825s(0.32168f, 0.33767f);

    /* JADX INFO: renamed from: d */
    public static final C1825s f6359d = new C1825s(0.31271f, 0.32902f);

    /* JADX INFO: renamed from: e */
    public static final float[] f6360e = {0.964212f, 1.0f, 0.825188f};

    /* JADX INFO: renamed from: a */
    public static AbstractC1809c m3696a(AbstractC1809c abstractC1809c) {
        if (AbstractC1808b.m3688a(abstractC1809c.f6325b, AbstractC1808b.f6319a)) {
            C1823q c1823q = (C1823q) abstractC1809c;
            C1825s c1825s = c1823q.f6375d;
            C1825s c1825s2 = f6357b;
            if (!m3699d(c1825s, c1825s2)) {
                return new C1823q(c1823q.f6324a, c1823q.f6379h, c1825s2, m3703h(m3698c(C1807a.f6317b.f6318a, c1825s.m3705a(), c1825s2.m3705a()), c1823q.f6380i), c1823q.f6382k, c1823q.f6385n, c1823q.f6376e, c1823q.f6377f, c1823q.f6378g, -1);
            }
        }
        return abstractC1809c;
    }

    /* JADX INFO: renamed from: b */
    public static float m3697b(float[] fArr) {
        float f = fArr[0];
        float f4 = fArr[1];
        float f5 = fArr[2];
        float f6 = fArr[3];
        float f7 = fArr[4];
        float f8 = fArr[5];
        float fM2657g = AbstractC1489d.m2657g(f, f8, (((f5 * f8) + ((f4 * f7) + (f * f6))) - (f6 * f7)) - (f4 * f5), 0.5f);
        return fM2657g < 0.0f ? -fM2657g : fM2657g;
    }

    /* JADX INFO: renamed from: c */
    public static final float[] m3698c(float[] fArr, float[] fArr2, float[] fArr3) {
        m3704i(fArr, fArr2);
        m3704i(fArr, fArr3);
        float[] fArr4 = {fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]};
        float[] fArrM3702g = m3702g(fArr);
        float f = fArr4[0];
        float f4 = fArr[0] * f;
        float f5 = fArr4[1];
        float f6 = fArr[1] * f5;
        float f7 = fArr4[2];
        return m3703h(fArrM3702g, new float[]{f4, f6, fArr[2] * f7, fArr[3] * f, fArr[4] * f5, fArr[5] * f7, f * fArr[6], f5 * fArr[7], f7 * fArr[8]});
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m3699d(C1825s c1825s, C1825s c1825s2) {
        if (c1825s == c1825s2) {
            return true;
        }
        return Math.abs(c1825s.f6396a - c1825s2.f6396a) < 0.001f && Math.abs(c1825s.f6397b - c1825s2.f6397b) < 0.001f;
    }

    /* JADX INFO: renamed from: e */
    public static final C1813g m3700e(AbstractC1809c abstractC1809c, AbstractC1809c abstractC1809c2) {
        if (abstractC1809c == abstractC1809c2) {
            return new C1811e(abstractC1809c, abstractC1809c, 1);
        }
        long j4 = abstractC1809c.f6325b;
        long j5 = AbstractC1808b.f6319a;
        return (AbstractC1808b.m3688a(j4, j5) && AbstractC1808b.m3688a(abstractC1809c2.f6325b, j5)) ? new C1812f((C1823q) abstractC1809c, (C1823q) abstractC1809c2) : new C1813g(abstractC1809c, abstractC1809c2, 0);
    }

    /* JADX INFO: renamed from: f */
    public static float m3701f(float f, float f4, float f5, float f6) {
        return (f * f6) - (f4 * f5);
    }

    /* JADX INFO: renamed from: g */
    public static final float[] m3702g(float[] fArr) {
        float f = fArr[0];
        float f4 = fArr[3];
        float f5 = fArr[6];
        float f6 = fArr[1];
        float f7 = fArr[4];
        float f8 = fArr[7];
        float f9 = fArr[2];
        float f10 = fArr[5];
        float f11 = fArr[8];
        float f12 = (f7 * f11) - (f8 * f10);
        float f13 = (f8 * f9) - (f6 * f11);
        float f14 = (f6 * f10) - (f7 * f9);
        float f15 = (f5 * f14) + (f4 * f13) + (f * f12);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f12 / f15;
        fArr2[1] = f13 / f15;
        fArr2[2] = f14 / f15;
        fArr2[3] = ((f5 * f10) - (f4 * f11)) / f15;
        fArr2[4] = ((f11 * f) - (f5 * f9)) / f15;
        fArr2[5] = ((f9 * f4) - (f10 * f)) / f15;
        fArr2[6] = ((f4 * f8) - (f5 * f7)) / f15;
        fArr2[7] = ((f5 * f6) - (f8 * f)) / f15;
        fArr2[8] = ((f * f7) - (f4 * f6)) / f15;
        return fArr2;
    }

    /* JADX INFO: renamed from: h */
    public static final float[] m3703h(float[] fArr, float[] fArr2) {
        float f = fArr[0];
        float f4 = fArr2[0];
        float f5 = fArr[3];
        float f6 = fArr2[1];
        float f7 = fArr[6];
        float f8 = fArr2[2];
        float f9 = (f7 * f8) + (f5 * f6) + (f * f4);
        float f10 = fArr[1];
        float f11 = fArr[4];
        float f12 = fArr[7];
        float f13 = (f12 * f8) + (f11 * f6) + (f10 * f4);
        float f14 = fArr[2];
        float f15 = fArr[5];
        float f16 = fArr[8];
        float f17 = (f8 * f16) + (f6 * f15) + (f4 * f14);
        float f18 = fArr2[3];
        float f19 = fArr2[4];
        float f20 = fArr2[5];
        float f21 = (f7 * f20) + (f5 * f19) + (f * f18);
        float f22 = (f12 * f20) + (f11 * f19) + (f10 * f18);
        float f23 = (f20 * f16) + (f19 * f15) + (f18 * f14);
        float f24 = fArr2[6];
        float f25 = fArr2[7];
        float f26 = (f5 * f25) + (f * f24);
        float f27 = fArr2[8];
        return new float[]{f9, f13, f17, f21, f22, f23, (f7 * f27) + f26, (f12 * f27) + (f11 * f25) + (f10 * f24), (f16 * f27) + (f15 * f25) + (f14 * f24)};
    }

    /* JADX INFO: renamed from: i */
    public static final void m3704i(float[] fArr, float[] fArr2) {
        float f = fArr2[0];
        float f4 = fArr2[1];
        float f5 = fArr2[2];
        fArr2[0] = (fArr[6] * f5) + (fArr[3] * f4) + (fArr[0] * f);
        fArr2[1] = (fArr[7] * f5) + (fArr[4] * f4) + (fArr[1] * f);
        fArr2[2] = (fArr[8] * f5) + (fArr[5] * f4) + (fArr[2] * f);
    }
}
