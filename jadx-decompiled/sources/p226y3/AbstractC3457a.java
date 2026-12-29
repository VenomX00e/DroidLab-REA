package p226y3;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.accessibility.AccessibilityWindowInfo;
import android.widget.EdgeEffect;
import androidx.compose.animation.AbstractC1649b;
import androidx.compose.foundation.AbstractC1650a;
import androidx.compose.foundation.layout.AbstractC1656c;
import androidx.compose.foundation.layout.C1654a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p116ui.graphics.AbstractC1661a;
import com.google.android.gms.internal.play_billing.AbstractC1985v0;
import com.google.android.gms.internal.play_billing.C1867C0;
import com.google.android.gms.internal.play_billing.C1893L0;
import com.google.android.gms.internal.play_billing.C1912V0;
import com.google.android.gms.internal.play_billing.C1952k0;
import com.google.android.gms.internal.play_billing.C1961n0;
import com.google.android.gms.internal.play_billing.C1988w0;
import com.google.android.gms.internal.play_billing.InterfaceC1904R0;
import com.google.android.gms.internal.play_billing.InterfaceC1997z0;
import com.lightsourcelabs.droidlab.R;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p000A.AbstractC0004e;
import p005B.AbstractC0025a;
import p008B2.C0039g;
import p009B3.C0041a;
import p009B3.C0042b;
import p009B3.C0044d;
import p011C0.AbstractC0070q;
import p011C0.C0054a;
import p011C0.C0059f;
import p011C0.C0065l;
import p011C0.C0066m;
import p013C2.C0128o;
import p013C2.EnumC0121k0;
import p013C2.RunnableC0136w;
import p018D2.C0162B0;
import p018D2.C0344r;
import p019D3.AbstractC0388i;
import p020E.AbstractC0403l;
import p028F2.C0471C;
import p028F2.C0482H0;
import p028F2.C0494T;
import p028F2.C0497W;
import p028F2.C0503b;
import p028F2.C0507d;
import p028F2.C0525m;
import p028F2.C0531p;
import p028F2.C0533q;
import p028F2.C0534q0;
import p028F2.C0535r;
import p028F2.C0537s;
import p035H.AbstractC0707b;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0724h0;
import p035H.C0726i0;
import p035H.C0728j0;
import p035H.C0733m;
import p035H.C0741q;
import p035H.C0752v0;
import p035H.InterfaceC0706a1;
import p035H.InterfaceC0717e0;
import p035H.InterfaceC0740p0;
import p039I.C0793E;
import p058M0.AbstractC1065p;
import p071P.AbstractC1197g;
import p079R.C1301s;
import p080R0.AbstractC1312d;
import p087T.AbstractC1365m;
import p087T.C1353a;
import p087T.C1354b;
import p087T.C1355c;
import p087T.C1356d;
import p087T.C1361i;
import p087T.InterfaceC1364l;
import p088T0.C1372f;
import p098W0.AbstractC1429b;
import p105Y1.C1485d;
import p106Y2.AbstractC1489d;
import p106Y2.C1496k;
import p107Z.C1506c;
import p107Z.C1507d;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p112a0.AbstractC1570n;
import p112a0.C1565i;
import p112a0.C1574r;
import p113a1.AbstractC1583A;
import p113a1.C1632z;
import p123c0.C1853g;
import p123c0.InterfaceC1850d;
import p130e.C2018a;
import p132e1.AbstractC2028c;
import p132e1.AbstractC2029d;
import p146h2.C2148g;
import p149i0.C2158a;
import p152i3.C2241h;
import p152i3.C2246m;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2360w;
import p156j3.AbstractC2362y;
import p163l0.AbstractC2517d;
import p167m.C2528a;
import p177o0.InterfaceC2658x;
import p183p2.AbstractC2686a;
import p186q0.C2769e;
import p186q0.C2771f;
import p186q0.C2781k;
import p186q0.InterfaceC2773g;
import p190r.AbstractC2854d;
import p190r.AbstractC2860g;
import p190r.C2852c;
import p190r.C2869k0;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p212w.AbstractC3210A;
import p212w.AbstractC3220g;
import p212w.AbstractC3225l;
import p212w.AbstractC3230q;
import p212w.C3211B;
import p212w.C3232s;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;
import p231z3.AbstractC3497a;
import p231z3.AbstractC3500d;

/* JADX INFO: renamed from: y3.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3457a {

    /* JADX INFO: renamed from: a */
    public static boolean f11732a = false;

    /* JADX INFO: renamed from: b */
    public static Method f11733b;

    /* JADX INFO: renamed from: A */
    public static final boolean m6006A(char c2, char c4, boolean z4) {
        if (c2 == c4) {
            return true;
        }
        if (!z4) {
            return false;
        }
        char upperCase = Character.toUpperCase(c2);
        char upperCase2 = Character.toUpperCase(c4);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    /* JADX INFO: renamed from: B */
    public static final float m6007B(float f) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((((long) Float.floatToRawIntBits(f)) & 8589934591L) / ((long) 3))) + 709952852);
        float f4 = fIntBitsToFloat - ((fIntBitsToFloat - (f / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f4 - ((f4 - (f / (f4 * f4))) * 0.33333334f);
    }

    /* JADX INFO: renamed from: C */
    public static Bitmap m6008C(Bitmap bitmap, float f, float f4) {
        int i4;
        AbstractC3284h.m5898e(bitmap, "source");
        int iM6059p = m6059p((int) f, 1, 50);
        int width = (int) (bitmap.getWidth() * f4);
        if (width < 16) {
            width = 16;
        }
        int height = (int) (bitmap.getHeight() * f4);
        if (height < 16) {
            height = 16;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
        AbstractC3284h.m5897d(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        Bitmap bitmapCopy = bitmapCreateScaledBitmap.copy(Bitmap.Config.ARGB_8888, true);
        if (iM6059p < 1) {
            AbstractC3284h.m5895b(bitmapCopy);
            return bitmapCopy;
        }
        int width2 = bitmapCopy.getWidth();
        int height2 = bitmapCopy.getHeight();
        int i5 = width2 * height2;
        int[] iArr = new int[i5];
        bitmapCopy.getPixels(iArr, 0, width2, 0, 0, width2, height2);
        int i6 = width2 - 1;
        int i7 = height2 - 1;
        int i8 = iM6059p + iM6059p;
        int i9 = i8 + 1;
        int[] iArr2 = new int[i5];
        int[] iArr3 = new int[i5];
        int[] iArr4 = new int[i5];
        int[] iArr5 = new int[i5];
        int[] iArr6 = new int[Math.max(width2, height2)];
        int i10 = (i8 + 2) >> 1;
        int i11 = i10 * i10;
        int i12 = i11 * 256;
        int[] iArr7 = new int[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            iArr7[i13] = i13 / i11;
        }
        int[][] iArr8 = new int[i9][];
        for (int i14 = 0; i14 < i9; i14++) {
            iArr8[i14] = new int[4];
        }
        int i15 = iM6059p + 1;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (i16 < height2) {
            int[][] iArr9 = iArr8;
            int i19 = -iM6059p;
            int[] iArr10 = iArr6;
            int i20 = i15;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            int i24 = 0;
            int i25 = 0;
            int i26 = 0;
            int i27 = 0;
            int i28 = 0;
            int i29 = 0;
            int i30 = 0;
            int i31 = 0;
            int i32 = 0;
            if (i19 <= iM6059p) {
                while (true) {
                    int i33 = iArr[Math.min(i6, Math.max(i19, 0)) + i17];
                    int[] iArr11 = iArr9[i19 + iM6059p];
                    iArr11[0] = (i33 >> 16) & 255;
                    iArr11[1] = (i33 >> 8) & 255;
                    iArr11[2] = i33 & 255;
                    iArr11[3] = (i33 >> 24) & 255;
                    int iAbs = i20 - Math.abs(i19);
                    int i34 = iArr11[0];
                    i21 = (i34 * iAbs) + i21;
                    int i35 = iArr11[1];
                    i22 = (i35 * iAbs) + i22;
                    int i36 = iArr11[2];
                    i23 = (i36 * iAbs) + i23;
                    int i37 = iArr11[3];
                    i24 = (iAbs * i37) + i24;
                    if (i19 > 0) {
                        i29 += i34;
                        i30 += i35;
                        i31 += i36;
                        i32 += i37;
                    } else {
                        i25 += i34;
                        i26 += i35;
                        i27 += i36;
                        i28 += i37;
                    }
                    if (i19 == iM6059p) {
                        break;
                    }
                    i19++;
                }
            }
            int i38 = iM6059p;
            int i39 = 0;
            while (i39 < width2) {
                iArr2[i17] = iArr7[i21];
                iArr3[i17] = iArr7[i22];
                iArr4[i17] = iArr7[i23];
                iArr5[i17] = iArr7[i24];
                int i40 = i21 - i25;
                int i41 = i22 - i26;
                int i42 = i23 - i27;
                int i43 = i24 - i28;
                int[] iArr12 = iArr9[((i38 - iM6059p) + i9) % i9];
                int i44 = i25 - iArr12[0];
                int i45 = i26 - iArr12[1];
                int i46 = i27 - iArr12[2];
                int i47 = i28 - iArr12[3];
                if (i16 == 0) {
                    i4 = i39;
                    iArr10[i4] = Math.min(i39 + iM6059p + 1, i6);
                } else {
                    i4 = i39;
                }
                int i48 = iArr[i18 + iArr10[i4]];
                int i49 = i38;
                int i50 = (i48 >> 16) & 255;
                iArr12[0] = i50;
                int i51 = (i48 >> 8) & 255;
                iArr12[1] = i51;
                int i52 = i48 & 255;
                iArr12[2] = i52;
                int i53 = (i48 >> 24) & 255;
                iArr12[3] = i53;
                int i54 = i29 + i50;
                int i55 = i30 + i51;
                int i56 = i31 + i52;
                int i57 = i32 + i53;
                i21 = i40 + i54;
                i22 = i41 + i55;
                i23 = i42 + i56;
                i24 = i43 + i57;
                i38 = (i49 + 1) % i9;
                int[] iArr13 = iArr9[i38 % i9];
                int i58 = iArr13[0];
                i25 = i44 + i58;
                int i59 = iArr13[1];
                i26 = i45 + i59;
                int i60 = iArr13[2];
                i27 = i46 + i60;
                int i61 = iArr13[3];
                i28 = i47 + i61;
                i29 = i54 - i58;
                i30 = i55 - i59;
                i31 = i56 - i60;
                i32 = i57 - i61;
                i17++;
                i39 = i4 + 1;
            }
            i18 += width2;
            i16++;
            iArr8 = iArr9;
            iArr6 = iArr10;
            i15 = i20;
        }
        int[][] iArr14 = iArr8;
        int[] iArr15 = iArr6;
        int i62 = i15;
        int i63 = 0;
        while (i63 < width2) {
            int i64 = -iM6059p;
            int i65 = i64 * width2;
            int i66 = i63;
            int i67 = 0;
            int i68 = 0;
            int i69 = 0;
            int i70 = 0;
            int i71 = 0;
            int i72 = 0;
            int i73 = 0;
            int i74 = 0;
            int i75 = 0;
            int i76 = 0;
            int i77 = 0;
            int i78 = 0;
            if (i64 <= iM6059p) {
                while (true) {
                    int iMax = Math.max(0, i65) + i66;
                    int[] iArr16 = iArr14[i64 + iM6059p];
                    iArr16[0] = iArr2[iMax];
                    iArr16[1] = iArr3[iMax];
                    iArr16[2] = iArr4[iMax];
                    iArr16[3] = iArr5[iMax];
                    int iAbs2 = i62 - Math.abs(i64);
                    i67 = (iArr2[iMax] * iAbs2) + i67;
                    i68 = (iArr3[iMax] * iAbs2) + i68;
                    i69 = (iArr4[iMax] * iAbs2) + i69;
                    i70 = (iArr5[iMax] * iAbs2) + i70;
                    if (i64 > 0) {
                        i75 += iArr16[0];
                        i76 += iArr16[1];
                        i77 += iArr16[2];
                        i78 += iArr16[3];
                    } else {
                        i71 += iArr16[0];
                        i72 += iArr16[1];
                        i73 += iArr16[2];
                        i74 += iArr16[3];
                    }
                    if (i64 < i7) {
                        i65 += width2;
                    }
                    if (i64 == iM6059p) {
                        break;
                    }
                    i64++;
                }
            }
            int i79 = iM6059p;
            int i80 = i66;
            int i81 = 0;
            while (i81 < height2) {
                iArr[i80] = (iArr7[i70] << 24) | (iArr7[i67] << 16) | (iArr7[i68] << 8) | iArr7[i69];
                int i82 = i67 - i71;
                int i83 = i68 - i72;
                int i84 = i69 - i73;
                int i85 = i70 - i74;
                int[] iArr17 = iArr14[((i79 - iM6059p) + i9) % i9];
                int i86 = i71 - iArr17[0];
                int i87 = i72 - iArr17[1];
                int i88 = i73 - iArr17[2];
                int i89 = i74 - iArr17[3];
                int i90 = iM6059p;
                if (i66 == 0) {
                    iArr15[i81] = Math.min(i81 + i62, i7) * width2;
                }
                int i91 = i66 + iArr15[i81];
                int i92 = iArr2[i91];
                iArr17[0] = i92;
                int i93 = iArr3[i91];
                iArr17[1] = i93;
                int i94 = iArr4[i91];
                iArr17[2] = i94;
                int i95 = iArr5[i91];
                iArr17[3] = i95;
                int i96 = i75 + i92;
                int i97 = i76 + i93;
                int i98 = i77 + i94;
                int i99 = i78 + i95;
                i67 = i82 + i96;
                i68 = i83 + i97;
                i69 = i84 + i98;
                i70 = i85 + i99;
                i79 = (i79 + 1) % i9;
                int[] iArr18 = iArr14[i79 % i9];
                int i100 = iArr18[0];
                i71 = i86 + i100;
                int i101 = iArr18[1];
                i72 = i87 + i101;
                int i102 = iArr18[2];
                i73 = i88 + i102;
                int i103 = iArr18[3];
                i74 = i89 + i103;
                i75 = i96 - i100;
                i76 = i97 - i101;
                i77 = i98 - i102;
                i78 = i99 - i103;
                i80 += width2;
                i81++;
                iM6059p = i90;
            }
            i63 = i66 + 1;
        }
        bitmapCopy.setPixels(iArr, 0, width2, 0, 0, width2, height2);
        if (bitmapCopy != bitmapCreateScaledBitmap) {
            bitmapCreateScaledBitmap.recycle();
        }
        return bitmapCopy;
    }

    /* JADX INFO: renamed from: D */
    public static float m6009D(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC2029d.m4267b(edgeEffect);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: E */
    public static Object m6010E(String str, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 34) {
            return AbstractC1429b.m2532a(bundle, str, C2018a.class);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (C2018a.class.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    /* JADX INFO: renamed from: F */
    public static boolean m6011F() {
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        if (tapAccessibilityService == null) {
            return false;
        }
        try {
            List<AccessibilityWindowInfo> windows = tapAccessibilityService.getWindows();
            if (windows == null) {
                return false;
            }
            Iterator<AccessibilityWindowInfo> it = windows.iterator();
            while (it.hasNext()) {
                if (it.next().getType() == 2) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: G */
    public static boolean m6012G(char c2) {
        return Character.isWhitespace(c2) || Character.isSpaceChar(c2);
    }

    /* JADX INFO: renamed from: H */
    public static String m6013H(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i4 = 0; i4 < str.length(); i4++) {
            sb.append(str.charAt(i4));
            if (str2.length() > i4) {
                sb.append(str2.charAt(i4));
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: I */
    public static float m6014I(EdgeEffect edgeEffect, float f, float f4) {
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC2029d.m4268c(edgeEffect, f, f4);
        }
        AbstractC2028c.m4265a(edgeEffect, f, f4);
        return f;
    }

    /* JADX INFO: renamed from: J */
    public static final void m6015J(InterfaceC1850d interfaceC1850d, long j4, float f, float f4, float f5, long j5) {
        double radians = (float) Math.toRadians(f4);
        long jM5193e = AbstractC2686a.m5193e((((float) Math.cos(radians)) * f) + C1506c.m2722d(j4), (f * ((float) Math.sin(radians))) + C1506c.m2723e(j4));
        InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.3f, j5), f5 * 2.2f, jM5193e, null, 120);
        InterfaceC1850d.m3756A(interfaceC1850d, j5, f5, jM5193e, null, 120);
    }

    /* JADX INFO: renamed from: K */
    public static int m6016K(C0044d c0044d) {
        AbstractC3497a abstractC3497a = AbstractC3500d.f11821i;
        try {
            return AbstractC2517d.m4922o(c0044d);
        } catch (IllegalArgumentException e2) {
            throw new NoSuchElementException(e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: L */
    public static void m6017L(EnumC0121k0 enumC0121k0) {
        TapAccessibilityService.f6869G = enumC0121k0;
        TapAccessibilityService.f6870H = System.currentTimeMillis();
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        if (tapAccessibilityService != null) {
            Handler handler = tapAccessibilityService.f6878k;
            RunnableC0136w runnableC0136w = tapAccessibilityService.f6879l;
            if (runnableC0136w != null) {
                handler.removeCallbacks(runnableC0136w);
            }
            RunnableC0136w runnableC0136w2 = new RunnableC0136w(1, tapAccessibilityService);
            tapAccessibilityService.f6879l = runnableC0136w2;
            handler.postDelayed(runnableC0136w2, 250L);
        }
    }

    /* JADX INFO: renamed from: M */
    public static final C0724h0 m6018M(C0741q c0741q) {
        Object objM1438J = c0741q.m1438J();
        C0702Z c0702z = C0733m.f2959a;
        if (objM1438J == c0702z) {
            objM1438J = C0713d.m1367E(0.0f);
            c0741q.m1457b0(objM1438J);
        }
        C0724h0 c0724h0 = (C0724h0) objM1438J;
        Object objM1438J2 = c0741q.m1438J();
        if (objM1438J2 == c0702z) {
            objM1438J2 = new C0535r(c0724h0, null);
            c0741q.m1457b0(objM1438J2);
        }
        C0713d.m1384d(c0741q, C2246m.f7694a, (InterfaceC3206e) objM1438J2);
        return c0724h0;
    }

    /* JADX INFO: renamed from: N */
    public static final C0728j0 m6019N(C0741q c0741q) {
        Object objM1438J = c0741q.m1438J();
        C0702Z c0702z = C0733m.f2959a;
        if (objM1438J == c0702z) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i4 = AbstractC0707b.f2923b;
            objM1438J = new C0728j0(jCurrentTimeMillis);
            c0741q.m1457b0(objM1438J);
        }
        C0728j0 c0728j0 = (C0728j0) objM1438J;
        Object objM1438J2 = c0741q.m1438J();
        if (objM1438J2 == c0702z) {
            objM1438J2 = new C0537s(c0728j0, null);
            c0741q.m1457b0(objM1438J2);
        }
        C0713d.m1384d(c0741q, C2246m.f7694a, (InterfaceC3206e) objM1438J2);
        return c0728j0;
    }

    /* JADX INFO: renamed from: O */
    public static int m6020O(double d3) {
        if (Double.isNaN(d3)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (d3 > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d3 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d3);
    }

    /* JADX INFO: renamed from: P */
    public static int m6021P(float f) {
        if (Float.isNaN(f)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f);
    }

    /* JADX INFO: renamed from: Q */
    public static long m6022Q(double d3) {
        if (Double.isNaN(d3)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(d3);
    }

    /* JADX INFO: renamed from: R */
    public static final void m6023R(C0793E c0793e, int i4, int i5) {
        int i6 = 1 << i4;
        int i7 = c0793e.f3185k;
        if ((i7 & i6) == 0) {
            c0793e.f3185k = i6 | i7;
            c0793e.f3181g[(c0793e.f3182h - c0793e.m1606a0().f3173a) + i4] = i5;
        } else {
            C0713d.m1378P("Already pushed argument " + c0793e.m1606a0().mo1573b(i4));
            throw null;
        }
    }

    /* JADX INFO: renamed from: S */
    public static final void m6024S(C0793E c0793e, int i4, Object obj) {
        int i5 = 1 << i4;
        int i6 = c0793e.f3186l;
        if ((i6 & i5) == 0) {
            c0793e.f3186l = i5 | i6;
            c0793e.f3183i[(c0793e.f3184j - c0793e.m1606a0().f3174b) + i4] = obj;
        } else {
            C0713d.m1378P("Already pushed argument " + c0793e.m1606a0().mo1574c(i4));
            throw null;
        }
    }

    /* JADX INFO: renamed from: T */
    public static C0042b m6025T(C0044d c0044d, int i4) {
        AbstractC3284h.m5898e(c0044d, "<this>");
        boolean z4 = i4 > 0;
        Integer numValueOf = Integer.valueOf(i4);
        if (!z4) {
            throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
        }
        int i5 = c0044d.f107i;
        int i6 = c0044d.f108j;
        if (c0044d.f109k <= 0) {
            i4 = -i4;
        }
        return new C0042b(i5, i6, i4);
    }

    /* JADX INFO: renamed from: U */
    public static final void m6026U(Object obj) {
        if (obj instanceof C2241h) {
            throw ((C2241h) obj).f7685i;
        }
    }

    /* JADX INFO: renamed from: V */
    public static final long m6027V(long j4) {
        return AbstractC1541a.m2831k((int) (j4 >> 32), (int) (j4 & 4294967295L));
    }

    /* JADX INFO: renamed from: W */
    public static C0044d m6028W(int i4, int i5) {
        if (i5 > Integer.MIN_VALUE) {
            return new C0044d(i4, i5 - 1, 1);
        }
        C0044d c0044d = C0044d.f114l;
        return C0044d.f114l;
    }

    /* JADX INFO: renamed from: X */
    public static final boolean m6029X(String str, InterfaceC3202a interfaceC3202a) {
        try {
            boolean zBooleanValue = ((Boolean) interfaceC3202a.mo135a()).booleanValue();
            if (!zBooleanValue && str != null) {
                Log.e("ReflectionGuard", str);
            }
            return zBooleanValue;
        } catch (ClassNotFoundException unused) {
            if (str == null) {
                str = "";
            }
            Log.e("ReflectionGuard", "ClassNotFound: ".concat(str));
            return false;
        } catch (NoSuchMethodException unused2) {
            if (str == null) {
                str = "";
            }
            Log.e("ReflectionGuard", "NoSuchMethod: ".concat(str));
            return false;
        }
    }

    /* JADX INFO: renamed from: Y */
    public static ArrayList m6030Y(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(th.toString());
        arrayList.add(th.getClass().getSimpleName());
        arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return arrayList;
    }

    /* JADX INFO: renamed from: Z */
    public static int m6031Z(int i4) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i4) * (-862048943)), 15)) * 461845907);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:37:0x0100  */
    /* JADX WARN: Code duplicated, block: B:42:0x011b  */
    /* JADX WARN: Code duplicated, block: B:45:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:47:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:52:0x0202  */
    /* JADX WARN: Code duplicated, block: B:57:0x0259  */
    /* JADX WARN: Code duplicated, block: B:59:0x0264  */
    /* JADX WARN: Code duplicated, block: B:61:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:63:0x031a  */
    /* JADX WARN: Code duplicated, block: B:64:0x031e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0339  */
    /* JADX WARN: Code duplicated, block: B:72:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:74:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:79:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:84:0x0440  */
    /* JADX WARN: Code duplicated, block: B:86:0x044d  */
    /* JADX WARN: Instruction removed from duplicated block: B:59:0x0264, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:86:0x044d, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public static final void m6032a(C0497W c0497w, InterfaceC1364l interfaceC1364l, C0741q c0741q, int i4) {
        int i5;
        C0482H0 c0482h0;
        C2769e c2769e;
        boolean zM1465g;
        Object objM1438J;
        boolean z4;
        C1361i c1361i;
        C1654a c1654a;
        C0482H0 c0482h1;
        int i6;
        long j4;
        int i7;
        C1361i c1361i2;
        boolean z5;
        boolean z6;
        InterfaceC1364l interfaceC1364l2;
        int i8;
        long j5;
        C0482H0 c0482h2;
        int i9;
        C0497W c0497w2 = c0497w;
        C0741q c0741q2 = c0741q;
        C1355c c1355c = C1353a.f4886r;
        C1354b c1354b = C1353a.f4890v;
        C1356d c1356d = C1353a.f4881m;
        C0482H0 c0482h3 = c0497w2.f2327d;
        boolean z7 = c0497w2.f2325b;
        Calendar calendar = c0497w2.f2324a;
        c0741q2.m1447T(-969703337);
        if ((i4 & 6) == 0) {
            i5 = i4 | (c0741q2.m1467i(c0497w2) ? 4 : 2);
        } else {
            i5 = i4;
        }
        int i10 = i5 | 48;
        if ((i10 & 19) == 18 && c0741q2.m1429A()) {
            c0741q2.m1442O();
            interfaceC1364l2 = interfaceC1364l;
        } else {
            C0724h0 c0724h0M6018M = m6018M(c0741q2);
            long jM2962b = AbstractC1570n.m2962b(4278584847L);
            C1485d c1485d = AbstractC1570n.f5392a;
            FillElement fillElement = AbstractC1656c.f5790b;
            InterfaceC1364l interfaceC1364lM3276b = AbstractC1650a.m3276b(fillElement, jM2962b, c1485d);
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(C1353a.f4877i);
            int i11 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3276b);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C2769e c2769e2 = C2771f.f9530e;
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e, c2769e2);
            C2769e c2769e3 = C2771f.f9529d;
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, c2769e3);
            C2769e c2769e4 = C2771f.f9531f;
            if (c0741q2.f2998O) {
                c0482h0 = c0482h3;
            } else {
                c0482h0 = c0482h3;
                if (!AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i11))) {
                }
                c2769e = C2771f.f9528c;
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e);
                zM1465g = c0741q2.m1465g(c0724h0M6018M);
                objM1438J = c0741q2.m1438J();
                if (zM1465g || objM1438J == C0733m.f2959a) {
                    objM1438J = new C0128o(5, c0724h0M6018M);
                    c0741q2.m1457b0(objM1438J);
                }
                AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J, c0741q2, 6);
                z4 = c0497w2.f2329f;
                c1361i = C1361i.f4901a;
                c1654a = C1654a.f5786a;
                if (z4) {
                    c0741q2.m1446S(-10547321);
                    InterfaceC1364l interfaceC1364lMo3279a = c1654a.mo3279a(c1356d);
                    C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, c1354b, c0741q2, 48);
                    i8 = c0741q2.f2999P;
                    InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q2.m1472n();
                    InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lMo3279a);
                    c0741q2.m1449V();
                    if (c0741q2.f2998O) {
                        c0741q2.m1471m(c2781k);
                    } else {
                        c0741q2.m1463e0();
                    }
                    C0713d.m1376N(c0741q2, c3232sM5831a, c2769e2);
                    C0713d.m1376N(c0741q2, interfaceC0740p0M1472n2, c2769e3);
                    if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i8))) {
                        AbstractC1489d.m2670t(i8, c0741q2, i8, c2769e4);
                    }
                    C0713d.m1376N(c0741q2, interfaceC1364lM2429b2, c2769e);
                    String strM954z = AbstractC0388i.m954z(calendar, z7);
                    long jM2390v = AbstractC1312d.m2390v(130);
                    C0065l c0065l = C0065l.f177k;
                    long jM2390v2 = AbstractC1312d.m2390v(2);
                    j5 = C1574r.f5399c;
                    c0482h2 = c0482h0;
                    AbstractC0403l.m958a(strM954z, null, j5, jM2390v, null, c0065l, null, jM2390v2, 0L, 0, false, 0, 0, null, c0741q, 12782976, 0, 130898);
                    AbstractC0403l.m958a(AbstractC0388i.m910I(calendar), null, C1574r.m2986b(0.9f, j5), AbstractC1312d.m2390v(130), null, c0065l, null, AbstractC1312d.m2390v(2), 0L, 0, false, 0, 0, null, c0741q, 12782976, 0, 130898);
                    AbstractC2350m.m4573b(c0741q, AbstractC1656c.m3281b(c1361i, 20));
                    C3211B c3211bM5813a = AbstractC3210A.m5813a(AbstractC3220g.f10938a, c1355c, c0741q, 0);
                    i9 = c0741q.f2999P;
                    InterfaceC0740p0 interfaceC0740p0M1472n3 = c0741q.m1472n();
                    InterfaceC1364l interfaceC1364lM2429b3 = AbstractC1365m.m2429b(c0741q, c1361i);
                    c0741q.m1449V();
                    if (c0741q.f2998O) {
                        c0741q.m1471m(c2781k);
                    } else {
                        c0741q.m1463e0();
                    }
                    C0713d.m1376N(c0741q, c3211bM5813a, c2769e2);
                    C0713d.m1376N(c0741q, interfaceC0740p0M1472n3, c2769e3);
                    if (c0741q.f2998O || !AbstractC3284h.m5894a(c0741q.m1438J(), Integer.valueOf(i9))) {
                        AbstractC1489d.m2670t(i9, c0741q, i9, c2769e4);
                    }
                    C0713d.m1376N(c0741q, interfaceC1364lM2429b3, c2769e);
                    c1361i2 = c1361i;
                    AbstractC0403l.m958a(AbstractC0388i.m950v(calendar), null, C1574r.m2986b(0.7f, j5), AbstractC1312d.m2390v(18), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
                    c0741q2 = c0741q;
                    if (c0482h2 == null) {
                        c0741q2.m1446S(1322614334);
                    } else {
                        c0741q2.m1446S(1322614335);
                        AbstractC0403l.m958a("   " + c0482h2.f2255c + " " + c0482h2.f2253a + "°", null, C1574r.m2986b(0.7f, j5), AbstractC1312d.m2390v(18), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
                        c0741q2 = c0741q;
                    }
                    c0741q2.m1476r(false);
                    z6 = true;
                    c0741q2.m1476r(true);
                    AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3281b(c1361i2, 24));
                    c0497w2 = c0497w;
                    m6034b(c0497w2, null, 0L, c0741q2, i10 & 14, 6);
                    c0741q2.m1476r(true);
                    c0741q2.m1476r(false);
                } else {
                    c0482h1 = c0482h0;
                    c0741q2.m1446S(-9441551);
                    InterfaceC1364l interfaceC1364lMo3279a2 = c1654a.mo3279a(c1356d);
                    C3232s c3232sM5831a2 = AbstractC3230q.m5831a(AbstractC3220g.f10939b, c1354b, c0741q2, 48);
                    i6 = c0741q2.f2999P;
                    InterfaceC0740p0 interfaceC0740p0M1472n4 = c0741q2.m1472n();
                    InterfaceC1364l interfaceC1364lM2429b4 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lMo3279a2);
                    c0741q2.m1449V();
                    if (c0741q2.f2998O) {
                        c0741q2.m1471m(c2781k);
                    } else {
                        c0741q2.m1463e0();
                    }
                    C0713d.m1376N(c0741q2, c3232sM5831a2, c2769e2);
                    C0713d.m1376N(c0741q2, interfaceC0740p0M1472n4, c2769e3);
                    if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i6))) {
                        AbstractC1489d.m2670t(i6, c0741q2, i6, c2769e4);
                    }
                    C0713d.m1376N(c0741q2, interfaceC1364lM2429b4, c2769e);
                    String strM59u = AbstractC0025a.m59u(AbstractC0388i.m954z(calendar, z7), ":", AbstractC0388i.m910I(calendar));
                    long jM2390v3 = AbstractC1312d.m2390v(150);
                    C0065l c0065l2 = C0065l.f177k;
                    long jM2390v4 = AbstractC1312d.m2390v(2);
                    j4 = C1574r.f5399c;
                    AbstractC0403l.m958a(strM59u, null, j4, jM2390v3, null, c0065l2, null, jM2390v4, 0L, 0, false, 0, 0, null, c0741q, 12782976, 0, 130898);
                    C3211B c3211bM5813a2 = AbstractC3210A.m5813a(AbstractC3220g.f10938a, c1355c, c0741q, 0);
                    i7 = c0741q.f2999P;
                    InterfaceC0740p0 interfaceC0740p0M1472n5 = c0741q.m1472n();
                    InterfaceC1364l interfaceC1364lM2429b5 = AbstractC1365m.m2429b(c0741q, c1361i);
                    c0741q.m1449V();
                    if (c0741q.f2998O) {
                        c0741q.m1471m(c2781k);
                    } else {
                        c0741q.m1463e0();
                    }
                    C0713d.m1376N(c0741q, c3211bM5813a2, c2769e2);
                    C0713d.m1376N(c0741q, interfaceC0740p0M1472n5, c2769e3);
                    if (c0741q.f2998O || !AbstractC3284h.m5894a(c0741q.m1438J(), Integer.valueOf(i7))) {
                        AbstractC1489d.m2670t(i7, c0741q, i7, c2769e4);
                    }
                    C0713d.m1376N(c0741q, interfaceC1364lM2429b5, c2769e);
                    c1361i2 = c1361i;
                    AbstractC0403l.m958a(AbstractC0388i.m950v(calendar), null, C1574r.m2986b(0.7f, j4), AbstractC1312d.m2390v(18), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
                    c0741q2 = c0741q;
                    if (c0482h1 == null) {
                        c0741q2.m1446S(997087189);
                        c0741q2.m1476r(false);
                        z5 = false;
                    } else {
                        c0741q2.m1446S(997087190);
                        AbstractC0403l.m958a("   " + c0482h1.f2255c + " " + c0482h1.f2253a + "°", null, C1574r.m2986b(0.7f, j4), AbstractC1312d.m2390v(18), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
                        c0741q2 = c0741q;
                        z5 = false;
                        c0741q2.m1476r(false);
                    }
                    z6 = true;
                    c0741q2.m1476r(true);
                    c0741q2.m1476r(true);
                    c0497w2 = c0497w;
                    m6034b(c0497w2, AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4879k), 24), 0L, c0741q2, i10 & 14, 4);
                    c0741q2.m1476r(z5);
                }
                c0741q2.m1476r(z6);
                interfaceC1364l2 = c1361i2;
            }
            AbstractC1489d.m2670t(i11, c0741q2, i11, c2769e4);
            c2769e = C2771f.f9528c;
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e);
            zM1465g = c0741q2.m1465g(c0724h0M6018M);
            objM1438J = c0741q2.m1438J();
            if (zM1465g) {
                objM1438J = new C0128o(5, c0724h0M6018M);
                c0741q2.m1457b0(objM1438J);
            } else {
                objM1438J = new C0128o(5, c0724h0M6018M);
                c0741q2.m1457b0(objM1438J);
            }
            AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J, c0741q2, 6);
            z4 = c0497w2.f2329f;
            c1361i = C1361i.f4901a;
            c1654a = C1654a.f5786a;
            if (z4) {
                c0741q2.m1446S(-10547321);
                InterfaceC1364l interfaceC1364lMo3279a3 = c1654a.mo3279a(c1356d);
                C3232s c3232sM5831a3 = AbstractC3230q.m5831a(AbstractC3220g.f10939b, c1354b, c0741q2, 48);
                i8 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n6 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b6 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lMo3279a3);
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, c3232sM5831a3, c2769e2);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n6, c2769e3);
                if (c0741q2.f2998O) {
                    AbstractC1489d.m2670t(i8, c0741q2, i8, c2769e4);
                } else {
                    AbstractC1489d.m2670t(i8, c0741q2, i8, c2769e4);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b6, c2769e);
                String strM954z2 = AbstractC0388i.m954z(calendar, z7);
                long jM2390v5 = AbstractC1312d.m2390v(130);
                C0065l c0065l3 = C0065l.f177k;
                long jM2390v6 = AbstractC1312d.m2390v(2);
                j5 = C1574r.f5399c;
                c0482h2 = c0482h0;
                AbstractC0403l.m958a(strM954z2, null, j5, jM2390v5, null, c0065l3, null, jM2390v6, 0L, 0, false, 0, 0, null, c0741q, 12782976, 0, 130898);
                AbstractC0403l.m958a(AbstractC0388i.m910I(calendar), null, C1574r.m2986b(0.9f, j5), AbstractC1312d.m2390v(130), null, c0065l3, null, AbstractC1312d.m2390v(2), 0L, 0, false, 0, 0, null, c0741q, 12782976, 0, 130898);
                AbstractC2350m.m4573b(c0741q, AbstractC1656c.m3281b(c1361i, 20));
                C3211B c3211bM5813a3 = AbstractC3210A.m5813a(AbstractC3220g.f10938a, c1355c, c0741q, 0);
                i9 = c0741q.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n7 = c0741q.m1472n();
                InterfaceC1364l interfaceC1364lM2429b7 = AbstractC1365m.m2429b(c0741q, c1361i);
                c0741q.m1449V();
                if (c0741q.f2998O) {
                    c0741q.m1471m(c2781k);
                } else {
                    c0741q.m1463e0();
                }
                C0713d.m1376N(c0741q, c3211bM5813a3, c2769e2);
                C0713d.m1376N(c0741q, interfaceC0740p0M1472n7, c2769e3);
                if (c0741q.f2998O) {
                    AbstractC1489d.m2670t(i9, c0741q, i9, c2769e4);
                } else {
                    AbstractC1489d.m2670t(i9, c0741q, i9, c2769e4);
                }
                C0713d.m1376N(c0741q, interfaceC1364lM2429b7, c2769e);
                c1361i2 = c1361i;
                AbstractC0403l.m958a(AbstractC0388i.m950v(calendar), null, C1574r.m2986b(0.7f, j5), AbstractC1312d.m2390v(18), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
                c0741q2 = c0741q;
                if (c0482h2 == null) {
                    c0741q2.m1446S(1322614334);
                } else {
                    c0741q2.m1446S(1322614335);
                    AbstractC0403l.m958a("   " + c0482h2.f2255c + " " + c0482h2.f2253a + "°", null, C1574r.m2986b(0.7f, j5), AbstractC1312d.m2390v(18), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
                    c0741q2 = c0741q;
                }
                c0741q2.m1476r(false);
                z6 = true;
                c0741q2.m1476r(true);
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3281b(c1361i2, 24));
                c0497w2 = c0497w;
                m6034b(c0497w2, null, 0L, c0741q2, i10 & 14, 6);
                c0741q2.m1476r(true);
                c0741q2.m1476r(false);
            } else {
                c0482h1 = c0482h0;
                c0741q2.m1446S(-9441551);
                InterfaceC1364l interfaceC1364lMo3279a4 = c1654a.mo3279a(c1356d);
                C3232s c3232sM5831a4 = AbstractC3230q.m5831a(AbstractC3220g.f10939b, c1354b, c0741q2, 48);
                i6 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n8 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b8 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lMo3279a4);
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, c3232sM5831a4, c2769e2);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n8, c2769e3);
                if (c0741q2.f2998O) {
                    AbstractC1489d.m2670t(i6, c0741q2, i6, c2769e4);
                } else {
                    AbstractC1489d.m2670t(i6, c0741q2, i6, c2769e4);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b8, c2769e);
                String strM59u2 = AbstractC0025a.m59u(AbstractC0388i.m954z(calendar, z7), ":", AbstractC0388i.m910I(calendar));
                long jM2390v7 = AbstractC1312d.m2390v(150);
                C0065l c0065l4 = C0065l.f177k;
                long jM2390v8 = AbstractC1312d.m2390v(2);
                j4 = C1574r.f5399c;
                AbstractC0403l.m958a(strM59u2, null, j4, jM2390v7, null, c0065l4, null, jM2390v8, 0L, 0, false, 0, 0, null, c0741q, 12782976, 0, 130898);
                C3211B c3211bM5813a4 = AbstractC3210A.m5813a(AbstractC3220g.f10938a, c1355c, c0741q, 0);
                i7 = c0741q.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n9 = c0741q.m1472n();
                InterfaceC1364l interfaceC1364lM2429b9 = AbstractC1365m.m2429b(c0741q, c1361i);
                c0741q.m1449V();
                if (c0741q.f2998O) {
                    c0741q.m1471m(c2781k);
                } else {
                    c0741q.m1463e0();
                }
                C0713d.m1376N(c0741q, c3211bM5813a4, c2769e2);
                C0713d.m1376N(c0741q, interfaceC0740p0M1472n9, c2769e3);
                if (c0741q.f2998O) {
                    AbstractC1489d.m2670t(i7, c0741q, i7, c2769e4);
                } else {
                    AbstractC1489d.m2670t(i7, c0741q, i7, c2769e4);
                }
                C0713d.m1376N(c0741q, interfaceC1364lM2429b9, c2769e);
                c1361i2 = c1361i;
                AbstractC0403l.m958a(AbstractC0388i.m950v(calendar), null, C1574r.m2986b(0.7f, j4), AbstractC1312d.m2390v(18), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
                c0741q2 = c0741q;
                if (c0482h1 == null) {
                    c0741q2.m1446S(997087189);
                    c0741q2.m1476r(false);
                    z5 = false;
                } else {
                    c0741q2.m1446S(997087190);
                    AbstractC0403l.m958a("   " + c0482h1.f2255c + " " + c0482h1.f2253a + "°", null, C1574r.m2986b(0.7f, j4), AbstractC1312d.m2390v(18), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
                    c0741q2 = c0741q;
                    z5 = false;
                    c0741q2.m1476r(false);
                }
                z6 = true;
                c0741q2.m1476r(true);
                c0741q2.m1476r(true);
                c0497w2 = c0497w;
                m6034b(c0497w2, AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4879k), 24), 0L, c0741q2, i10 & 14, 4);
                c0741q2.m1476r(z5);
            }
            c0741q2.m1476r(z6);
            interfaceC1364l2 = c1361i2;
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0503b(c0497w2, interfaceC1364l2, i4, 1);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public static int m6033a0(byte[] bArr, int i4, C1952k0 c1952k0) throws C1867C0 {
        int iM6043f0 = m6043f0(bArr, i4, c1952k0);
        int i5 = c1952k0.f6658a;
        if (i5 < 0) {
            throw new C1867C0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i5 > bArr.length - iM6043f0) {
            throw new C1867C0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i5 == 0) {
            c1952k0.f6660c = C1961n0.f6679k;
            return iM6043f0;
        }
        c1952k0.f6660c = C1961n0.m4003g(bArr, iM6043f0, i5);
        return iM6043f0 + i5;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0344  */
    /* JADX WARN: Code duplicated, block: B:103:0x0361  */
    /* JADX WARN: Code duplicated, block: B:105:0x0371  */
    /* JADX WARN: Code duplicated, block: B:106:0x037d  */
    /* JADX WARN: Code duplicated, block: B:109:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:113:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0073  */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0081  */
    /* JADX WARN: Code duplicated, block: B:47:0x0094  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:61:0x0108  */
    /* JADX WARN: Code duplicated, block: B:64:0x012c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0137  */
    /* JADX WARN: Code duplicated, block: B:68:0x0174  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:82:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:83:0x0200  */
    /* JADX WARN: Code duplicated, block: B:86:0x020d  */
    /* JADX WARN: Code duplicated, block: B:88:0x021b  */
    /* JADX WARN: Code duplicated, block: B:91:0x022d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0285  */
    /* JADX WARN: Code duplicated, block: B:96:0x02df  */
    /* JADX INFO: renamed from: b */
    public static final void m6034b(final C0497W c0497w, InterfaceC1364l interfaceC1364l, long j4, C0741q c0741q, final int i4, final int i5) {
        int i6;
        InterfaceC1364l interfaceC1364l2;
        int i7;
        long j5;
        int i8;
        int i9;
        C1361i c1361i;
        InterfaceC1364l interfaceC1364l3;
        long j6;
        long jM2962b;
        Object objM1438J;
        C0702Z c0702z;
        InterfaceC0717e0 interfaceC0717e0;
        Object objM1438J2;
        InterfaceC0717e0 interfaceC0717e1;
        float f;
        Object objM1438J3;
        final InterfaceC0706a1 interfaceC0706a1M5489a;
        C0741q c0741q2;
        InterfaceC0706a1 interfaceC0706a1M5489a2;
        Object objM1438J4;
        InterfaceC0717e0 interfaceC0717e2;
        Object objM1438J5;
        int i10;
        C2781k c2781k;
        C2769e c2769e;
        InterfaceC0706a1 interfaceC0706a1;
        int i11;
        InterfaceC0717e0 interfaceC0717e3;
        boolean z4;
        float f4;
        float f5;
        boolean z5;
        long j7;
        InterfaceC0717e0 interfaceC0717e4;
        InterfaceC1364l interfaceC1364l4;
        C0702Z c0702z2;
        InterfaceC0717e0 interfaceC0717e5;
        long j8;
        long j9;
        C0741q c0741q3;
        boolean z6;
        final long j10;
        final InterfaceC1364l interfaceC1364l5;
        Object objM1438J6;
        final InterfaceC0717e0 interfaceC0717e6;
        C0752v0 c0752v0M1478t;
        C0741q c0741q4 = c0741q;
        C0702Z c0702z3 = C0702Z.f2914n;
        AbstractC3284h.m5898e(c0497w, "data");
        C0507d c0507d = c0497w.f2326c;
        c0741q4.m1447T(-2121389545);
        if ((i4 & 6) == 0) {
            i6 = (c0741q4.m1467i(c0497w) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i12 = i5 & 2;
        if (i12 == 0) {
            if ((i4 & 48) == 0) {
                interfaceC1364l2 = interfaceC1364l;
                i6 |= c0741q4.m1465g(interfaceC1364l2) ? 32 : 16;
            }
            i7 = i5 & 4;
            if (i7 != 0) {
                i6 |= 384;
                j5 = j4;
            } else {
                j5 = j4;
                if ((i4 & 384) == 0) {
                    if (c0741q4.m1464f(j5)) {
                        i8 = 256;
                    } else {
                        i8 = 128;
                    }
                    i6 |= i8;
                }
            }
            i9 = i6;
            if ((i9 & 147) == 146 || !c0741q4.m1429A()) {
                c1361i = C1361i.f4901a;
                if (i12 != 0) {
                    interfaceC1364l3 = c1361i;
                } else {
                    interfaceC1364l3 = interfaceC1364l2;
                }
                if (i7 != 0) {
                    j6 = C1574r.f5399c;
                } else {
                    j6 = j5;
                }
                jM2962b = AbstractC1570n.m2962b(4279206501L);
                objM1438J = c0741q4.m1438J();
                c0702z = C0733m.f2959a;
                if (objM1438J == c0702z) {
                    objM1438J = C0713d.m1369G(Boolean.FALSE, c0702z3);
                    c0741q4.m1457b0(objM1438J);
                }
                interfaceC0717e0 = (InterfaceC0717e0) objM1438J;
                objM1438J2 = c0741q4.m1438J();
                if (objM1438J2 == c0702z) {
                    objM1438J2 = C0713d.m1369G(Boolean.FALSE, c0702z3);
                    c0741q4.m1457b0(objM1438J2);
                }
                interfaceC0717e1 = (InterfaceC0717e0) objM1438J2;
                if (((Boolean) interfaceC0717e0.getValue()).booleanValue()) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                C2869k0 c2869k0M5487n = AbstractC2854d.m5487n(220, 6, null);
                objM1438J3 = c0741q4.m1438J();
                if (objM1438J3 == c0702z) {
                    objM1438J3 = new C0128o(6, interfaceC0717e1);
                    c0741q4.m1457b0(objM1438J3);
                }
                interfaceC0706a1M5489a = AbstractC2860g.m5489a(f, c2869k0M5487n, "statsAlpha", (InterfaceC3204c) objM1438J3, c0741q4, 27696, 4);
                c0741q2 = c0741q;
                interfaceC0706a1M5489a2 = AbstractC2860g.m5489a(((Boolean) interfaceC0717e0.getValue()).booleanValue() ? 1.0f : 0.88f, AbstractC2854d.m5487n(220, 6, null), "statsScale", null, c0741q2, 3120, 20);
                Boolean bool = (Boolean) interfaceC0717e0.getValue();
                bool.getClass();
                objM1438J4 = c0741q2.m1438J();
                if (objM1438J4 == c0702z) {
                    interfaceC0717e2 = interfaceC0717e0;
                    objM1438J4 = new C0531p(interfaceC0717e2, interfaceC0717e1, null);
                    c0741q2.m1457b0(objM1438J4);
                } else {
                    interfaceC0717e2 = interfaceC0717e0;
                }
                C0713d.m1384d(c0741q2, bool, (InterfaceC3206e) objM1438J4);
                InterfaceC1364l interfaceC1364lM4605d = AbstractC2360w.m4605d(AbstractC1650a.m3276b(AbstractC2686a.m5198m(AbstractC1649b.m3274a(interfaceC1364l3, AbstractC2854d.m5487n(250, 6, null)), AbstractC0004e.m2a()), C1574r.m2986b(0.18f, jM2962b), AbstractC1570n.f5392a), 1, C1574r.m2986b(0.35f, jM2962b), AbstractC0004e.m2a());
                objM1438J5 = c0741q2.m1438J();
                if (objM1438J5 == c0702z) {
                    objM1438J5 = new C0525m(interfaceC0717e2, 0);
                    c0741q2.m1457b0(objM1438J5);
                }
                InterfaceC1364l interfaceC1364lM4936e = C2528a.m4936e(interfaceC1364lM4605d, (InterfaceC3202a) objM1438J5);
                InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(C1353a.f4877i);
                i10 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM4936e);
                InterfaceC2773g.f9532h.getClass();
                c2781k = C2771f.f9527b;
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C2769e c2769e2 = C2771f.f9530e;
                C0713d.m1376N(c0741q2, interfaceC2658xM5830e, c2769e2);
                C2769e c2769e3 = C2771f.f9529d;
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, c2769e3);
                c2769e = C2771f.f9531f;
                if (c0741q2.f2998O) {
                    interfaceC0706a1 = interfaceC0706a1M5489a2;
                } else {
                    interfaceC0706a1 = interfaceC0706a1M5489a2;
                    if (!AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i10))) {
                    }
                    C2769e c2769e4 = C2771f.f9528c;
                    C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e4);
                    InterfaceC1364l interfaceC1364lM3284e = AbstractC1656c.m3284e(c1361i, 14, 8);
                    C3211B c3211bM5813a = AbstractC3210A.m5813a(AbstractC3220g.f10938a, C1353a.f4887s, c0741q2, 48);
                    i11 = c0741q2.f2999P;
                    InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q2.m1472n();
                    InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3284e);
                    c0741q2.m1449V();
                    interfaceC0717e3 = interfaceC0717e2;
                    if (c0741q2.f2998O) {
                        c0741q2.m1471m(c2781k);
                    } else {
                        c0741q2.m1463e0();
                    }
                    C0713d.m1376N(c0741q2, c3211bM5813a, c2769e2);
                    C0713d.m1376N(c0741q2, interfaceC0740p0M1472n2, c2769e3);
                    if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i11))) {
                        AbstractC1489d.m2670t(i11, c0741q2, i11, c2769e);
                    }
                    C0713d.m1376N(c0741q2, interfaceC1364lM2429b2, c2769e4);
                    z4 = c0507d.f2354b;
                    f4 = c0507d.f2355c;
                    if (z4) {
                        c0741q2.m1446S(-470921457);
                        interfaceC0717e4 = interfaceC0717e1;
                        c0702z2 = c0702z;
                        interfaceC0717e5 = interfaceC0717e3;
                        f5 = f4;
                        interfaceC1364l4 = interfaceC1364l3;
                        z5 = false;
                        AbstractC0403l.m958a("⚡ ", null, jM2962b, AbstractC1312d.m2390v(14), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3462, 0, 131058);
                        j7 = jM2962b;
                        c0741q2 = c0741q;
                    } else {
                        f5 = f4;
                        z5 = false;
                        j7 = jM2962b;
                        interfaceC0717e4 = interfaceC0717e1;
                        interfaceC1364l4 = interfaceC1364l3;
                        c0702z2 = c0702z;
                        interfaceC0717e5 = interfaceC0717e3;
                        c0741q2.m1446S(-474598367);
                    }
                    c0741q2.m1476r(z5);
                    j8 = j6;
                    AbstractC0403l.m958a(c0507d.f2353a + "%", null, j8, AbstractC1312d.m2390v(16), null, C0065l.f180n, null, 0L, 0L, 0, false, 0, 0, null, c0741q, (i9 & 896) | 199680, 0, 131026);
                    if (c0507d.f2354b || f5 <= 0.5f) {
                        j9 = j8;
                        c0741q3 = c0741q;
                        z6 = true;
                        c0741q3.m1446S(-474598367);
                    } else {
                        c0741q.m1446S(-470598220);
                        j9 = j8;
                        z6 = true;
                        AbstractC0403l.m958a(String.format("  %.1f W", Arrays.copyOf(new Object[]{Float.valueOf(f5)}, 1)), null, C1574r.m2986b(0.6f, j8), AbstractC1312d.m2390v(13), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3072, 0, 131058);
                        c0741q3 = c0741q;
                    }
                    c0741q3.m1476r(z5);
                    c0741q3.m1476r(z6);
                    c0741q3.m1476r(z6);
                    if (((Boolean) interfaceC0717e4.getValue()).booleanValue()) {
                        c0741q3.m1446S(2129700024);
                        C1356d c1356d = C1353a.f4881m;
                        objM1438J6 = c0741q3.m1438J();
                        if (objM1438J6 == c0702z2) {
                            interfaceC0717e6 = interfaceC0717e5;
                            objM1438J6 = new C0525m(interfaceC0717e6, 1);
                            c0741q3.m1457b0(objM1438J6);
                        } else {
                            interfaceC0717e6 = interfaceC0717e5;
                        }
                        final InterfaceC0706a1 interfaceC0706a2 = interfaceC0706a1;
                        final long j11 = j7;
                        c0741q4 = c0741q;
                        AbstractC1065p.m1933b(c1356d, 0L, (InterfaceC3202a) objM1438J6, null, AbstractC1197g.m2143b(-215876497, new InterfaceC3206e() { // from class: F2.n
                            @Override // p211v3.InterfaceC3206e
                            /* JADX INFO: renamed from: f */
                            public final Object mo63f(Object obj, Object obj2) {
                                C0741q c0741q5 = (C0741q) obj;
                                if ((((Integer) obj2).intValue() & 3) == 2 && c0741q5.m1429A()) {
                                    c0741q5.m1442O();
                                } else {
                                    float fFloatValue = ((Number) interfaceC0706a1M5489a.getValue()).floatValue();
                                    InterfaceC0706a1 interfaceC0706a3 = interfaceC0706a2;
                                    float fFloatValue2 = ((Number) interfaceC0706a3.getValue()).floatValue();
                                    float fFloatValue3 = ((Number) interfaceC0706a3.getValue()).floatValue();
                                    C1361i c1361i2 = C1361i.f4901a;
                                    InterfaceC1364l interfaceC1364lM3298b = AbstractC1661a.m3298b(c1361i2, fFloatValue2, fFloatValue3, fFloatValue, null, 131064);
                                    float f6 = 16;
                                    InterfaceC1364l interfaceC1364lM3276b = AbstractC1650a.m3276b(AbstractC1656c.m3283d(interfaceC1364lM3298b, f6), AbstractC1570n.m2962b(3859944215L), AbstractC0004e.m3b(f6));
                                    Object objM1438J7 = c0741q5.m1438J();
                                    if (objM1438J7 == C0733m.f2959a) {
                                        objM1438J7 = new C0525m(interfaceC0717e6, 2);
                                        c0741q5.m1457b0(objM1438J7);
                                    }
                                    InterfaceC1364l interfaceC1364lM3283d = AbstractC1656c.m3283d(C2528a.m4936e(interfaceC1364lM3276b, (InterfaceC3202a) objM1438J7), 20);
                                    InterfaceC2658x interfaceC2658xM5830e2 = AbstractC3225l.m5830e(C1353a.f4877i);
                                    int i13 = c0741q5.f2999P;
                                    InterfaceC0740p0 interfaceC0740p0M1472n3 = c0741q5.m1472n();
                                    InterfaceC1364l interfaceC1364lM2429b3 = AbstractC1365m.m2429b(c0741q5, interfaceC1364lM3283d);
                                    InterfaceC2773g.f9532h.getClass();
                                    C2781k c2781k2 = C2771f.f9527b;
                                    c0741q5.m1449V();
                                    if (c0741q5.f2998O) {
                                        c0741q5.m1471m(c2781k2);
                                    } else {
                                        c0741q5.m1463e0();
                                    }
                                    C2769e c2769e5 = C2771f.f9530e;
                                    C0713d.m1376N(c0741q5, interfaceC2658xM5830e2, c2769e5);
                                    C2769e c2769e6 = C2771f.f9529d;
                                    C0713d.m1376N(c0741q5, interfaceC0740p0M1472n3, c2769e6);
                                    C2769e c2769e7 = C2771f.f9531f;
                                    if (c0741q5.f2998O || !AbstractC3284h.m5894a(c0741q5.m1438J(), Integer.valueOf(i13))) {
                                        AbstractC1489d.m2670t(i13, c0741q5, i13, c2769e7);
                                    }
                                    C2769e c2769e8 = C2771f.f9528c;
                                    C0713d.m1376N(c0741q5, interfaceC1364lM2429b3, c2769e8);
                                    C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4890v, c0741q5, 48);
                                    int i14 = c0741q5.f2999P;
                                    InterfaceC0740p0 interfaceC0740p0M1472n4 = c0741q5.m1472n();
                                    InterfaceC1364l interfaceC1364lM2429b4 = AbstractC1365m.m2429b(c0741q5, c1361i2);
                                    c0741q5.m1449V();
                                    if (c0741q5.f2998O) {
                                        c0741q5.m1471m(c2781k2);
                                    } else {
                                        c0741q5.m1463e0();
                                    }
                                    C0713d.m1376N(c0741q5, c3232sM5831a, c2769e5);
                                    C0713d.m1376N(c0741q5, interfaceC0740p0M1472n4, c2769e6);
                                    if (c0741q5.f2998O || !AbstractC3284h.m5894a(c0741q5.m1438J(), Integer.valueOf(i14))) {
                                        AbstractC1489d.m2670t(i14, c0741q5, i14, c2769e7);
                                    }
                                    C0713d.m1376N(c0741q5, interfaceC1364lM2429b4, c2769e8);
                                    AbstractC0403l.m958a("BATTERY DIAGNOSTICS", null, j11, AbstractC1312d.m2390v(11), null, C0065l.f182p, null, AbstractC1312d.m2357C((float) 1.5d, 4294967296L), 0L, 0, false, 0, 0, null, c0741q5, 12782982, 0, 130898);
                                    AbstractC2350m.m4573b(c0741q5, AbstractC1656c.m3281b(c1361i2, f6));
                                    C0507d c0507d2 = c0497w.f2326c;
                                    int i15 = c0507d2.f2353a;
                                    boolean z7 = c0507d2.f2354b;
                                    AbstractC3457a.m6036c("Level", i15 + "%", c0741q5, 6);
                                    float f7 = c0507d2.f2355c;
                                    AbstractC3457a.m6036c("Status", z7 ? "Charging" : "Discharging", c0741q5, 6);
                                    if (!z7 || f7 <= 0.5f) {
                                        c0741q5.m1446S(1840032975);
                                    } else {
                                        c0741q5.m1446S(1845513403);
                                        AbstractC3457a.m6036c("Charging Rate", String.format("%.1f W", Arrays.copyOf(new Object[]{Float.valueOf(f7)}, 1)), c0741q5, 6);
                                    }
                                    c0741q5.m1476r(false);
                                    float f8 = c0507d2.f2356d;
                                    AbstractC3457a.m6036c("Temperature", String.format("%.1f °C / %.1f °F", Arrays.copyOf(new Object[]{Float.valueOf(f8), Float.valueOf(((9.0f * f8) / 5.0f) + 32.0f)}, 2)), c0741q5, 6);
                                    AbstractC3457a.m6036c("Voltage", String.format("%.2f V", Arrays.copyOf(new Object[]{Float.valueOf(c0507d2.f2357e / 1000.0f)}, 1)), c0741q5, 6);
                                    AbstractC3457a.m6036c("Health", c0507d2.f2358f, c0741q5, 6);
                                    c0741q5.m1476r(true);
                                    c0741q5.m1476r(true);
                                }
                                return C2246m.f7694a;
                            }
                        }, c0741q3), c0741q4, 24966);
                    } else {
                        c0741q4 = c0741q3;
                        c0741q4.m1446S(2125407051);
                    }
                    c0741q4.m1476r(z5);
                    j10 = j9;
                    interfaceC1364l5 = interfaceC1364l4;
                }
                AbstractC1489d.m2670t(i10, c0741q2, i10, c2769e);
                C2769e c2769e5 = C2771f.f9528c;
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e5);
                InterfaceC1364l interfaceC1364lM3284e2 = AbstractC1656c.m3284e(c1361i, 14, 8);
                C3211B c3211bM5813a2 = AbstractC3210A.m5813a(AbstractC3220g.f10938a, C1353a.f4887s, c0741q2, 48);
                i11 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n3 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b3 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3284e2);
                c0741q2.m1449V();
                interfaceC0717e3 = interfaceC0717e2;
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, c3211bM5813a2, c2769e2);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n3, c2769e3);
                if (c0741q2.f2998O) {
                    AbstractC1489d.m2670t(i11, c0741q2, i11, c2769e);
                } else {
                    AbstractC1489d.m2670t(i11, c0741q2, i11, c2769e);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b3, c2769e5);
                z4 = c0507d.f2354b;
                f4 = c0507d.f2355c;
                if (z4) {
                    c0741q2.m1446S(-470921457);
                    interfaceC0717e4 = interfaceC0717e1;
                    c0702z2 = c0702z;
                    interfaceC0717e5 = interfaceC0717e3;
                    f5 = f4;
                    interfaceC1364l4 = interfaceC1364l3;
                    z5 = false;
                    AbstractC0403l.m958a("⚡ ", null, jM2962b, AbstractC1312d.m2390v(14), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3462, 0, 131058);
                    j7 = jM2962b;
                    c0741q2 = c0741q;
                } else {
                    f5 = f4;
                    z5 = false;
                    j7 = jM2962b;
                    interfaceC0717e4 = interfaceC0717e1;
                    interfaceC1364l4 = interfaceC1364l3;
                    c0702z2 = c0702z;
                    interfaceC0717e5 = interfaceC0717e3;
                    c0741q2.m1446S(-474598367);
                }
                c0741q2.m1476r(z5);
                j8 = j6;
                AbstractC0403l.m958a(c0507d.f2353a + "%", null, j8, AbstractC1312d.m2390v(16), null, C0065l.f180n, null, 0L, 0L, 0, false, 0, 0, null, c0741q, (i9 & 896) | 199680, 0, 131026);
                if (c0507d.f2354b) {
                    j9 = j8;
                    c0741q3 = c0741q;
                    z6 = true;
                    c0741q3.m1446S(-474598367);
                } else {
                    j9 = j8;
                    c0741q3 = c0741q;
                    z6 = true;
                    c0741q3.m1446S(-474598367);
                }
                c0741q3.m1476r(z5);
                c0741q3.m1476r(z6);
                c0741q3.m1476r(z6);
                if (((Boolean) interfaceC0717e4.getValue()).booleanValue()) {
                    c0741q3.m1446S(2129700024);
                    C1356d c1356d2 = C1353a.f4881m;
                    objM1438J6 = c0741q3.m1438J();
                    if (objM1438J6 == c0702z2) {
                        interfaceC0717e6 = interfaceC0717e5;
                        objM1438J6 = new C0525m(interfaceC0717e6, 1);
                        c0741q3.m1457b0(objM1438J6);
                    } else {
                        interfaceC0717e6 = interfaceC0717e5;
                    }
                    final InterfaceC0706a1 interfaceC0706a3 = interfaceC0706a1;
                    final long j12 = j7;
                    c0741q4 = c0741q;
                    AbstractC1065p.m1933b(c1356d2, 0L, (InterfaceC3202a) objM1438J6, null, AbstractC1197g.m2143b(-215876497, new InterfaceC3206e() { // from class: F2.n
                        @Override // p211v3.InterfaceC3206e
                        /* JADX INFO: renamed from: f */
                        public final Object mo63f(Object obj, Object obj2) {
                            C0741q c0741q5 = (C0741q) obj;
                            if ((((Integer) obj2).intValue() & 3) == 2 && c0741q5.m1429A()) {
                                c0741q5.m1442O();
                            } else {
                                float fFloatValue = ((Number) interfaceC0706a1M5489a.getValue()).floatValue();
                                InterfaceC0706a1 interfaceC0706a4 = interfaceC0706a3;
                                float fFloatValue2 = ((Number) interfaceC0706a4.getValue()).floatValue();
                                float fFloatValue3 = ((Number) interfaceC0706a4.getValue()).floatValue();
                                C1361i c1361i2 = C1361i.f4901a;
                                InterfaceC1364l interfaceC1364lM3298b = AbstractC1661a.m3298b(c1361i2, fFloatValue2, fFloatValue3, fFloatValue, null, 131064);
                                float f6 = 16;
                                InterfaceC1364l interfaceC1364lM3276b = AbstractC1650a.m3276b(AbstractC1656c.m3283d(interfaceC1364lM3298b, f6), AbstractC1570n.m2962b(3859944215L), AbstractC0004e.m3b(f6));
                                Object objM1438J7 = c0741q5.m1438J();
                                if (objM1438J7 == C0733m.f2959a) {
                                    objM1438J7 = new C0525m(interfaceC0717e6, 2);
                                    c0741q5.m1457b0(objM1438J7);
                                }
                                InterfaceC1364l interfaceC1364lM3283d = AbstractC1656c.m3283d(C2528a.m4936e(interfaceC1364lM3276b, (InterfaceC3202a) objM1438J7), 20);
                                InterfaceC2658x interfaceC2658xM5830e2 = AbstractC3225l.m5830e(C1353a.f4877i);
                                int i13 = c0741q5.f2999P;
                                InterfaceC0740p0 interfaceC0740p0M1472n4 = c0741q5.m1472n();
                                InterfaceC1364l interfaceC1364lM2429b4 = AbstractC1365m.m2429b(c0741q5, interfaceC1364lM3283d);
                                InterfaceC2773g.f9532h.getClass();
                                C2781k c2781k2 = C2771f.f9527b;
                                c0741q5.m1449V();
                                if (c0741q5.f2998O) {
                                    c0741q5.m1471m(c2781k2);
                                } else {
                                    c0741q5.m1463e0();
                                }
                                C2769e c2769e6 = C2771f.f9530e;
                                C0713d.m1376N(c0741q5, interfaceC2658xM5830e2, c2769e6);
                                C2769e c2769e7 = C2771f.f9529d;
                                C0713d.m1376N(c0741q5, interfaceC0740p0M1472n4, c2769e7);
                                C2769e c2769e8 = C2771f.f9531f;
                                if (c0741q5.f2998O || !AbstractC3284h.m5894a(c0741q5.m1438J(), Integer.valueOf(i13))) {
                                    AbstractC1489d.m2670t(i13, c0741q5, i13, c2769e8);
                                }
                                C2769e c2769e9 = C2771f.f9528c;
                                C0713d.m1376N(c0741q5, interfaceC1364lM2429b4, c2769e9);
                                C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4890v, c0741q5, 48);
                                int i14 = c0741q5.f2999P;
                                InterfaceC0740p0 interfaceC0740p0M1472n5 = c0741q5.m1472n();
                                InterfaceC1364l interfaceC1364lM2429b5 = AbstractC1365m.m2429b(c0741q5, c1361i2);
                                c0741q5.m1449V();
                                if (c0741q5.f2998O) {
                                    c0741q5.m1471m(c2781k2);
                                } else {
                                    c0741q5.m1463e0();
                                }
                                C0713d.m1376N(c0741q5, c3232sM5831a, c2769e6);
                                C0713d.m1376N(c0741q5, interfaceC0740p0M1472n5, c2769e7);
                                if (c0741q5.f2998O || !AbstractC3284h.m5894a(c0741q5.m1438J(), Integer.valueOf(i14))) {
                                    AbstractC1489d.m2670t(i14, c0741q5, i14, c2769e8);
                                }
                                C0713d.m1376N(c0741q5, interfaceC1364lM2429b5, c2769e9);
                                AbstractC0403l.m958a("BATTERY DIAGNOSTICS", null, j12, AbstractC1312d.m2390v(11), null, C0065l.f182p, null, AbstractC1312d.m2357C((float) 1.5d, 4294967296L), 0L, 0, false, 0, 0, null, c0741q5, 12782982, 0, 130898);
                                AbstractC2350m.m4573b(c0741q5, AbstractC1656c.m3281b(c1361i2, f6));
                                C0507d c0507d2 = c0497w.f2326c;
                                int i15 = c0507d2.f2353a;
                                boolean z7 = c0507d2.f2354b;
                                AbstractC3457a.m6036c("Level", i15 + "%", c0741q5, 6);
                                float f7 = c0507d2.f2355c;
                                AbstractC3457a.m6036c("Status", z7 ? "Charging" : "Discharging", c0741q5, 6);
                                if (!z7 || f7 <= 0.5f) {
                                    c0741q5.m1446S(1840032975);
                                } else {
                                    c0741q5.m1446S(1845513403);
                                    AbstractC3457a.m6036c("Charging Rate", String.format("%.1f W", Arrays.copyOf(new Object[]{Float.valueOf(f7)}, 1)), c0741q5, 6);
                                }
                                c0741q5.m1476r(false);
                                float f8 = c0507d2.f2356d;
                                AbstractC3457a.m6036c("Temperature", String.format("%.1f °C / %.1f °F", Arrays.copyOf(new Object[]{Float.valueOf(f8), Float.valueOf(((9.0f * f8) / 5.0f) + 32.0f)}, 2)), c0741q5, 6);
                                AbstractC3457a.m6036c("Voltage", String.format("%.2f V", Arrays.copyOf(new Object[]{Float.valueOf(c0507d2.f2357e / 1000.0f)}, 1)), c0741q5, 6);
                                AbstractC3457a.m6036c("Health", c0507d2.f2358f, c0741q5, 6);
                                c0741q5.m1476r(true);
                                c0741q5.m1476r(true);
                            }
                            return C2246m.f7694a;
                        }
                    }, c0741q3), c0741q4, 24966);
                } else {
                    c0741q4 = c0741q3;
                    c0741q4.m1446S(2125407051);
                }
                c0741q4.m1476r(z5);
                j10 = j9;
                interfaceC1364l5 = interfaceC1364l4;
            } else {
                c0741q4.m1442O();
                interfaceC1364l5 = interfaceC1364l2;
                j10 = j5;
            }
            c0752v0M1478t = c0741q4.m1478t();
            if (c0752v0M1478t != null) {
                c0752v0M1478t.f3053d = new InterfaceC3206e() { // from class: F2.o
                    @Override // p211v3.InterfaceC3206e
                    /* JADX INFO: renamed from: f */
                    public final Object mo63f(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        AbstractC3457a.m6034b(c0497w, interfaceC1364l5, j10, (C0741q) obj, C0713d.m1379Q(i4 | 1), i5);
                        return C2246m.f7694a;
                    }
                };
            }
        }
        i6 |= 48;
        interfaceC1364l2 = interfaceC1364l;
        i7 = i5 & 4;
        if (i7 != 0) {
            i6 |= 384;
            j5 = j4;
        } else {
            j5 = j4;
            if ((i4 & 384) == 0) {
                if (c0741q4.m1464f(j5)) {
                    i8 = 256;
                } else {
                    i8 = 128;
                }
                i6 |= i8;
            }
        }
        i9 = i6;
        if ((i9 & 147) == 146) {
            c1361i = C1361i.f4901a;
            if (i12 != 0) {
                interfaceC1364l3 = c1361i;
            } else {
                interfaceC1364l3 = interfaceC1364l2;
            }
            if (i7 != 0) {
                j6 = C1574r.f5399c;
            } else {
                j6 = j5;
            }
            jM2962b = AbstractC1570n.m2962b(4279206501L);
            objM1438J = c0741q4.m1438J();
            c0702z = C0733m.f2959a;
            if (objM1438J == c0702z) {
                objM1438J = C0713d.m1369G(Boolean.FALSE, c0702z3);
                c0741q4.m1457b0(objM1438J);
            }
            interfaceC0717e0 = (InterfaceC0717e0) objM1438J;
            objM1438J2 = c0741q4.m1438J();
            if (objM1438J2 == c0702z) {
                objM1438J2 = C0713d.m1369G(Boolean.FALSE, c0702z3);
                c0741q4.m1457b0(objM1438J2);
            }
            interfaceC0717e1 = (InterfaceC0717e0) objM1438J2;
            if (((Boolean) interfaceC0717e0.getValue()).booleanValue()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            C2869k0 c2869k0M5487n2 = AbstractC2854d.m5487n(220, 6, null);
            objM1438J3 = c0741q4.m1438J();
            if (objM1438J3 == c0702z) {
                objM1438J3 = new C0128o(6, interfaceC0717e1);
                c0741q4.m1457b0(objM1438J3);
            }
            interfaceC0706a1M5489a = AbstractC2860g.m5489a(f, c2869k0M5487n2, "statsAlpha", (InterfaceC3204c) objM1438J3, c0741q4, 27696, 4);
            c0741q2 = c0741q;
            interfaceC0706a1M5489a2 = AbstractC2860g.m5489a(((Boolean) interfaceC0717e0.getValue()).booleanValue() ? 1.0f : 0.88f, AbstractC2854d.m5487n(220, 6, null), "statsScale", null, c0741q2, 3120, 20);
            Boolean bool2 = (Boolean) interfaceC0717e0.getValue();
            bool2.getClass();
            objM1438J4 = c0741q2.m1438J();
            if (objM1438J4 == c0702z) {
                interfaceC0717e2 = interfaceC0717e0;
                objM1438J4 = new C0531p(interfaceC0717e2, interfaceC0717e1, null);
                c0741q2.m1457b0(objM1438J4);
            } else {
                interfaceC0717e2 = interfaceC0717e0;
            }
            C0713d.m1384d(c0741q2, bool2, (InterfaceC3206e) objM1438J4);
            InterfaceC1364l interfaceC1364lM4605d2 = AbstractC2360w.m4605d(AbstractC1650a.m3276b(AbstractC2686a.m5198m(AbstractC1649b.m3274a(interfaceC1364l3, AbstractC2854d.m5487n(250, 6, null)), AbstractC0004e.m2a()), C1574r.m2986b(0.18f, jM2962b), AbstractC1570n.f5392a), 1, C1574r.m2986b(0.35f, jM2962b), AbstractC0004e.m2a());
            objM1438J5 = c0741q2.m1438J();
            if (objM1438J5 == c0702z) {
                objM1438J5 = new C0525m(interfaceC0717e2, 0);
                c0741q2.m1457b0(objM1438J5);
            }
            InterfaceC1364l interfaceC1364lM4936e2 = C2528a.m4936e(interfaceC1364lM4605d2, (InterfaceC3202a) objM1438J5);
            InterfaceC2658x interfaceC2658xM5830e2 = AbstractC3225l.m5830e(C1353a.f4877i);
            i10 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n4 = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b4 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM4936e2);
            InterfaceC2773g.f9532h.getClass();
            c2781k = C2771f.f9527b;
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C2769e c2769e6 = C2771f.f9530e;
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e2, c2769e6);
            C2769e c2769e7 = C2771f.f9529d;
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n4, c2769e7);
            c2769e = C2771f.f9531f;
            if (c0741q2.f2998O) {
                interfaceC0706a1 = interfaceC0706a1M5489a2;
                if (!AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i10))) {
                }
                C2769e c2769e8 = C2771f.f9528c;
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b4, c2769e8);
                InterfaceC1364l interfaceC1364lM3284e3 = AbstractC1656c.m3284e(c1361i, 14, 8);
                C3211B c3211bM5813a3 = AbstractC3210A.m5813a(AbstractC3220g.f10938a, C1353a.f4887s, c0741q2, 48);
                i11 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n5 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b5 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3284e3);
                c0741q2.m1449V();
                interfaceC0717e3 = interfaceC0717e2;
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, c3211bM5813a3, c2769e6);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n5, c2769e7);
                if (c0741q2.f2998O) {
                    AbstractC1489d.m2670t(i11, c0741q2, i11, c2769e);
                } else {
                    AbstractC1489d.m2670t(i11, c0741q2, i11, c2769e);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b5, c2769e8);
                z4 = c0507d.f2354b;
                f4 = c0507d.f2355c;
                if (z4) {
                    c0741q2.m1446S(-470921457);
                    interfaceC0717e4 = interfaceC0717e1;
                    c0702z2 = c0702z;
                    interfaceC0717e5 = interfaceC0717e3;
                    f5 = f4;
                    interfaceC1364l4 = interfaceC1364l3;
                    z5 = false;
                    AbstractC0403l.m958a("⚡ ", null, jM2962b, AbstractC1312d.m2390v(14), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3462, 0, 131058);
                    j7 = jM2962b;
                    c0741q2 = c0741q;
                } else {
                    f5 = f4;
                    z5 = false;
                    j7 = jM2962b;
                    interfaceC0717e4 = interfaceC0717e1;
                    interfaceC1364l4 = interfaceC1364l3;
                    c0702z2 = c0702z;
                    interfaceC0717e5 = interfaceC0717e3;
                    c0741q2.m1446S(-474598367);
                }
                c0741q2.m1476r(z5);
                j8 = j6;
                AbstractC0403l.m958a(c0507d.f2353a + "%", null, j8, AbstractC1312d.m2390v(16), null, C0065l.f180n, null, 0L, 0L, 0, false, 0, 0, null, c0741q, (i9 & 896) | 199680, 0, 131026);
                if (c0507d.f2354b) {
                    j9 = j8;
                    c0741q3 = c0741q;
                    z6 = true;
                    c0741q3.m1446S(-474598367);
                } else {
                    j9 = j8;
                    c0741q3 = c0741q;
                    z6 = true;
                    c0741q3.m1446S(-474598367);
                }
                c0741q3.m1476r(z5);
                c0741q3.m1476r(z6);
                c0741q3.m1476r(z6);
                if (((Boolean) interfaceC0717e4.getValue()).booleanValue()) {
                    c0741q3.m1446S(2129700024);
                    C1356d c1356d3 = C1353a.f4881m;
                    objM1438J6 = c0741q3.m1438J();
                    if (objM1438J6 == c0702z2) {
                        interfaceC0717e6 = interfaceC0717e5;
                        objM1438J6 = new C0525m(interfaceC0717e6, 1);
                        c0741q3.m1457b0(objM1438J6);
                    } else {
                        interfaceC0717e6 = interfaceC0717e5;
                    }
                    final InterfaceC0706a1 interfaceC0706a4 = interfaceC0706a1;
                    final long j13 = j7;
                    c0741q4 = c0741q;
                    AbstractC1065p.m1933b(c1356d3, 0L, (InterfaceC3202a) objM1438J6, null, AbstractC1197g.m2143b(-215876497, new InterfaceC3206e() { // from class: F2.n
                        @Override // p211v3.InterfaceC3206e
                        /* JADX INFO: renamed from: f */
                        public final Object mo63f(Object obj, Object obj2) {
                            C0741q c0741q5 = (C0741q) obj;
                            if ((((Integer) obj2).intValue() & 3) == 2 && c0741q5.m1429A()) {
                                c0741q5.m1442O();
                            } else {
                                float fFloatValue = ((Number) interfaceC0706a1M5489a.getValue()).floatValue();
                                InterfaceC0706a1 interfaceC0706a5 = interfaceC0706a4;
                                float fFloatValue2 = ((Number) interfaceC0706a5.getValue()).floatValue();
                                float fFloatValue3 = ((Number) interfaceC0706a5.getValue()).floatValue();
                                C1361i c1361i2 = C1361i.f4901a;
                                InterfaceC1364l interfaceC1364lM3298b = AbstractC1661a.m3298b(c1361i2, fFloatValue2, fFloatValue3, fFloatValue, null, 131064);
                                float f6 = 16;
                                InterfaceC1364l interfaceC1364lM3276b = AbstractC1650a.m3276b(AbstractC1656c.m3283d(interfaceC1364lM3298b, f6), AbstractC1570n.m2962b(3859944215L), AbstractC0004e.m3b(f6));
                                Object objM1438J7 = c0741q5.m1438J();
                                if (objM1438J7 == C0733m.f2959a) {
                                    objM1438J7 = new C0525m(interfaceC0717e6, 2);
                                    c0741q5.m1457b0(objM1438J7);
                                }
                                InterfaceC1364l interfaceC1364lM3283d = AbstractC1656c.m3283d(C2528a.m4936e(interfaceC1364lM3276b, (InterfaceC3202a) objM1438J7), 20);
                                InterfaceC2658x interfaceC2658xM5830e3 = AbstractC3225l.m5830e(C1353a.f4877i);
                                int i13 = c0741q5.f2999P;
                                InterfaceC0740p0 interfaceC0740p0M1472n6 = c0741q5.m1472n();
                                InterfaceC1364l interfaceC1364lM2429b6 = AbstractC1365m.m2429b(c0741q5, interfaceC1364lM3283d);
                                InterfaceC2773g.f9532h.getClass();
                                C2781k c2781k2 = C2771f.f9527b;
                                c0741q5.m1449V();
                                if (c0741q5.f2998O) {
                                    c0741q5.m1471m(c2781k2);
                                } else {
                                    c0741q5.m1463e0();
                                }
                                C2769e c2769e9 = C2771f.f9530e;
                                C0713d.m1376N(c0741q5, interfaceC2658xM5830e3, c2769e9);
                                C2769e c2769e10 = C2771f.f9529d;
                                C0713d.m1376N(c0741q5, interfaceC0740p0M1472n6, c2769e10);
                                C2769e c2769e11 = C2771f.f9531f;
                                if (c0741q5.f2998O || !AbstractC3284h.m5894a(c0741q5.m1438J(), Integer.valueOf(i13))) {
                                    AbstractC1489d.m2670t(i13, c0741q5, i13, c2769e11);
                                }
                                C2769e c2769e12 = C2771f.f9528c;
                                C0713d.m1376N(c0741q5, interfaceC1364lM2429b6, c2769e12);
                                C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4890v, c0741q5, 48);
                                int i14 = c0741q5.f2999P;
                                InterfaceC0740p0 interfaceC0740p0M1472n7 = c0741q5.m1472n();
                                InterfaceC1364l interfaceC1364lM2429b7 = AbstractC1365m.m2429b(c0741q5, c1361i2);
                                c0741q5.m1449V();
                                if (c0741q5.f2998O) {
                                    c0741q5.m1471m(c2781k2);
                                } else {
                                    c0741q5.m1463e0();
                                }
                                C0713d.m1376N(c0741q5, c3232sM5831a, c2769e9);
                                C0713d.m1376N(c0741q5, interfaceC0740p0M1472n7, c2769e10);
                                if (c0741q5.f2998O || !AbstractC3284h.m5894a(c0741q5.m1438J(), Integer.valueOf(i14))) {
                                    AbstractC1489d.m2670t(i14, c0741q5, i14, c2769e11);
                                }
                                C0713d.m1376N(c0741q5, interfaceC1364lM2429b7, c2769e12);
                                AbstractC0403l.m958a("BATTERY DIAGNOSTICS", null, j13, AbstractC1312d.m2390v(11), null, C0065l.f182p, null, AbstractC1312d.m2357C((float) 1.5d, 4294967296L), 0L, 0, false, 0, 0, null, c0741q5, 12782982, 0, 130898);
                                AbstractC2350m.m4573b(c0741q5, AbstractC1656c.m3281b(c1361i2, f6));
                                C0507d c0507d2 = c0497w.f2326c;
                                int i15 = c0507d2.f2353a;
                                boolean z7 = c0507d2.f2354b;
                                AbstractC3457a.m6036c("Level", i15 + "%", c0741q5, 6);
                                float f7 = c0507d2.f2355c;
                                AbstractC3457a.m6036c("Status", z7 ? "Charging" : "Discharging", c0741q5, 6);
                                if (!z7 || f7 <= 0.5f) {
                                    c0741q5.m1446S(1840032975);
                                } else {
                                    c0741q5.m1446S(1845513403);
                                    AbstractC3457a.m6036c("Charging Rate", String.format("%.1f W", Arrays.copyOf(new Object[]{Float.valueOf(f7)}, 1)), c0741q5, 6);
                                }
                                c0741q5.m1476r(false);
                                float f8 = c0507d2.f2356d;
                                AbstractC3457a.m6036c("Temperature", String.format("%.1f °C / %.1f °F", Arrays.copyOf(new Object[]{Float.valueOf(f8), Float.valueOf(((9.0f * f8) / 5.0f) + 32.0f)}, 2)), c0741q5, 6);
                                AbstractC3457a.m6036c("Voltage", String.format("%.2f V", Arrays.copyOf(new Object[]{Float.valueOf(c0507d2.f2357e / 1000.0f)}, 1)), c0741q5, 6);
                                AbstractC3457a.m6036c("Health", c0507d2.f2358f, c0741q5, 6);
                                c0741q5.m1476r(true);
                                c0741q5.m1476r(true);
                            }
                            return C2246m.f7694a;
                        }
                    }, c0741q3), c0741q4, 24966);
                } else {
                    c0741q4 = c0741q3;
                    c0741q4.m1446S(2125407051);
                }
                c0741q4.m1476r(z5);
                j10 = j9;
                interfaceC1364l5 = interfaceC1364l4;
            } else {
                interfaceC0706a1 = interfaceC0706a1M5489a2;
            }
            AbstractC1489d.m2670t(i10, c0741q2, i10, c2769e);
            C2769e c2769e9 = C2771f.f9528c;
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b4, c2769e9);
            InterfaceC1364l interfaceC1364lM3284e4 = AbstractC1656c.m3284e(c1361i, 14, 8);
            C3211B c3211bM5813a4 = AbstractC3210A.m5813a(AbstractC3220g.f10938a, C1353a.f4887s, c0741q2, 48);
            i11 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n6 = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b6 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3284e4);
            c0741q2.m1449V();
            interfaceC0717e3 = interfaceC0717e2;
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, c3211bM5813a4, c2769e6);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n6, c2769e7);
            if (c0741q2.f2998O) {
                AbstractC1489d.m2670t(i11, c0741q2, i11, c2769e);
            } else {
                AbstractC1489d.m2670t(i11, c0741q2, i11, c2769e);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b6, c2769e9);
            z4 = c0507d.f2354b;
            f4 = c0507d.f2355c;
            if (z4) {
                c0741q2.m1446S(-470921457);
                interfaceC0717e4 = interfaceC0717e1;
                c0702z2 = c0702z;
                interfaceC0717e5 = interfaceC0717e3;
                f5 = f4;
                interfaceC1364l4 = interfaceC1364l3;
                z5 = false;
                AbstractC0403l.m958a("⚡ ", null, jM2962b, AbstractC1312d.m2390v(14), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3462, 0, 131058);
                j7 = jM2962b;
                c0741q2 = c0741q;
            } else {
                f5 = f4;
                z5 = false;
                j7 = jM2962b;
                interfaceC0717e4 = interfaceC0717e1;
                interfaceC1364l4 = interfaceC1364l3;
                c0702z2 = c0702z;
                interfaceC0717e5 = interfaceC0717e3;
                c0741q2.m1446S(-474598367);
            }
            c0741q2.m1476r(z5);
            j8 = j6;
            AbstractC0403l.m958a(c0507d.f2353a + "%", null, j8, AbstractC1312d.m2390v(16), null, C0065l.f180n, null, 0L, 0L, 0, false, 0, 0, null, c0741q, (i9 & 896) | 199680, 0, 131026);
            if (c0507d.f2354b) {
                j9 = j8;
                c0741q3 = c0741q;
                z6 = true;
                c0741q3.m1446S(-474598367);
            } else {
                j9 = j8;
                c0741q3 = c0741q;
                z6 = true;
                c0741q3.m1446S(-474598367);
            }
            c0741q3.m1476r(z5);
            c0741q3.m1476r(z6);
            c0741q3.m1476r(z6);
            if (((Boolean) interfaceC0717e4.getValue()).booleanValue()) {
                c0741q3.m1446S(2129700024);
                C1356d c1356d4 = C1353a.f4881m;
                objM1438J6 = c0741q3.m1438J();
                if (objM1438J6 == c0702z2) {
                    interfaceC0717e6 = interfaceC0717e5;
                    objM1438J6 = new C0525m(interfaceC0717e6, 1);
                    c0741q3.m1457b0(objM1438J6);
                } else {
                    interfaceC0717e6 = interfaceC0717e5;
                }
                final InterfaceC0706a1 interfaceC0706a5 = interfaceC0706a1;
                final long j14 = j7;
                c0741q4 = c0741q;
                AbstractC1065p.m1933b(c1356d4, 0L, (InterfaceC3202a) objM1438J6, null, AbstractC1197g.m2143b(-215876497, new InterfaceC3206e() { // from class: F2.n
                    @Override // p211v3.InterfaceC3206e
                    /* JADX INFO: renamed from: f */
                    public final Object mo63f(Object obj, Object obj2) {
                        C0741q c0741q5 = (C0741q) obj;
                        if ((((Integer) obj2).intValue() & 3) == 2 && c0741q5.m1429A()) {
                            c0741q5.m1442O();
                        } else {
                            float fFloatValue = ((Number) interfaceC0706a1M5489a.getValue()).floatValue();
                            InterfaceC0706a1 interfaceC0706a6 = interfaceC0706a5;
                            float fFloatValue2 = ((Number) interfaceC0706a6.getValue()).floatValue();
                            float fFloatValue3 = ((Number) interfaceC0706a6.getValue()).floatValue();
                            C1361i c1361i2 = C1361i.f4901a;
                            InterfaceC1364l interfaceC1364lM3298b = AbstractC1661a.m3298b(c1361i2, fFloatValue2, fFloatValue3, fFloatValue, null, 131064);
                            float f6 = 16;
                            InterfaceC1364l interfaceC1364lM3276b = AbstractC1650a.m3276b(AbstractC1656c.m3283d(interfaceC1364lM3298b, f6), AbstractC1570n.m2962b(3859944215L), AbstractC0004e.m3b(f6));
                            Object objM1438J7 = c0741q5.m1438J();
                            if (objM1438J7 == C0733m.f2959a) {
                                objM1438J7 = new C0525m(interfaceC0717e6, 2);
                                c0741q5.m1457b0(objM1438J7);
                            }
                            InterfaceC1364l interfaceC1364lM3283d = AbstractC1656c.m3283d(C2528a.m4936e(interfaceC1364lM3276b, (InterfaceC3202a) objM1438J7), 20);
                            InterfaceC2658x interfaceC2658xM5830e3 = AbstractC3225l.m5830e(C1353a.f4877i);
                            int i13 = c0741q5.f2999P;
                            InterfaceC0740p0 interfaceC0740p0M1472n7 = c0741q5.m1472n();
                            InterfaceC1364l interfaceC1364lM2429b7 = AbstractC1365m.m2429b(c0741q5, interfaceC1364lM3283d);
                            InterfaceC2773g.f9532h.getClass();
                            C2781k c2781k2 = C2771f.f9527b;
                            c0741q5.m1449V();
                            if (c0741q5.f2998O) {
                                c0741q5.m1471m(c2781k2);
                            } else {
                                c0741q5.m1463e0();
                            }
                            C2769e c2769e10 = C2771f.f9530e;
                            C0713d.m1376N(c0741q5, interfaceC2658xM5830e3, c2769e10);
                            C2769e c2769e11 = C2771f.f9529d;
                            C0713d.m1376N(c0741q5, interfaceC0740p0M1472n7, c2769e11);
                            C2769e c2769e12 = C2771f.f9531f;
                            if (c0741q5.f2998O || !AbstractC3284h.m5894a(c0741q5.m1438J(), Integer.valueOf(i13))) {
                                AbstractC1489d.m2670t(i13, c0741q5, i13, c2769e12);
                            }
                            C2769e c2769e13 = C2771f.f9528c;
                            C0713d.m1376N(c0741q5, interfaceC1364lM2429b7, c2769e13);
                            C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4890v, c0741q5, 48);
                            int i14 = c0741q5.f2999P;
                            InterfaceC0740p0 interfaceC0740p0M1472n8 = c0741q5.m1472n();
                            InterfaceC1364l interfaceC1364lM2429b8 = AbstractC1365m.m2429b(c0741q5, c1361i2);
                            c0741q5.m1449V();
                            if (c0741q5.f2998O) {
                                c0741q5.m1471m(c2781k2);
                            } else {
                                c0741q5.m1463e0();
                            }
                            C0713d.m1376N(c0741q5, c3232sM5831a, c2769e10);
                            C0713d.m1376N(c0741q5, interfaceC0740p0M1472n8, c2769e11);
                            if (c0741q5.f2998O || !AbstractC3284h.m5894a(c0741q5.m1438J(), Integer.valueOf(i14))) {
                                AbstractC1489d.m2670t(i14, c0741q5, i14, c2769e12);
                            }
                            C0713d.m1376N(c0741q5, interfaceC1364lM2429b8, c2769e13);
                            AbstractC0403l.m958a("BATTERY DIAGNOSTICS", null, j14, AbstractC1312d.m2390v(11), null, C0065l.f182p, null, AbstractC1312d.m2357C((float) 1.5d, 4294967296L), 0L, 0, false, 0, 0, null, c0741q5, 12782982, 0, 130898);
                            AbstractC2350m.m4573b(c0741q5, AbstractC1656c.m3281b(c1361i2, f6));
                            C0507d c0507d2 = c0497w.f2326c;
                            int i15 = c0507d2.f2353a;
                            boolean z7 = c0507d2.f2354b;
                            AbstractC3457a.m6036c("Level", i15 + "%", c0741q5, 6);
                            float f7 = c0507d2.f2355c;
                            AbstractC3457a.m6036c("Status", z7 ? "Charging" : "Discharging", c0741q5, 6);
                            if (!z7 || f7 <= 0.5f) {
                                c0741q5.m1446S(1840032975);
                            } else {
                                c0741q5.m1446S(1845513403);
                                AbstractC3457a.m6036c("Charging Rate", String.format("%.1f W", Arrays.copyOf(new Object[]{Float.valueOf(f7)}, 1)), c0741q5, 6);
                            }
                            c0741q5.m1476r(false);
                            float f8 = c0507d2.f2356d;
                            AbstractC3457a.m6036c("Temperature", String.format("%.1f °C / %.1f °F", Arrays.copyOf(new Object[]{Float.valueOf(f8), Float.valueOf(((9.0f * f8) / 5.0f) + 32.0f)}, 2)), c0741q5, 6);
                            AbstractC3457a.m6036c("Voltage", String.format("%.2f V", Arrays.copyOf(new Object[]{Float.valueOf(c0507d2.f2357e / 1000.0f)}, 1)), c0741q5, 6);
                            AbstractC3457a.m6036c("Health", c0507d2.f2358f, c0741q5, 6);
                            c0741q5.m1476r(true);
                            c0741q5.m1476r(true);
                        }
                        return C2246m.f7694a;
                    }
                }, c0741q3), c0741q4, 24966);
            } else {
                c0741q4 = c0741q3;
                c0741q4.m1446S(2125407051);
            }
            c0741q4.m1476r(z5);
            j10 = j9;
            interfaceC1364l5 = interfaceC1364l4;
        } else {
            c1361i = C1361i.f4901a;
            if (i12 != 0) {
                interfaceC1364l3 = c1361i;
            } else {
                interfaceC1364l3 = interfaceC1364l2;
            }
            if (i7 != 0) {
                j6 = C1574r.f5399c;
            } else {
                j6 = j5;
            }
            jM2962b = AbstractC1570n.m2962b(4279206501L);
            objM1438J = c0741q4.m1438J();
            c0702z = C0733m.f2959a;
            if (objM1438J == c0702z) {
                objM1438J = C0713d.m1369G(Boolean.FALSE, c0702z3);
                c0741q4.m1457b0(objM1438J);
            }
            interfaceC0717e0 = (InterfaceC0717e0) objM1438J;
            objM1438J2 = c0741q4.m1438J();
            if (objM1438J2 == c0702z) {
                objM1438J2 = C0713d.m1369G(Boolean.FALSE, c0702z3);
                c0741q4.m1457b0(objM1438J2);
            }
            interfaceC0717e1 = (InterfaceC0717e0) objM1438J2;
            if (((Boolean) interfaceC0717e0.getValue()).booleanValue()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            C2869k0 c2869k0M5487n3 = AbstractC2854d.m5487n(220, 6, null);
            objM1438J3 = c0741q4.m1438J();
            if (objM1438J3 == c0702z) {
                objM1438J3 = new C0128o(6, interfaceC0717e1);
                c0741q4.m1457b0(objM1438J3);
            }
            interfaceC0706a1M5489a = AbstractC2860g.m5489a(f, c2869k0M5487n3, "statsAlpha", (InterfaceC3204c) objM1438J3, c0741q4, 27696, 4);
            c0741q2 = c0741q;
            interfaceC0706a1M5489a2 = AbstractC2860g.m5489a(((Boolean) interfaceC0717e0.getValue()).booleanValue() ? 1.0f : 0.88f, AbstractC2854d.m5487n(220, 6, null), "statsScale", null, c0741q2, 3120, 20);
            Boolean bool3 = (Boolean) interfaceC0717e0.getValue();
            bool3.getClass();
            objM1438J4 = c0741q2.m1438J();
            if (objM1438J4 == c0702z) {
                interfaceC0717e2 = interfaceC0717e0;
                objM1438J4 = new C0531p(interfaceC0717e2, interfaceC0717e1, null);
                c0741q2.m1457b0(objM1438J4);
            } else {
                interfaceC0717e2 = interfaceC0717e0;
            }
            C0713d.m1384d(c0741q2, bool3, (InterfaceC3206e) objM1438J4);
            InterfaceC1364l interfaceC1364lM4605d3 = AbstractC2360w.m4605d(AbstractC1650a.m3276b(AbstractC2686a.m5198m(AbstractC1649b.m3274a(interfaceC1364l3, AbstractC2854d.m5487n(250, 6, null)), AbstractC0004e.m2a()), C1574r.m2986b(0.18f, jM2962b), AbstractC1570n.f5392a), 1, C1574r.m2986b(0.35f, jM2962b), AbstractC0004e.m2a());
            objM1438J5 = c0741q2.m1438J();
            if (objM1438J5 == c0702z) {
                objM1438J5 = new C0525m(interfaceC0717e2, 0);
                c0741q2.m1457b0(objM1438J5);
            }
            InterfaceC1364l interfaceC1364lM4936e3 = C2528a.m4936e(interfaceC1364lM4605d3, (InterfaceC3202a) objM1438J5);
            InterfaceC2658x interfaceC2658xM5830e3 = AbstractC3225l.m5830e(C1353a.f4877i);
            i10 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n7 = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b7 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM4936e3);
            InterfaceC2773g.f9532h.getClass();
            c2781k = C2771f.f9527b;
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C2769e c2769e10 = C2771f.f9530e;
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e3, c2769e10);
            C2769e c2769e11 = C2771f.f9529d;
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n7, c2769e11);
            c2769e = C2771f.f9531f;
            if (c0741q2.f2998O) {
                interfaceC0706a1 = interfaceC0706a1M5489a2;
                if (!AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i10))) {
                }
                C2769e c2769e12 = C2771f.f9528c;
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b7, c2769e12);
                InterfaceC1364l interfaceC1364lM3284e5 = AbstractC1656c.m3284e(c1361i, 14, 8);
                C3211B c3211bM5813a5 = AbstractC3210A.m5813a(AbstractC3220g.f10938a, C1353a.f4887s, c0741q2, 48);
                i11 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n8 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b8 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3284e5);
                c0741q2.m1449V();
                interfaceC0717e3 = interfaceC0717e2;
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, c3211bM5813a5, c2769e10);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n8, c2769e11);
                if (c0741q2.f2998O) {
                    AbstractC1489d.m2670t(i11, c0741q2, i11, c2769e);
                } else {
                    AbstractC1489d.m2670t(i11, c0741q2, i11, c2769e);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b8, c2769e12);
                z4 = c0507d.f2354b;
                f4 = c0507d.f2355c;
                if (z4) {
                    c0741q2.m1446S(-470921457);
                    interfaceC0717e4 = interfaceC0717e1;
                    c0702z2 = c0702z;
                    interfaceC0717e5 = interfaceC0717e3;
                    f5 = f4;
                    interfaceC1364l4 = interfaceC1364l3;
                    z5 = false;
                    AbstractC0403l.m958a("⚡ ", null, jM2962b, AbstractC1312d.m2390v(14), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3462, 0, 131058);
                    j7 = jM2962b;
                    c0741q2 = c0741q;
                } else {
                    f5 = f4;
                    z5 = false;
                    j7 = jM2962b;
                    interfaceC0717e4 = interfaceC0717e1;
                    interfaceC1364l4 = interfaceC1364l3;
                    c0702z2 = c0702z;
                    interfaceC0717e5 = interfaceC0717e3;
                    c0741q2.m1446S(-474598367);
                }
                c0741q2.m1476r(z5);
                j8 = j6;
                AbstractC0403l.m958a(c0507d.f2353a + "%", null, j8, AbstractC1312d.m2390v(16), null, C0065l.f180n, null, 0L, 0L, 0, false, 0, 0, null, c0741q, (i9 & 896) | 199680, 0, 131026);
                if (c0507d.f2354b) {
                    j9 = j8;
                    c0741q3 = c0741q;
                    z6 = true;
                    c0741q3.m1446S(-474598367);
                } else {
                    j9 = j8;
                    c0741q3 = c0741q;
                    z6 = true;
                    c0741q3.m1446S(-474598367);
                }
                c0741q3.m1476r(z5);
                c0741q3.m1476r(z6);
                c0741q3.m1476r(z6);
                if (((Boolean) interfaceC0717e4.getValue()).booleanValue()) {
                    c0741q3.m1446S(2129700024);
                    C1356d c1356d5 = C1353a.f4881m;
                    objM1438J6 = c0741q3.m1438J();
                    if (objM1438J6 == c0702z2) {
                        interfaceC0717e6 = interfaceC0717e5;
                        objM1438J6 = new C0525m(interfaceC0717e6, 1);
                        c0741q3.m1457b0(objM1438J6);
                    } else {
                        interfaceC0717e6 = interfaceC0717e5;
                    }
                    final InterfaceC0706a1 interfaceC0706a6 = interfaceC0706a1;
                    final long j15 = j7;
                    c0741q4 = c0741q;
                    AbstractC1065p.m1933b(c1356d5, 0L, (InterfaceC3202a) objM1438J6, null, AbstractC1197g.m2143b(-215876497, new InterfaceC3206e() { // from class: F2.n
                        @Override // p211v3.InterfaceC3206e
                        /* JADX INFO: renamed from: f */
                        public final Object mo63f(Object obj, Object obj2) {
                            C0741q c0741q5 = (C0741q) obj;
                            if ((((Integer) obj2).intValue() & 3) == 2 && c0741q5.m1429A()) {
                                c0741q5.m1442O();
                            } else {
                                float fFloatValue = ((Number) interfaceC0706a1M5489a.getValue()).floatValue();
                                InterfaceC0706a1 interfaceC0706a7 = interfaceC0706a6;
                                float fFloatValue2 = ((Number) interfaceC0706a7.getValue()).floatValue();
                                float fFloatValue3 = ((Number) interfaceC0706a7.getValue()).floatValue();
                                C1361i c1361i2 = C1361i.f4901a;
                                InterfaceC1364l interfaceC1364lM3298b = AbstractC1661a.m3298b(c1361i2, fFloatValue2, fFloatValue3, fFloatValue, null, 131064);
                                float f6 = 16;
                                InterfaceC1364l interfaceC1364lM3276b = AbstractC1650a.m3276b(AbstractC1656c.m3283d(interfaceC1364lM3298b, f6), AbstractC1570n.m2962b(3859944215L), AbstractC0004e.m3b(f6));
                                Object objM1438J7 = c0741q5.m1438J();
                                if (objM1438J7 == C0733m.f2959a) {
                                    objM1438J7 = new C0525m(interfaceC0717e6, 2);
                                    c0741q5.m1457b0(objM1438J7);
                                }
                                InterfaceC1364l interfaceC1364lM3283d = AbstractC1656c.m3283d(C2528a.m4936e(interfaceC1364lM3276b, (InterfaceC3202a) objM1438J7), 20);
                                InterfaceC2658x interfaceC2658xM5830e4 = AbstractC3225l.m5830e(C1353a.f4877i);
                                int i13 = c0741q5.f2999P;
                                InterfaceC0740p0 interfaceC0740p0M1472n9 = c0741q5.m1472n();
                                InterfaceC1364l interfaceC1364lM2429b9 = AbstractC1365m.m2429b(c0741q5, interfaceC1364lM3283d);
                                InterfaceC2773g.f9532h.getClass();
                                C2781k c2781k2 = C2771f.f9527b;
                                c0741q5.m1449V();
                                if (c0741q5.f2998O) {
                                    c0741q5.m1471m(c2781k2);
                                } else {
                                    c0741q5.m1463e0();
                                }
                                C2769e c2769e13 = C2771f.f9530e;
                                C0713d.m1376N(c0741q5, interfaceC2658xM5830e4, c2769e13);
                                C2769e c2769e14 = C2771f.f9529d;
                                C0713d.m1376N(c0741q5, interfaceC0740p0M1472n9, c2769e14);
                                C2769e c2769e15 = C2771f.f9531f;
                                if (c0741q5.f2998O || !AbstractC3284h.m5894a(c0741q5.m1438J(), Integer.valueOf(i13))) {
                                    AbstractC1489d.m2670t(i13, c0741q5, i13, c2769e15);
                                }
                                C2769e c2769e16 = C2771f.f9528c;
                                C0713d.m1376N(c0741q5, interfaceC1364lM2429b9, c2769e16);
                                C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4890v, c0741q5, 48);
                                int i14 = c0741q5.f2999P;
                                InterfaceC0740p0 interfaceC0740p0M1472n10 = c0741q5.m1472n();
                                InterfaceC1364l interfaceC1364lM2429b10 = AbstractC1365m.m2429b(c0741q5, c1361i2);
                                c0741q5.m1449V();
                                if (c0741q5.f2998O) {
                                    c0741q5.m1471m(c2781k2);
                                } else {
                                    c0741q5.m1463e0();
                                }
                                C0713d.m1376N(c0741q5, c3232sM5831a, c2769e13);
                                C0713d.m1376N(c0741q5, interfaceC0740p0M1472n10, c2769e14);
                                if (c0741q5.f2998O || !AbstractC3284h.m5894a(c0741q5.m1438J(), Integer.valueOf(i14))) {
                                    AbstractC1489d.m2670t(i14, c0741q5, i14, c2769e15);
                                }
                                C0713d.m1376N(c0741q5, interfaceC1364lM2429b10, c2769e16);
                                AbstractC0403l.m958a("BATTERY DIAGNOSTICS", null, j15, AbstractC1312d.m2390v(11), null, C0065l.f182p, null, AbstractC1312d.m2357C((float) 1.5d, 4294967296L), 0L, 0, false, 0, 0, null, c0741q5, 12782982, 0, 130898);
                                AbstractC2350m.m4573b(c0741q5, AbstractC1656c.m3281b(c1361i2, f6));
                                C0507d c0507d2 = c0497w.f2326c;
                                int i15 = c0507d2.f2353a;
                                boolean z7 = c0507d2.f2354b;
                                AbstractC3457a.m6036c("Level", i15 + "%", c0741q5, 6);
                                float f7 = c0507d2.f2355c;
                                AbstractC3457a.m6036c("Status", z7 ? "Charging" : "Discharging", c0741q5, 6);
                                if (!z7 || f7 <= 0.5f) {
                                    c0741q5.m1446S(1840032975);
                                } else {
                                    c0741q5.m1446S(1845513403);
                                    AbstractC3457a.m6036c("Charging Rate", String.format("%.1f W", Arrays.copyOf(new Object[]{Float.valueOf(f7)}, 1)), c0741q5, 6);
                                }
                                c0741q5.m1476r(false);
                                float f8 = c0507d2.f2356d;
                                AbstractC3457a.m6036c("Temperature", String.format("%.1f °C / %.1f °F", Arrays.copyOf(new Object[]{Float.valueOf(f8), Float.valueOf(((9.0f * f8) / 5.0f) + 32.0f)}, 2)), c0741q5, 6);
                                AbstractC3457a.m6036c("Voltage", String.format("%.2f V", Arrays.copyOf(new Object[]{Float.valueOf(c0507d2.f2357e / 1000.0f)}, 1)), c0741q5, 6);
                                AbstractC3457a.m6036c("Health", c0507d2.f2358f, c0741q5, 6);
                                c0741q5.m1476r(true);
                                c0741q5.m1476r(true);
                            }
                            return C2246m.f7694a;
                        }
                    }, c0741q3), c0741q4, 24966);
                } else {
                    c0741q4 = c0741q3;
                    c0741q4.m1446S(2125407051);
                }
                c0741q4.m1476r(z5);
                j10 = j9;
                interfaceC1364l5 = interfaceC1364l4;
            } else {
                interfaceC0706a1 = interfaceC0706a1M5489a2;
            }
            AbstractC1489d.m2670t(i10, c0741q2, i10, c2769e);
            C2769e c2769e13 = C2771f.f9528c;
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b7, c2769e13);
            InterfaceC1364l interfaceC1364lM3284e6 = AbstractC1656c.m3284e(c1361i, 14, 8);
            C3211B c3211bM5813a6 = AbstractC3210A.m5813a(AbstractC3220g.f10938a, C1353a.f4887s, c0741q2, 48);
            i11 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n9 = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b9 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3284e6);
            c0741q2.m1449V();
            interfaceC0717e3 = interfaceC0717e2;
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, c3211bM5813a6, c2769e10);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n9, c2769e11);
            if (c0741q2.f2998O) {
                AbstractC1489d.m2670t(i11, c0741q2, i11, c2769e);
            } else {
                AbstractC1489d.m2670t(i11, c0741q2, i11, c2769e);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b9, c2769e13);
            z4 = c0507d.f2354b;
            f4 = c0507d.f2355c;
            if (z4) {
                c0741q2.m1446S(-470921457);
                interfaceC0717e4 = interfaceC0717e1;
                c0702z2 = c0702z;
                interfaceC0717e5 = interfaceC0717e3;
                f5 = f4;
                interfaceC1364l4 = interfaceC1364l3;
                z5 = false;
                AbstractC0403l.m958a("⚡ ", null, jM2962b, AbstractC1312d.m2390v(14), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3462, 0, 131058);
                j7 = jM2962b;
                c0741q2 = c0741q;
            } else {
                f5 = f4;
                z5 = false;
                j7 = jM2962b;
                interfaceC0717e4 = interfaceC0717e1;
                interfaceC1364l4 = interfaceC1364l3;
                c0702z2 = c0702z;
                interfaceC0717e5 = interfaceC0717e3;
                c0741q2.m1446S(-474598367);
            }
            c0741q2.m1476r(z5);
            j8 = j6;
            AbstractC0403l.m958a(c0507d.f2353a + "%", null, j8, AbstractC1312d.m2390v(16), null, C0065l.f180n, null, 0L, 0L, 0, false, 0, 0, null, c0741q, (i9 & 896) | 199680, 0, 131026);
            if (c0507d.f2354b) {
                j9 = j8;
                c0741q3 = c0741q;
                z6 = true;
                c0741q3.m1446S(-474598367);
            } else {
                j9 = j8;
                c0741q3 = c0741q;
                z6 = true;
                c0741q3.m1446S(-474598367);
            }
            c0741q3.m1476r(z5);
            c0741q3.m1476r(z6);
            c0741q3.m1476r(z6);
            if (((Boolean) interfaceC0717e4.getValue()).booleanValue()) {
                c0741q3.m1446S(2129700024);
                C1356d c1356d6 = C1353a.f4881m;
                objM1438J6 = c0741q3.m1438J();
                if (objM1438J6 == c0702z2) {
                    interfaceC0717e6 = interfaceC0717e5;
                    objM1438J6 = new C0525m(interfaceC0717e6, 1);
                    c0741q3.m1457b0(objM1438J6);
                } else {
                    interfaceC0717e6 = interfaceC0717e5;
                }
                final InterfaceC0706a1 interfaceC0706a7 = interfaceC0706a1;
                final long j16 = j7;
                c0741q4 = c0741q;
                AbstractC1065p.m1933b(c1356d6, 0L, (InterfaceC3202a) objM1438J6, null, AbstractC1197g.m2143b(-215876497, new InterfaceC3206e() { // from class: F2.n
                    @Override // p211v3.InterfaceC3206e
                    /* JADX INFO: renamed from: f */
                    public final Object mo63f(Object obj, Object obj2) {
                        C0741q c0741q5 = (C0741q) obj;
                        if ((((Integer) obj2).intValue() & 3) == 2 && c0741q5.m1429A()) {
                            c0741q5.m1442O();
                        } else {
                            float fFloatValue = ((Number) interfaceC0706a1M5489a.getValue()).floatValue();
                            InterfaceC0706a1 interfaceC0706a8 = interfaceC0706a7;
                            float fFloatValue2 = ((Number) interfaceC0706a8.getValue()).floatValue();
                            float fFloatValue3 = ((Number) interfaceC0706a8.getValue()).floatValue();
                            C1361i c1361i2 = C1361i.f4901a;
                            InterfaceC1364l interfaceC1364lM3298b = AbstractC1661a.m3298b(c1361i2, fFloatValue2, fFloatValue3, fFloatValue, null, 131064);
                            float f6 = 16;
                            InterfaceC1364l interfaceC1364lM3276b = AbstractC1650a.m3276b(AbstractC1656c.m3283d(interfaceC1364lM3298b, f6), AbstractC1570n.m2962b(3859944215L), AbstractC0004e.m3b(f6));
                            Object objM1438J7 = c0741q5.m1438J();
                            if (objM1438J7 == C0733m.f2959a) {
                                objM1438J7 = new C0525m(interfaceC0717e6, 2);
                                c0741q5.m1457b0(objM1438J7);
                            }
                            InterfaceC1364l interfaceC1364lM3283d = AbstractC1656c.m3283d(C2528a.m4936e(interfaceC1364lM3276b, (InterfaceC3202a) objM1438J7), 20);
                            InterfaceC2658x interfaceC2658xM5830e4 = AbstractC3225l.m5830e(C1353a.f4877i);
                            int i13 = c0741q5.f2999P;
                            InterfaceC0740p0 interfaceC0740p0M1472n10 = c0741q5.m1472n();
                            InterfaceC1364l interfaceC1364lM2429b10 = AbstractC1365m.m2429b(c0741q5, interfaceC1364lM3283d);
                            InterfaceC2773g.f9532h.getClass();
                            C2781k c2781k2 = C2771f.f9527b;
                            c0741q5.m1449V();
                            if (c0741q5.f2998O) {
                                c0741q5.m1471m(c2781k2);
                            } else {
                                c0741q5.m1463e0();
                            }
                            C2769e c2769e14 = C2771f.f9530e;
                            C0713d.m1376N(c0741q5, interfaceC2658xM5830e4, c2769e14);
                            C2769e c2769e15 = C2771f.f9529d;
                            C0713d.m1376N(c0741q5, interfaceC0740p0M1472n10, c2769e15);
                            C2769e c2769e16 = C2771f.f9531f;
                            if (c0741q5.f2998O || !AbstractC3284h.m5894a(c0741q5.m1438J(), Integer.valueOf(i13))) {
                                AbstractC1489d.m2670t(i13, c0741q5, i13, c2769e16);
                            }
                            C2769e c2769e17 = C2771f.f9528c;
                            C0713d.m1376N(c0741q5, interfaceC1364lM2429b10, c2769e17);
                            C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4890v, c0741q5, 48);
                            int i14 = c0741q5.f2999P;
                            InterfaceC0740p0 interfaceC0740p0M1472n11 = c0741q5.m1472n();
                            InterfaceC1364l interfaceC1364lM2429b11 = AbstractC1365m.m2429b(c0741q5, c1361i2);
                            c0741q5.m1449V();
                            if (c0741q5.f2998O) {
                                c0741q5.m1471m(c2781k2);
                            } else {
                                c0741q5.m1463e0();
                            }
                            C0713d.m1376N(c0741q5, c3232sM5831a, c2769e14);
                            C0713d.m1376N(c0741q5, interfaceC0740p0M1472n11, c2769e15);
                            if (c0741q5.f2998O || !AbstractC3284h.m5894a(c0741q5.m1438J(), Integer.valueOf(i14))) {
                                AbstractC1489d.m2670t(i14, c0741q5, i14, c2769e16);
                            }
                            C0713d.m1376N(c0741q5, interfaceC1364lM2429b11, c2769e17);
                            AbstractC0403l.m958a("BATTERY DIAGNOSTICS", null, j16, AbstractC1312d.m2390v(11), null, C0065l.f182p, null, AbstractC1312d.m2357C((float) 1.5d, 4294967296L), 0L, 0, false, 0, 0, null, c0741q5, 12782982, 0, 130898);
                            AbstractC2350m.m4573b(c0741q5, AbstractC1656c.m3281b(c1361i2, f6));
                            C0507d c0507d2 = c0497w.f2326c;
                            int i15 = c0507d2.f2353a;
                            boolean z7 = c0507d2.f2354b;
                            AbstractC3457a.m6036c("Level", i15 + "%", c0741q5, 6);
                            float f7 = c0507d2.f2355c;
                            AbstractC3457a.m6036c("Status", z7 ? "Charging" : "Discharging", c0741q5, 6);
                            if (!z7 || f7 <= 0.5f) {
                                c0741q5.m1446S(1840032975);
                            } else {
                                c0741q5.m1446S(1845513403);
                                AbstractC3457a.m6036c("Charging Rate", String.format("%.1f W", Arrays.copyOf(new Object[]{Float.valueOf(f7)}, 1)), c0741q5, 6);
                            }
                            c0741q5.m1476r(false);
                            float f8 = c0507d2.f2356d;
                            AbstractC3457a.m6036c("Temperature", String.format("%.1f °C / %.1f °F", Arrays.copyOf(new Object[]{Float.valueOf(f8), Float.valueOf(((9.0f * f8) / 5.0f) + 32.0f)}, 2)), c0741q5, 6);
                            AbstractC3457a.m6036c("Voltage", String.format("%.2f V", Arrays.copyOf(new Object[]{Float.valueOf(c0507d2.f2357e / 1000.0f)}, 1)), c0741q5, 6);
                            AbstractC3457a.m6036c("Health", c0507d2.f2358f, c0741q5, 6);
                            c0741q5.m1476r(true);
                            c0741q5.m1476r(true);
                        }
                        return C2246m.f7694a;
                    }
                }, c0741q3), c0741q4, 24966);
            } else {
                c0741q4 = c0741q3;
                c0741q4.m1446S(2125407051);
            }
            c0741q4.m1476r(z5);
            j10 = j9;
            interfaceC1364l5 = interfaceC1364l4;
        }
        c0752v0M1478t = c0741q4.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new InterfaceC3206e() { // from class: F2.o
                @Override // p211v3.InterfaceC3206e
                /* JADX INFO: renamed from: f */
                public final Object mo63f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    AbstractC3457a.m6034b(c0497w, interfaceC1364l5, j10, (C0741q) obj, C0713d.m1379Q(i4 | 1), i5);
                    return C2246m.f7694a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b0 */
    public static int m6035b0(byte[] bArr, int i4) {
        int i5 = bArr[i4] & 255;
        int i6 = bArr[i4 + 1] & 255;
        int i7 = bArr[i4 + 2] & 255;
        return ((bArr[i4 + 3] & 255) << 24) | (i6 << 8) | i5 | (i7 << 16);
    }

    /* JADX INFO: renamed from: c */
    public static final void m6036c(String str, String str2, C0741q c0741q, int i4) {
        C0741q c0741q2 = c0741q;
        c0741q2.m1447T(259488927);
        int i5 = i4 | (c0741q2.m1465g(str2) ? 32 : 16);
        if ((i5 & 19) == 18 && c0741q2.m1429A()) {
            c0741q2.m1442O();
        } else {
            InterfaceC1364l interfaceC1364lM3285f = AbstractC1656c.m3285f(AbstractC1656c.m3289j(220), 0.0f, 6, 1);
            C3211B c3211bM5813a = AbstractC3210A.m5813a(AbstractC3220g.f10941d, C1353a.f4886r, c0741q2, 6);
            int i6 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3285f);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, c3211bM5813a, C2771f.f9530e);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, C2771f.f9529d);
            C2769e c2769e = C2771f.f9531f;
            if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i6))) {
                AbstractC1489d.m2670t(i6, c0741q2, i6, c2769e);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b, C2771f.f9528c);
            long j4 = C1574r.f5399c;
            AbstractC0403l.m958a(str, null, C1574r.m2986b(0.5f, j4), AbstractC1312d.m2390v(13), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q2, 3462, 0, 131058);
            AbstractC0403l.m958a(str2, null, j4, AbstractC1312d.m2390v(13), null, C0065l.f181o, null, 0L, 0L, 0, false, 0, 0, null, c0741q, ((i5 >> 3) & 14) | 200064, 0, 131026);
            c0741q2 = c0741q;
            c0741q2.m1476r(true);
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0162B0(i4, 1, str, str2);
        }
    }

    /* JADX INFO: renamed from: c0 */
    public static int m6037c0(InterfaceC1904R0 interfaceC1904R0, int i4, byte[] bArr, int i5, int i6, InterfaceC1997z0 interfaceC1997z0, C1952k0 c1952k0) throws C1867C0 {
        AbstractC1985v0 abstractC1985v0Mo3853e = interfaceC1904R0.mo3853e();
        InterfaceC1904R0 interfaceC1904R1 = interfaceC1904R0;
        byte[] bArr2 = bArr;
        int i7 = i6;
        C1952k0 c1952k1 = c1952k0;
        int iM6053k0 = m6053k0(abstractC1985v0Mo3853e, interfaceC1904R1, bArr2, i5, i7, c1952k1);
        interfaceC1904R1.mo3849a(abstractC1985v0Mo3853e);
        c1952k1.f6660c = abstractC1985v0Mo3853e;
        interfaceC1997z0.add(abstractC1985v0Mo3853e);
        while (iM6053k0 < i7) {
            C1952k0 c1952k2 = c1952k1;
            int i8 = i7;
            int iM6043f0 = m6043f0(bArr2, iM6053k0, c1952k2);
            if (i4 != c1952k2.f6658a) {
                break;
            }
            byte[] bArr3 = bArr2;
            InterfaceC1904R0 interfaceC1904R2 = interfaceC1904R1;
            AbstractC1985v0 abstractC1985v0Mo3853e2 = interfaceC1904R2.mo3853e();
            iM6053k0 = m6053k0(abstractC1985v0Mo3853e2, interfaceC1904R2, bArr3, iM6043f0, i8, c1952k2);
            interfaceC1904R1 = interfaceC1904R2;
            bArr2 = bArr3;
            i7 = i8;
            c1952k1 = c1952k2;
            interfaceC1904R1.mo3849a(abstractC1985v0Mo3853e2);
            c1952k1.f6660c = abstractC1985v0Mo3853e2;
            interfaceC1997z0.add(abstractC1985v0Mo3853e2);
        }
        return iM6053k0;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0128  */
    /* JADX WARN: Code duplicated, block: B:45:0x0167  */
    /* JADX WARN: Code duplicated, block: B:46:0x016b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0186  */
    /* JADX WARN: Code duplicated, block: B:54:0x020a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0215  */
    /* JADX WARN: Instruction removed from duplicated block: B:55:0x0215, please report this as an issue */
    /* JADX INFO: renamed from: d */
    public static final void m6038d(C0497W c0497w, InterfaceC1364l interfaceC1364l, C0741q c0741q, int i4) {
        int i5;
        C2769e c2769e;
        boolean zM1467i;
        Object objM1438J;
        int i6;
        C0482H0 c0482h0;
        InterfaceC1364l interfaceC1364l2;
        C0497W c0497w2 = c0497w;
        C0741q c0741q2 = c0741q;
        Calendar calendar = c0497w2.f2324a;
        c0741q2.m1447T(-899742047);
        if ((i4 & 6) == 0) {
            i5 = i4 | (c0741q2.m1467i(c0497w2) ? 4 : 2);
        } else {
            i5 = i4;
        }
        int i7 = i5 | 48;
        if ((i7 & 19) == 18 && c0741q2.m1429A()) {
            c0741q2.m1442O();
            interfaceC1364l2 = interfaceC1364l;
        } else {
            final C0724h0 c0724h0M6018M = m6018M(c0741q2);
            final float f = (calendar.get(13) + (calendar.get(12) * 60)) / 3600.0f;
            Object objM1438J2 = c0741q2.m1438J();
            C0702Z c0702z = C0733m.f2959a;
            if (objM1438J2 == c0702z) {
                objM1438J2 = AbstractC2854d.m5474a();
                c0741q2.m1457b0(objM1438J2);
            }
            final C2852c c2852c = (C2852c) objM1438J2;
            int i8 = calendar.get(11);
            Object objM1438J3 = c0741q2.m1438J();
            if (objM1438J3 == c0702z) {
                objM1438J3 = C0713d.m1368F(i8);
                c0741q2.m1457b0(objM1438J3);
            }
            C0726i0 c0726i0 = (C0726i0) objM1438J3;
            Integer numValueOf = Integer.valueOf(i8);
            boolean zM1462e = c0741q2.m1462e(i8) | c0741q2.m1467i(c2852c);
            Object objM1438J4 = c0741q2.m1438J();
            if (zM1462e || objM1438J4 == c0702z) {
                objM1438J4 = new C0471C(i8, c2852c, c0726i0, null);
                c0741q2.m1457b0(objM1438J4);
            }
            C0713d.m1384d(c0741q2, numValueOf, (InterfaceC3206e) objM1438J4);
            final long jM2962b = AbstractC1570n.m2962b(4293446010L);
            final long jM2962b2 = AbstractC1570n.m2962b(4288656583L);
            long jM2962b3 = AbstractC1570n.m2962b(4278848528L);
            C1485d c1485d = AbstractC1570n.f5392a;
            FillElement fillElement = AbstractC1656c.f5790b;
            InterfaceC1364l interfaceC1364lM3276b = AbstractC1650a.m3276b(fillElement, jM2962b3, c1485d);
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(C1353a.f4877i);
            int i9 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3276b);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C2769e c2769e2 = C2771f.f9530e;
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e, c2769e2);
            C2769e c2769e3 = C2771f.f9529d;
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, c2769e3);
            C2769e c2769e4 = C2771f.f9531f;
            if (c0741q2.f2998O) {
                c2769e = c2769e3;
            } else {
                c2769e = c2769e3;
                if (!AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i9))) {
                }
                C2769e c2769e5 = C2771f.f9528c;
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e5);
                zM1467i = c0741q2.m1467i(c2852c) | c0741q2.m1460d(f) | c0741q2.m1465g(c0724h0M6018M);
                objM1438J = c0741q2.m1438J();
                if (zM1467i || objM1438J == c0702z) {
                    objM1438J = new InterfaceC3204c() { // from class: F2.B
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r2v18, types: [c0.d] */
                        /* JADX WARN: Type inference failed for: r2v5 */
                        /* JADX WARN: Type inference failed for: r2v8 */
                        @Override // p211v3.InterfaceC3204c
                        /* JADX INFO: renamed from: h */
                        public final Object mo64h(Object obj) throws Throwable {
                            long j4;
                            C0039g c0039g;
                            C0039g c0039g2;
                            C0039g c0039g3;
                            float f4 = f;
                            long j5 = jM2962b;
                            long j6 = jM2962b2;
                            InterfaceC0706a1 interfaceC0706a1 = c0724h0M6018M;
                            InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
                            AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                            float fM2739d = C1509f.m2739d(interfaceC1850d.mo3767c()) * 0.5f;
                            float fM2737b = C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.5f;
                            float fM2737b2 = C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.26f;
                            float fM2737b3 = C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.3f;
                            float fFloatValue = ((Number) c2852c.m5469c()).floatValue() % 360.0f;
                            long jM5193e = AbstractC2686a.m5193e(fM2739d, fM2737b);
                            C0039g c0039gMo3754y = interfaceC1850d.mo3754y();
                            long jM88F = c0039gMo3754y.m88F();
                            c0039gMo3754y.m87E().mo2940l();
                            try {
                                ((C1496k) c0039gMo3754y.f98j).m2687A(fFloatValue, jM5193e);
                                float f5 = fM2737b - fM2737b3;
                                float f6 = fM2737b3 + fM2737b;
                                C1565i c1565iM2964d = AbstractC1570n.m2964d();
                                float f7 = fM2739d - fM2737b2;
                                c1565iM2964d.m2954f(f7, f5);
                                float f8 = fM2739d + fM2737b2;
                                c1565iM2964d.m2953e(f8, f5);
                                float f9 = fM2739d + 7.0f;
                                c1565iM2964d.m2953e(f9, fM2737b);
                                float f10 = fM2739d - 7.0f;
                                c1565iM2964d.m2953e(f10, fM2737b);
                                c1565iM2964d.m2951c();
                                C1565i c1565iM2964d2 = AbstractC1570n.m2964d();
                                c1565iM2964d2.m2954f(f10, fM2737b);
                                c1565iM2964d2.m2953e(f9, fM2737b);
                                c1565iM2964d2.m2953e(f8, f6);
                                c1565iM2964d2.m2953e(f7, f6);
                                c1565iM2964d2.m2951c();
                                ?? r4 = 1065353216;
                                float f11 = 1.0f - f4;
                                C0039g c0039gMo3754y2 = interfaceC1850d.mo3754y();
                                C0039g c0039g4 = c0039gMo3754y;
                                try {
                                    long jM88F2 = c0039gMo3754y2.m88F();
                                    c0039gMo3754y2.m87E().mo2940l();
                                    try {
                                        try {
                                            ((C0039g) ((C1496k) c0039gMo3754y2.f98j).f5212j).m87E().mo2935f(c1565iM2964d);
                                            float fM2672v = AbstractC1489d.m2672v(fM2737b, f5, 1.0f - (f11 * 0.92f), f5);
                                            long jM5193e2 = AbstractC2686a.m5193e(f7, fM2672v);
                                            long jM2831k = AbstractC1541a.m2831k(2 * fM2737b2, fM2737b - fM2672v);
                                            r4 = interfaceC1850d;
                                            f5 = fM2737b2;
                                            try {
                                                InterfaceC1850d.m3757B(r4, j5, jM5193e2, jM2831k, null, 120);
                                                try {
                                                    c0039gMo3754y2.m87E().mo2939k();
                                                    c0039gMo3754y2.m101T(jM88F2);
                                                    C0039g c0039gMo3754y3 = r4.mo3754y();
                                                    long jM88F3 = c0039gMo3754y3.m88F();
                                                    c0039gMo3754y3.m87E().mo2940l();
                                                    try {
                                                        ((C0039g) ((C1496k) c0039gMo3754y3.f98j).f5212j).m87E().mo2935f(c1565iM2964d2);
                                                        C1565i c1565iM2964d3 = AbstractC1570n.m2964d();
                                                        float fM2674x = AbstractC1489d.m2674x(f4, 0.75f, 0.25f, f5);
                                                        c1565iM2964d3.m2954f(fM2739d - fM2674x, f6);
                                                        f5 = fM2674x + fM2739d;
                                                        c1565iM2964d3.f5384a.quadTo(fM2739d, ((fM2737b - f6) * 0.85f * f4 * 1.6f) + f6, f5, f6);
                                                        c1565iM2964d3.m2951c();
                                                        InterfaceC1850d.m3763m(r4, c1565iM2964d3, j5, null, 60);
                                                        c0039gMo3754y3.m87E().mo2939k();
                                                        c0039gMo3754y3.m101T(jM88F3);
                                                        if (f4 > 0.001f) {
                                                            float f12 = (f6 - fM2737b) - 8.0f;
                                                            for (int i10 = 0; i10 < 5; i10++) {
                                                                InterfaceC1850d.m3756A(r4, j5, 2.2f, AbstractC2686a.m5193e((((i10 % 2) - 0.5f) * 2.0f) + fM2739d, ((((i10 * f12) / 5.0f) + (((Number) interfaceC0706a1.getValue()).floatValue() * 260.0f)) % f12) + fM2737b), null, 120);
                                                            }
                                                        }
                                                        InterfaceC1850d.m3763m(r4, c1565iM2964d, C1574r.m2986b(0.5f, j6), new C1853g(3.0f, 30), 52);
                                                        InterfaceC1850d.m3763m(r4, c1565iM2964d2, C1574r.m2986b(0.5f, j6), new C1853g(3.0f, 30), 52);
                                                        Iterator it = AbstractC2348k.m4531m0(new Float[]{Float.valueOf(f5 - 12.0f), Float.valueOf(f6 + 12.0f)}).iterator();
                                                        c0039g4 = c0039g4;
                                                        while (it.hasNext()) {
                                                            float fFloatValue2 = ((Number) it.next()).floatValue();
                                                            long jM2962b4 = AbstractC1570n.m2962b(4285422405L);
                                                            long jM5193e3 = AbstractC2686a.m5193e(f7 - 18.0f, fFloatValue2);
                                                            long jM5193e4 = AbstractC2686a.m5193e(f8 + 18.0f, fFloatValue2);
                                                            c0039g3 = c0039g4;
                                                            try {
                                                                r4.mo3746N(jM2962b4, jM5193e3, jM5193e4, 10.0f, (496 & 16) != 0 ? 0 : 1);
                                                                c0039g4 = c0039g3;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                j4 = jM88F;
                                                                c0039g = c0039g3;
                                                                c0039g.m87E().mo2939k();
                                                                c0039g.m101T(j4);
                                                                throw th;
                                                            }
                                                        }
                                                        C0039g c0039g5 = c0039g4;
                                                        c0039g5.m87E().mo2939k();
                                                        c0039g5.m101T(jM88F);
                                                        return C2246m.f7694a;
                                                    } catch (Throwable th2) {
                                                        c0039gMo3754y3.m87E().mo2939k();
                                                        c0039gMo3754y3.m101T(jM88F3);
                                                        throw th2;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    c0039g3 = c0039g4;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                c0039g2 = c0039gMo3754y2;
                                                c0039g2.m87E().mo2939k();
                                                c0039g2.m101T(jM88F2);
                                                throw th;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            c0039g = f5;
                                            j4 = r4;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        c0039g2 = c0039gMo3754y2;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    j4 = jM88F;
                                    c0039g = c0039g4;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                j4 = jM88F;
                                c0039g = c0039gMo3754y;
                            }
                        }
                    };
                    c0741q2.m1457b0(objM1438J);
                }
                AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J, c0741q2, 6);
                C1356d c1356d = C1353a.f4880l;
                C1654a c1654a = C1654a.f5786a;
                InterfaceC1364l interfaceC1364lM3286g = AbstractC1656c.m3286g(c1654a.mo3279a(c1356d), 44, 0.0f, 0.0f, 14);
                C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4889u, c0741q2, 0);
                i6 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3286g);
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, c3232sM5831a, c2769e2);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n2, c2769e);
                if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i6))) {
                    AbstractC1489d.m2670t(i6, c0741q2, i6, c2769e4);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b2, c2769e5);
                AbstractC0403l.m958a(AbstractC0025a.m59u(AbstractC0388i.m954z(calendar, c0497w2.f2325b), ":", AbstractC0388i.m910I(calendar)), null, AbstractC1570n.m2962b(4293781206L), AbstractC1312d.m2390v(84), null, C0065l.f177k, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 131026);
                AbstractC0403l.m958a(AbstractC0388i.m949u(calendar), null, C1574r.m2986b(0.55f, AbstractC1570n.m2962b(4293781206L)), AbstractC1312d.m2390v(15), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
                c0741q2 = c0741q;
                c0482h0 = c0497w2.f2327d;
                if (c0482h0 == null) {
                    c0741q2.m1446S(-1879477357);
                    c0741q2.m1476r(false);
                } else {
                    c0741q2.m1446S(-1879477356);
                    AbstractC0403l.m958a(c0482h0.f2255c + " " + c0482h0.f2253a + "Â° " + c0482h0.f2254b, null, C1574r.m2986b(0.4f, AbstractC1570n.m2962b(4293781206L)), AbstractC1312d.m2390v(14), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
                    c0741q2 = c0741q;
                    c0741q2.m1476r(false);
                }
                c0741q2.m1476r(true);
                c0497w2 = c0497w;
                m6034b(c0497w2, AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4879k), 24), 0L, c0741q2, i7 & 14, 4);
                c0741q2.m1476r(true);
                interfaceC1364l2 = C1361i.f4901a;
            }
            AbstractC1489d.m2670t(i9, c0741q2, i9, c2769e4);
            C2769e c2769e6 = C2771f.f9528c;
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e6);
            zM1467i = c0741q2.m1467i(c2852c) | c0741q2.m1460d(f) | c0741q2.m1465g(c0724h0M6018M);
            objM1438J = c0741q2.m1438J();
            if (zM1467i) {
                objM1438J = new InterfaceC3204c() { // from class: F2.B
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r2v18, types: [c0.d] */
                    /* JADX WARN: Type inference failed for: r2v5 */
                    /* JADX WARN: Type inference failed for: r2v8 */
                    @Override // p211v3.InterfaceC3204c
                    /* JADX INFO: renamed from: h */
                    public final Object mo64h(Object obj) throws Throwable {
                        long j4;
                        C0039g c0039g;
                        C0039g c0039g2;
                        C0039g c0039g3;
                        float f4 = f;
                        long j5 = jM2962b;
                        long j6 = jM2962b2;
                        InterfaceC0706a1 interfaceC0706a1 = c0724h0M6018M;
                        InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
                        AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                        float fM2739d = C1509f.m2739d(interfaceC1850d.mo3767c()) * 0.5f;
                        float fM2737b = C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.5f;
                        float fM2737b2 = C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.26f;
                        float fM2737b3 = C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.3f;
                        float fFloatValue = ((Number) c2852c.m5469c()).floatValue() % 360.0f;
                        long jM5193e = AbstractC2686a.m5193e(fM2739d, fM2737b);
                        C0039g c0039gMo3754y = interfaceC1850d.mo3754y();
                        long jM88F = c0039gMo3754y.m88F();
                        c0039gMo3754y.m87E().mo2940l();
                        try {
                            ((C1496k) c0039gMo3754y.f98j).m2687A(fFloatValue, jM5193e);
                            float f5 = fM2737b - fM2737b3;
                            float f6 = fM2737b3 + fM2737b;
                            C1565i c1565iM2964d = AbstractC1570n.m2964d();
                            float f7 = fM2739d - fM2737b2;
                            c1565iM2964d.m2954f(f7, f5);
                            float f8 = fM2739d + fM2737b2;
                            c1565iM2964d.m2953e(f8, f5);
                            float f9 = fM2739d + 7.0f;
                            c1565iM2964d.m2953e(f9, fM2737b);
                            float f10 = fM2739d - 7.0f;
                            c1565iM2964d.m2953e(f10, fM2737b);
                            c1565iM2964d.m2951c();
                            C1565i c1565iM2964d2 = AbstractC1570n.m2964d();
                            c1565iM2964d2.m2954f(f10, fM2737b);
                            c1565iM2964d2.m2953e(f9, fM2737b);
                            c1565iM2964d2.m2953e(f8, f6);
                            c1565iM2964d2.m2953e(f7, f6);
                            c1565iM2964d2.m2951c();
                            ?? r4 = 1065353216;
                            float f11 = 1.0f - f4;
                            C0039g c0039gMo3754y2 = interfaceC1850d.mo3754y();
                            C0039g c0039g4 = c0039gMo3754y;
                            try {
                                long jM88F2 = c0039gMo3754y2.m88F();
                                c0039gMo3754y2.m87E().mo2940l();
                                try {
                                    try {
                                        ((C0039g) ((C1496k) c0039gMo3754y2.f98j).f5212j).m87E().mo2935f(c1565iM2964d);
                                        float fM2672v = AbstractC1489d.m2672v(fM2737b, f5, 1.0f - (f11 * 0.92f), f5);
                                        long jM5193e2 = AbstractC2686a.m5193e(f7, fM2672v);
                                        long jM2831k = AbstractC1541a.m2831k(2 * fM2737b2, fM2737b - fM2672v);
                                        r4 = interfaceC1850d;
                                        f5 = fM2737b2;
                                        try {
                                            InterfaceC1850d.m3757B(r4, j5, jM5193e2, jM2831k, null, 120);
                                            try {
                                                c0039gMo3754y2.m87E().mo2939k();
                                                c0039gMo3754y2.m101T(jM88F2);
                                                C0039g c0039gMo3754y3 = r4.mo3754y();
                                                long jM88F3 = c0039gMo3754y3.m88F();
                                                c0039gMo3754y3.m87E().mo2940l();
                                                try {
                                                    ((C0039g) ((C1496k) c0039gMo3754y3.f98j).f5212j).m87E().mo2935f(c1565iM2964d2);
                                                    C1565i c1565iM2964d3 = AbstractC1570n.m2964d();
                                                    float fM2674x = AbstractC1489d.m2674x(f4, 0.75f, 0.25f, f5);
                                                    c1565iM2964d3.m2954f(fM2739d - fM2674x, f6);
                                                    f5 = fM2674x + fM2739d;
                                                    c1565iM2964d3.f5384a.quadTo(fM2739d, ((fM2737b - f6) * 0.85f * f4 * 1.6f) + f6, f5, f6);
                                                    c1565iM2964d3.m2951c();
                                                    InterfaceC1850d.m3763m(r4, c1565iM2964d3, j5, null, 60);
                                                    c0039gMo3754y3.m87E().mo2939k();
                                                    c0039gMo3754y3.m101T(jM88F3);
                                                    if (f4 > 0.001f) {
                                                        float f12 = (f6 - fM2737b) - 8.0f;
                                                        for (int i10 = 0; i10 < 5; i10++) {
                                                            InterfaceC1850d.m3756A(r4, j5, 2.2f, AbstractC2686a.m5193e((((i10 % 2) - 0.5f) * 2.0f) + fM2739d, ((((i10 * f12) / 5.0f) + (((Number) interfaceC0706a1.getValue()).floatValue() * 260.0f)) % f12) + fM2737b), null, 120);
                                                        }
                                                    }
                                                    InterfaceC1850d.m3763m(r4, c1565iM2964d, C1574r.m2986b(0.5f, j6), new C1853g(3.0f, 30), 52);
                                                    InterfaceC1850d.m3763m(r4, c1565iM2964d2, C1574r.m2986b(0.5f, j6), new C1853g(3.0f, 30), 52);
                                                    Iterator it = AbstractC2348k.m4531m0(new Float[]{Float.valueOf(f5 - 12.0f), Float.valueOf(f6 + 12.0f)}).iterator();
                                                    c0039g4 = c0039g4;
                                                    while (it.hasNext()) {
                                                        float fFloatValue2 = ((Number) it.next()).floatValue();
                                                        long jM2962b4 = AbstractC1570n.m2962b(4285422405L);
                                                        long jM5193e3 = AbstractC2686a.m5193e(f7 - 18.0f, fFloatValue2);
                                                        long jM5193e4 = AbstractC2686a.m5193e(f8 + 18.0f, fFloatValue2);
                                                        c0039g3 = c0039g4;
                                                        try {
                                                            r4.mo3746N(jM2962b4, jM5193e3, jM5193e4, 10.0f, (496 & 16) != 0 ? 0 : 1);
                                                            c0039g4 = c0039g3;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            j4 = jM88F;
                                                            c0039g = c0039g3;
                                                            c0039g.m87E().mo2939k();
                                                            c0039g.m101T(j4);
                                                            throw th;
                                                        }
                                                    }
                                                    C0039g c0039g5 = c0039g4;
                                                    c0039g5.m87E().mo2939k();
                                                    c0039g5.m101T(jM88F);
                                                    return C2246m.f7694a;
                                                } catch (Throwable th2) {
                                                    c0039gMo3754y3.m87E().mo2939k();
                                                    c0039gMo3754y3.m101T(jM88F3);
                                                    throw th2;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                c0039g3 = c0039g4;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            c0039g2 = c0039gMo3754y2;
                                            c0039g2.m87E().mo2939k();
                                            c0039g2.m101T(jM88F2);
                                            throw th;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        c0039g = f5;
                                        j4 = r4;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    c0039g2 = c0039gMo3754y2;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                j4 = jM88F;
                                c0039g = c0039g4;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            j4 = jM88F;
                            c0039g = c0039gMo3754y;
                        }
                    }
                };
                c0741q2.m1457b0(objM1438J);
            } else {
                objM1438J = new InterfaceC3204c() { // from class: F2.B
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r2v18, types: [c0.d] */
                    /* JADX WARN: Type inference failed for: r2v5 */
                    /* JADX WARN: Type inference failed for: r2v8 */
                    @Override // p211v3.InterfaceC3204c
                    /* JADX INFO: renamed from: h */
                    public final Object mo64h(Object obj) throws Throwable {
                        long j4;
                        C0039g c0039g;
                        C0039g c0039g2;
                        C0039g c0039g3;
                        float f4 = f;
                        long j5 = jM2962b;
                        long j6 = jM2962b2;
                        InterfaceC0706a1 interfaceC0706a1 = c0724h0M6018M;
                        InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
                        AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                        float fM2739d = C1509f.m2739d(interfaceC1850d.mo3767c()) * 0.5f;
                        float fM2737b = C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.5f;
                        float fM2737b2 = C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.26f;
                        float fM2737b3 = C1509f.m2737b(interfaceC1850d.mo3767c()) * 0.3f;
                        float fFloatValue = ((Number) c2852c.m5469c()).floatValue() % 360.0f;
                        long jM5193e = AbstractC2686a.m5193e(fM2739d, fM2737b);
                        C0039g c0039gMo3754y = interfaceC1850d.mo3754y();
                        long jM88F = c0039gMo3754y.m88F();
                        c0039gMo3754y.m87E().mo2940l();
                        try {
                            ((C1496k) c0039gMo3754y.f98j).m2687A(fFloatValue, jM5193e);
                            float f5 = fM2737b - fM2737b3;
                            float f6 = fM2737b3 + fM2737b;
                            C1565i c1565iM2964d = AbstractC1570n.m2964d();
                            float f7 = fM2739d - fM2737b2;
                            c1565iM2964d.m2954f(f7, f5);
                            float f8 = fM2739d + fM2737b2;
                            c1565iM2964d.m2953e(f8, f5);
                            float f9 = fM2739d + 7.0f;
                            c1565iM2964d.m2953e(f9, fM2737b);
                            float f10 = fM2739d - 7.0f;
                            c1565iM2964d.m2953e(f10, fM2737b);
                            c1565iM2964d.m2951c();
                            C1565i c1565iM2964d2 = AbstractC1570n.m2964d();
                            c1565iM2964d2.m2954f(f10, fM2737b);
                            c1565iM2964d2.m2953e(f9, fM2737b);
                            c1565iM2964d2.m2953e(f8, f6);
                            c1565iM2964d2.m2953e(f7, f6);
                            c1565iM2964d2.m2951c();
                            ?? r4 = 1065353216;
                            float f11 = 1.0f - f4;
                            C0039g c0039gMo3754y2 = interfaceC1850d.mo3754y();
                            C0039g c0039g4 = c0039gMo3754y;
                            try {
                                long jM88F2 = c0039gMo3754y2.m88F();
                                c0039gMo3754y2.m87E().mo2940l();
                                try {
                                    try {
                                        ((C0039g) ((C1496k) c0039gMo3754y2.f98j).f5212j).m87E().mo2935f(c1565iM2964d);
                                        float fM2672v = AbstractC1489d.m2672v(fM2737b, f5, 1.0f - (f11 * 0.92f), f5);
                                        long jM5193e2 = AbstractC2686a.m5193e(f7, fM2672v);
                                        long jM2831k = AbstractC1541a.m2831k(2 * fM2737b2, fM2737b - fM2672v);
                                        r4 = interfaceC1850d;
                                        f5 = fM2737b2;
                                        try {
                                            InterfaceC1850d.m3757B(r4, j5, jM5193e2, jM2831k, null, 120);
                                            try {
                                                c0039gMo3754y2.m87E().mo2939k();
                                                c0039gMo3754y2.m101T(jM88F2);
                                                C0039g c0039gMo3754y3 = r4.mo3754y();
                                                long jM88F3 = c0039gMo3754y3.m88F();
                                                c0039gMo3754y3.m87E().mo2940l();
                                                try {
                                                    ((C0039g) ((C1496k) c0039gMo3754y3.f98j).f5212j).m87E().mo2935f(c1565iM2964d2);
                                                    C1565i c1565iM2964d3 = AbstractC1570n.m2964d();
                                                    float fM2674x = AbstractC1489d.m2674x(f4, 0.75f, 0.25f, f5);
                                                    c1565iM2964d3.m2954f(fM2739d - fM2674x, f6);
                                                    f5 = fM2674x + fM2739d;
                                                    c1565iM2964d3.f5384a.quadTo(fM2739d, ((fM2737b - f6) * 0.85f * f4 * 1.6f) + f6, f5, f6);
                                                    c1565iM2964d3.m2951c();
                                                    InterfaceC1850d.m3763m(r4, c1565iM2964d3, j5, null, 60);
                                                    c0039gMo3754y3.m87E().mo2939k();
                                                    c0039gMo3754y3.m101T(jM88F3);
                                                    if (f4 > 0.001f) {
                                                        float f12 = (f6 - fM2737b) - 8.0f;
                                                        for (int i10 = 0; i10 < 5; i10++) {
                                                            InterfaceC1850d.m3756A(r4, j5, 2.2f, AbstractC2686a.m5193e((((i10 % 2) - 0.5f) * 2.0f) + fM2739d, ((((i10 * f12) / 5.0f) + (((Number) interfaceC0706a1.getValue()).floatValue() * 260.0f)) % f12) + fM2737b), null, 120);
                                                        }
                                                    }
                                                    InterfaceC1850d.m3763m(r4, c1565iM2964d, C1574r.m2986b(0.5f, j6), new C1853g(3.0f, 30), 52);
                                                    InterfaceC1850d.m3763m(r4, c1565iM2964d2, C1574r.m2986b(0.5f, j6), new C1853g(3.0f, 30), 52);
                                                    Iterator it = AbstractC2348k.m4531m0(new Float[]{Float.valueOf(f5 - 12.0f), Float.valueOf(f6 + 12.0f)}).iterator();
                                                    c0039g4 = c0039g4;
                                                    while (it.hasNext()) {
                                                        float fFloatValue2 = ((Number) it.next()).floatValue();
                                                        long jM2962b4 = AbstractC1570n.m2962b(4285422405L);
                                                        long jM5193e3 = AbstractC2686a.m5193e(f7 - 18.0f, fFloatValue2);
                                                        long jM5193e4 = AbstractC2686a.m5193e(f8 + 18.0f, fFloatValue2);
                                                        c0039g3 = c0039g4;
                                                        try {
                                                            r4.mo3746N(jM2962b4, jM5193e3, jM5193e4, 10.0f, (496 & 16) != 0 ? 0 : 1);
                                                            c0039g4 = c0039g3;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            j4 = jM88F;
                                                            c0039g = c0039g3;
                                                            c0039g.m87E().mo2939k();
                                                            c0039g.m101T(j4);
                                                            throw th;
                                                        }
                                                    }
                                                    C0039g c0039g5 = c0039g4;
                                                    c0039g5.m87E().mo2939k();
                                                    c0039g5.m101T(jM88F);
                                                    return C2246m.f7694a;
                                                } catch (Throwable th2) {
                                                    c0039gMo3754y3.m87E().mo2939k();
                                                    c0039gMo3754y3.m101T(jM88F3);
                                                    throw th2;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                c0039g3 = c0039g4;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            c0039g2 = c0039gMo3754y2;
                                            c0039g2.m87E().mo2939k();
                                            c0039g2.m101T(jM88F2);
                                            throw th;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        c0039g = f5;
                                        j4 = r4;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    c0039g2 = c0039gMo3754y2;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                j4 = jM88F;
                                c0039g = c0039g4;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            j4 = jM88F;
                            c0039g = c0039gMo3754y;
                        }
                    }
                };
                c0741q2.m1457b0(objM1438J);
            }
            AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J, c0741q2, 6);
            C1356d c1356d2 = C1353a.f4880l;
            C1654a c1654a2 = C1654a.f5786a;
            InterfaceC1364l interfaceC1364lM3286g2 = AbstractC1656c.m3286g(c1654a2.mo3279a(c1356d2), 44, 0.0f, 0.0f, 14);
            C3232s c3232sM5831a2 = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4889u, c0741q2, 0);
            i6 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n3 = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b3 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3286g2);
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, c3232sM5831a2, c2769e2);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n3, c2769e);
            if (c0741q2.f2998O) {
                AbstractC1489d.m2670t(i6, c0741q2, i6, c2769e4);
            } else {
                AbstractC1489d.m2670t(i6, c0741q2, i6, c2769e4);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b3, c2769e6);
            AbstractC0403l.m958a(AbstractC0025a.m59u(AbstractC0388i.m954z(calendar, c0497w2.f2325b), ":", AbstractC0388i.m910I(calendar)), null, AbstractC1570n.m2962b(4293781206L), AbstractC1312d.m2390v(84), null, C0065l.f177k, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 131026);
            AbstractC0403l.m958a(AbstractC0388i.m949u(calendar), null, C1574r.m2986b(0.55f, AbstractC1570n.m2962b(4293781206L)), AbstractC1312d.m2390v(15), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
            c0741q2 = c0741q;
            c0482h0 = c0497w2.f2327d;
            if (c0482h0 == null) {
                c0741q2.m1446S(-1879477357);
                c0741q2.m1476r(false);
            } else {
                c0741q2.m1446S(-1879477356);
                AbstractC0403l.m958a(c0482h0.f2255c + " " + c0482h0.f2253a + "Â° " + c0482h0.f2254b, null, C1574r.m2986b(0.4f, AbstractC1570n.m2962b(4293781206L)), AbstractC1312d.m2390v(14), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
                c0741q2 = c0741q;
                c0741q2.m1476r(false);
            }
            c0741q2.m1476r(true);
            c0497w2 = c0497w;
            m6034b(c0497w2, AbstractC1656c.m3283d(c1654a2.mo3279a(C1353a.f4879k), 24), 0L, c0741q2, i7 & 14, 4);
            c0741q2.m1476r(true);
            interfaceC1364l2 = C1361i.f4901a;
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0503b(c0497w2, interfaceC1364l2, i4, 9);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public static int m6039d0(byte[] bArr, int i4, InterfaceC1997z0 interfaceC1997z0, C1952k0 c1952k0) throws C1867C0 {
        C1988w0 c1988w0 = (C1988w0) interfaceC1997z0;
        int iM6043f0 = m6043f0(bArr, i4, c1952k0);
        int i5 = c1952k0.f6658a + iM6043f0;
        while (iM6043f0 < i5) {
            iM6043f0 = m6043f0(bArr, iM6043f0, c1952k0);
            c1988w0.m4073d(c1952k0.f6658a);
        }
        if (iM6043f0 == i5) {
            return iM6043f0;
        }
        throw new C1867C0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: e */
    public static final long m6040e(int i4, int i5) {
        return (((long) i5) & 4294967295L) | (((long) i4) << 32);
    }

    /* JADX INFO: renamed from: e0 */
    public static int m6041e0(int i4, byte[] bArr, int i5, int i6, C1912V0 c1912v0, C1952k0 c1952k0) throws C1867C0 {
        if ((i4 >>> 3) == 0) {
            throw new C1867C0("Protocol message contained an invalid tag (zero).");
        }
        int i7 = i4 & 7;
        if (i7 == 0) {
            int iM6049i0 = m6049i0(bArr, i5, c1952k0);
            c1912v0.m3906c(i4, Long.valueOf(c1952k0.f6659b));
            return iM6049i0;
        }
        if (i7 == 1) {
            c1912v0.m3906c(i4, Long.valueOf(m6055l0(bArr, i5)));
            return i5 + 8;
        }
        if (i7 == 2) {
            int iM6043f0 = m6043f0(bArr, i5, c1952k0);
            int i8 = c1952k0.f6658a;
            if (i8 < 0) {
                throw new C1867C0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i8 > bArr.length - iM6043f0) {
                throw new C1867C0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i8 == 0) {
                c1912v0.m3906c(i4, C1961n0.f6679k);
            } else {
                c1912v0.m3906c(i4, C1961n0.m4003g(bArr, iM6043f0, i8));
            }
            return iM6043f0 + i8;
        }
        if (i7 != 3) {
            if (i7 != 5) {
                throw new C1867C0("Protocol message contained an invalid tag (zero).");
            }
            c1912v0.m3906c(i4, Integer.valueOf(m6035b0(bArr, i5)));
            return i5 + 4;
        }
        int i9 = (i4 & (-8)) | 4;
        C1912V0 c1912v0M3904b = C1912V0.m3904b();
        int i10 = c1952k0.f6661d + 1;
        c1952k0.f6661d = i10;
        if (i10 >= 100) {
            throw new C1867C0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i11 = 0;
        while (i5 < i6) {
            int iM6043f1 = m6043f0(bArr, i5, c1952k0);
            int i12 = c1952k0.f6658a;
            if (i12 == i9) {
                i11 = i12;
                i5 = iM6043f1;
                break;
            }
            i5 = m6041e0(i12, bArr, iM6043f1, i6, c1912v0M3904b, c1952k0);
            i11 = i12;
        }
        c1952k0.f6661d--;
        if (i5 > i6 || i11 != i9) {
            throw new C1867C0("Failed to parse the message.");
        }
        c1912v0.m3906c(i4, c1912v0M3904b);
        return i5;
    }

    /* JADX INFO: renamed from: f */
    public static final long m6042f(int i4) {
        long j4 = (((long) i4) << 32) | (((long) 0) & 4294967295L);
        int i5 = C2158a.f7443n;
        return j4;
    }

    /* JADX INFO: renamed from: f0 */
    public static int m6043f0(byte[] bArr, int i4, C1952k0 c1952k0) {
        int i5 = i4 + 1;
        byte b4 = bArr[i4];
        if (b4 < 0) {
            return m6045g0(b4, bArr, i5, c1952k0);
        }
        c1952k0.f6658a = b4;
        return i5;
    }

    /* JADX INFO: renamed from: g */
    public static final void m6044g(C0497W c0497w, InterfaceC1364l interfaceC1364l, C0741q c0741q, int i4) {
        int i5;
        boolean z4;
        InterfaceC1364l interfaceC1364l2;
        boolean z5;
        C0741q c0741q2 = c0741q;
        C0482H0 c0482h0 = c0497w.f2327d;
        Calendar calendar = c0497w.f2324a;
        c0741q2.m1447T(-1712399903);
        if ((i4 & 6) == 0) {
            i5 = i4 | (c0741q2.m1467i(c0497w) ? 4 : 2);
        } else {
            i5 = i4;
        }
        int i6 = i5 | 48;
        if ((i6 & 19) == 18 && c0741q2.m1429A()) {
            c0741q2.m1442O();
            interfaceC1364l2 = interfaceC1364l;
        } else {
            C0728j0 c0728j0M6019N = m6019N(c0741q2);
            long jM2962b = AbstractC1570n.m2962b(4278519565L);
            C1485d c1485d = AbstractC1570n.f5392a;
            FillElement fillElement = AbstractC1656c.f5790b;
            InterfaceC1364l interfaceC1364lM3276b = AbstractC1650a.m3276b(fillElement, jM2962b, c1485d);
            C1356d c1356d = C1353a.f4877i;
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(c1356d);
            int i7 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3276b);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C2769e c2769e = C2771f.f9530e;
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e, c2769e);
            C2769e c2769e2 = C2771f.f9529d;
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, c2769e2);
            C2769e c2769e3 = C2771f.f9531f;
            if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i7))) {
                AbstractC1489d.m2670t(i7, c0741q2, i7, c2769e3);
            }
            C2769e c2769e4 = C2771f.f9528c;
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e4);
            boolean zM1467i = c0741q2.m1467i(c0497w) | c0741q2.m1465g(c0728j0M6019N);
            Object objM1438J = c0741q2.m1438J();
            if (zM1467i || objM1438J == C0733m.f2959a) {
                objM1438J = new C0494T(c0497w, c0728j0M6019N, 0);
                c0741q2.m1457b0(objM1438J);
            }
            AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J, c0741q2, 6);
            C1356d c1356d2 = C1353a.f4881m;
            C1654a c1654a = C1654a.f5786a;
            InterfaceC1364l interfaceC1364lMo3279a = c1654a.mo3279a(c1356d2);
            C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4890v, c0741q2, 48);
            int i8 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lMo3279a);
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, c3232sM5831a, c2769e);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n2, c2769e2);
            if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i8))) {
                AbstractC1489d.m2670t(i8, c0741q2, i8, c2769e3);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b2, c2769e4);
            String strM59u = AbstractC0025a.m59u(AbstractC0388i.m954z(calendar, c0497w.f2325b), ":", AbstractC0388i.m910I(calendar));
            long jM2390v = AbstractC1312d.m2390v(54);
            C0065l c0065l = C0065l.f178l;
            long j4 = C1574r.f5399c;
            AbstractC0403l.m958a(strM59u, null, j4, jM2390v, null, c0065l, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 131026);
            AbstractC0403l.m958a(AbstractC0388i.m949u(calendar), null, C1574r.m2986b(0.55f, j4), AbstractC1312d.m2390v(14), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
            c0741q2 = c0741q;
            c0741q2.m1476r(true);
            if (c0497w.f2329f) {
                c0741q2.m1446S(1764606351);
                m6034b(c0497w, AbstractC1656c.m3286g(c1654a.mo3279a(C1353a.f4884p), 0.0f, 0.0f, 32, 7), 0L, c0741q2, i6 & 14, 4);
                if (c0482h0 == null) {
                    c0741q2.m1446S(1764723282);
                    c0741q2.m1476r(false);
                    z5 = false;
                } else {
                    c0741q2.m1446S(1764723283);
                    AbstractC0403l.m958a(c0482h0.f2255c + "  " + c0482h0.f2253a + "°", AbstractC1656c.m3286g(c1654a.mo3279a(C1353a.f4878j), 0.0f, 24, 0.0f, 13), C1574r.m2986b(0.55f, j4), AbstractC1312d.m2390v(18), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131056);
                    c0741q2 = c0741q;
                    z5 = false;
                    c0741q2.m1476r(false);
                }
                c0741q2.m1476r(z5);
            } else {
                c0741q2.m1446S(1765036197);
                float f = 24;
                m6034b(c0497w, AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4879k), f), 0L, c0741q2, i6 & 14, 4);
                if (c0482h0 == null) {
                    c0741q2.m1446S(1765138713);
                    c0741q2.m1476r(false);
                    z4 = false;
                } else {
                    c0741q2.m1446S(1765138714);
                    AbstractC0403l.m958a(c0482h0.f2255c + "  " + c0482h0.f2253a + "°", AbstractC1656c.m3283d(c1654a.mo3279a(c1356d), f), C1574r.m2986b(0.55f, j4), AbstractC1312d.m2390v(18), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131056);
                    c0741q2 = c0741q;
                    z4 = false;
                    c0741q2.m1476r(false);
                }
                c0741q2.m1476r(z4);
            }
            c0741q2.m1476r(true);
            interfaceC1364l2 = C1361i.f4901a;
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0503b(c0497w, interfaceC1364l2, i4, 15);
        }
    }

    /* JADX INFO: renamed from: g0 */
    public static int m6045g0(int i4, byte[] bArr, int i5, C1952k0 c1952k0) {
        byte b4 = bArr[i5];
        int i6 = i5 + 1;
        int i7 = i4 & 127;
        if (b4 >= 0) {
            c1952k0.f6658a = i7 | (b4 << 7);
            return i6;
        }
        int i8 = i7 | ((b4 & 127) << 7);
        int i9 = i5 + 2;
        byte b5 = bArr[i6];
        if (b5 >= 0) {
            c1952k0.f6658a = i8 | (b5 << 14);
            return i9;
        }
        int i10 = i8 | ((b5 & 127) << 14);
        int i11 = i5 + 3;
        byte b6 = bArr[i9];
        if (b6 >= 0) {
            c1952k0.f6658a = i10 | (b6 << 21);
            return i11;
        }
        int i12 = i10 | ((b6 & 127) << 21);
        int i13 = i5 + 4;
        byte b7 = bArr[i11];
        if (b7 >= 0) {
            c1952k0.f6658a = i12 | (b7 << 28);
            return i13;
        }
        int i14 = i12 | ((b7 & 127) << 28);
        while (true) {
            int i15 = i13 + 1;
            if (bArr[i13] >= 0) {
                c1952k0.f6658a = i14;
                return i15;
            }
            i13 = i15;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final C1507d m6046h(long j4, long j5) {
        return new C1507d(C1506c.m2722d(j4), C1506c.m2723e(j4), C1509f.m2739d(j5) + C1506c.m2722d(j4), C1509f.m2737b(j5) + C1506c.m2723e(j4));
    }

    /* JADX INFO: renamed from: h0 */
    public static int m6047h0(int i4, byte[] bArr, int i5, int i6, InterfaceC1997z0 interfaceC1997z0, C1952k0 c1952k0) {
        C1988w0 c1988w0 = (C1988w0) interfaceC1997z0;
        int iM6043f0 = m6043f0(bArr, i5, c1952k0);
        c1988w0.m4073d(c1952k0.f6658a);
        while (iM6043f0 < i6) {
            int iM6043f1 = m6043f0(bArr, iM6043f0, c1952k0);
            if (i4 != c1952k0.f6658a) {
                break;
            }
            iM6043f0 = m6043f0(bArr, iM6043f1, c1952k0);
            c1988w0.m4073d(c1952k0.f6658a);
        }
        return iM6043f0;
    }

    /* JADX INFO: renamed from: i */
    public static final void m6048i(C0497W c0497w, InterfaceC1364l interfaceC1364l, C0741q c0741q, int i4) {
        int i5;
        C2781k c2781k;
        C2769e c2769e;
        InterfaceC1364l interfaceC1364l2;
        C0497W c0497w2 = c0497w;
        C0741q c0741q2 = c0741q;
        Calendar calendar = c0497w2.f2324a;
        c0741q2.m1447T(-965597861);
        if ((i4 & 6) == 0) {
            i5 = i4 | (c0741q2.m1467i(c0497w2) ? 4 : 2);
        } else {
            i5 = i4;
        }
        int i6 = i5 | 48;
        if ((i6 & 19) == 18 && c0741q2.m1429A()) {
            c0741q2.m1442O();
            interfaceC1364l2 = interfaceC1364l;
        } else {
            C0724h0 c0724h0M6018M = m6018M(c0741q2);
            Object objM1438J = c0741q2.m1438J();
            C0702Z c0702z = C0733m.f2959a;
            if (objM1438J == c0702z) {
                objM1438J = AbstractC2517d.m4914g(13);
                c0741q2.m1457b0(objM1438J);
            }
            AbstractC3500d abstractC3500d = (AbstractC3500d) objM1438J;
            Object objM1438J2 = c0741q2.m1438J();
            if (objM1438J2 == c0702z) {
                objM1438J2 = new C1301s();
                c0741q2.m1457b0(objM1438J2);
            }
            C1301s c1301s = (C1301s) objM1438J2;
            Integer numValueOf = Integer.valueOf(calendar.get(12));
            boolean zM1467i = c0741q2.m1467i(abstractC3500d) | c0741q2.m1465g(c0724h0M6018M);
            Object objM1438J3 = c0741q2.m1438J();
            if (zM1467i || objM1438J3 == c0702z) {
                objM1438J3 = new C0534q0(c1301s, abstractC3500d, c0724h0M6018M, null);
                c0741q2.m1457b0(objM1438J3);
            }
            C0713d.m1384d(c0741q2, numValueOf, (InterfaceC3206e) objM1438J3);
            long jM2962b = AbstractC1570n.m2962b(4279111184L);
            C1485d c1485d = AbstractC1570n.f5392a;
            FillElement fillElement = AbstractC1656c.f5790b;
            InterfaceC1364l interfaceC1364lM3276b = AbstractC1650a.m3276b(fillElement, jM2962b, c1485d);
            C1356d c1356d = C1353a.f4877i;
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(c1356d);
            int i7 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3276b);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k2 = C2771f.f9527b;
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k2);
            } else {
                c0741q2.m1463e0();
            }
            C2769e c2769e2 = C2771f.f9530e;
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e, c2769e2);
            C2769e c2769e3 = C2771f.f9529d;
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, c2769e3);
            C2769e c2769e4 = C2771f.f9531f;
            if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i7))) {
                AbstractC1489d.m2670t(i7, c0741q2, i7, c2769e4);
            }
            C2769e c2769e5 = C2771f.f9528c;
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e5);
            boolean zM1465g = c0741q2.m1465g(c0724h0M6018M);
            Object objM1438J4 = c0741q2.m1438J();
            if (zM1465g || objM1438J4 == c0702z) {
                objM1438J4 = new C0533q(c1301s, 2, c0724h0M6018M);
                c0741q2.m1457b0(objM1438J4);
            }
            AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J4, c0741q2, 6);
            C1356d c1356d2 = C1353a.f4881m;
            C1654a c1654a = C1654a.f5786a;
            InterfaceC1364l interfaceC1364lMo3279a = c1654a.mo3279a(c1356d2);
            C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4890v, c0741q2, 48);
            int i8 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lMo3279a);
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k2);
            } else {
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, c3232sM5831a, c2769e2);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n2, c2769e3);
            if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i8))) {
                AbstractC1489d.m2670t(i8, c0741q2, i8, c2769e4);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b2, c2769e5);
            AbstractC0403l.m958a(AbstractC0025a.m59u(AbstractC0388i.m954z(calendar, c0497w2.f2325b), ":", AbstractC0388i.m910I(calendar)), null, AbstractC1570n.m2962b(4293781206L), AbstractC1312d.m2390v(82), null, C0065l.f179m, AbstractC0070q.f191b, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 130962);
            AbstractC0403l.m958a(AbstractC0388i.m950v(calendar), null, C1574r.m2986b(0.5f, AbstractC1570n.m2962b(4293781206L)), AbstractC1312d.m2390v(14), null, null, null, AbstractC1312d.m2390v(3), 0L, 0, false, 0, 0, null, c0741q, 12586368, 0, 130930);
            c0741q2 = c0741q;
            c0741q2.m1476r(true);
            float f = 28;
            InterfaceC1364l interfaceC1364lM3276b2 = AbstractC1650a.m3276b(AbstractC1656c.m3287h(AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4885q), f), 30), AbstractC1570n.m2962b(4289935662L), c1485d);
            InterfaceC2658x interfaceC2658xM5830e2 = AbstractC3225l.m5830e(c1356d);
            int i9 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n3 = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b3 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3276b2);
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c2781k = c2781k2;
                c0741q2.m1471m(c2781k);
            } else {
                c2781k = c2781k2;
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e2, c2769e2);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n3, c2769e3);
            if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i9))) {
                c2769e = c2769e4;
                AbstractC1489d.m2670t(i9, c0741q2, i9, c2769e);
            } else {
                c2769e = c2769e4;
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b3, c2769e5);
            InterfaceC1364l interfaceC1364lM3283d = AbstractC1656c.m3283d(AbstractC1650a.m3276b(AbstractC1656c.m3287h(c1654a.mo3279a(c1356d2), 18), AbstractC1570n.m2962b(4289935662L), c1485d), 1);
            InterfaceC2658x interfaceC2658xM5830e3 = AbstractC3225l.m5830e(c1356d);
            int i10 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n4 = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b4 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3283d);
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e3, c2769e2);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n4, c2769e3);
            if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i10))) {
                AbstractC1489d.m2670t(i10, c0741q2, i10, c2769e);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b4, c2769e5);
            Object objM1438J5 = c0741q2.m1438J();
            if (objM1438J5 == c0702z) {
                objM1438J5 = new C0344r(9);
                c0741q2.m1457b0(objM1438J5);
            }
            AbstractC2362y.m4630a(fillElement, (InterfaceC3204c) objM1438J5, c0741q2, 54);
            c0741q2.m1476r(true);
            c0741q2.m1476r(true);
            C0482H0 c0482h0 = c0497w.f2327d;
            if (c0482h0 == null) {
                c0741q2.m1446S(-987697373);
                c0741q2.m1476r(false);
            } else {
                c0741q2.m1446S(-987697372);
                AbstractC0403l.m958a(c0482h0.f2253a + "Â° " + c0482h0.f2254b, AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4883o), f), C1574r.m2986b(0.4f, AbstractC1570n.m2962b(4293781206L)), AbstractC1312d.m2390v(13), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131056);
                c0741q2 = c0741q;
                c0741q2.m1476r(false);
            }
            c0497w2 = c0497w;
            m6034b(c0497w2, AbstractC1656c.m3283d(c1654a.mo3279a(C1353a.f4879k), 24), AbstractC1570n.m2962b(4293781206L), c0741q2, (i6 & 14) | 384, 0);
            c0741q2.m1476r(true);
            interfaceC1364l2 = C1361i.f4901a;
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0503b(c0497w2, interfaceC1364l2, i4, 18);
        }
    }

    /* JADX INFO: renamed from: i0 */
    public static int m6049i0(byte[] bArr, int i4, C1952k0 c1952k0) {
        long j4 = bArr[i4];
        int i5 = i4 + 1;
        if (j4 >= 0) {
            c1952k0.f6659b = j4;
            return i5;
        }
        int i6 = i4 + 2;
        byte b4 = bArr[i5];
        long j5 = (j4 & 127) | (((long) (b4 & 127)) << 7);
        int i7 = 7;
        while (b4 < 0) {
            int i8 = i6 + 1;
            byte b5 = bArr[i6];
            i7 += 7;
            j5 |= ((long) (b5 & 127)) << i7;
            b4 = b5;
            i6 = i8;
        }
        c1952k0.f6659b = j5;
        return i6;
    }

    /* JADX INFO: renamed from: j */
    public static final void m6050j(int i4, List list) {
        int size = list.size();
        if (i4 < 0 || i4 >= size) {
            throw new IndexOutOfBoundsException("Index " + i4 + " is out of bounds. The list has " + size + " elements.");
        }
    }

    /* JADX INFO: renamed from: j0 */
    public static int m6051j0(Object obj, InterfaceC1904R0 interfaceC1904R0, byte[] bArr, int i4, int i5, int i6, C1952k0 c1952k0) throws C1867C0 {
        C1893L0 c1893l0 = (C1893L0) interfaceC1904R0;
        int i7 = c1952k0.f6661d + 1;
        c1952k0.f6661d = i7;
        if (i7 >= 100) {
            throw new C1867C0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iM3867t = c1893l0.m3867t(obj, bArr, i4, i5, i6, c1952k0);
        c1952k0.f6661d--;
        c1952k0.f6660c = obj;
        return iM3867t;
    }

    /* JADX INFO: renamed from: k */
    public static final void m6052k(List list, int i4, int i5) {
        int size = list.size();
        if (i4 > i5) {
            throw new IllegalArgumentException("Indices are out of order. fromIndex (" + i4 + ") is greater than toIndex (" + i5 + ").");
        }
        if (i4 < 0) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m46h(i4, "fromIndex (", ") is less than 0."));
        }
        if (i5 <= size) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i5 + ") is more than than the list size (" + size + ')');
    }

    /* JADX INFO: renamed from: k0 */
    public static int m6053k0(Object obj, InterfaceC1904R0 interfaceC1904R0, byte[] bArr, int i4, int i5, C1952k0 c1952k0) throws C1867C0 {
        int iM6045g0 = i4 + 1;
        int i6 = bArr[i4];
        if (i6 < 0) {
            iM6045g0 = m6045g0(i6, bArr, iM6045g0, c1952k0);
            i6 = c1952k0.f6658a;
        }
        int i7 = iM6045g0;
        if (i6 < 0 || i6 > i5 - i7) {
            throw new C1867C0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i8 = c1952k0.f6661d + 1;
        c1952k0.f6661d = i8;
        if (i8 >= 100) {
            throw new C1867C0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i9 = i7 + i6;
        interfaceC1904R0.mo3855g(obj, bArr, i7, i9, c1952k0);
        c1952k0.f6661d--;
        c1952k0.f6660c = obj;
        return i9;
    }

    /* JADX INFO: renamed from: l */
    public static final void m6054l(InterfaceC1850d interfaceC1850d, float f, float f4, float f5, long j4) {
        InterfaceC1850d.m3765u(interfaceC1850d, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(C1574r.m2986b(0.5f, j4)), new C1574r(C1574r.f5402f)}), AbstractC2686a.m5193e(f, f4), f5, 8), f5, AbstractC2686a.m5193e(f, f4), 0.0f, 120);
    }

    /* JADX INFO: renamed from: l0 */
    public static long m6055l0(byte[] bArr, int i4) {
        return (((long) bArr[i4]) & 255) | ((((long) bArr[i4 + 1]) & 255) << 8) | ((((long) bArr[i4 + 2]) & 255) << 16) | ((((long) bArr[i4 + 3]) & 255) << 24) | ((((long) bArr[i4 + 4]) & 255) << 32) | ((((long) bArr[i4 + 5]) & 255) << 40) | ((((long) bArr[i4 + 6]) & 255) << 48) | ((((long) bArr[i4 + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: m */
    public static void m6056m(int i4) {
        if (2 > i4 || i4 >= 37) {
            StringBuilder sbM2668r = AbstractC1489d.m2668r(i4, "radix ", " was not in valid range ");
            sbM2668r.append(new C0044d(2, 36, 1));
            throw new IllegalArgumentException(sbM2668r.toString());
        }
    }

    /* JADX INFO: renamed from: n */
    public static double m6057n(double d3, double d4, double d5) {
        if (d4 <= d5) {
            if (d3 < d4) {
                return d4;
            }
            return d3 > d5 ? d5 : d3;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d5 + " is less than minimum " + d4 + '.');
    }

    /* JADX INFO: renamed from: o */
    public static float m6058o(float f, float f4, float f5) {
        if (f4 <= f5) {
            if (f < f4) {
                return f4;
            }
            return f > f5 ? f5 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f5 + " is less than minimum " + f4 + '.');
    }

    /* JADX INFO: renamed from: p */
    public static int m6059p(int i4, int i5, int i6) {
        if (i5 <= i6) {
            if (i4 < i5) {
                return i5;
            }
            return i4 > i6 ? i6 : i4;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i6 + " is less than minimum " + i5 + '.');
    }

    /* JADX INFO: renamed from: q */
    public static long m6060q(long j4, long j5, long j6) {
        if (j5 <= j6) {
            if (j4 < j5) {
                return j5;
            }
            return j4 > j6 ? j6 : j4;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j6 + " is less than minimum " + j5 + '.');
    }

    /* JADX INFO: renamed from: r */
    public static Comparable m6061r(Comparable comparable, C0041a c0041a) {
        AbstractC3284h.m5898e(c0041a, "range");
        float f = c0041a.f106b;
        float f4 = c0041a.f105a;
        if (c0041a.m130c()) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: " + c0041a + '.');
        }
        if (!C0041a.m127d(comparable, Float.valueOf(f4)) || C0041a.m127d(Float.valueOf(f4), comparable)) {
            return (!C0041a.m127d(Float.valueOf(f), comparable) || C0041a.m127d(comparable, Float.valueOf(f))) ? comparable : Float.valueOf(f);
        }
        return Float.valueOf(f4);
    }

    /* JADX INFO: renamed from: s */
    public static final C2241h m6062s(Throwable th) {
        AbstractC3284h.m5898e(th, "exception");
        return new C2241h(th);
    }

    /* JADX INFO: renamed from: t */
    public static final C0059f m6063t(Context context) {
        C2148g c2148g = new C2148g(1);
        context.getApplicationContext();
        return new C0059f(c2148g, new C0054a(Build.VERSION.SDK_INT >= 31 ? C0066m.f186a.m143a(context) : 0));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:41:0x0091  */
    /* JADX WARN: Code duplicated, block: B:46:0x009c A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:54:0x00b6, B:56:0x00b9, B:57:0x00c5, B:58:0x00ca, B:59:0x00cb, B:60:0x00d0), top: B:74:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1 A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:54:0x00b6, B:56:0x00b9, B:57:0x00c5, B:58:0x00ca, B:59:0x00cb, B:60:0x00d0), top: B:74:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00df  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ed A[SYNTHETIC] */
    /* JADX INFO: renamed from: u */
    public static C1372f[] m6064u(String str) {
        int i4;
        String strTrim;
        float[] fArr;
        ArrayList arrayList = new ArrayList();
        int i5 = 0;
        int i6 = 0;
        int i7 = 1;
        while (i7 < str.length()) {
            while (i7 < str.length()) {
                char cCharAt = str.charAt(i7);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                        continue;
                    } else if (cCharAt != 'e' && cCharAt != 'E') {
                        strTrim = str.substring(i6, i7).trim();
                        if (strTrim.isEmpty()) {
                            if (strTrim.charAt(i5) != 'z' || strTrim.charAt(i5) == 'Z') {
                                fArr = new float[i5];
                            } else {
                                try {
                                    float[] fArr2 = new float[strTrim.length()];
                                    int length = strTrim.length();
                                    int i8 = i5;
                                    int i9 = 1;
                                    while (i9 < length) {
                                        int i10 = i5;
                                        int i11 = i10;
                                        int i12 = i11;
                                        int i13 = i12;
                                        for (int i14 = i9; i14 < strTrim.length(); i14++) {
                                            char cCharAt2 = strTrim.charAt(i14);
                                            if (cCharAt2 == ' ') {
                                                i10 = 0;
                                                i12 = 1;
                                            } else if (cCharAt2 != 'E' && cCharAt2 != 'e') {
                                                switch (cCharAt2) {
                                                    case ',':
                                                        i10 = 0;
                                                        i12 = 1;
                                                        break;
                                                    case '-':
                                                        if (i14 == i9 || i10 != 0) {
                                                            i10 = 0;
                                                        } else {
                                                            i10 = 0;
                                                            i12 = 1;
                                                            i13 = 1;
                                                        }
                                                        break;
                                                    case '.':
                                                        if (i11 == 0) {
                                                            i10 = 0;
                                                            i11 = 1;
                                                        } else {
                                                            i10 = 0;
                                                            i12 = 1;
                                                            i13 = 1;
                                                        }
                                                        break;
                                                    default:
                                                        i10 = 0;
                                                        break;
                                                }
                                            } else {
                                                i10 = 1;
                                            }
                                            if (i12 != 0) {
                                                if (i9 < i14) {
                                                    fArr2[i8] = Float.parseFloat(strTrim.substring(i9, i14));
                                                    i8++;
                                                }
                                                if (i13 != 0) {
                                                    i9 = i14;
                                                } else {
                                                    i9 = i14 + 1;
                                                }
                                                i5 = 0;
                                            }
                                        }
                                        if (i9 < i14) {
                                            fArr2[i8] = Float.parseFloat(strTrim.substring(i9, i14));
                                            i8++;
                                        }
                                        if (i13 != 0) {
                                            i9 = i14;
                                        } else {
                                            i9 = i14 + 1;
                                        }
                                        i5 = 0;
                                    }
                                    if (i8 < 0) {
                                        throw new IllegalArgumentException();
                                    }
                                    int length2 = fArr2.length;
                                    if (length2 < 0) {
                                        throw new ArrayIndexOutOfBoundsException();
                                    }
                                    fArr = new float[i8];
                                    System.arraycopy(fArr2, 0, fArr, 0, Math.min(i8, length2));
                                    i5 = 0;
                                } catch (NumberFormatException e2) {
                                    throw new RuntimeException(AbstractC0025a.m48j("error in parsing \"", strTrim, "\""), e2);
                                }
                            }
                            arrayList.add(new C1372f(strTrim.charAt(i5), fArr));
                        }
                        i6 = i7;
                        i7++;
                        i5 = 0;
                    }
                } else if (cCharAt != 'e') {
                    continue;
                }
                i7++;
            }
            strTrim = str.substring(i6, i7).trim();
            if (strTrim.isEmpty()) {
                if (strTrim.charAt(i5) != 'z') {
                    fArr = new float[i5];
                } else {
                    fArr = new float[i5];
                }
                arrayList.add(new C1372f(strTrim.charAt(i5), fArr));
            }
            i6 = i7;
            i7++;
            i5 = 0;
        }
        if (i7 - i6 != 1 || i6 >= str.length()) {
            i4 = 0;
        } else {
            i4 = 0;
            arrayList.add(new C1372f(str.charAt(i6), new float[0]));
        }
        return (C1372f[]) arrayList.toArray(new C1372f[i4]);
    }

    /* JADX INFO: renamed from: v */
    public static void m6065v(String str, String str2, Object obj) {
        String strConcat = "TRuntime.".concat(str);
        if (Log.isLoggable(strConcat, 3)) {
            Log.d(strConcat, String.format(str2, obj));
        }
    }

    /* JADX INFO: renamed from: x */
    public static boolean m6066x(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        Field field = AbstractC1583A.f5416a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList2 = C1632z.f5480d;
        C1632z c1632z = (C1632z) view.getTag(R.id.tag_unhandled_key_event_manager);
        WeakReference weakReference = null;
        if (c1632z == null) {
            c1632z = new C1632z();
            c1632z.f5481a = null;
            c1632z.f5482b = null;
            c1632z.f5483c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, c1632z);
        }
        WeakReference weakReference2 = c1632z.f5483c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        c1632z.f5483c = new WeakReference(keyEvent);
        if (c1632z.f5482b == null) {
            c1632z.f5482b = new SparseArray();
        }
        SparseArray sparseArray = c1632z.f5482b;
        if (keyEvent.getAction() == 1 && (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
            weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
            sparseArray.removeAt(iIndexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view2 = (View) weakReference.get();
        if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
            return true;
        }
        throw AbstractC1489d.m2664n(size, arrayList);
    }

    /* JADX INFO: renamed from: y */
    public static void m6067y(String str, String str2, Exception exc) {
        String strConcat = "TRuntime.".concat(str);
        if (Log.isLoggable(strConcat, 6)) {
            Log.e(strConcat, str2, exc);
        }
    }

    /* JADX INFO: renamed from: w */
    public abstract String mo3541w(byte[] bArr, int i4, int i5);

    /* JADX INFO: renamed from: z */
    public abstract int mo3542z(String str, byte[] bArr, int i4, int i5);
}
