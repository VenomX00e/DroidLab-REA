package p112a0;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import p002A1.C0017c;
import p045J0.C0912h;
import p068O1.C1122A;
import p105Y1.C1485d;
import p107Z.C1505b;
import p107Z.C1506c;
import p107Z.C1507d;
import p118b0.AbstractC1808b;
import p118b0.AbstractC1809c;
import p118b0.C1810d;
import p183p2.AbstractC2686a;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: a0.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1570n {

    /* JADX INFO: renamed from: a */
    public static final C1485d f5392a = new C1485d(7);

    /* JADX INFO: renamed from: b */
    public static Method f5393b;

    /* JADX INFO: renamed from: c */
    public static Method f5394c;

    /* JADX INFO: renamed from: d */
    public static boolean f5395d;

    /* JADX WARN: Code duplicated, block: B:102:0x0152  */
    /* JADX WARN: Code duplicated, block: B:106:0x0159  */
    /* JADX WARN: Code duplicated, block: B:109:0x0166 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0168  */
    /* JADX WARN: Code duplicated, block: B:112:0x016d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0171  */
    /* JADX WARN: Code duplicated, block: B:115:0x0175 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0177 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x0179  */
    /* JADX WARN: Code duplicated, block: B:119:0x0182  */
    /* JADX WARN: Code duplicated, block: B:121:0x0187  */
    /* JADX WARN: Code duplicated, block: B:122:0x0189  */
    /* JADX WARN: Code duplicated, block: B:124:0x018f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0198  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:79:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0107  */
    /* JADX WARN: Code duplicated, block: B:81:0x010a  */
    /* JADX WARN: Code duplicated, block: B:83:0x010d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0111  */
    /* JADX WARN: Code duplicated, block: B:86:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0119  */
    /* JADX WARN: Code duplicated, block: B:90:0x0122  */
    /* JADX WARN: Code duplicated, block: B:92:0x0128  */
    /* JADX WARN: Code duplicated, block: B:93:0x012b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0131  */
    /* JADX WARN: Code duplicated, block: B:97:0x013b  */
    /* JADX INFO: renamed from: a */
    public static final long m2961a(float f, float f4, float f5, float f6, AbstractC1809c abstractC1809c) {
        int i4;
        int i5;
        int i6;
        float fMo3690b;
        float fMo3689a;
        int iFloatToRawIntBits;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        float fMo3690b2;
        float fMo3689a2;
        int iFloatToRawIntBits2;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        float f7;
        if (abstractC1809c.mo3691c()) {
            float f8 = f6 < 0.0f ? 0.0f : f6;
            if (f8 > 1.0f) {
                f8 = 1.0f;
            }
            int i23 = ((int) ((f8 * 255.0f) + 0.5f)) << 24;
            float f9 = f < 0.0f ? 0.0f : f;
            if (f9 > 1.0f) {
                f9 = 1.0f;
            }
            int i24 = i23 | (((int) ((f9 * 255.0f) + 0.5f)) << 16);
            float f10 = f4 < 0.0f ? 0.0f : f4;
            if (f10 > 1.0f) {
                f10 = 1.0f;
            }
            int i25 = i24 | (((int) ((f10 * 255.0f) + 0.5f)) << 8);
            f7 = f5 >= 0.0f ? f5 : 0.0f;
            long j4 = ((long) (i25 | ((int) (((f7 <= 1.0f ? f7 : 1.0f) * 255.0f) + 0.5f)))) << 32;
            int i26 = C1574r.f5404h;
            return j4;
        }
        long j5 = abstractC1809c.f6325b;
        int i27 = AbstractC1808b.f6323e;
        if (((int) (j5 >> 32)) != 3) {
            throw new IllegalArgumentException("Color only works with ColorSpaces with 3 components");
        }
        int i28 = abstractC1809c.f6326c;
        if (i28 == -1) {
            throw new IllegalArgumentException("Unknown color space, please use a color space in ColorSpaces");
        }
        int i29 = 0;
        float fMo3690b3 = abstractC1809c.mo3690b(0);
        float fMo3689a3 = abstractC1809c.mo3689a(0);
        if (f >= fMo3690b3) {
            fMo3690b3 = f;
        }
        if (fMo3690b3 <= fMo3689a3) {
            fMo3689a3 = fMo3690b3;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(fMo3689a3);
        int i30 = iFloatToRawIntBits3 >>> 31;
        int i31 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i32 = iFloatToRawIntBits3 & 8388607;
        if (i31 == 255) {
            i5 = i32 != 0 ? 512 : 0;
            i4 = 31;
        } else {
            i4 = i31 - 112;
            if (i4 >= 31) {
                i5 = 0;
                i4 = 49;
            } else {
                if (i4 > 0) {
                    int i33 = i32 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i6 = (((i4 << 10) | i33) + 1) | (i30 << 15);
                    } else {
                        i5 = i33;
                    }
                    short s4 = (short) i6;
                    fMo3690b = abstractC1809c.mo3690b(1);
                    fMo3689a = abstractC1809c.mo3689a(1);
                    if (f4 >= fMo3690b) {
                        fMo3690b = f4;
                    }
                    if (fMo3690b <= fMo3689a) {
                        fMo3689a = fMo3690b;
                    }
                    iFloatToRawIntBits = Float.floatToRawIntBits(fMo3689a);
                    i7 = iFloatToRawIntBits >>> 31;
                    i8 = (iFloatToRawIntBits >>> 23) & 255;
                    i9 = iFloatToRawIntBits & 8388607;
                    if (i8 == 255) {
                        if (i9 != 0) {
                            i12 = 512;
                        } else {
                            i12 = 0;
                        }
                        i10 = 31;
                    } else {
                        i10 = i8 - 112;
                        if (i10 >= 31) {
                            i12 = 0;
                            i10 = 49;
                        } else {
                            if (i10 <= 0) {
                                i11 = i9 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i13 = (((i10 << 10) | i11) + 1) | (i7 << 15);
                                } else {
                                    i12 = i11;
                                }
                                short s5 = (short) i13;
                                fMo3690b2 = abstractC1809c.mo3690b(2);
                                fMo3689a2 = abstractC1809c.mo3689a(2);
                                if (f5 >= fMo3690b2) {
                                    fMo3690b2 = f5;
                                }
                                if (fMo3690b2 <= fMo3689a2) {
                                    fMo3689a2 = fMo3690b2;
                                }
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(fMo3689a2);
                                i15 = iFloatToRawIntBits2 >>> 31;
                                i16 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i17 = 8388607 & iFloatToRawIntBits2;
                                if (i16 == 255) {
                                    i20 = i17 != 0 ? 512 : 0;
                                    i29 = 31;
                                } else {
                                    i18 = i16 - 112;
                                    if (i18 >= 31) {
                                        i20 = 0;
                                        i29 = 49;
                                    } else {
                                        if (i18 <= 0) {
                                            i19 = i17 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i21 = (((i18 << 10) | i19) + 1) | (i15 << 15);
                                            } else {
                                                i20 = i19;
                                                i29 = i18;
                                            }
                                            short s6 = (short) i21;
                                            f7 = f6 >= 0.0f ? f6 : 0.0f;
                                            long j6 = (((long) i28) & 63) | ((((long) s4) & 65535) << 48) | ((((long) s5) & 65535) << 32) | ((65535 & ((long) s6)) << 16) | ((((long) ((int) (((f7 <= 1.0f ? f7 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                                            int i34 = C1574r.f5404h;
                                            return j6;
                                        }
                                        if (i18 >= -10) {
                                            i22 = (i17 | 8388608) >> (1 - i18);
                                            if ((i22 & 4096) != 0) {
                                                i22 += 8192;
                                            }
                                            i20 = i22 >> 13;
                                        } else {
                                            i20 = 0;
                                        }
                                    }
                                }
                                i21 = i20 | (i15 << 15) | (i29 << 10);
                                short s7 = (short) i21;
                                if (f6 >= 0.0f) {
                                }
                                long j7 = (((long) i28) & 63) | ((((long) s4) & 65535) << 48) | ((((long) s5) & 65535) << 32) | ((65535 & ((long) s7)) << 16) | ((((long) ((int) (((f7 <= 1.0f ? f7 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                                int i35 = C1574r.f5404h;
                                return j7;
                            }
                            if (i10 >= -10) {
                                i14 = (i9 | 8388608) >> (1 - i10);
                                if ((i14 & 4096) != 0) {
                                    i14 += 8192;
                                }
                                i12 = i14 >> 13;
                                i10 = 0;
                            } else {
                                i12 = 0;
                                i10 = 0;
                            }
                        }
                    }
                    i13 = i12 | (i7 << 15) | (i10 << 10);
                    short s8 = (short) i13;
                    fMo3690b2 = abstractC1809c.mo3690b(2);
                    fMo3689a2 = abstractC1809c.mo3689a(2);
                    if (f5 >= fMo3690b2) {
                        fMo3690b2 = f5;
                    }
                    if (fMo3690b2 <= fMo3689a2) {
                        fMo3689a2 = fMo3690b2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fMo3689a2);
                    i15 = iFloatToRawIntBits2 >>> 31;
                    i16 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i17 = 8388607 & iFloatToRawIntBits2;
                    if (i16 == 255) {
                        i20 = i17 != 0 ? 512 : 0;
                        i29 = 31;
                    } else {
                        i18 = i16 - 112;
                        if (i18 >= 31) {
                            i20 = 0;
                            i29 = 49;
                        } else {
                            if (i18 <= 0) {
                                i19 = i17 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i21 = (((i18 << 10) | i19) + 1) | (i15 << 15);
                                } else {
                                    i20 = i19;
                                    i29 = i18;
                                }
                                short s9 = (short) i21;
                                if (f6 >= 0.0f) {
                                }
                                long j8 = (((long) i28) & 63) | ((((long) s4) & 65535) << 48) | ((((long) s8) & 65535) << 32) | ((65535 & ((long) s9)) << 16) | ((((long) ((int) (((f7 <= 1.0f ? f7 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                                int i36 = C1574r.f5404h;
                                return j8;
                            }
                            if (i18 >= -10) {
                                i22 = (i17 | 8388608) >> (1 - i18);
                                if ((i22 & 4096) != 0) {
                                    i22 += 8192;
                                }
                                i20 = i22 >> 13;
                            } else {
                                i20 = 0;
                            }
                        }
                    }
                    i21 = i20 | (i15 << 15) | (i29 << 10);
                    short s10 = (short) i21;
                    if (f6 >= 0.0f) {
                    }
                    long j9 = (((long) i28) & 63) | ((((long) s4) & 65535) << 48) | ((((long) s8) & 65535) << 32) | ((65535 & ((long) s10)) << 16) | ((((long) ((int) (((f7 <= 1.0f ? f7 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                    int i37 = C1574r.f5404h;
                    return j9;
                }
                if (i4 >= -10) {
                    int i38 = (i32 | 8388608) >> (1 - i4);
                    if ((i38 & 4096) != 0) {
                        i38 += 8192;
                    }
                    i5 = i38 >> 13;
                    i4 = 0;
                } else {
                    i5 = 0;
                    i4 = 0;
                }
            }
        }
        i6 = i5 | (i30 << 15) | (i4 << 10);
        short s11 = (short) i6;
        fMo3690b = abstractC1809c.mo3690b(1);
        fMo3689a = abstractC1809c.mo3689a(1);
        if (f4 >= fMo3690b) {
            fMo3690b = f4;
        }
        if (fMo3690b <= fMo3689a) {
            fMo3689a = fMo3690b;
        }
        iFloatToRawIntBits = Float.floatToRawIntBits(fMo3689a);
        i7 = iFloatToRawIntBits >>> 31;
        i8 = (iFloatToRawIntBits >>> 23) & 255;
        i9 = iFloatToRawIntBits & 8388607;
        if (i8 == 255) {
            if (i9 != 0) {
                i12 = 512;
            } else {
                i12 = 0;
            }
            i10 = 31;
        } else {
            i10 = i8 - 112;
            if (i10 >= 31) {
                i12 = 0;
                i10 = 49;
            } else {
                if (i10 <= 0) {
                    i11 = i9 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i13 = (((i10 << 10) | i11) + 1) | (i7 << 15);
                    } else {
                        i12 = i11;
                    }
                    short s12 = (short) i13;
                    fMo3690b2 = abstractC1809c.mo3690b(2);
                    fMo3689a2 = abstractC1809c.mo3689a(2);
                    if (f5 >= fMo3690b2) {
                        fMo3690b2 = f5;
                    }
                    if (fMo3690b2 <= fMo3689a2) {
                        fMo3689a2 = fMo3690b2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fMo3689a2);
                    i15 = iFloatToRawIntBits2 >>> 31;
                    i16 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i17 = 8388607 & iFloatToRawIntBits2;
                    if (i16 == 255) {
                        i20 = i17 != 0 ? 512 : 0;
                        i29 = 31;
                    } else {
                        i18 = i16 - 112;
                        if (i18 >= 31) {
                            i20 = 0;
                            i29 = 49;
                        } else {
                            if (i18 <= 0) {
                                i19 = i17 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i21 = (((i18 << 10) | i19) + 1) | (i15 << 15);
                                } else {
                                    i20 = i19;
                                    i29 = i18;
                                }
                                short s13 = (short) i21;
                                if (f6 >= 0.0f) {
                                }
                                long j10 = (((long) i28) & 63) | ((((long) s11) & 65535) << 48) | ((((long) s12) & 65535) << 32) | ((65535 & ((long) s13)) << 16) | ((((long) ((int) (((f7 <= 1.0f ? f7 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                                int i39 = C1574r.f5404h;
                                return j10;
                            }
                            if (i18 >= -10) {
                                i22 = (i17 | 8388608) >> (1 - i18);
                                if ((i22 & 4096) != 0) {
                                    i22 += 8192;
                                }
                                i20 = i22 >> 13;
                            } else {
                                i20 = 0;
                            }
                        }
                    }
                    i21 = i20 | (i15 << 15) | (i29 << 10);
                    short s14 = (short) i21;
                    if (f6 >= 0.0f) {
                    }
                    long j11 = (((long) i28) & 63) | ((((long) s11) & 65535) << 48) | ((((long) s12) & 65535) << 32) | ((65535 & ((long) s14)) << 16) | ((((long) ((int) (((f7 <= 1.0f ? f7 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                    int i310 = C1574r.f5404h;
                    return j11;
                }
                if (i10 >= -10) {
                    i14 = (i9 | 8388608) >> (1 - i10);
                    if ((i14 & 4096) != 0) {
                        i14 += 8192;
                    }
                    i12 = i14 >> 13;
                    i10 = 0;
                } else {
                    i12 = 0;
                    i10 = 0;
                }
            }
        }
        i13 = i12 | (i7 << 15) | (i10 << 10);
        short s15 = (short) i13;
        fMo3690b2 = abstractC1809c.mo3690b(2);
        fMo3689a2 = abstractC1809c.mo3689a(2);
        if (f5 >= fMo3690b2) {
            fMo3690b2 = f5;
        }
        if (fMo3690b2 <= fMo3689a2) {
            fMo3689a2 = fMo3690b2;
        }
        iFloatToRawIntBits2 = Float.floatToRawIntBits(fMo3689a2);
        i15 = iFloatToRawIntBits2 >>> 31;
        i16 = (iFloatToRawIntBits2 >>> 23) & 255;
        i17 = 8388607 & iFloatToRawIntBits2;
        if (i16 == 255) {
            i20 = i17 != 0 ? 512 : 0;
            i29 = 31;
        } else {
            i18 = i16 - 112;
            if (i18 >= 31) {
                i20 = 0;
                i29 = 49;
            } else {
                if (i18 <= 0) {
                    i19 = i17 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i21 = (((i18 << 10) | i19) + 1) | (i15 << 15);
                    } else {
                        i20 = i19;
                        i29 = i18;
                    }
                    short s16 = (short) i21;
                    if (f6 >= 0.0f) {
                    }
                    long j12 = (((long) i28) & 63) | ((((long) s11) & 65535) << 48) | ((((long) s15) & 65535) << 32) | ((65535 & ((long) s16)) << 16) | ((((long) ((int) (((f7 <= 1.0f ? f7 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                    int i311 = C1574r.f5404h;
                    return j12;
                }
                if (i18 >= -10) {
                    i22 = (i17 | 8388608) >> (1 - i18);
                    if ((i22 & 4096) != 0) {
                        i22 += 8192;
                    }
                    i20 = i22 >> 13;
                } else {
                    i20 = 0;
                }
            }
        }
        i21 = i20 | (i15 << 15) | (i29 << 10);
        short s17 = (short) i21;
        if (f6 >= 0.0f) {
        }
        long j13 = (((long) i28) & 63) | ((((long) s11) & 65535) << 48) | ((((long) s15) & 65535) << 32) | ((65535 & ((long) s17)) << 16) | ((((long) ((int) (((f7 <= 1.0f ? f7 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
        int i312 = C1574r.f5404h;
        return j13;
    }

    /* JADX INFO: renamed from: b */
    public static final long m2962b(long j4) {
        long j5 = j4 << 32;
        int i4 = C1574r.f5404h;
        return j5;
    }

    /* JADX INFO: renamed from: c */
    public static final C1122A m2963c() {
        return new C1122A(new Paint(7));
    }

    /* JADX INFO: renamed from: d */
    public static final C1565i m2964d() {
        return new C1565i(new Path());
    }

    /* JADX INFO: renamed from: e */
    public static final float m2965e(float[] fArr, int i4, float[] fArr2, int i5) {
        int i6 = i4 * 4;
        return (fArr[i6 + 3] * fArr2[12 + i5]) + (fArr[i6 + 2] * fArr2[8 + i5]) + (fArr[i6 + 1] * fArr2[4 + i5]) + (fArr[i6] * fArr2[i5]);
    }

    /* JADX INFO: renamed from: f */
    public static final Path.Direction m2966f(int i4) {
        int iM5506d = AbstractC2864i.m5506d(i4);
        if (iM5506d == 0) {
            return Path.Direction.CCW;
        }
        if (iM5506d == 1) {
            return Path.Direction.CW;
        }
        throw new C0017c();
    }

    /* JADX INFO: renamed from: h */
    public static float[] m2967h() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    /* JADX INFO: renamed from: i */
    public static void m2968i(Canvas canvas, boolean z4) {
        Method method;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 29) {
            C1573q.f5397a.m2984a(canvas, z4);
            return;
        }
        if (!f5395d) {
            try {
                if (i4 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    f5393b = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    f5394c = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    f5393b = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    f5394c = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = f5393b;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = f5394c;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            f5395d = true;
        }
        if (z4) {
            try {
                Method method4 = f5393b;
                if (method4 != null) {
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z4 || (method = f5394c) == null) {
            return;
        }
        method.invoke(canvas, null);
    }

    /* JADX INFO: renamed from: j */
    public static final long m2969j(float[] fArr, long j4) {
        float fM2722d = C1506c.m2722d(j4);
        float fM2723e = C1506c.m2723e(j4);
        float f = 1 / (((fArr[7] * fM2723e) + (fArr[3] * fM2722d)) + fArr[15]);
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            f = 0.0f;
        }
        return AbstractC2686a.m5193e(((fArr[4] * fM2723e) + (fArr[0] * fM2722d) + fArr[12]) * f, ((fArr[5] * fM2723e) + (fArr[1] * fM2722d) + fArr[13]) * f);
    }

    /* JADX INFO: renamed from: k */
    public static final void m2970k(float[] fArr, C1505b c1505b) {
        long jM2969j = m2969j(fArr, AbstractC2686a.m5193e(c1505b.f5250a, c1505b.f5251b));
        long jM2969j2 = m2969j(fArr, AbstractC2686a.m5193e(c1505b.f5250a, c1505b.f5253d));
        long jM2969j3 = m2969j(fArr, AbstractC2686a.m5193e(c1505b.f5252c, c1505b.f5251b));
        long jM2969j4 = m2969j(fArr, AbstractC2686a.m5193e(c1505b.f5252c, c1505b.f5253d));
        c1505b.f5250a = Math.min(Math.min(C1506c.m2722d(jM2969j), C1506c.m2722d(jM2969j2)), Math.min(C1506c.m2722d(jM2969j3), C1506c.m2722d(jM2969j4)));
        c1505b.f5251b = Math.min(Math.min(C1506c.m2723e(jM2969j), C1506c.m2723e(jM2969j2)), Math.min(C1506c.m2723e(jM2969j3), C1506c.m2723e(jM2969j4)));
        c1505b.f5252c = Math.max(Math.max(C1506c.m2722d(jM2969j), C1506c.m2722d(jM2969j2)), Math.max(C1506c.m2722d(jM2969j3), C1506c.m2722d(jM2969j4)));
        c1505b.f5253d = Math.max(Math.max(C1506c.m2723e(jM2969j), C1506c.m2723e(jM2969j2)), Math.max(C1506c.m2723e(jM2969j3), C1506c.m2723e(jM2969j4)));
    }

    /* JADX INFO: renamed from: l */
    public static final void m2971l(float[] fArr) {
        int i4 = 0;
        while (i4 < 4) {
            int i5 = 0;
            while (i5 < 4) {
                fArr[(i5 * 4) + i4] = i4 == i5 ? 1.0f : 0.0f;
                i5++;
            }
            i4++;
        }
    }

    /* JADX INFO: renamed from: m */
    public static final void m2972m(float[] fArr, Matrix matrix) {
        matrix.getValues(fArr);
        float f = fArr[0];
        float f4 = fArr[1];
        float f5 = fArr[2];
        float f6 = fArr[3];
        float f7 = fArr[4];
        float f8 = fArr[5];
        float f9 = fArr[6];
        float f10 = fArr[7];
        float f11 = fArr[8];
        fArr[0] = f;
        fArr[1] = f6;
        fArr[2] = 0.0f;
        fArr[3] = f9;
        fArr[4] = f4;
        fArr[5] = f7;
        fArr[6] = 0.0f;
        fArr[7] = f10;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f5;
        fArr[13] = f8;
        fArr[14] = 0.0f;
        fArr[15] = f11;
    }

    /* JADX INFO: renamed from: n */
    public static final void m2973n(float[] fArr, float[] fArr2) {
        float fM2965e = m2965e(fArr, 0, fArr2, 0);
        float fM2965e2 = m2965e(fArr, 0, fArr2, 1);
        float fM2965e3 = m2965e(fArr, 0, fArr2, 2);
        float fM2965e4 = m2965e(fArr, 0, fArr2, 3);
        float fM2965e5 = m2965e(fArr, 1, fArr2, 0);
        float fM2965e6 = m2965e(fArr, 1, fArr2, 1);
        float fM2965e7 = m2965e(fArr, 1, fArr2, 2);
        float fM2965e8 = m2965e(fArr, 1, fArr2, 3);
        float fM2965e9 = m2965e(fArr, 2, fArr2, 0);
        float fM2965e10 = m2965e(fArr, 2, fArr2, 1);
        float fM2965e11 = m2965e(fArr, 2, fArr2, 2);
        float fM2965e12 = m2965e(fArr, 2, fArr2, 3);
        float fM2965e13 = m2965e(fArr, 3, fArr2, 0);
        float fM2965e14 = m2965e(fArr, 3, fArr2, 1);
        float fM2965e15 = m2965e(fArr, 3, fArr2, 2);
        float fM2965e16 = m2965e(fArr, 3, fArr2, 3);
        fArr[0] = fM2965e;
        fArr[1] = fM2965e2;
        fArr[2] = fM2965e3;
        fArr[3] = fM2965e4;
        fArr[4] = fM2965e5;
        fArr[5] = fM2965e6;
        fArr[6] = fM2965e7;
        fArr[7] = fM2965e8;
        fArr[8] = fM2965e9;
        fArr[9] = fM2965e10;
        fArr[10] = fM2965e11;
        fArr[11] = fM2965e12;
        fArr[12] = fM2965e13;
        fArr[13] = fM2965e14;
        fArr[14] = fM2965e15;
        fArr[15] = fM2965e16;
    }

    /* JADX INFO: renamed from: o */
    public static final BlendMode m2974o(int i4) {
        if (i4 == 0) {
            return BlendMode.CLEAR;
        }
        if (i4 == 1) {
            return BlendMode.SRC;
        }
        if (i4 == 2) {
            return BlendMode.DST;
        }
        if (i4 == 3) {
            return BlendMode.SRC_OVER;
        }
        if (i4 == 4) {
            return BlendMode.DST_OVER;
        }
        if (i4 == 5) {
            return BlendMode.SRC_IN;
        }
        if (i4 == 6) {
            return BlendMode.DST_IN;
        }
        if (i4 == 7) {
            return BlendMode.SRC_OUT;
        }
        if (i4 == 8) {
            return BlendMode.DST_OUT;
        }
        if (i4 == 9) {
            return BlendMode.SRC_ATOP;
        }
        if (i4 == 10) {
            return BlendMode.DST_ATOP;
        }
        if (i4 == 11) {
            return BlendMode.XOR;
        }
        if (i4 == 12) {
            return BlendMode.PLUS;
        }
        if (i4 == 13) {
            return BlendMode.MODULATE;
        }
        if (i4 == 14) {
            return BlendMode.SCREEN;
        }
        if (i4 == 15) {
            return BlendMode.OVERLAY;
        }
        if (i4 == 16) {
            return BlendMode.DARKEN;
        }
        if (i4 == 17) {
            return BlendMode.LIGHTEN;
        }
        if (i4 == 18) {
            return BlendMode.COLOR_DODGE;
        }
        if (i4 == 19) {
            return BlendMode.COLOR_BURN;
        }
        if (i4 == 20) {
            return BlendMode.HARD_LIGHT;
        }
        if (i4 == 21) {
            return BlendMode.SOFT_LIGHT;
        }
        if (i4 == 22) {
            return BlendMode.DIFFERENCE;
        }
        if (i4 == 23) {
            return BlendMode.EXCLUSION;
        }
        if (i4 == 24) {
            return BlendMode.MULTIPLY;
        }
        if (i4 == 25) {
            return BlendMode.HUE;
        }
        if (i4 == 26) {
            return BlendMode.SATURATION;
        }
        if (i4 == 27) {
            return BlendMode.COLOR;
        }
        return i4 == 28 ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    /* JADX INFO: renamed from: p */
    public static final Rect m2975p(C0912h c0912h) {
        return new Rect(c0912h.f3541a, c0912h.f3542b, c0912h.f3543c, c0912h.f3544d);
    }

    /* JADX INFO: renamed from: q */
    public static final Rect m2976q(C1507d c1507d) {
        return new Rect((int) c1507d.f5256a, (int) c1507d.f5257b, (int) c1507d.f5258c, (int) c1507d.f5259d);
    }

    /* JADX INFO: renamed from: r */
    public static final int m2977r(long j4) {
        float[] fArr = C1810d.f6327a;
        return (int) (C1574r.m2985a(j4, C1810d.f6329c) >>> 32);
    }

    /* JADX INFO: renamed from: s */
    public static final Bitmap.Config m2978s(int i4) {
        if (i4 == 0) {
            return Bitmap.Config.ARGB_8888;
        }
        if (i4 == 1) {
            return Bitmap.Config.ALPHA_8;
        }
        if (i4 == 2) {
            return Bitmap.Config.RGB_565;
        }
        if (i4 == 3) {
            return Bitmap.Config.RGBA_F16;
        }
        return i4 == 4 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    /* JADX INFO: renamed from: t */
    public static final PorterDuff.Mode m2979t(int i4) {
        if (i4 == 0) {
            return PorterDuff.Mode.CLEAR;
        }
        if (i4 == 1) {
            return PorterDuff.Mode.SRC;
        }
        if (i4 == 2) {
            return PorterDuff.Mode.DST;
        }
        if (i4 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i4 == 4) {
            return PorterDuff.Mode.DST_OVER;
        }
        if (i4 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i4 == 6) {
            return PorterDuff.Mode.DST_IN;
        }
        if (i4 == 7) {
            return PorterDuff.Mode.SRC_OUT;
        }
        if (i4 == 8) {
            return PorterDuff.Mode.DST_OUT;
        }
        if (i4 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        if (i4 == 10) {
            return PorterDuff.Mode.DST_ATOP;
        }
        if (i4 == 11) {
            return PorterDuff.Mode.XOR;
        }
        if (i4 == 12) {
            return PorterDuff.Mode.ADD;
        }
        if (i4 == 14) {
            return PorterDuff.Mode.SCREEN;
        }
        if (i4 == 15) {
            return PorterDuff.Mode.OVERLAY;
        }
        if (i4 == 16) {
            return PorterDuff.Mode.DARKEN;
        }
        if (i4 == 17) {
            return PorterDuff.Mode.LIGHTEN;
        }
        return i4 == 13 ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }

    /* JADX INFO: renamed from: u */
    public static void m2980u(float[] fArr, float f, float f4) {
        float f5 = (fArr[8] * 0.0f) + (fArr[4] * f4) + (fArr[0] * f) + fArr[12];
        float f6 = (fArr[9] * 0.0f) + (fArr[5] * f4) + (fArr[1] * f) + fArr[13];
        float f7 = (fArr[10] * 0.0f) + (fArr[6] * f4) + (fArr[2] * f) + fArr[14];
        float f8 = (fArr[11] * 0.0f) + (fArr[7] * f4) + (fArr[3] * f) + fArr[15];
        fArr[12] = f5;
        fArr[13] = f6;
        fArr[14] = f7;
        fArr[15] = f8;
    }

    /* JADX INFO: renamed from: v */
    public static final void m2981v(List list) {
        if (list.size() < 2) {
            throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000d A[PHI: r0
      0x000d: PHI (r0v2 float) = (r0v1 float), (r0v0 float) binds: [B:11:0x001c, B:5:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    /* JADX INFO: renamed from: w */
    public static final int m2982w(float f, float[] fArr, int i4) {
        float f4 = 0.0f;
        if (f >= 0.0f) {
            f4 = 1.0f;
            if (f > 1.0f) {
                if (f <= 1.0000008f) {
                    f = f4;
                } else {
                    f = Float.NaN;
                }
            }
        } else if (f >= -8.34465E-7f) {
            f = f4;
        } else {
            f = Float.NaN;
        }
        fArr[i4] = f;
        return !Float.isNaN(f) ? 1 : 0;
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo2864g(float f, long j4, C1122A c1122a);
}
