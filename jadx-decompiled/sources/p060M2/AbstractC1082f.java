package p060M2;

import androidx.compose.foundation.layout.AbstractC1656c;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import p005B.AbstractC0025a;
import p028F2.C0479G;
import p033G2.C0639h;
import p035H.C0713d;
import p035H.C0724h0;
import p035H.C0733m;
import p035H.C0741q;
import p035H.C0752v0;
import p087T.C1361i;
import p087T.InterfaceC1364l;
import p106Y2.AbstractC1489d;
import p107Z.C1506c;
import p112a0.C1574r;
import p118b0.C1810d;
import p118b0.C1818l;
import p152i3.C2243j;
import p152i3.C2246m;
import p156j3.AbstractC2362y;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: M2.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1082f {

    /* JADX INFO: renamed from: a */
    public static final C2243j f4027a = AbstractC2686a.m5179I(new C0639h(8));

    /* JADX INFO: renamed from: a */
    public static final void m1961a(final InterfaceC1078b interfaceC1078b, final C1083g c1083g, InterfaceC1364l interfaceC1364l, float f, float f4, float f5, boolean z4, C0741q c0741q, final int i4) {
        boolean z5;
        float fM1410g;
        final InterfaceC1364l interfaceC1364l2;
        final float f6;
        final float f7;
        final float f8;
        c0741q.m1447T(602209587);
        int i5 = i4 | (c0741q.m1465g(interfaceC1078b) ? 4 : 2) | (c0741q.m1467i(c1083g) ? 32 : 16) | 12807552;
        if ((4793491 & i5) == 4793490 && c0741q.m1429A()) {
            c0741q.m1442O();
            interfaceC1364l2 = interfaceC1364l;
            f6 = f;
            f8 = f4;
            f7 = f5;
            z5 = z4;
        } else {
            int i6 = i5 & 14;
            boolean z6 = i6 == 4;
            Object objM1438J = c0741q.m1438J();
            Object obj = C0733m.f2959a;
            if (z6 || objM1438J == obj) {
                objM1438J = C0713d.m1367E(0.0f);
                c0741q.m1457b0(objM1438J);
            }
            C0724h0 c0724h0 = (C0724h0) objM1438J;
            Boolean boolValueOf = Boolean.valueOf(z4);
            boolean zM1465g = c0741q.m1465g(c0724h0) | c0741q.m1460d(3.75f);
            Object objM1438J2 = c0741q.m1438J();
            if (zM1465g || objM1438J2 == obj) {
                z5 = z4;
                objM1438J2 = new C1081e(3.75f, z5, c0724h0, null);
                c0741q.m1457b0(objM1438J2);
            } else {
                z5 = z4;
            }
            C0713d.m1385e(interfaceC1078b, boolValueOf, (InterfaceC3206e) objM1438J2, c0741q);
            if (c0724h0.m1410g() < 0.35f) {
                fM1410g = c0724h0.m1410g() / 0.35f;
            } else if (c0724h0.m1410g() < 2.75f) {
                fM1410g = 1.0f;
            } else {
                fM1410g = c0724h0.m1410g() < 3.75f ? 1.0f - (((c0724h0.m1410g() - 0.35f) - 2.4f) / 1.0f) : 0.0f;
            }
            float fM6058o = AbstractC3457a.m6058o(fM1410g, 0.0f, 1.0f);
            boolean zM1465g2 = c0741q.m1465g(c0724h0) | (i6 == 4) | c0741q.m1460d(fM6058o) | c0741q.m1467i(c1083g);
            Object objM1438J3 = c0741q.m1438J();
            if (zM1465g2 || objM1438J3 == obj) {
                Object c0479g = new C0479G(interfaceC1078b, fM6058o, c1083g, c0724h0, 1);
                c0741q.m1457b0(c0479g);
                objM1438J3 = c0479g;
            }
            AbstractC2362y.m4630a(AbstractC1656c.f5790b, (InterfaceC3204c) objM1438J3, c0741q, 0);
            interfaceC1364l2 = C1361i.f4901a;
            f6 = 0.35f;
            f7 = 1.0f;
            f8 = 2.4f;
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            final boolean z7 = z5;
            c0752v0M1478t.f3053d = new InterfaceC3206e(c1083g, interfaceC1364l2, f6, f8, f7, z7, i4) { // from class: M2.c

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ C1083g f4010j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ InterfaceC1364l f4011k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ float f4012l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ float f4013m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ float f4014n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ boolean f4015o;

                @Override // p211v3.InterfaceC3206e
                /* JADX INFO: renamed from: f */
                public final Object mo63f(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM1379Q = C0713d.m1379Q(1572865);
                    AbstractC1082f.m1961a(this.f4009i, this.f4010j, this.f4011k, this.f4012l, this.f4013m, this.f4014n, this.f4015o, (C0741q) obj2, iM1379Q);
                    return C2246m.f7694a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final String m1962b(String str) throws IOException {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        StringBuilder sbM51m = AbstractC0025a.m51m(lowerCase, "toLowerCase(...)");
        int length = lowerCase.length();
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = lowerCase.charAt(i4);
            if (Character.isLetterOrDigit(cCharAt)) {
                sbM51m.append(cCharAt);
            }
        }
        return sbM51m.toString();
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC1078b m1963c(String str) {
        String strM1962b;
        Object obj = null;
        if (str == null || (strM1962b = m1962b(str)) == null) {
            return null;
        }
        for (Object obj2 : (List) f4027a.getValue()) {
            if (AbstractC3284h.m5894a(m1962b(((InterfaceC1078b) obj2).getName()), strM1962b)) {
                obj = obj2;
                break;
            }
        }
        return (InterfaceC1078b) obj;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:47:0x0103  */
    /* JADX WARN: Code duplicated, block: B:48:0x0107 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x010b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0114  */
    /* JADX WARN: Code duplicated, block: B:55:0x011a  */
    /* JADX WARN: Code duplicated, block: B:56:0x011c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0122  */
    /* JADX WARN: Code duplicated, block: B:60:0x012c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0141 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0144  */
    /* JADX WARN: Code duplicated, block: B:68:0x014b  */
    /* JADX WARN: Code duplicated, block: B:70:0x014f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0153 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x0155  */
    /* JADX WARN: Code duplicated, block: B:75:0x015e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0165  */
    /* JADX WARN: Code duplicated, block: B:79:0x0167  */
    /* JADX WARN: Code duplicated, block: B:81:0x016d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0177  */
    /* JADX INFO: renamed from: d */
    public static final long m1964d(C1083g c1083g, float f) {
        int i4;
        int i5;
        int i6;
        int iFloatToRawIntBits;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int iFloatToRawIntBits2;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        AbstractC3284h.m5898e(c1083g, "<this>");
        List list = c1083g.f4028a;
        if (list.isEmpty()) {
            return C1574r.f5399c;
        }
        if (list.size() == 1) {
            return ((C1574r) list.get(0)).f5405a;
        }
        float fM6058o = AbstractC3457a.m6058o(f, 0.0f, 0.999f) * (list.size() - 1);
        int i22 = (int) fM6058o;
        long j4 = ((C1574r) list.get(i22)).f5405a;
        long j5 = ((C1574r) list.get(i22 + 1)).f5405a;
        float f4 = fM6058o - i22;
        C1818l c1818l = C1810d.f6346t;
        long jM2985a = C1574r.m2985a(j4, c1818l);
        long jM2985a2 = C1574r.m2985a(j5, c1818l);
        float fM2988d = C1574r.m2988d(jM2985a);
        float fM2992h = C1574r.m2992h(jM2985a);
        float fM2991g = C1574r.m2991g(jM2985a);
        float fM2989e = C1574r.m2989e(jM2985a);
        float fM2988d2 = C1574r.m2988d(jM2985a2);
        float fM2992h2 = C1574r.m2992h(jM2985a2);
        float fM2991g2 = C1574r.m2991g(jM2985a2);
        float fM2989e2 = C1574r.m2989e(jM2985a2);
        if (f4 < 0.0f) {
            f4 = 0.0f;
        }
        if (f4 > 1.0f) {
            f4 = 1.0f;
        }
        float f5 = 1 - f4;
        float f6 = (fM2992h2 * f4) + (fM2992h * f5);
        float f7 = (fM2991g2 * f4) + (fM2991g * f5);
        float f8 = (fM2989e2 * f4) + (fM2989e * f5);
        float f9 = (f4 * fM2988d2) + (f5 * fM2988d);
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(f6);
        int i23 = iFloatToRawIntBits3 >>> 31;
        int i24 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i25 = iFloatToRawIntBits3 & 8388607;
        int i26 = 49;
        if (i24 == 255) {
            i5 = i25 != 0 ? 512 : 0;
            i4 = 31;
        } else {
            i4 = i24 - 112;
            if (i4 >= 31) {
                i4 = 49;
                i5 = 0;
            } else {
                if (i4 > 0) {
                    int i27 = i25 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i6 = (((i4 << 10) | i27) + 1) | (i23 << 15);
                    } else {
                        i5 = i27;
                    }
                    short s4 = (short) i6;
                    iFloatToRawIntBits = Float.floatToRawIntBits(f7);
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
                            i10 = 49;
                            i12 = 0;
                        } else {
                            if (i10 <= 0) {
                                i11 = i9 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i13 = (((i10 << 10) | i11) + 1) | (i7 << 15);
                                } else {
                                    i12 = i11;
                                }
                                short s5 = (short) i13;
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(f8);
                                i15 = iFloatToRawIntBits2 >>> 31;
                                i16 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i17 = iFloatToRawIntBits2 & 8388607;
                                if (i16 == 255) {
                                    i26 = 31;
                                    i19 = i17 == 0 ? 0 : 512;
                                } else {
                                    i18 = i16 - 112;
                                    if (i18 >= 31) {
                                        i19 = 0;
                                    } else {
                                        if (i18 <= 0) {
                                            i19 = i17 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i20 = ((i19 | (i18 << 10)) + 1) | (i15 << 15);
                                            } else {
                                                i26 = i18;
                                            }
                                            return C1574r.m2985a(((((long) ((short) i20)) & 65535) << 16) | ((((long) s5) & 65535) << 32) | ((((long) s4) & 65535) << 48) | ((((long) ((int) ((Math.max(0.0f, Math.min(f9, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) c1818l.f6326c) & 63), C1574r.m2990f(j5));
                                        }
                                        if (i18 >= -10) {
                                            i21 = (i17 | 8388608) >> (1 - i18);
                                            if ((i21 & 4096) != 0) {
                                                i21 += 8192;
                                            }
                                            i19 = i21 >> 13;
                                        } else {
                                            i19 = 0;
                                        }
                                        i26 = 0;
                                    }
                                }
                                i20 = i19 | (i15 << 15) | (i26 << 10);
                                return C1574r.m2985a(((((long) ((short) i20)) & 65535) << 16) | ((((long) s5) & 65535) << 32) | ((((long) s4) & 65535) << 48) | ((((long) ((int) ((Math.max(0.0f, Math.min(f9, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) c1818l.f6326c) & 63), C1574r.m2990f(j5));
                            }
                            if (i10 >= -10) {
                                i14 = (i9 | 8388608) >> (1 - i10);
                                if ((i14 & 4096) != 0) {
                                    i14 += 8192;
                                }
                                i12 = i14 >> 13;
                            } else {
                                i12 = 0;
                            }
                            i10 = 0;
                        }
                    }
                    i13 = i12 | (i7 << 15) | (i10 << 10);
                    short s6 = (short) i13;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f8);
                    i15 = iFloatToRawIntBits2 >>> 31;
                    i16 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i17 = iFloatToRawIntBits2 & 8388607;
                    if (i16 == 255) {
                        i26 = 31;
                        i19 = i17 == 0 ? 0 : 512;
                    } else {
                        i18 = i16 - 112;
                        if (i18 >= 31) {
                            i19 = 0;
                        } else {
                            if (i18 <= 0) {
                                i19 = i17 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i20 = ((i19 | (i18 << 10)) + 1) | (i15 << 15);
                                } else {
                                    i26 = i18;
                                }
                                return C1574r.m2985a(((((long) ((short) i20)) & 65535) << 16) | ((((long) s6) & 65535) << 32) | ((((long) s4) & 65535) << 48) | ((((long) ((int) ((Math.max(0.0f, Math.min(f9, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) c1818l.f6326c) & 63), C1574r.m2990f(j5));
                            }
                            if (i18 >= -10) {
                                i21 = (i17 | 8388608) >> (1 - i18);
                                if ((i21 & 4096) != 0) {
                                    i21 += 8192;
                                }
                                i19 = i21 >> 13;
                            } else {
                                i19 = 0;
                            }
                            i26 = 0;
                        }
                    }
                    i20 = i19 | (i15 << 15) | (i26 << 10);
                    return C1574r.m2985a(((((long) ((short) i20)) & 65535) << 16) | ((((long) s6) & 65535) << 32) | ((((long) s4) & 65535) << 48) | ((((long) ((int) ((Math.max(0.0f, Math.min(f9, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) c1818l.f6326c) & 63), C1574r.m2990f(j5));
                }
                if (i4 >= -10) {
                    int i28 = (i25 | 8388608) >> (1 - i4);
                    if ((i28 & 4096) != 0) {
                        i28 += 8192;
                    }
                    i5 = i28 >> 13;
                } else {
                    i5 = 0;
                }
                i4 = 0;
            }
        }
        i6 = i5 | (i23 << 15) | (i4 << 10);
        short s7 = (short) i6;
        iFloatToRawIntBits = Float.floatToRawIntBits(f7);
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
                i10 = 49;
                i12 = 0;
            } else {
                if (i10 <= 0) {
                    i11 = i9 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i13 = (((i10 << 10) | i11) + 1) | (i7 << 15);
                    } else {
                        i12 = i11;
                    }
                    short s8 = (short) i13;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f8);
                    i15 = iFloatToRawIntBits2 >>> 31;
                    i16 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i17 = iFloatToRawIntBits2 & 8388607;
                    if (i16 == 255) {
                        i26 = 31;
                        i19 = i17 == 0 ? 0 : 512;
                    } else {
                        i18 = i16 - 112;
                        if (i18 >= 31) {
                            i19 = 0;
                        } else {
                            if (i18 <= 0) {
                                i19 = i17 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i20 = ((i19 | (i18 << 10)) + 1) | (i15 << 15);
                                } else {
                                    i26 = i18;
                                }
                                return C1574r.m2985a(((((long) ((short) i20)) & 65535) << 16) | ((((long) s8) & 65535) << 32) | ((((long) s7) & 65535) << 48) | ((((long) ((int) ((Math.max(0.0f, Math.min(f9, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) c1818l.f6326c) & 63), C1574r.m2990f(j5));
                            }
                            if (i18 >= -10) {
                                i21 = (i17 | 8388608) >> (1 - i18);
                                if ((i21 & 4096) != 0) {
                                    i21 += 8192;
                                }
                                i19 = i21 >> 13;
                            } else {
                                i19 = 0;
                            }
                            i26 = 0;
                        }
                    }
                    i20 = i19 | (i15 << 15) | (i26 << 10);
                    return C1574r.m2985a(((((long) ((short) i20)) & 65535) << 16) | ((((long) s8) & 65535) << 32) | ((((long) s7) & 65535) << 48) | ((((long) ((int) ((Math.max(0.0f, Math.min(f9, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) c1818l.f6326c) & 63), C1574r.m2990f(j5));
                }
                if (i10 >= -10) {
                    i14 = (i9 | 8388608) >> (1 - i10);
                    if ((i14 & 4096) != 0) {
                        i14 += 8192;
                    }
                    i12 = i14 >> 13;
                } else {
                    i12 = 0;
                }
                i10 = 0;
            }
        }
        i13 = i12 | (i7 << 15) | (i10 << 10);
        short s9 = (short) i13;
        iFloatToRawIntBits2 = Float.floatToRawIntBits(f8);
        i15 = iFloatToRawIntBits2 >>> 31;
        i16 = (iFloatToRawIntBits2 >>> 23) & 255;
        i17 = iFloatToRawIntBits2 & 8388607;
        if (i16 == 255) {
            i26 = 31;
            i19 = i17 == 0 ? 0 : 512;
        } else {
            i18 = i16 - 112;
            if (i18 >= 31) {
                i19 = 0;
            } else {
                if (i18 <= 0) {
                    i19 = i17 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i20 = ((i19 | (i18 << 10)) + 1) | (i15 << 15);
                    } else {
                        i26 = i18;
                    }
                    return C1574r.m2985a(((((long) ((short) i20)) & 65535) << 16) | ((((long) s9) & 65535) << 32) | ((((long) s7) & 65535) << 48) | ((((long) ((int) ((Math.max(0.0f, Math.min(f9, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) c1818l.f6326c) & 63), C1574r.m2990f(j5));
                }
                if (i18 >= -10) {
                    i21 = (i17 | 8388608) >> (1 - i18);
                    if ((i21 & 4096) != 0) {
                        i21 += 8192;
                    }
                    i19 = i21 >> 13;
                } else {
                    i19 = 0;
                }
                i26 = 0;
            }
        }
        i20 = i19 | (i15 << 15) | (i26 << 10);
        return C1574r.m2985a(((((long) ((short) i20)) & 65535) << 16) | ((((long) s9) & 65535) << 32) | ((((long) s7) & 65535) << 48) | ((((long) ((int) ((Math.max(0.0f, Math.min(f9, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) c1818l.f6326c) & 63), C1574r.m2990f(j5));
    }

    /* JADX INFO: renamed from: e */
    public static final long m1965e(float f, long j4) {
        double d3 = f;
        return AbstractC2686a.m5193e((C1506c.m2722d(j4) * ((float) Math.cos(d3))) - (C1506c.m2723e(j4) * ((float) Math.sin(d3))), (C1506c.m2723e(j4) * ((float) Math.cos(d3))) + (C1506c.m2722d(j4) * ((float) Math.sin(d3))));
    }

    /* JADX INFO: renamed from: f */
    public static final float m1966f(float f) {
        float fM6058o = AbstractC3457a.m6058o(f, 0.0f, 1.0f);
        return AbstractC1489d.m2657g(fM6058o, 2.0f, 3.0f, fM6058o * fM6058o);
    }

    /* JADX INFO: renamed from: g */
    public static final long m1967g(long j4) {
        float fSqrt = (float) Math.sqrt((C1506c.m2723e(j4) * C1506c.m2723e(j4)) + (C1506c.m2722d(j4) * C1506c.m2722d(j4)));
        return fSqrt == 0.0f ? j4 : AbstractC2686a.m5193e(C1506c.m2722d(j4) / fSqrt, C1506c.m2723e(j4) / fSqrt);
    }
}
