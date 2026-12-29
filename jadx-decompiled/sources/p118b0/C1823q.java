package p118b0;

import java.util.Arrays;
import p074P2.C1240i;
import p112a0.AbstractC1570n;
import p159k1.C2412i;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: b0.q */
/* JADX INFO: loaded from: classes.dex */
public final class C1823q extends AbstractC1809c {

    /* JADX INFO: renamed from: r */
    public static final C1240i f6374r = new C1240i(7);

    /* JADX INFO: renamed from: d */
    public final C1825s f6375d;

    /* JADX INFO: renamed from: e */
    public final float f6376e;

    /* JADX INFO: renamed from: f */
    public final float f6377f;

    /* JADX INFO: renamed from: g */
    public final C1824r f6378g;

    /* JADX INFO: renamed from: h */
    public final float[] f6379h;

    /* JADX INFO: renamed from: i */
    public final float[] f6380i;

    /* JADX INFO: renamed from: j */
    public final float[] f6381j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC1815i f6382k;

    /* JADX INFO: renamed from: l */
    public final C1822p f6383l;

    /* JADX INFO: renamed from: m */
    public final C1819m f6384m;

    /* JADX INFO: renamed from: n */
    public final InterfaceC1815i f6385n;

    /* JADX INFO: renamed from: o */
    public final C1822p f6386o;

    /* JADX INFO: renamed from: p */
    public final C1819m f6387p;

    /* JADX INFO: renamed from: q */
    public final boolean f6388q;

    public C1823q(String str, float[] fArr, C1825s c1825s, final C1824r c1824r, int i4) {
        InterfaceC1815i interfaceC1815i;
        InterfaceC1815i interfaceC1815i2;
        double d3 = c1824r.f6394f;
        double d4 = c1824r.f6395g;
        if (d3 == 0.0d && d4 == 0.0d) {
            final int i5 = 0;
            interfaceC1815i = new InterfaceC1815i() { // from class: b0.o
                @Override // p118b0.InterfaceC1815i
                /* JADX INFO: renamed from: b */
                public final double mo2245b(double d5) {
                    switch (i5) {
                        case 0:
                            C1824r c1824r2 = c1824r;
                            double d6 = c1824r2.f6390b;
                            double d7 = c1824r2.f6391c;
                            double d8 = c1824r2.f6392d;
                            return d5 >= c1824r2.f6393e * d8 ? (Math.pow(d5, 1.0d / c1824r2.f6389a) - d7) / d6 : d5 / d8;
                        case 1:
                            C1824r c1824r3 = c1824r;
                            double d9 = c1824r3.f6390b;
                            double d10 = c1824r3.f6391c;
                            double d11 = c1824r3.f6392d;
                            return d5 >= c1824r3.f6393e * d11 ? (Math.pow(d5 - c1824r3.f6394f, 1.0d / c1824r3.f6389a) - d10) / d9 : (d5 - c1824r3.f6395g) / d11;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            C1824r c1824r4 = c1824r;
                            double d12 = c1824r4.f6390b;
                            return d5 >= c1824r4.f6393e ? Math.pow((d12 * d5) + c1824r4.f6391c, c1824r4.f6389a) : d5 * c1824r4.f6392d;
                        default:
                            C1824r c1824r5 = c1824r;
                            double d13 = c1824r5.f6390b;
                            double d14 = c1824r5.f6391c;
                            double d15 = c1824r5.f6392d;
                            return d5 >= c1824r5.f6393e ? Math.pow((d5 * d13) + d14, c1824r5.f6389a) + c1824r5.f6394f : (d15 * d5) + c1824r5.f6395g;
                    }
                }
            };
        } else {
            final int i6 = 1;
            interfaceC1815i = new InterfaceC1815i() { // from class: b0.o
                @Override // p118b0.InterfaceC1815i
                /* JADX INFO: renamed from: b */
                public final double mo2245b(double d5) {
                    switch (i6) {
                        case 0:
                            C1824r c1824r2 = c1824r;
                            double d6 = c1824r2.f6390b;
                            double d7 = c1824r2.f6391c;
                            double d8 = c1824r2.f6392d;
                            return d5 >= c1824r2.f6393e * d8 ? (Math.pow(d5, 1.0d / c1824r2.f6389a) - d7) / d6 : d5 / d8;
                        case 1:
                            C1824r c1824r3 = c1824r;
                            double d9 = c1824r3.f6390b;
                            double d10 = c1824r3.f6391c;
                            double d11 = c1824r3.f6392d;
                            return d5 >= c1824r3.f6393e * d11 ? (Math.pow(d5 - c1824r3.f6394f, 1.0d / c1824r3.f6389a) - d10) / d9 : (d5 - c1824r3.f6395g) / d11;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            C1824r c1824r4 = c1824r;
                            double d12 = c1824r4.f6390b;
                            return d5 >= c1824r4.f6393e ? Math.pow((d12 * d5) + c1824r4.f6391c, c1824r4.f6389a) : d5 * c1824r4.f6392d;
                        default:
                            C1824r c1824r5 = c1824r;
                            double d13 = c1824r5.f6390b;
                            double d14 = c1824r5.f6391c;
                            double d15 = c1824r5.f6392d;
                            return d5 >= c1824r5.f6393e ? Math.pow((d5 * d13) + d14, c1824r5.f6389a) + c1824r5.f6394f : (d15 * d5) + c1824r5.f6395g;
                    }
                }
            };
        }
        if (d3 == 0.0d && d4 == 0.0d) {
            final int i7 = 2;
            interfaceC1815i2 = new InterfaceC1815i() { // from class: b0.o
                @Override // p118b0.InterfaceC1815i
                /* JADX INFO: renamed from: b */
                public final double mo2245b(double d5) {
                    switch (i7) {
                        case 0:
                            C1824r c1824r2 = c1824r;
                            double d6 = c1824r2.f6390b;
                            double d7 = c1824r2.f6391c;
                            double d8 = c1824r2.f6392d;
                            return d5 >= c1824r2.f6393e * d8 ? (Math.pow(d5, 1.0d / c1824r2.f6389a) - d7) / d6 : d5 / d8;
                        case 1:
                            C1824r c1824r3 = c1824r;
                            double d9 = c1824r3.f6390b;
                            double d10 = c1824r3.f6391c;
                            double d11 = c1824r3.f6392d;
                            return d5 >= c1824r3.f6393e * d11 ? (Math.pow(d5 - c1824r3.f6394f, 1.0d / c1824r3.f6389a) - d10) / d9 : (d5 - c1824r3.f6395g) / d11;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            C1824r c1824r4 = c1824r;
                            double d12 = c1824r4.f6390b;
                            return d5 >= c1824r4.f6393e ? Math.pow((d12 * d5) + c1824r4.f6391c, c1824r4.f6389a) : d5 * c1824r4.f6392d;
                        default:
                            C1824r c1824r5 = c1824r;
                            double d13 = c1824r5.f6390b;
                            double d14 = c1824r5.f6391c;
                            double d15 = c1824r5.f6392d;
                            return d5 >= c1824r5.f6393e ? Math.pow((d5 * d13) + d14, c1824r5.f6389a) + c1824r5.f6394f : (d15 * d5) + c1824r5.f6395g;
                    }
                }
            };
        } else {
            final int i8 = 3;
            interfaceC1815i2 = new InterfaceC1815i() { // from class: b0.o
                @Override // p118b0.InterfaceC1815i
                /* JADX INFO: renamed from: b */
                public final double mo2245b(double d5) {
                    switch (i8) {
                        case 0:
                            C1824r c1824r2 = c1824r;
                            double d6 = c1824r2.f6390b;
                            double d7 = c1824r2.f6391c;
                            double d8 = c1824r2.f6392d;
                            return d5 >= c1824r2.f6393e * d8 ? (Math.pow(d5, 1.0d / c1824r2.f6389a) - d7) / d6 : d5 / d8;
                        case 1:
                            C1824r c1824r3 = c1824r;
                            double d9 = c1824r3.f6390b;
                            double d10 = c1824r3.f6391c;
                            double d11 = c1824r3.f6392d;
                            return d5 >= c1824r3.f6393e * d11 ? (Math.pow(d5 - c1824r3.f6394f, 1.0d / c1824r3.f6389a) - d10) / d9 : (d5 - c1824r3.f6395g) / d11;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            C1824r c1824r4 = c1824r;
                            double d12 = c1824r4.f6390b;
                            return d5 >= c1824r4.f6393e ? Math.pow((d12 * d5) + c1824r4.f6391c, c1824r4.f6389a) : d5 * c1824r4.f6392d;
                        default:
                            C1824r c1824r5 = c1824r;
                            double d13 = c1824r5.f6390b;
                            double d14 = c1824r5.f6391c;
                            double d15 = c1824r5.f6392d;
                            return d5 >= c1824r5.f6393e ? Math.pow((d5 * d13) + d14, c1824r5.f6389a) + c1824r5.f6394f : (d15 * d5) + c1824r5.f6395g;
                    }
                }
            };
        }
        this(str, fArr, c1825s, null, interfaceC1815i, interfaceC1815i2, 0.0f, 1.0f, c1824r, i4);
    }

    @Override // p118b0.AbstractC1809c
    /* JADX INFO: renamed from: a */
    public final float mo3689a(int i4) {
        return this.f6377f;
    }

    @Override // p118b0.AbstractC1809c
    /* JADX INFO: renamed from: b */
    public final float mo3690b(int i4) {
        return this.f6376e;
    }

    @Override // p118b0.AbstractC1809c
    /* JADX INFO: renamed from: c */
    public final boolean mo3691c() {
        return this.f6388q;
    }

    @Override // p118b0.AbstractC1809c
    /* JADX INFO: renamed from: d */
    public final long mo3692d(float f, float f4, float f5) {
        double d3 = f;
        C1819m c1819m = this.f6387p;
        float fMo2245b = (float) c1819m.mo2245b(d3);
        float fMo2245b2 = (float) c1819m.mo2245b(f4);
        float fMo2245b3 = (float) c1819m.mo2245b(f5);
        float[] fArr = this.f6380i;
        float f6 = (fArr[6] * fMo2245b3) + (fArr[3] * fMo2245b2) + (fArr[0] * fMo2245b);
        return (((long) Float.floatToRawIntBits((fArr[7] * fMo2245b3) + (fArr[4] * fMo2245b2) + (fArr[1] * fMo2245b))) & 4294967295L) | (Float.floatToRawIntBits(f6) << 32);
    }

    @Override // p118b0.AbstractC1809c
    /* JADX INFO: renamed from: e */
    public final float mo3693e(float f, float f4, float f5) {
        double d3 = f;
        C1819m c1819m = this.f6387p;
        float fMo2245b = (float) c1819m.mo2245b(d3);
        float fMo2245b2 = (float) c1819m.mo2245b(f4);
        float fMo2245b3 = (float) c1819m.mo2245b(f5);
        float[] fArr = this.f6380i;
        return (fArr[8] * fMo2245b3) + (fArr[5] * fMo2245b2) + (fArr[2] * fMo2245b);
    }

    @Override // p118b0.AbstractC1809c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1823q.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        C1823q c1823q = (C1823q) obj;
        C1824r c1824r = c1823q.f6378g;
        if (Float.compare(c1823q.f6376e, this.f6376e) != 0 || Float.compare(c1823q.f6377f, this.f6377f) != 0 || !AbstractC3284h.m5894a(this.f6375d, c1823q.f6375d) || !Arrays.equals(this.f6379h, c1823q.f6379h)) {
            return false;
        }
        C1824r c1824r2 = this.f6378g;
        if (c1824r2 != null) {
            return AbstractC3284h.m5894a(c1824r2, c1824r);
        }
        if (c1824r == null) {
            return true;
        }
        if (AbstractC3284h.m5894a(this.f6382k, c1823q.f6382k)) {
            return AbstractC3284h.m5894a(this.f6385n, c1823q.f6385n);
        }
        return false;
    }

    @Override // p118b0.AbstractC1809c
    /* JADX INFO: renamed from: f */
    public final long mo3694f(float f, float f4, float f5, float f6, AbstractC1809c abstractC1809c) {
        float[] fArr = this.f6381j;
        float f7 = (fArr[6] * f5) + (fArr[3] * f4) + (fArr[0] * f);
        float f8 = (fArr[7] * f5) + (fArr[4] * f4) + (fArr[1] * f);
        float f9 = (fArr[8] * f5) + (fArr[5] * f4) + (fArr[2] * f);
        C1819m c1819m = this.f6384m;
        return AbstractC1570n.m2961a((float) c1819m.mo2245b(f7), (float) c1819m.mo2245b(f8), (float) c1819m.mo2245b(f9), f6, abstractC1809c);
    }

    @Override // p118b0.AbstractC1809c
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.f6379h) + ((this.f6375d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f = this.f6376e;
        int iFloatToIntBits = (iHashCode + (f == 0.0f ? 0 : Float.floatToIntBits(f))) * 31;
        float f4 = this.f6377f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f4 == 0.0f ? 0 : Float.floatToIntBits(f4))) * 31;
        C1824r c1824r = this.f6378g;
        int iHashCode2 = iFloatToIntBits2 + (c1824r != null ? c1824r.hashCode() : 0);
        if (c1824r == null) {
            return this.f6385n.hashCode() + ((this.f6382k.hashCode() + (iHashCode2 * 31)) * 31);
        }
        return iHashCode2;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0210  */
    /* JADX WARN: Code duplicated, block: B:45:0x0215  */
    /* JADX WARN: Code duplicated, block: B:47:0x0219  */
    /* JADX WARN: Code duplicated, block: B:53:0x0237  */
    /* JADX WARN: Code duplicated, block: B:56:0x0240  */
    /* JADX WARN: Code duplicated, block: B:63:0x0254  */
    /* JADX WARN: Code duplicated, block: B:65:0x026c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0286 A[EDGE_INSN: B:68:0x0286->B:69:0x0288 BREAK  A[LOOP:1: B:61:0x024e->B:67:0x027f]] */
    /* JADX WARN: Code duplicated, block: B:76:0x0237 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0286 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public C1823q(String str, float[] fArr, C1825s c1825s, float[] fArr2, InterfaceC1815i interfaceC1815i, InterfaceC1815i interfaceC1815i2, float f, float f4, C1824r c1824r, int i4) {
        int i5;
        float f5;
        float f6;
        float[] fArr3;
        C1823q c1823q;
        double d3;
        int i6;
        super(AbstractC1808b.f6319a, str, i4);
        this.f6375d = c1825s;
        this.f6376e = f;
        this.f6377f = f4;
        this.f6378g = c1824r;
        this.f6382k = interfaceC1815i;
        boolean z4 = 1;
        z4 = 1;
        this.f6383l = new C1822p(this, z4 ? 1 : 0);
        int i7 = 0;
        this.f6384m = new C1819m(this, i7);
        this.f6385n = interfaceC1815i2;
        this.f6386o = new C1822p(this, i7);
        this.f6387p = new C1819m(this, z4 ? 1 : 0);
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f < f4) {
            float[] fArr4 = new float[6];
            if (fArr.length == 9) {
                float f7 = fArr[0];
                float f8 = fArr[1];
                float f9 = f7 + f8 + fArr[2];
                fArr4[0] = f7 / f9;
                fArr4[1] = f8 / f9;
                float f10 = fArr[3];
                float f11 = fArr[4];
                float f12 = f10 + f11 + fArr[5];
                fArr4[2] = f10 / f12;
                fArr4[3] = f11 / f12;
                float f13 = fArr[6];
                float f14 = fArr[7];
                float f15 = f13 + f14 + fArr[8];
                fArr4[4] = f13 / f15;
                fArr4[5] = f14 / f15;
            } else {
                System.arraycopy(fArr, 0, fArr4, 0, 6);
            }
            this.f6379h = fArr4;
            if (fArr2 == null) {
                float f16 = fArr4[0];
                float f17 = fArr4[1];
                float f18 = fArr4[2];
                float f19 = fArr4[3];
                float f20 = fArr4[4];
                float f21 = fArr4[5];
                f5 = 1.0f;
                float f22 = c1825s.f6396a;
                i5 = 0;
                float f23 = c1825s.f6397b;
                float f24 = 1;
                float f25 = (f24 - f16) / f17;
                float f26 = (f24 - f18) / f19;
                float f27 = (f24 - f20) / f21;
                float f28 = (f24 - f22) / f23;
                float f29 = f16 / f17;
                float f30 = (f18 / f19) - f29;
                float f31 = (f22 / f23) - f29;
                float f32 = f26 - f25;
                float f33 = (f20 / f21) - f29;
                float f34 = (((f28 - f25) * f30) - (f31 * f32)) / (((f27 - f25) * f30) - (f32 * f33));
                float f35 = (f31 - (f33 * f34)) / f30;
                float f36 = (1.0f - f35) - f34;
                float f37 = f36 / f17;
                float f38 = f35 / f19;
                float f39 = f34 / f21;
                this.f6380i = new float[]{f37 * f16, f36, ((1.0f - f16) - f17) * f37, f38 * f18, f35, ((1.0f - f18) - f19) * f38, f39 * f20, f34, ((1.0f - f20) - f21) * f39};
            } else {
                i5 = 0;
                f5 = 1.0f;
                if (fArr2.length == 9) {
                    this.f6380i = fArr2;
                } else {
                    throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
                }
            }
            this.f6381j = AbstractC1816j.m3702g(this.f6380i);
            float fM3697b = AbstractC1816j.m3697b(fArr4);
            float[] fArr5 = C1810d.f6327a;
            if (fM3697b / AbstractC1816j.m3697b(C1810d.f6328b) > 0.9f) {
                float[] fArr6 = C1810d.f6327a;
                float f40 = fArr4[i5];
                float f41 = fArr6[i5];
                float f42 = fArr4[1];
                float f43 = fArr6[1];
                float f44 = fArr4[2] - fArr6[2];
                float f45 = fArr4[3] - fArr6[3];
                float f46 = fArr4[4];
                float f47 = fArr6[4];
                float f48 = fArr4[5];
                float f49 = fArr6[5];
                f6 = 0.0f;
                float[] fArr7 = new float[6];
                fArr7[i5] = f40 - f41;
                fArr7[1] = f42 - f43;
                fArr7[2] = f44;
                fArr7[3] = f45;
                fArr7[4] = f46 - f47;
                fArr7[5] = f48 - f49;
                if (AbstractC1816j.m3701f(fArr7[i5], fArr7[1], f41 - f47, f43 - f49) < 0.0f || AbstractC1816j.m3701f(fArr6[i5] - fArr6[2], fArr6[1] - fArr6[3], fArr7[i5], fArr7[1]) < 0.0f || AbstractC1816j.m3701f(fArr7[2], fArr7[3], fArr6[2] - fArr6[i5], fArr6[3] - fArr6[1]) < 0.0f || AbstractC1816j.m3701f(fArr6[2] - fArr6[4], fArr6[3] - fArr6[5], fArr7[2], fArr7[3]) < 0.0f || AbstractC1816j.m3701f(fArr7[4], fArr7[5], fArr6[4] - fArr6[2], fArr6[5] - fArr6[3]) < 0.0f || AbstractC1816j.m3701f(fArr6[4] - fArr6[i5], fArr6[5] - fArr6[1], fArr7[4], fArr7[5]) < 0.0f) {
                }
                if (i4 != 0) {
                    fArr3 = C1810d.f6327a;
                    if (fArr4 == fArr3) {
                        i6 = i5;
                        while (true) {
                            if (i6 < 6) {
                                if (Float.compare(fArr4[i6], fArr3[i6]) != 0 || Math.abs(fArr4[i6] - fArr3[i6]) <= 0.001f) {
                                    i6++;
                                }
                            } else {
                                if (AbstractC1816j.m3699d(c1825s, AbstractC1816j.f6359d)) {
                                    break;
                                }
                                float[] fArr8 = C1810d.f6327a;
                                c1823q = C1810d.f6329c;
                                while (d3 <= 1.0d) {
                                    if (Math.abs(interfaceC1815i.mo2245b(d3) - c1823q.f6382k.mo2245b(d3)) <= 0.001d) {
                                    }
                                }
                            }
                            z4 = i5;
                            break;
                        }
                    }
                    if (AbstractC1816j.m3699d(c1825s, AbstractC1816j.f6359d) || f != f6 || f4 != f5) {
                        z4 = i5;
                        break;
                    }
                    float[] fArr9 = C1810d.f6327a;
                    c1823q = C1810d.f6329c;
                    for (d3 = 0.0d; d3 <= 1.0d; d3 += 0.00392156862745098d) {
                        if (Math.abs(interfaceC1815i.mo2245b(d3) - c1823q.f6382k.mo2245b(d3)) <= 0.001d || Math.abs(interfaceC1815i2.mo2245b(d3) - c1823q.f6385n.mo2245b(d3)) > 0.001d) {
                            z4 = i5;
                            break;
                        }
                    }
                }
                this.f6388q = z4;
                return;
            }
            f6 = 0.0f;
            int i8 = (f > f6 ? 1 : (f == f6 ? 0 : -1));
            if (i4 != 0) {
                fArr3 = C1810d.f6327a;
                if (fArr4 == fArr3) {
                    i6 = i5;
                    while (true) {
                        if (i6 < 6) {
                            if (Float.compare(fArr4[i6], fArr3[i6]) != 0) {
                            }
                            i6++;
                        } else {
                            if (AbstractC1816j.m3699d(c1825s, AbstractC1816j.f6359d)) {
                                break;
                            }
                            float[] fArr10 = C1810d.f6327a;
                            c1823q = C1810d.f6329c;
                            while (d3 <= 1.0d) {
                                if (Math.abs(interfaceC1815i.mo2245b(d3) - c1823q.f6382k.mo2245b(d3)) <= 0.001d) {
                                }
                            }
                        }
                        z4 = i5;
                        break;
                    }
                }
                if (AbstractC1816j.m3699d(c1825s, AbstractC1816j.f6359d)) {
                    z4 = i5;
                    break;
                }
                float[] fArr11 = C1810d.f6327a;
                c1823q = C1810d.f6329c;
                while (d3 <= 1.0d) {
                    if (Math.abs(interfaceC1815i.mo2245b(d3) - c1823q.f6382k.mo2245b(d3)) <= 0.001d) {
                    }
                    z4 = i5;
                }
            }
            this.f6388q = z4;
            return;
        }
        throw new IllegalArgumentException("Invalid range: min=" + f + ", max=" + f4 + "; min must be strictly < max");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1823q(String str, float[] fArr, C1825s c1825s, final double d3, float f, float f4, int i4) {
        InterfaceC1815i interfaceC1815i;
        InterfaceC1815i interfaceC1815i2 = f6374r;
        if (d3 == 1.0d) {
            interfaceC1815i = interfaceC1815i2;
        } else {
            final int i5 = 0;
            interfaceC1815i = new InterfaceC1815i() { // from class: b0.n
                @Override // p118b0.InterfaceC1815i
                /* JADX INFO: renamed from: b */
                public final double mo2245b(double d4) {
                    switch (i5) {
                        case 0:
                            if (d4 < 0.0d) {
                                d4 = 0.0d;
                            }
                            return Math.pow(d4, 1.0d / d3);
                        default:
                            if (d4 < 0.0d) {
                                d4 = 0.0d;
                            }
                            return Math.pow(d4, d3);
                    }
                }
            };
        }
        if (d3 != 1.0d) {
            final int i6 = 1;
            interfaceC1815i2 = new InterfaceC1815i() { // from class: b0.n
                @Override // p118b0.InterfaceC1815i
                /* JADX INFO: renamed from: b */
                public final double mo2245b(double d4) {
                    switch (i6) {
                        case 0:
                            if (d4 < 0.0d) {
                                d4 = 0.0d;
                            }
                            return Math.pow(d4, 1.0d / d3);
                        default:
                            if (d4 < 0.0d) {
                                d4 = 0.0d;
                            }
                            return Math.pow(d4, d3);
                    }
                }
            };
        }
        this(str, fArr, c1825s, null, interfaceC1815i, interfaceC1815i2, f, f4, new C1824r(d3, 1.0d, 0.0d, 0.0d, 0.0d), i4);
    }
}
