package p118b0;

import p112a0.AbstractC1570n;

/* JADX INFO: renamed from: b0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1817k extends AbstractC1809c {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f6361d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1817k(int i4, int i5, long j4, String str) {
        super(j4, str, i4);
        this.f6361d = i5;
    }

    @Override // p118b0.AbstractC1809c
    /* JADX INFO: renamed from: a */
    public final float mo3689a(int i4) {
        switch (this.f6361d) {
            case 0:
                return i4 == 0 ? 100.0f : 128.0f;
            default:
                return 2.0f;
        }
    }

    @Override // p118b0.AbstractC1809c
    /* JADX INFO: renamed from: b */
    public final float mo3690b(int i4) {
        switch (this.f6361d) {
            case 0:
                return i4 == 0 ? 0.0f : -128.0f;
            default:
                return -2.0f;
        }
    }

    @Override // p118b0.AbstractC1809c
    /* JADX INFO: renamed from: d */
    public final long mo3692d(float f, float f4, float f5) {
        switch (this.f6361d) {
            case 0:
                if (f < 0.0f) {
                    f = 0.0f;
                }
                if (f > 100.0f) {
                    f = 100.0f;
                }
                if (f4 < -128.0f) {
                    f4 = -128.0f;
                }
                if (f4 > 128.0f) {
                    f4 = 128.0f;
                }
                float f6 = (f + 16.0f) / 116.0f;
                float f7 = (f4 * 0.002f) + f6;
                float f8 = f7 > 0.20689656f ? f7 * f7 * f7 : (f7 - 0.13793103f) * 0.12841855f;
                float f9 = f6 > 0.20689656f ? f6 * f6 * f6 : (f6 - 0.13793103f) * 0.12841855f;
                float[] fArr = AbstractC1816j.f6360e;
                return (((long) Float.floatToRawIntBits(f9 * fArr[1])) & 4294967295L) | (((long) Float.floatToRawIntBits(f8 * fArr[0])) << 32);
            default:
                if (f < -2.0f) {
                    f = -2.0f;
                }
                if (f > 2.0f) {
                    f = 2.0f;
                }
                if (f4 < -2.0f) {
                    f4 = -2.0f;
                }
                return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f4 <= 2.0f ? f4 : 2.0f)) & 4294967295L);
        }
    }

    @Override // p118b0.AbstractC1809c
    /* JADX INFO: renamed from: e */
    public final float mo3693e(float f, float f4, float f5) {
        switch (this.f6361d) {
            case 0:
                if (f < 0.0f) {
                    f = 0.0f;
                }
                if (f > 100.0f) {
                    f = 100.0f;
                }
                if (f5 < -128.0f) {
                    f5 = -128.0f;
                }
                if (f5 > 128.0f) {
                    f5 = 128.0f;
                }
                float f6 = ((f + 16.0f) / 116.0f) - (f5 * 0.005f);
                return (f6 > 0.20689656f ? f6 * f6 * f6 : 0.12841855f * (f6 - 0.13793103f)) * AbstractC1816j.f6360e[2];
            default:
                if (f5 < -2.0f) {
                    f5 = -2.0f;
                }
                if (f5 > 2.0f) {
                    return 2.0f;
                }
                return f5;
        }
    }

    @Override // p118b0.AbstractC1809c
    /* JADX INFO: renamed from: f */
    public final long mo3694f(float f, float f4, float f5, float f6, AbstractC1809c abstractC1809c) {
        switch (this.f6361d) {
            case 0:
                float[] fArr = AbstractC1816j.f6360e;
                float f7 = f / fArr[0];
                float f8 = f4 / fArr[1];
                float f9 = f5 / fArr[2];
                float fCbrt = f7 > 0.008856452f ? (float) Math.cbrt(f7) : (f7 * 7.787037f) + 0.13793103f;
                float fCbrt2 = f8 > 0.008856452f ? (float) Math.cbrt(f8) : (f8 * 7.787037f) + 0.13793103f;
                float f10 = (116.0f * fCbrt2) - 16.0f;
                float f11 = (fCbrt - fCbrt2) * 500.0f;
                float fCbrt3 = (fCbrt2 - (f9 > 0.008856452f ? (float) Math.cbrt(f9) : (f9 * 7.787037f) + 0.13793103f)) * 200.0f;
                if (f10 < 0.0f) {
                    f10 = 0.0f;
                }
                if (f10 > 100.0f) {
                    f10 = 100.0f;
                }
                if (f11 < -128.0f) {
                    f11 = -128.0f;
                }
                if (f11 > 128.0f) {
                    f11 = 128.0f;
                }
                if (fCbrt3 < -128.0f) {
                    fCbrt3 = -128.0f;
                }
                return AbstractC1570n.m2961a(f10, f11, fCbrt3 <= 128.0f ? fCbrt3 : 128.0f, f6, abstractC1809c);
            default:
                if (f < -2.0f) {
                    f = -2.0f;
                }
                if (f > 2.0f) {
                    f = 2.0f;
                }
                if (f4 < -2.0f) {
                    f4 = -2.0f;
                }
                if (f4 > 2.0f) {
                    f4 = 2.0f;
                }
                if (f5 < -2.0f) {
                    f5 = -2.0f;
                }
                return AbstractC1570n.m2961a(f, f4, f5 <= 2.0f ? f5 : 2.0f, f6, abstractC1809c);
        }
    }
}
