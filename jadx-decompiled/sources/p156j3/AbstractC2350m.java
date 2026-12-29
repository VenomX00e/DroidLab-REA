package p156j3;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.foundation.gestures.AbstractC1653a;
import androidx.compose.foundation.lazy.layout.AbstractC1658b;
import androidx.compose.p116ui.input.nestedscroll.AbstractC1663a;
import androidx.compose.p116ui.semantics.AppendedSemanticsElement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import p002A1.C0017c;
import p005B.AbstractC0025a;
import p008B2.C0039g;
import p009B3.C0044d;
import p014C3.InterfaceC0142c;
import p029F3.AbstractC0612r;
import p035H.AbstractC0689S0;
import p035H.AbstractC0746s0;
import p035H.C0653A;
import p035H.C0669I;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0733m;
import p035H.C0741q;
import p035H.C0752v0;
import p035H.C0758y0;
import p035H.InterfaceC0706a1;
import p035H.InterfaceC0740p0;
import p045J0.EnumC0914j;
import p053K3.C0983c;
import p053K3.C0986f;
import p053K3.C0989i;
import p071P.AbstractC1197g;
import p071P.C1192b;
import p075Q.InterfaceC1246c;
import p087T.AbstractC1365m;
import p087T.C1353a;
import p087T.C1355c;
import p087T.C1361i;
import p087T.InterfaceC1364l;
import p106Y2.AbstractC1489d;
import p107Z.C1506c;
import p119b1.C1833h;
import p154j0.InterfaceC2310a;
import p158k0.AbstractC2399r;
import p158k0.C2387f;
import p161k3.C2443b;
import p162l.C2488j0;
import p163l0.AbstractC2517d;
import p167m.C2528a;
import p171m3.C2543d;
import p171m3.C2548i;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2544e;
import p171m3.InterfaceC2547h;
import p175n3.C2578b;
import p175n3.C2579c;
import p175n3.C2580d;
import p175n3.C2581e;
import p179o3.AbstractC2664a;
import p179o3.AbstractC2666c;
import p183p2.AbstractC2686a;
import p186q0.C2740E;
import p186q0.C2769e;
import p186q0.C2771f;
import p186q0.C2781k;
import p186q0.InterfaceC2773g;
import p191r0.AbstractC2915M;
import p191r0.AbstractC2943b0;
import p192r1.AbstractC2999h;
import p192r1.C2992a;
import p192r1.C2998g;
import p195s.AbstractC3033a0;
import p195s.AbstractC3057x;
import p195s.C3029X;
import p195s.C3031Z;
import p195s.C3046m;
import p195s.InterfaceC3035b0;
import p199t.AbstractC3106g;
import p199t.EnumC3080L;
import p199t.InterfaceC3100d;
import p204u.C3166g;
import p204u.C3171l;
import p207v.C3182g;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3206e;
import p212w.C3224k;
import p212w.C3237x;
import p213w0.AbstractC3249j;
import p213w0.C3241b;
import p213w0.C3252m;
import p213w0.C3255p;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3298v;
import p217x.C3319l;
import p217x.C3322o;
import p217x.C3323p;
import p222y.AbstractC3348D;
import p222y.C3355K;
import p222y.C3359d;
import p222y.C3360e;
import p222y.C3361f;
import p222y.C3364i;
import p222y.C3365j;
import p222y.C3367l;
import p222y.C3368m;
import p222y.C3369n;
import p222y.C3372q;
import p222y.C3376u;
import p222y.C3377v;
import p223y0.C3410z;

/* JADX INFO: renamed from: j3.m */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2350m {
    /* JADX INFO: renamed from: A */
    public static void m4563A(Parcel parcel, int i4) {
        parcel.setDataPosition(parcel.dataPosition() + m4596y(parcel, i4));
    }

    /* JADX INFO: renamed from: B */
    public static C2998g m4564B(int i4, float f, C2992a c2992a) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Star radii must both be greater than 0");
        }
        if (f >= 1.0f) {
            throw new IllegalArgumentException("innerRadius must be less than radius");
        }
        float[] fArr = new float[i4 * 4];
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            float f4 = AbstractC2999h.f10321b / i4;
            long jM5697c = AbstractC2999h.m5697c(1.0f, 2 * f4 * i6);
            fArr[i5] = C2528a.m4948q(jM5697c) + 0.0f;
            fArr[i5 + 1] = C2528a.m4949r(jM5697c) + 0.0f;
            long jM5697c2 = AbstractC2999h.m5697c(f, f4 * ((i6 * 2) + 1));
            int i7 = i5 + 3;
            fArr[i5 + 2] = C2528a.m4948q(jM5697c2) + 0.0f;
            i5 += 4;
            fArr[i7] = C2528a.m4949r(jM5697c2) + 0.0f;
        }
        return AbstractC2517d.m4915h(fArr, c2992a, null);
    }

    /* JADX INFO: renamed from: C */
    public static final void m4565C(String str) {
        throw new IllegalArgumentException(str);
    }

    /* JADX INFO: renamed from: D */
    public static final void m4566D(String str) {
        throw new IllegalStateException(str);
    }

    /* JADX INFO: renamed from: E */
    public static final void m4567E(String str) {
        throw new IllegalStateException(str);
    }

    /* JADX INFO: renamed from: F */
    public static void m4568F() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    /* JADX INFO: renamed from: G */
    public static int m4569G(Parcel parcel) {
        int i4 = parcel.readInt();
        int iM4596y = m4596y(parcel, i4);
        char c2 = (char) i4;
        int iDataPosition = parcel.dataPosition();
        if (c2 != 20293) {
            throw new C0017c("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i4))), parcel);
        }
        int i5 = iM4596y + iDataPosition;
        if (i5 < iDataPosition || i5 > parcel.dataSize()) {
            throw new C0017c(AbstractC0025a.m45g(iDataPosition, i5, "Size read is invalid start=", " end="), parcel);
        }
        return i5;
    }

    /* JADX INFO: renamed from: H */
    public static Object m4570H(InterfaceC3206e interfaceC3206e, Object obj, InterfaceC2542c interfaceC2542c) {
        AbstractC3284h.m5898e(interfaceC3206e, "<this>");
        InterfaceC2547h context = interfaceC2542c.getContext();
        Object c2580d = context == C2548i.f8781i ? new C2580d(interfaceC2542c) : new C2581e(interfaceC2542c, context);
        AbstractC3298v.m5910d(2, interfaceC3206e);
        return interfaceC3206e.mo63f(obj, c2580d);
    }

    /* JADX INFO: renamed from: I */
    public static void m4571I(Parcel parcel, int i4, int i5) {
        int iM4596y = m4596y(parcel, i4);
        if (iM4596y == i5) {
            return;
        }
        String hexString = Integer.toHexString(iM4596y);
        StringBuilder sb = new StringBuilder("Expected size ");
        sb.append(i5);
        sb.append(" got ");
        sb.append(iM4596y);
        sb.append(" (0x");
        throw new C0017c(AbstractC1489d.m2667q(sb, hexString, ")"), parcel);
    }

    /* JADX WARN: Code duplicated, block: B:217:0x031a A[PHI: r3
      0x031a: PHI (r3v38 y.l) = (r3v31 y.l), (r3v39 y.l) binds: [B:216:0x0318, B:212:0x0311] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:221:0x0325  */
    /* JADX WARN: Code duplicated, block: B:224:0x0330  */
    /* JADX WARN: Code duplicated, block: B:225:0x0333  */
    /* JADX WARN: Code duplicated, block: B:228:0x033a A[PHI: r7 r16
      0x033a: PHI (r7v14 u.l) = (r7v15 u.l), (r7v16 u.l) binds: [B:227:0x0338, B:224:0x0330] A[DONT_GENERATE, DONT_INLINE]
      0x033a: PHI (r16v33 boolean) = (r16v34 boolean), (r16v36 boolean) binds: [B:227:0x0338, B:224:0x0330] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:229:0x033c  */
    /* JADX WARN: Code duplicated, block: B:232:0x034f  */
    /* JADX WARN: Code duplicated, block: B:235:0x0357  */
    /* JADX WARN: Code duplicated, block: B:238:0x035c  */
    /* JADX WARN: Code duplicated, block: B:239:0x035e  */
    /* JADX WARN: Code duplicated, block: B:242:0x036d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:245:0x037c  */
    /* JADX WARN: Code duplicated, block: B:248:0x039a  */
    /* JADX WARN: Code duplicated, block: B:250:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:257:0x03b5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:258:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:261:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:262:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:265:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:266:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:269:0x03da A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:272:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:275:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:276:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:279:0x0406 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:280:0x0408  */
    /* JADX WARN: Code duplicated, block: B:283:0x042b  */
    /* JADX WARN: Code duplicated, block: B:284:0x043d  */
    /* JADX WARN: Code duplicated, block: B:287:0x044e  */
    /* JADX WARN: Code duplicated, block: B:289:0x0454  */
    /* JADX WARN: Code duplicated, block: B:295:0x0464  */
    /* JADX WARN: Code duplicated, block: B:297:0x046b  */
    /* JADX WARN: Code duplicated, block: B:303:0x047a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:304:0x047c  */
    /* JADX WARN: Code duplicated, block: B:307:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:308:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:310:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:312:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:318:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:320:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:326:0x04ff A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:327:0x0501  */
    /* JADX WARN: Code duplicated, block: B:331:0x0527  */
    /* JADX WARN: Code duplicated, block: B:333:0x053c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:334:0x053e  */
    /* JADX WARN: Code duplicated, block: B:337:0x054e  */
    /* JADX WARN: Code duplicated, block: B:340:0x0573  */
    /* JADX WARN: Code duplicated, block: B:341:0x057a  */
    /* JADX INFO: renamed from: a */
    public static final void m4572a(InterfaceC1364l interfaceC1364l, C3359d c3359d, C3237x c3237x, C3166g c3166g, boolean z4, float f, C3367l c3367l, InterfaceC2310a interfaceC2310a, C1355c c1355c, C3171l c3171l, C1192b c1192b, C0741q c0741q, int i4, int i5) {
        int i6;
        int i7;
        C3367l c3367l2;
        boolean z5;
        boolean z6;
        C3171l c3171l2;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean zM1465g;
        Object objM1438J;
        boolean z11;
        C3359d c3359d2;
        C0983c c0983c;
        int i8;
        InterfaceC0142c interfaceC0142c;
        boolean zM1466h;
        Object objM1438J2;
        boolean z12;
        boolean z13;
        boolean z14;
        Object objM1438J3;
        InterfaceC3100d interfaceC3100d;
        boolean z15;
        boolean zM1465g2;
        Object objM1438J4;
        InterfaceC1364l interfaceC1364l2;
        InterfaceC1364l interfaceC1364lM3291a;
        C1361i c1361i;
        InterfaceC1364l interfaceC1364lMo2415d;
        boolean z16;
        Object objM1438J5;
        C3368m c3368m;
        C2387f c2387f;
        AbstractC0746s0 abstractC0746s0;
        EnumC0914j enumC0914j;
        int i9;
        boolean zM1465g3;
        Object objM1438J6;
        Context context;
        C3031Z c3031z;
        boolean z17;
        InterfaceC3035b0 interfaceC3035b0;
        boolean z18;
        C3359d c3359d3;
        boolean zM1465g4;
        Object objM1438J7;
        InterfaceC2310a interfaceC2310a2 = interfaceC2310a;
        Object obj = C1353a.f4890v;
        c0741q.m1447T(538371694);
        if ((i4 & 6) == 0) {
            i6 = i4 | (c0741q.m1465g(interfaceC1364l) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= c0741q.m1465g(c3359d) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= c0741q.m1465g(c3237x) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= c0741q.m1466h(false) ? 2048 : 1024;
        }
        int i10 = i4 & 24576;
        Object obj2 = EnumC3080L.f10572j;
        if (i10 == 0) {
            i6 |= c0741q.m1465g(obj2) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            i6 |= c0741q.m1465g(c3166g) ? 131072 : 65536;
        }
        if ((i4 & 1572864) == 0) {
            i6 |= c0741q.m1466h(z4) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i6 |= c0741q.m1462e(0) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i6 |= c0741q.m1460d(f) ? 67108864 : 33554432;
        }
        if ((i4 & 805306368) == 0) {
            i6 |= c0741q.m1465g(c3367l) ? 536870912 : 268435456;
        }
        int i11 = i6;
        if ((i5 & 6) == 0) {
            i7 = i5 | (c0741q.m1467i(interfaceC2310a2) ? 4 : 2);
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= c0741q.m1467i(null) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i7 |= c0741q.m1465g(obj) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= c0741q.m1465g(c1355c) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i7 |= c0741q.m1465g(c3171l) ? 16384 : 8192;
        }
        if ((i5 & 196608) == 0) {
            i7 |= c0741q.m1467i(c1192b) ? 131072 : 65536;
        }
        if ((i11 & 306783379) == 306783378 && (i7 & 74899) == 74898 && c0741q.m1429A()) {
            c0741q.m1442O();
            interfaceC1364l2 = interfaceC1364l;
            c3359d3 = c3359d;
        } else {
            int i12 = i11 & 112;
            boolean z19 = i12 == 32;
            Object objM1438J8 = c0741q.m1438J();
            Object obj3 = C0733m.f2959a;
            if (z19 || objM1438J8 == obj3) {
                objM1438J8 = new C3361f(c3359d, 1);
                c0741q.m1457b0(objM1438J8);
            }
            Object obj4 = (InterfaceC3202a) objM1438J8;
            int i13 = i11 >> 3;
            int i14 = i13 & 14;
            int i15 = i7 >> 12;
            int i16 = i14 | (i15 & 112) | ((i7 << 3) & 896);
            Object objM1372J = C0713d.m1372J(c1192b, c0741q);
            Object objM1372J2 = C0713d.m1372J(null, c0741q);
            boolean zM1465g5 = ((((i16 & 14) ^ 6) > 4 && c0741q.m1465g(c3359d)) || (i16 & 6) == 4) | c0741q.m1465g(objM1372J) | c0741q.m1465g(objM1372J2) | c0741q.m1465g(obj4);
            Object objM1438J9 = c0741q.m1438J();
            if (zM1465g5 || objM1438J9 == obj3) {
                C0702Z c0702z = C0702Z.f2912l;
                C2740E c2740e = new C2740E(objM1372J, objM1372J2, obj4, 5);
                C0039g c0039g = AbstractC0689S0.f2868a;
                objM1438J9 = new C0989i(new C0669I(new C0758y0(new C0669I(c2740e, c0702z), 12, c3359d), c0702z), InterfaceC0706a1.class, "value", "getValue()Ljava/lang/Object;", 0, 1);
                c0741q.m1457b0(objM1438J9);
            }
            InterfaceC0142c interfaceC0142c2 = (InterfaceC0142c) objM1438J9;
            Object objM1438J10 = c0741q.m1438J();
            if (objM1438J10 == obj3) {
                Object c0653a = new C0653A(C0713d.m1403w(c0741q));
                c0741q.m1457b0(c0653a);
                objM1438J10 = c0653a;
            }
            C0983c c0983c2 = ((C0653A) objM1438J10).f2718i;
            boolean z20 = i12 == 32;
            Object objM1438J11 = c0741q.m1438J();
            if (z20 || objM1438J11 == obj3) {
                objM1438J11 = new C3361f(c3359d, 0);
                c0741q.m1457b0(objM1438J11);
            }
            InterfaceC3202a interfaceC3202a = (InterfaceC3202a) objM1438J11;
            int i17 = i11 & 7168;
            int i18 = i11 >> 6;
            int i19 = (65520 & i11) | (i18 & 458752) | (i18 & 3670016) | (i18 & 29360128);
            int i20 = i7 << 18;
            int i21 = i19 | (i20 & 234881024) | (i20 & 1879048192);
            boolean z21 = ((((i21 & 896) ^ 384) > 256 && c0741q.m1465g(c3237x)) || (i21 & 384) == 256) | ((((i21 & 112) ^ 48) > 32 && c0741q.m1465g(c3359d)) || (i21 & 48) == 32) | ((((i21 & 7168) ^ 3072) > 2048 && c0741q.m1466h(false)) || (i21 & 3072) == 2048) | ((((57344 & i21) ^ 24576) > 16384 && c0741q.m1465g(obj2)) || (i21 & 24576) == 16384) | ((((i21 & 234881024) ^ 100663296) > 67108864 && c0741q.m1465g(obj)) || (i21 & 100663296) == 67108864) | ((((i21 & 1879048192) ^ 805306368) > 536870912 && c0741q.m1465g(c1355c)) || (i21 & 805306368) == 536870912) | ((((i21 & 3670016) ^ 1572864) > 1048576 && c0741q.m1460d(f)) || (i21 & 1572864) == 1048576);
            if (((i21 & 29360128) ^ 12582912) > 8388608) {
                c3367l2 = c3367l;
                if (c0741q.m1465g(c3367l2)) {
                    z5 = true;
                }
                z6 = z21 | z5;
                if (((i15 & 14) ^ 6) > 4) {
                    c3171l2 = c3171l;
                    if (!c0741q.m1465g(c3171l2)) {
                        z7 = z6;
                    }
                    z8 = true;
                    boolean zM1465g6 = z7 | z8 | c0741q.m1465g(interfaceC3202a);
                    if (((i21 & 458752) ^ 196608) > 131072) {
                        z9 = false;
                        if (!c0741q.m1462e(0)) {
                            z10 = true;
                        }
                        zM1465g = zM1465g6 | z10 | c0741q.m1465g(c0983c2);
                        objM1438J = c0741q.m1438J();
                        if (!zM1465g || objM1438J == obj3) {
                            z11 = true;
                            c3359d2 = c3359d;
                            c0983c = c0983c2;
                            i8 = 4;
                            objM1438J = new C3377v(c3359d2, c3237x, f, c3367l2, interfaceC0142c2, interfaceC3202a, c1355c, c3171l2, c0983c);
                            interfaceC0142c = interfaceC0142c2;
                            c0741q.m1457b0(objM1438J);
                        } else {
                            c3359d2 = c3359d;
                            interfaceC0142c = interfaceC0142c2;
                            z11 = true;
                            c0983c = c0983c2;
                            i8 = 4;
                        }
                        InterfaceC3206e interfaceC3206e = (InterfaceC3206e) objM1438J;
                        zM1466h = c0741q.m1466h(false) | ((((i14 ^ 6) > i8 || !c0741q.m1465g(c3359d2)) && (i13 & 6) != i8) ? false : z11);
                        objM1438J2 = c0741q.m1438J();
                        if (zM1466h || objM1438J2 == obj3) {
                            objM1438J2 = new C3365j(c3359d2, false);
                            c0741q.m1457b0(objM1438J2);
                        }
                        C3365j c3365j = (C3365j) objM1438J2;
                        if (r34 == 32) {
                            z12 = z11;
                        } else {
                            z12 = false;
                        }
                        if ((i11 & 458752) == 131072) {
                            z13 = z11;
                        } else {
                            z13 = false;
                        }
                        z14 = z12 | z13;
                        objM1438J3 = c0741q.m1438J();
                        if (z14 || objM1438J3 == obj3) {
                            objM1438J3 = new C3355K(c3166g, c3359d2);
                            c0741q.m1457b0(objM1438J3);
                        }
                        C3355K c3355k = (C3355K) objM1438J3;
                        interfaceC3100d = (InterfaceC3100d) c0741q.m1470l(AbstractC3106g.f10636a);
                        if (i12 == 32) {
                            z15 = z11;
                        } else {
                            z15 = false;
                        }
                        zM1465g2 = z15 | c0741q.m1465g(interfaceC3100d);
                        objM1438J4 = c0741q.m1438J();
                        if (zM1465g2 || objM1438J4 == obj3) {
                            objM1438J4 = new C3369n(c3359d2, interfaceC3100d);
                            c0741q.m1457b0(objM1438J4);
                        }
                        C3369n c3369n = (C3369n) objM1438J4;
                        interfaceC1364l2 = interfaceC1364l;
                        interfaceC1364lM3291a = AbstractC1658b.m3291a(interfaceC1364l2.mo2415d(c3359d2.f11311x).mo2415d(c3359d2.f11309v), interfaceC0142c, c3365j, z4);
                        c1361i = C1361i.f4901a;
                        if (z4) {
                            C3372q c3372q = new C3372q(false, c3359d2, c0983c);
                            AtomicInteger atomicInteger = AbstractC3249j.f11034a;
                            interfaceC1364lMo2415d = interfaceC1364lM3291a.mo2415d(new AppendedSemanticsElement(c3372q, false));
                        } else {
                            interfaceC1364lMo2415d = interfaceC1364lM3291a.mo2415d(c1361i);
                        }
                        int i22 = i14 | ((i11 >> 18) & 112);
                        z16 = (((((i22 & 112) ^ 48) > 32 || !c0741q.m1462e(0)) && (i22 & 48) != 32) ? false : z11) | (((((i22 & 14) ^ 6) > 4 || !c0741q.m1465g(c3359d2)) && (i22 & 6) != 4) ? false : z11);
                        objM1438J5 = c0741q.m1438J();
                        if (z16 || objM1438J5 == obj3) {
                            objM1438J5 = new C3368m(c3359d2);
                            c0741q.m1457b0(objM1438J5);
                        }
                        c3368m = (C3368m) objM1438J5;
                        c2387f = c3359d2.f11308u;
                        abstractC0746s0 = AbstractC2943b0.f10081l;
                        enumC0914j = (EnumC0914j) c0741q.m1470l(abstractC0746s0);
                        i9 = 512 | i17 | ((i11 << 3) & 458752) | (i11 & 3670016);
                        if (z4) {
                            c0741q.m1446S(-1890632411);
                            zM1465g3 = c0741q.m1465g(c3368m) | c0741q.m1465g(c2387f) | (((((i9 & 7168) ^ 3072) > 2048 || !c0741q.m1466h(false)) && (i9 & 3072) != 2048) ? false : z11) | c0741q.m1465g(enumC0914j) | (((((i9 & 458752) ^ 196608) > 131072 || !c0741q.m1465g(obj2)) && (i9 & 196608) != 131072) ? false : z11);
                            objM1438J6 = c0741q.m1438J();
                            if (zM1465g3 || objM1438J6 == obj3) {
                                objM1438J6 = new C3319l(c3368m, c2387f, enumC0914j);
                                c0741q.m1457b0(objM1438J6);
                            }
                            interfaceC1364lMo2415d = interfaceC1364lMo2415d.mo2415d((C3319l) objM1438J6);
                            c0741q.m1476r(false);
                        } else {
                            c0741q.m1446S(-1890658823);
                            c0741q.m1476r(false);
                        }
                        C3182g c3182g = c3359d2.f11304q;
                        context = (Context) c0741q.m1470l(AbstractC2915M.f9990b);
                        c3031z = (C3031Z) c0741q.m1470l(AbstractC3033a0.f10401a);
                        if (c3031z != null) {
                            c0741q.m1446S(1586021609);
                            zM1465g4 = c0741q.m1465g(context) | c0741q.m1465g(c3031z);
                            objM1438J7 = c0741q.m1438J();
                            if (zM1465g4 || objM1438J7 == obj3) {
                                objM1438J7 = new C3046m(context, c3031z);
                                c0741q.m1457b0(objM1438J7);
                            }
                            interfaceC3035b0 = (C3046m) objM1438J7;
                            z17 = false;
                            c0741q.m1476r(false);
                        } else {
                            z17 = false;
                            c0741q.m1446S(1586120933);
                            c0741q.m1476r(false);
                            interfaceC3035b0 = C3029X.f10394j;
                        }
                        InterfaceC3035b0 interfaceC3035b1 = interfaceC3035b0;
                        InterfaceC1364l interfaceC1364lMo2415d2 = interfaceC1364lMo2415d.mo2415d(AbstractC3057x.f10502b).mo2415d(interfaceC3035b1.mo5728c());
                        if (((EnumC0914j) c0741q.m1470l(abstractC0746s0)) == EnumC0914j.f3547j) {
                            z18 = z17;
                        } else {
                            z18 = z11;
                        }
                        c3359d3 = c3359d2;
                        interfaceC2310a2 = interfaceC2310a;
                        AbstractC2362y.m4632c(interfaceC0142c, AbstractC1663a.m3300a(AbstractC1653a.m3278b(interfaceC1364lMo2415d2, c3359d2, interfaceC3035b1, z4, z18, c3355k, c3182g, c3369n).mo2415d(AbstractC2399r.m4717a(c1361i, c3359d3, new C3364i(c3359d3, null))), interfaceC2310a2), c3359d3.f11307t, interfaceC3206e, c0741q, 0);
                    } else {
                        z9 = false;
                    }
                    if ((i21 & 196608) == 131072) {
                        z10 = true;
                    } else {
                        z10 = z9;
                    }
                    zM1465g = zM1465g6 | z10 | c0741q.m1465g(c0983c2);
                    objM1438J = c0741q.m1438J();
                    if (zM1465g) {
                        z11 = true;
                        c3359d2 = c3359d;
                        c0983c = c0983c2;
                        i8 = 4;
                        objM1438J = new C3377v(c3359d2, c3237x, f, c3367l2, interfaceC0142c2, interfaceC3202a, c1355c, c3171l2, c0983c);
                        interfaceC0142c = interfaceC0142c2;
                        c0741q.m1457b0(objM1438J);
                    } else {
                        z11 = true;
                        c3359d2 = c3359d;
                        c0983c = c0983c2;
                        i8 = 4;
                        objM1438J = new C3377v(c3359d2, c3237x, f, c3367l2, interfaceC0142c2, interfaceC3202a, c1355c, c3171l2, c0983c);
                        interfaceC0142c = interfaceC0142c2;
                        c0741q.m1457b0(objM1438J);
                    }
                    InterfaceC3206e interfaceC3206e2 = (InterfaceC3206e) objM1438J;
                    zM1466h = c0741q.m1466h(false) | ((((i14 ^ 6) > i8 || !c0741q.m1465g(c3359d2)) && (i13 & 6) != i8) ? false : z11);
                    objM1438J2 = c0741q.m1438J();
                    if (zM1466h) {
                        objM1438J2 = new C3365j(c3359d2, false);
                        c0741q.m1457b0(objM1438J2);
                    } else {
                        objM1438J2 = new C3365j(c3359d2, false);
                        c0741q.m1457b0(objM1438J2);
                    }
                    C3365j c3365j2 = (C3365j) objM1438J2;
                    if (r34 == 32) {
                        z12 = z11;
                    } else {
                        z12 = false;
                    }
                    if ((i11 & 458752) == 131072) {
                        z13 = z11;
                    } else {
                        z13 = false;
                    }
                    z14 = z12 | z13;
                    objM1438J3 = c0741q.m1438J();
                    if (z14) {
                        objM1438J3 = new C3355K(c3166g, c3359d2);
                        c0741q.m1457b0(objM1438J3);
                    } else {
                        objM1438J3 = new C3355K(c3166g, c3359d2);
                        c0741q.m1457b0(objM1438J3);
                    }
                    C3355K c3355k2 = (C3355K) objM1438J3;
                    interfaceC3100d = (InterfaceC3100d) c0741q.m1470l(AbstractC3106g.f10636a);
                    if (i12 == 32) {
                        z15 = z11;
                    } else {
                        z15 = false;
                    }
                    zM1465g2 = z15 | c0741q.m1465g(interfaceC3100d);
                    objM1438J4 = c0741q.m1438J();
                    if (zM1465g2) {
                        objM1438J4 = new C3369n(c3359d2, interfaceC3100d);
                        c0741q.m1457b0(objM1438J4);
                    } else {
                        objM1438J4 = new C3369n(c3359d2, interfaceC3100d);
                        c0741q.m1457b0(objM1438J4);
                    }
                    C3369n c3369n2 = (C3369n) objM1438J4;
                    interfaceC1364l2 = interfaceC1364l;
                    interfaceC1364lM3291a = AbstractC1658b.m3291a(interfaceC1364l2.mo2415d(c3359d2.f11311x).mo2415d(c3359d2.f11309v), interfaceC0142c, c3365j2, z4);
                    c1361i = C1361i.f4901a;
                    if (z4) {
                        C3372q c3372q2 = new C3372q(false, c3359d2, c0983c);
                        AtomicInteger atomicInteger2 = AbstractC3249j.f11034a;
                        interfaceC1364lMo2415d = interfaceC1364lM3291a.mo2415d(new AppendedSemanticsElement(c3372q2, false));
                    } else {
                        interfaceC1364lMo2415d = interfaceC1364lM3291a.mo2415d(c1361i);
                    }
                    int i23 = i14 | ((i11 >> 18) & 112);
                    if (((i23 & 14) ^ 6) > 4) {
                    }
                    z16 = (((((i23 & 112) ^ 48) > 32 || !c0741q.m1462e(0)) && (i23 & 48) != 32) ? false : z11) | (((((i23 & 14) ^ 6) > 4 || !c0741q.m1465g(c3359d2)) && (i23 & 6) != 4) ? false : z11);
                    objM1438J5 = c0741q.m1438J();
                    if (z16) {
                        objM1438J5 = new C3368m(c3359d2);
                        c0741q.m1457b0(objM1438J5);
                    } else {
                        objM1438J5 = new C3368m(c3359d2);
                        c0741q.m1457b0(objM1438J5);
                    }
                    c3368m = (C3368m) objM1438J5;
                    c2387f = c3359d2.f11308u;
                    abstractC0746s0 = AbstractC2943b0.f10081l;
                    enumC0914j = (EnumC0914j) c0741q.m1470l(abstractC0746s0);
                    i9 = 512 | i17 | ((i11 << 3) & 458752) | (i11 & 3670016);
                    if (z4) {
                        c0741q.m1446S(-1890658823);
                        c0741q.m1476r(false);
                    } else {
                        c0741q.m1446S(-1890632411);
                        zM1465g3 = c0741q.m1465g(c3368m) | c0741q.m1465g(c2387f) | (((((i9 & 7168) ^ 3072) > 2048 || !c0741q.m1466h(false)) && (i9 & 3072) != 2048) ? false : z11) | c0741q.m1465g(enumC0914j) | (((((i9 & 458752) ^ 196608) > 131072 || !c0741q.m1465g(obj2)) && (i9 & 196608) != 131072) ? false : z11);
                        objM1438J6 = c0741q.m1438J();
                        if (zM1465g3) {
                            objM1438J6 = new C3319l(c3368m, c2387f, enumC0914j);
                            c0741q.m1457b0(objM1438J6);
                        } else {
                            objM1438J6 = new C3319l(c3368m, c2387f, enumC0914j);
                            c0741q.m1457b0(objM1438J6);
                        }
                        interfaceC1364lMo2415d = interfaceC1364lMo2415d.mo2415d((C3319l) objM1438J6);
                        c0741q.m1476r(false);
                    }
                    C3182g c3182g2 = c3359d2.f11304q;
                    context = (Context) c0741q.m1470l(AbstractC2915M.f9990b);
                    c3031z = (C3031Z) c0741q.m1470l(AbstractC3033a0.f10401a);
                    if (c3031z != null) {
                        c0741q.m1446S(1586021609);
                        zM1465g4 = c0741q.m1465g(context) | c0741q.m1465g(c3031z);
                        objM1438J7 = c0741q.m1438J();
                        if (zM1465g4) {
                            objM1438J7 = new C3046m(context, c3031z);
                            c0741q.m1457b0(objM1438J7);
                        } else {
                            objM1438J7 = new C3046m(context, c3031z);
                            c0741q.m1457b0(objM1438J7);
                        }
                        interfaceC3035b0 = (C3046m) objM1438J7;
                        z17 = false;
                        c0741q.m1476r(false);
                    } else {
                        z17 = false;
                        c0741q.m1446S(1586120933);
                        c0741q.m1476r(false);
                        interfaceC3035b0 = C3029X.f10394j;
                    }
                    InterfaceC3035b0 interfaceC3035b2 = interfaceC3035b0;
                    InterfaceC1364l interfaceC1364lMo2415d3 = interfaceC1364lMo2415d.mo2415d(AbstractC3057x.f10502b).mo2415d(interfaceC3035b2.mo5728c());
                    if (((EnumC0914j) c0741q.m1470l(abstractC0746s0)) == EnumC0914j.f3547j) {
                        z18 = z17;
                    } else {
                        z18 = z11;
                    }
                    c3359d3 = c3359d2;
                    interfaceC2310a2 = interfaceC2310a;
                    AbstractC2362y.m4632c(interfaceC0142c, AbstractC1663a.m3300a(AbstractC1653a.m3278b(interfaceC1364lMo2415d3, c3359d2, interfaceC3035b2, z4, z18, c3355k2, c3182g2, c3369n2).mo2415d(AbstractC2399r.m4717a(c1361i, c3359d3, new C3364i(c3359d3, null))), interfaceC2310a2), c3359d3.f11307t, interfaceC3206e2, c0741q, 0);
                } else {
                    c3171l2 = c3171l;
                }
                z7 = z6;
                if ((i15 & 6) == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean zM1465g7 = z7 | z8 | c0741q.m1465g(interfaceC3202a);
                if (((i21 & 458752) ^ 196608) > 131072) {
                    z9 = false;
                    if (!c0741q.m1462e(0)) {
                        z10 = true;
                    }
                    zM1465g = zM1465g7 | z10 | c0741q.m1465g(c0983c2);
                    objM1438J = c0741q.m1438J();
                    if (zM1465g) {
                        z11 = true;
                        c3359d2 = c3359d;
                        c0983c = c0983c2;
                        i8 = 4;
                        objM1438J = new C3377v(c3359d2, c3237x, f, c3367l2, interfaceC0142c2, interfaceC3202a, c1355c, c3171l2, c0983c);
                        interfaceC0142c = interfaceC0142c2;
                        c0741q.m1457b0(objM1438J);
                    } else {
                        z11 = true;
                        c3359d2 = c3359d;
                        c0983c = c0983c2;
                        i8 = 4;
                        objM1438J = new C3377v(c3359d2, c3237x, f, c3367l2, interfaceC0142c2, interfaceC3202a, c1355c, c3171l2, c0983c);
                        interfaceC0142c = interfaceC0142c2;
                        c0741q.m1457b0(objM1438J);
                    }
                    InterfaceC3206e interfaceC3206e3 = (InterfaceC3206e) objM1438J;
                    zM1466h = c0741q.m1466h(false) | ((((i14 ^ 6) > i8 || !c0741q.m1465g(c3359d2)) && (i13 & 6) != i8) ? false : z11);
                    objM1438J2 = c0741q.m1438J();
                    if (zM1466h) {
                        objM1438J2 = new C3365j(c3359d2, false);
                        c0741q.m1457b0(objM1438J2);
                    } else {
                        objM1438J2 = new C3365j(c3359d2, false);
                        c0741q.m1457b0(objM1438J2);
                    }
                    C3365j c3365j3 = (C3365j) objM1438J2;
                    if (r34 == 32) {
                        z12 = z11;
                    } else {
                        z12 = false;
                    }
                    if ((i11 & 458752) == 131072) {
                        z13 = z11;
                    } else {
                        z13 = false;
                    }
                    z14 = z12 | z13;
                    objM1438J3 = c0741q.m1438J();
                    if (z14) {
                        objM1438J3 = new C3355K(c3166g, c3359d2);
                        c0741q.m1457b0(objM1438J3);
                    } else {
                        objM1438J3 = new C3355K(c3166g, c3359d2);
                        c0741q.m1457b0(objM1438J3);
                    }
                    C3355K c3355k3 = (C3355K) objM1438J3;
                    interfaceC3100d = (InterfaceC3100d) c0741q.m1470l(AbstractC3106g.f10636a);
                    if (i12 == 32) {
                        z15 = z11;
                    } else {
                        z15 = false;
                    }
                    zM1465g2 = z15 | c0741q.m1465g(interfaceC3100d);
                    objM1438J4 = c0741q.m1438J();
                    if (zM1465g2) {
                        objM1438J4 = new C3369n(c3359d2, interfaceC3100d);
                        c0741q.m1457b0(objM1438J4);
                    } else {
                        objM1438J4 = new C3369n(c3359d2, interfaceC3100d);
                        c0741q.m1457b0(objM1438J4);
                    }
                    C3369n c3369n3 = (C3369n) objM1438J4;
                    interfaceC1364l2 = interfaceC1364l;
                    interfaceC1364lM3291a = AbstractC1658b.m3291a(interfaceC1364l2.mo2415d(c3359d2.f11311x).mo2415d(c3359d2.f11309v), interfaceC0142c, c3365j3, z4);
                    c1361i = C1361i.f4901a;
                    if (z4) {
                        C3372q c3372q3 = new C3372q(false, c3359d2, c0983c);
                        AtomicInteger atomicInteger3 = AbstractC3249j.f11034a;
                        interfaceC1364lMo2415d = interfaceC1364lM3291a.mo2415d(new AppendedSemanticsElement(c3372q3, false));
                    } else {
                        interfaceC1364lMo2415d = interfaceC1364lM3291a.mo2415d(c1361i);
                    }
                    int i24 = i14 | ((i11 >> 18) & 112);
                    if (((i24 & 14) ^ 6) > 4) {
                    }
                    z16 = (((((i24 & 112) ^ 48) > 32 || !c0741q.m1462e(0)) && (i24 & 48) != 32) ? false : z11) | (((((i24 & 14) ^ 6) > 4 || !c0741q.m1465g(c3359d2)) && (i24 & 6) != 4) ? false : z11);
                    objM1438J5 = c0741q.m1438J();
                    if (z16) {
                        objM1438J5 = new C3368m(c3359d2);
                        c0741q.m1457b0(objM1438J5);
                    } else {
                        objM1438J5 = new C3368m(c3359d2);
                        c0741q.m1457b0(objM1438J5);
                    }
                    c3368m = (C3368m) objM1438J5;
                    c2387f = c3359d2.f11308u;
                    abstractC0746s0 = AbstractC2943b0.f10081l;
                    enumC0914j = (EnumC0914j) c0741q.m1470l(abstractC0746s0);
                    i9 = 512 | i17 | ((i11 << 3) & 458752) | (i11 & 3670016);
                    if (z4) {
                        c0741q.m1446S(-1890658823);
                        c0741q.m1476r(false);
                    } else {
                        c0741q.m1446S(-1890632411);
                        zM1465g3 = c0741q.m1465g(c3368m) | c0741q.m1465g(c2387f) | (((((i9 & 7168) ^ 3072) > 2048 || !c0741q.m1466h(false)) && (i9 & 3072) != 2048) ? false : z11) | c0741q.m1465g(enumC0914j) | (((((i9 & 458752) ^ 196608) > 131072 || !c0741q.m1465g(obj2)) && (i9 & 196608) != 131072) ? false : z11);
                        objM1438J6 = c0741q.m1438J();
                        if (zM1465g3) {
                            objM1438J6 = new C3319l(c3368m, c2387f, enumC0914j);
                            c0741q.m1457b0(objM1438J6);
                        } else {
                            objM1438J6 = new C3319l(c3368m, c2387f, enumC0914j);
                            c0741q.m1457b0(objM1438J6);
                        }
                        interfaceC1364lMo2415d = interfaceC1364lMo2415d.mo2415d((C3319l) objM1438J6);
                        c0741q.m1476r(false);
                    }
                    C3182g c3182g3 = c3359d2.f11304q;
                    context = (Context) c0741q.m1470l(AbstractC2915M.f9990b);
                    c3031z = (C3031Z) c0741q.m1470l(AbstractC3033a0.f10401a);
                    if (c3031z != null) {
                        c0741q.m1446S(1586021609);
                        zM1465g4 = c0741q.m1465g(context) | c0741q.m1465g(c3031z);
                        objM1438J7 = c0741q.m1438J();
                        if (zM1465g4) {
                            objM1438J7 = new C3046m(context, c3031z);
                            c0741q.m1457b0(objM1438J7);
                        } else {
                            objM1438J7 = new C3046m(context, c3031z);
                            c0741q.m1457b0(objM1438J7);
                        }
                        interfaceC3035b0 = (C3046m) objM1438J7;
                        z17 = false;
                        c0741q.m1476r(false);
                    } else {
                        z17 = false;
                        c0741q.m1446S(1586120933);
                        c0741q.m1476r(false);
                        interfaceC3035b0 = C3029X.f10394j;
                    }
                    InterfaceC3035b0 interfaceC3035b3 = interfaceC3035b0;
                    InterfaceC1364l interfaceC1364lMo2415d4 = interfaceC1364lMo2415d.mo2415d(AbstractC3057x.f10502b).mo2415d(interfaceC3035b3.mo5728c());
                    if (((EnumC0914j) c0741q.m1470l(abstractC0746s0)) == EnumC0914j.f3547j) {
                        z18 = z17;
                    } else {
                        z18 = z11;
                    }
                    c3359d3 = c3359d2;
                    interfaceC2310a2 = interfaceC2310a;
                    AbstractC2362y.m4632c(interfaceC0142c, AbstractC1663a.m3300a(AbstractC1653a.m3278b(interfaceC1364lMo2415d4, c3359d2, interfaceC3035b3, z4, z18, c3355k3, c3182g3, c3369n3).mo2415d(AbstractC2399r.m4717a(c1361i, c3359d3, new C3364i(c3359d3, null))), interfaceC2310a2), c3359d3.f11307t, interfaceC3206e3, c0741q, 0);
                } else {
                    z9 = false;
                }
                if ((i21 & 196608) == 131072) {
                    z10 = true;
                } else {
                    z10 = z9;
                }
                zM1465g = zM1465g7 | z10 | c0741q.m1465g(c0983c2);
                objM1438J = c0741q.m1438J();
                if (zM1465g) {
                    z11 = true;
                    c3359d2 = c3359d;
                    c0983c = c0983c2;
                    i8 = 4;
                    objM1438J = new C3377v(c3359d2, c3237x, f, c3367l2, interfaceC0142c2, interfaceC3202a, c1355c, c3171l2, c0983c);
                    interfaceC0142c = interfaceC0142c2;
                    c0741q.m1457b0(objM1438J);
                } else {
                    z11 = true;
                    c3359d2 = c3359d;
                    c0983c = c0983c2;
                    i8 = 4;
                    objM1438J = new C3377v(c3359d2, c3237x, f, c3367l2, interfaceC0142c2, interfaceC3202a, c1355c, c3171l2, c0983c);
                    interfaceC0142c = interfaceC0142c2;
                    c0741q.m1457b0(objM1438J);
                }
                InterfaceC3206e interfaceC3206e4 = (InterfaceC3206e) objM1438J;
                zM1466h = c0741q.m1466h(false) | ((((i14 ^ 6) > i8 || !c0741q.m1465g(c3359d2)) && (i13 & 6) != i8) ? false : z11);
                objM1438J2 = c0741q.m1438J();
                if (zM1466h) {
                    objM1438J2 = new C3365j(c3359d2, false);
                    c0741q.m1457b0(objM1438J2);
                } else {
                    objM1438J2 = new C3365j(c3359d2, false);
                    c0741q.m1457b0(objM1438J2);
                }
                C3365j c3365j4 = (C3365j) objM1438J2;
                if (r34 == 32) {
                    z12 = z11;
                } else {
                    z12 = false;
                }
                if ((i11 & 458752) == 131072) {
                    z13 = z11;
                } else {
                    z13 = false;
                }
                z14 = z12 | z13;
                objM1438J3 = c0741q.m1438J();
                if (z14) {
                    objM1438J3 = new C3355K(c3166g, c3359d2);
                    c0741q.m1457b0(objM1438J3);
                } else {
                    objM1438J3 = new C3355K(c3166g, c3359d2);
                    c0741q.m1457b0(objM1438J3);
                }
                C3355K c3355k4 = (C3355K) objM1438J3;
                interfaceC3100d = (InterfaceC3100d) c0741q.m1470l(AbstractC3106g.f10636a);
                if (i12 == 32) {
                    z15 = z11;
                } else {
                    z15 = false;
                }
                zM1465g2 = z15 | c0741q.m1465g(interfaceC3100d);
                objM1438J4 = c0741q.m1438J();
                if (zM1465g2) {
                    objM1438J4 = new C3369n(c3359d2, interfaceC3100d);
                    c0741q.m1457b0(objM1438J4);
                } else {
                    objM1438J4 = new C3369n(c3359d2, interfaceC3100d);
                    c0741q.m1457b0(objM1438J4);
                }
                C3369n c3369n4 = (C3369n) objM1438J4;
                interfaceC1364l2 = interfaceC1364l;
                interfaceC1364lM3291a = AbstractC1658b.m3291a(interfaceC1364l2.mo2415d(c3359d2.f11311x).mo2415d(c3359d2.f11309v), interfaceC0142c, c3365j4, z4);
                c1361i = C1361i.f4901a;
                if (z4) {
                    C3372q c3372q4 = new C3372q(false, c3359d2, c0983c);
                    AtomicInteger atomicInteger4 = AbstractC3249j.f11034a;
                    interfaceC1364lMo2415d = interfaceC1364lM3291a.mo2415d(new AppendedSemanticsElement(c3372q4, false));
                } else {
                    interfaceC1364lMo2415d = interfaceC1364lM3291a.mo2415d(c1361i);
                }
                int i25 = i14 | ((i11 >> 18) & 112);
                if (((i25 & 14) ^ 6) > 4) {
                }
                z16 = (((((i25 & 112) ^ 48) > 32 || !c0741q.m1462e(0)) && (i25 & 48) != 32) ? false : z11) | (((((i25 & 14) ^ 6) > 4 || !c0741q.m1465g(c3359d2)) && (i25 & 6) != 4) ? false : z11);
                objM1438J5 = c0741q.m1438J();
                if (z16) {
                    objM1438J5 = new C3368m(c3359d2);
                    c0741q.m1457b0(objM1438J5);
                } else {
                    objM1438J5 = new C3368m(c3359d2);
                    c0741q.m1457b0(objM1438J5);
                }
                c3368m = (C3368m) objM1438J5;
                c2387f = c3359d2.f11308u;
                abstractC0746s0 = AbstractC2943b0.f10081l;
                enumC0914j = (EnumC0914j) c0741q.m1470l(abstractC0746s0);
                i9 = 512 | i17 | ((i11 << 3) & 458752) | (i11 & 3670016);
                if (z4) {
                    c0741q.m1446S(-1890658823);
                    c0741q.m1476r(false);
                } else {
                    c0741q.m1446S(-1890632411);
                    zM1465g3 = c0741q.m1465g(c3368m) | c0741q.m1465g(c2387f) | (((((i9 & 7168) ^ 3072) > 2048 || !c0741q.m1466h(false)) && (i9 & 3072) != 2048) ? false : z11) | c0741q.m1465g(enumC0914j) | (((((i9 & 458752) ^ 196608) > 131072 || !c0741q.m1465g(obj2)) && (i9 & 196608) != 131072) ? false : z11);
                    objM1438J6 = c0741q.m1438J();
                    if (zM1465g3) {
                        objM1438J6 = new C3319l(c3368m, c2387f, enumC0914j);
                        c0741q.m1457b0(objM1438J6);
                    } else {
                        objM1438J6 = new C3319l(c3368m, c2387f, enumC0914j);
                        c0741q.m1457b0(objM1438J6);
                    }
                    interfaceC1364lMo2415d = interfaceC1364lMo2415d.mo2415d((C3319l) objM1438J6);
                    c0741q.m1476r(false);
                }
                C3182g c3182g4 = c3359d2.f11304q;
                context = (Context) c0741q.m1470l(AbstractC2915M.f9990b);
                c3031z = (C3031Z) c0741q.m1470l(AbstractC3033a0.f10401a);
                if (c3031z != null) {
                    c0741q.m1446S(1586021609);
                    zM1465g4 = c0741q.m1465g(context) | c0741q.m1465g(c3031z);
                    objM1438J7 = c0741q.m1438J();
                    if (zM1465g4) {
                        objM1438J7 = new C3046m(context, c3031z);
                        c0741q.m1457b0(objM1438J7);
                    } else {
                        objM1438J7 = new C3046m(context, c3031z);
                        c0741q.m1457b0(objM1438J7);
                    }
                    interfaceC3035b0 = (C3046m) objM1438J7;
                    z17 = false;
                    c0741q.m1476r(false);
                } else {
                    z17 = false;
                    c0741q.m1446S(1586120933);
                    c0741q.m1476r(false);
                    interfaceC3035b0 = C3029X.f10394j;
                }
                InterfaceC3035b0 interfaceC3035b4 = interfaceC3035b0;
                InterfaceC1364l interfaceC1364lMo2415d5 = interfaceC1364lMo2415d.mo2415d(AbstractC3057x.f10502b).mo2415d(interfaceC3035b4.mo5728c());
                if (((EnumC0914j) c0741q.m1470l(abstractC0746s0)) == EnumC0914j.f3547j) {
                    z18 = z17;
                } else {
                    z18 = z11;
                }
                c3359d3 = c3359d2;
                interfaceC2310a2 = interfaceC2310a;
                AbstractC2362y.m4632c(interfaceC0142c, AbstractC1663a.m3300a(AbstractC1653a.m3278b(interfaceC1364lMo2415d5, c3359d2, interfaceC3035b4, z4, z18, c3355k4, c3182g4, c3369n4).mo2415d(AbstractC2399r.m4717a(c1361i, c3359d3, new C3364i(c3359d3, null))), interfaceC2310a2), c3359d3.f11307t, interfaceC3206e4, c0741q, 0);
            } else {
                c3367l2 = c3367l;
            }
            if ((i21 & 12582912) == 8388608) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = z21 | z5;
            if (((i15 & 14) ^ 6) > 4) {
                c3171l2 = c3171l;
                if (!c0741q.m1465g(c3171l2)) {
                    z7 = z6;
                }
                z8 = true;
                boolean zM1465g8 = z7 | z8 | c0741q.m1465g(interfaceC3202a);
                if (((i21 & 458752) ^ 196608) > 131072) {
                    z9 = false;
                    if (!c0741q.m1462e(0)) {
                        z10 = true;
                    }
                    zM1465g = zM1465g8 | z10 | c0741q.m1465g(c0983c2);
                    objM1438J = c0741q.m1438J();
                    if (zM1465g) {
                        z11 = true;
                        c3359d2 = c3359d;
                        c0983c = c0983c2;
                        i8 = 4;
                        objM1438J = new C3377v(c3359d2, c3237x, f, c3367l2, interfaceC0142c2, interfaceC3202a, c1355c, c3171l2, c0983c);
                        interfaceC0142c = interfaceC0142c2;
                        c0741q.m1457b0(objM1438J);
                    } else {
                        z11 = true;
                        c3359d2 = c3359d;
                        c0983c = c0983c2;
                        i8 = 4;
                        objM1438J = new C3377v(c3359d2, c3237x, f, c3367l2, interfaceC0142c2, interfaceC3202a, c1355c, c3171l2, c0983c);
                        interfaceC0142c = interfaceC0142c2;
                        c0741q.m1457b0(objM1438J);
                    }
                    InterfaceC3206e interfaceC3206e5 = (InterfaceC3206e) objM1438J;
                    zM1466h = c0741q.m1466h(false) | ((((i14 ^ 6) > i8 || !c0741q.m1465g(c3359d2)) && (i13 & 6) != i8) ? false : z11);
                    objM1438J2 = c0741q.m1438J();
                    if (zM1466h) {
                        objM1438J2 = new C3365j(c3359d2, false);
                        c0741q.m1457b0(objM1438J2);
                    } else {
                        objM1438J2 = new C3365j(c3359d2, false);
                        c0741q.m1457b0(objM1438J2);
                    }
                    C3365j c3365j5 = (C3365j) objM1438J2;
                    if (r34 == 32) {
                        z12 = z11;
                    } else {
                        z12 = false;
                    }
                    if ((i11 & 458752) == 131072) {
                        z13 = z11;
                    } else {
                        z13 = false;
                    }
                    z14 = z12 | z13;
                    objM1438J3 = c0741q.m1438J();
                    if (z14) {
                        objM1438J3 = new C3355K(c3166g, c3359d2);
                        c0741q.m1457b0(objM1438J3);
                    } else {
                        objM1438J3 = new C3355K(c3166g, c3359d2);
                        c0741q.m1457b0(objM1438J3);
                    }
                    C3355K c3355k5 = (C3355K) objM1438J3;
                    interfaceC3100d = (InterfaceC3100d) c0741q.m1470l(AbstractC3106g.f10636a);
                    if (i12 == 32) {
                        z15 = z11;
                    } else {
                        z15 = false;
                    }
                    zM1465g2 = z15 | c0741q.m1465g(interfaceC3100d);
                    objM1438J4 = c0741q.m1438J();
                    if (zM1465g2) {
                        objM1438J4 = new C3369n(c3359d2, interfaceC3100d);
                        c0741q.m1457b0(objM1438J4);
                    } else {
                        objM1438J4 = new C3369n(c3359d2, interfaceC3100d);
                        c0741q.m1457b0(objM1438J4);
                    }
                    C3369n c3369n5 = (C3369n) objM1438J4;
                    interfaceC1364l2 = interfaceC1364l;
                    interfaceC1364lM3291a = AbstractC1658b.m3291a(interfaceC1364l2.mo2415d(c3359d2.f11311x).mo2415d(c3359d2.f11309v), interfaceC0142c, c3365j5, z4);
                    c1361i = C1361i.f4901a;
                    if (z4) {
                        C3372q c3372q5 = new C3372q(false, c3359d2, c0983c);
                        AtomicInteger atomicInteger5 = AbstractC3249j.f11034a;
                        interfaceC1364lMo2415d = interfaceC1364lM3291a.mo2415d(new AppendedSemanticsElement(c3372q5, false));
                    } else {
                        interfaceC1364lMo2415d = interfaceC1364lM3291a.mo2415d(c1361i);
                    }
                    int i26 = i14 | ((i11 >> 18) & 112);
                    if (((i26 & 14) ^ 6) > 4) {
                    }
                    z16 = (((((i26 & 112) ^ 48) > 32 || !c0741q.m1462e(0)) && (i26 & 48) != 32) ? false : z11) | (((((i26 & 14) ^ 6) > 4 || !c0741q.m1465g(c3359d2)) && (i26 & 6) != 4) ? false : z11);
                    objM1438J5 = c0741q.m1438J();
                    if (z16) {
                        objM1438J5 = new C3368m(c3359d2);
                        c0741q.m1457b0(objM1438J5);
                    } else {
                        objM1438J5 = new C3368m(c3359d2);
                        c0741q.m1457b0(objM1438J5);
                    }
                    c3368m = (C3368m) objM1438J5;
                    c2387f = c3359d2.f11308u;
                    abstractC0746s0 = AbstractC2943b0.f10081l;
                    enumC0914j = (EnumC0914j) c0741q.m1470l(abstractC0746s0);
                    i9 = 512 | i17 | ((i11 << 3) & 458752) | (i11 & 3670016);
                    if (z4) {
                        c0741q.m1446S(-1890658823);
                        c0741q.m1476r(false);
                    } else {
                        c0741q.m1446S(-1890632411);
                        zM1465g3 = c0741q.m1465g(c3368m) | c0741q.m1465g(c2387f) | (((((i9 & 7168) ^ 3072) > 2048 || !c0741q.m1466h(false)) && (i9 & 3072) != 2048) ? false : z11) | c0741q.m1465g(enumC0914j) | (((((i9 & 458752) ^ 196608) > 131072 || !c0741q.m1465g(obj2)) && (i9 & 196608) != 131072) ? false : z11);
                        objM1438J6 = c0741q.m1438J();
                        if (zM1465g3) {
                            objM1438J6 = new C3319l(c3368m, c2387f, enumC0914j);
                            c0741q.m1457b0(objM1438J6);
                        } else {
                            objM1438J6 = new C3319l(c3368m, c2387f, enumC0914j);
                            c0741q.m1457b0(objM1438J6);
                        }
                        interfaceC1364lMo2415d = interfaceC1364lMo2415d.mo2415d((C3319l) objM1438J6);
                        c0741q.m1476r(false);
                    }
                    C3182g c3182g5 = c3359d2.f11304q;
                    context = (Context) c0741q.m1470l(AbstractC2915M.f9990b);
                    c3031z = (C3031Z) c0741q.m1470l(AbstractC3033a0.f10401a);
                    if (c3031z != null) {
                        c0741q.m1446S(1586021609);
                        zM1465g4 = c0741q.m1465g(context) | c0741q.m1465g(c3031z);
                        objM1438J7 = c0741q.m1438J();
                        if (zM1465g4) {
                            objM1438J7 = new C3046m(context, c3031z);
                            c0741q.m1457b0(objM1438J7);
                        } else {
                            objM1438J7 = new C3046m(context, c3031z);
                            c0741q.m1457b0(objM1438J7);
                        }
                        interfaceC3035b0 = (C3046m) objM1438J7;
                        z17 = false;
                        c0741q.m1476r(false);
                    } else {
                        z17 = false;
                        c0741q.m1446S(1586120933);
                        c0741q.m1476r(false);
                        interfaceC3035b0 = C3029X.f10394j;
                    }
                    InterfaceC3035b0 interfaceC3035b5 = interfaceC3035b0;
                    InterfaceC1364l interfaceC1364lMo2415d6 = interfaceC1364lMo2415d.mo2415d(AbstractC3057x.f10502b).mo2415d(interfaceC3035b5.mo5728c());
                    if (((EnumC0914j) c0741q.m1470l(abstractC0746s0)) == EnumC0914j.f3547j) {
                        z18 = z17;
                    } else {
                        z18 = z11;
                    }
                    c3359d3 = c3359d2;
                    interfaceC2310a2 = interfaceC2310a;
                    AbstractC2362y.m4632c(interfaceC0142c, AbstractC1663a.m3300a(AbstractC1653a.m3278b(interfaceC1364lMo2415d6, c3359d2, interfaceC3035b5, z4, z18, c3355k5, c3182g5, c3369n5).mo2415d(AbstractC2399r.m4717a(c1361i, c3359d3, new C3364i(c3359d3, null))), interfaceC2310a2), c3359d3.f11307t, interfaceC3206e5, c0741q, 0);
                } else {
                    z9 = false;
                }
                if ((i21 & 196608) == 131072) {
                    z10 = true;
                } else {
                    z10 = z9;
                }
                zM1465g = zM1465g8 | z10 | c0741q.m1465g(c0983c2);
                objM1438J = c0741q.m1438J();
                if (zM1465g) {
                    z11 = true;
                    c3359d2 = c3359d;
                    c0983c = c0983c2;
                    i8 = 4;
                    objM1438J = new C3377v(c3359d2, c3237x, f, c3367l2, interfaceC0142c2, interfaceC3202a, c1355c, c3171l2, c0983c);
                    interfaceC0142c = interfaceC0142c2;
                    c0741q.m1457b0(objM1438J);
                } else {
                    z11 = true;
                    c3359d2 = c3359d;
                    c0983c = c0983c2;
                    i8 = 4;
                    objM1438J = new C3377v(c3359d2, c3237x, f, c3367l2, interfaceC0142c2, interfaceC3202a, c1355c, c3171l2, c0983c);
                    interfaceC0142c = interfaceC0142c2;
                    c0741q.m1457b0(objM1438J);
                }
                InterfaceC3206e interfaceC3206e6 = (InterfaceC3206e) objM1438J;
                zM1466h = c0741q.m1466h(false) | ((((i14 ^ 6) > i8 || !c0741q.m1465g(c3359d2)) && (i13 & 6) != i8) ? false : z11);
                objM1438J2 = c0741q.m1438J();
                if (zM1466h) {
                    objM1438J2 = new C3365j(c3359d2, false);
                    c0741q.m1457b0(objM1438J2);
                } else {
                    objM1438J2 = new C3365j(c3359d2, false);
                    c0741q.m1457b0(objM1438J2);
                }
                C3365j c3365j6 = (C3365j) objM1438J2;
                if (r34 == 32) {
                    z12 = z11;
                } else {
                    z12 = false;
                }
                if ((i11 & 458752) == 131072) {
                    z13 = z11;
                } else {
                    z13 = false;
                }
                z14 = z12 | z13;
                objM1438J3 = c0741q.m1438J();
                if (z14) {
                    objM1438J3 = new C3355K(c3166g, c3359d2);
                    c0741q.m1457b0(objM1438J3);
                } else {
                    objM1438J3 = new C3355K(c3166g, c3359d2);
                    c0741q.m1457b0(objM1438J3);
                }
                C3355K c3355k6 = (C3355K) objM1438J3;
                interfaceC3100d = (InterfaceC3100d) c0741q.m1470l(AbstractC3106g.f10636a);
                if (i12 == 32) {
                    z15 = z11;
                } else {
                    z15 = false;
                }
                zM1465g2 = z15 | c0741q.m1465g(interfaceC3100d);
                objM1438J4 = c0741q.m1438J();
                if (zM1465g2) {
                    objM1438J4 = new C3369n(c3359d2, interfaceC3100d);
                    c0741q.m1457b0(objM1438J4);
                } else {
                    objM1438J4 = new C3369n(c3359d2, interfaceC3100d);
                    c0741q.m1457b0(objM1438J4);
                }
                C3369n c3369n6 = (C3369n) objM1438J4;
                interfaceC1364l2 = interfaceC1364l;
                interfaceC1364lM3291a = AbstractC1658b.m3291a(interfaceC1364l2.mo2415d(c3359d2.f11311x).mo2415d(c3359d2.f11309v), interfaceC0142c, c3365j6, z4);
                c1361i = C1361i.f4901a;
                if (z4) {
                    C3372q c3372q6 = new C3372q(false, c3359d2, c0983c);
                    AtomicInteger atomicInteger6 = AbstractC3249j.f11034a;
                    interfaceC1364lMo2415d = interfaceC1364lM3291a.mo2415d(new AppendedSemanticsElement(c3372q6, false));
                } else {
                    interfaceC1364lMo2415d = interfaceC1364lM3291a.mo2415d(c1361i);
                }
                int i27 = i14 | ((i11 >> 18) & 112);
                if (((i27 & 14) ^ 6) > 4) {
                }
                z16 = (((((i27 & 112) ^ 48) > 32 || !c0741q.m1462e(0)) && (i27 & 48) != 32) ? false : z11) | (((((i27 & 14) ^ 6) > 4 || !c0741q.m1465g(c3359d2)) && (i27 & 6) != 4) ? false : z11);
                objM1438J5 = c0741q.m1438J();
                if (z16) {
                    objM1438J5 = new C3368m(c3359d2);
                    c0741q.m1457b0(objM1438J5);
                } else {
                    objM1438J5 = new C3368m(c3359d2);
                    c0741q.m1457b0(objM1438J5);
                }
                c3368m = (C3368m) objM1438J5;
                c2387f = c3359d2.f11308u;
                abstractC0746s0 = AbstractC2943b0.f10081l;
                enumC0914j = (EnumC0914j) c0741q.m1470l(abstractC0746s0);
                i9 = 512 | i17 | ((i11 << 3) & 458752) | (i11 & 3670016);
                if (z4) {
                    c0741q.m1446S(-1890658823);
                    c0741q.m1476r(false);
                } else {
                    c0741q.m1446S(-1890632411);
                    zM1465g3 = c0741q.m1465g(c3368m) | c0741q.m1465g(c2387f) | (((((i9 & 7168) ^ 3072) > 2048 || !c0741q.m1466h(false)) && (i9 & 3072) != 2048) ? false : z11) | c0741q.m1465g(enumC0914j) | (((((i9 & 458752) ^ 196608) > 131072 || !c0741q.m1465g(obj2)) && (i9 & 196608) != 131072) ? false : z11);
                    objM1438J6 = c0741q.m1438J();
                    if (zM1465g3) {
                        objM1438J6 = new C3319l(c3368m, c2387f, enumC0914j);
                        c0741q.m1457b0(objM1438J6);
                    } else {
                        objM1438J6 = new C3319l(c3368m, c2387f, enumC0914j);
                        c0741q.m1457b0(objM1438J6);
                    }
                    interfaceC1364lMo2415d = interfaceC1364lMo2415d.mo2415d((C3319l) objM1438J6);
                    c0741q.m1476r(false);
                }
                C3182g c3182g6 = c3359d2.f11304q;
                context = (Context) c0741q.m1470l(AbstractC2915M.f9990b);
                c3031z = (C3031Z) c0741q.m1470l(AbstractC3033a0.f10401a);
                if (c3031z != null) {
                    c0741q.m1446S(1586021609);
                    zM1465g4 = c0741q.m1465g(context) | c0741q.m1465g(c3031z);
                    objM1438J7 = c0741q.m1438J();
                    if (zM1465g4) {
                        objM1438J7 = new C3046m(context, c3031z);
                        c0741q.m1457b0(objM1438J7);
                    } else {
                        objM1438J7 = new C3046m(context, c3031z);
                        c0741q.m1457b0(objM1438J7);
                    }
                    interfaceC3035b0 = (C3046m) objM1438J7;
                    z17 = false;
                    c0741q.m1476r(false);
                } else {
                    z17 = false;
                    c0741q.m1446S(1586120933);
                    c0741q.m1476r(false);
                    interfaceC3035b0 = C3029X.f10394j;
                }
                InterfaceC3035b0 interfaceC3035b6 = interfaceC3035b0;
                InterfaceC1364l interfaceC1364lMo2415d7 = interfaceC1364lMo2415d.mo2415d(AbstractC3057x.f10502b).mo2415d(interfaceC3035b6.mo5728c());
                if (((EnumC0914j) c0741q.m1470l(abstractC0746s0)) == EnumC0914j.f3547j) {
                    z18 = z17;
                } else {
                    z18 = z11;
                }
                c3359d3 = c3359d2;
                interfaceC2310a2 = interfaceC2310a;
                AbstractC2362y.m4632c(interfaceC0142c, AbstractC1663a.m3300a(AbstractC1653a.m3278b(interfaceC1364lMo2415d7, c3359d2, interfaceC3035b6, z4, z18, c3355k6, c3182g6, c3369n6).mo2415d(AbstractC2399r.m4717a(c1361i, c3359d3, new C3364i(c3359d3, null))), interfaceC2310a2), c3359d3.f11307t, interfaceC3206e6, c0741q, 0);
            } else {
                c3171l2 = c3171l;
            }
            z7 = z6;
            if ((i15 & 6) == 4) {
                z8 = true;
            } else {
                z8 = false;
            }
            boolean zM1465g9 = z7 | z8 | c0741q.m1465g(interfaceC3202a);
            if (((i21 & 458752) ^ 196608) > 131072) {
                z9 = false;
                if (!c0741q.m1462e(0)) {
                    z10 = true;
                }
                zM1465g = zM1465g9 | z10 | c0741q.m1465g(c0983c2);
                objM1438J = c0741q.m1438J();
                if (zM1465g) {
                    z11 = true;
                    c3359d2 = c3359d;
                    c0983c = c0983c2;
                    i8 = 4;
                    objM1438J = new C3377v(c3359d2, c3237x, f, c3367l2, interfaceC0142c2, interfaceC3202a, c1355c, c3171l2, c0983c);
                    interfaceC0142c = interfaceC0142c2;
                    c0741q.m1457b0(objM1438J);
                } else {
                    z11 = true;
                    c3359d2 = c3359d;
                    c0983c = c0983c2;
                    i8 = 4;
                    objM1438J = new C3377v(c3359d2, c3237x, f, c3367l2, interfaceC0142c2, interfaceC3202a, c1355c, c3171l2, c0983c);
                    interfaceC0142c = interfaceC0142c2;
                    c0741q.m1457b0(objM1438J);
                }
                InterfaceC3206e interfaceC3206e7 = (InterfaceC3206e) objM1438J;
                zM1466h = c0741q.m1466h(false) | ((((i14 ^ 6) > i8 || !c0741q.m1465g(c3359d2)) && (i13 & 6) != i8) ? false : z11);
                objM1438J2 = c0741q.m1438J();
                if (zM1466h) {
                    objM1438J2 = new C3365j(c3359d2, false);
                    c0741q.m1457b0(objM1438J2);
                } else {
                    objM1438J2 = new C3365j(c3359d2, false);
                    c0741q.m1457b0(objM1438J2);
                }
                C3365j c3365j7 = (C3365j) objM1438J2;
                if (r34 == 32) {
                    z12 = z11;
                } else {
                    z12 = false;
                }
                if ((i11 & 458752) == 131072) {
                    z13 = z11;
                } else {
                    z13 = false;
                }
                z14 = z12 | z13;
                objM1438J3 = c0741q.m1438J();
                if (z14) {
                    objM1438J3 = new C3355K(c3166g, c3359d2);
                    c0741q.m1457b0(objM1438J3);
                } else {
                    objM1438J3 = new C3355K(c3166g, c3359d2);
                    c0741q.m1457b0(objM1438J3);
                }
                C3355K c3355k7 = (C3355K) objM1438J3;
                interfaceC3100d = (InterfaceC3100d) c0741q.m1470l(AbstractC3106g.f10636a);
                if (i12 == 32) {
                    z15 = z11;
                } else {
                    z15 = false;
                }
                zM1465g2 = z15 | c0741q.m1465g(interfaceC3100d);
                objM1438J4 = c0741q.m1438J();
                if (zM1465g2) {
                    objM1438J4 = new C3369n(c3359d2, interfaceC3100d);
                    c0741q.m1457b0(objM1438J4);
                } else {
                    objM1438J4 = new C3369n(c3359d2, interfaceC3100d);
                    c0741q.m1457b0(objM1438J4);
                }
                C3369n c3369n7 = (C3369n) objM1438J4;
                interfaceC1364l2 = interfaceC1364l;
                interfaceC1364lM3291a = AbstractC1658b.m3291a(interfaceC1364l2.mo2415d(c3359d2.f11311x).mo2415d(c3359d2.f11309v), interfaceC0142c, c3365j7, z4);
                c1361i = C1361i.f4901a;
                if (z4) {
                    C3372q c3372q7 = new C3372q(false, c3359d2, c0983c);
                    AtomicInteger atomicInteger7 = AbstractC3249j.f11034a;
                    interfaceC1364lMo2415d = interfaceC1364lM3291a.mo2415d(new AppendedSemanticsElement(c3372q7, false));
                } else {
                    interfaceC1364lMo2415d = interfaceC1364lM3291a.mo2415d(c1361i);
                }
                int i28 = i14 | ((i11 >> 18) & 112);
                if (((i28 & 14) ^ 6) > 4) {
                }
                z16 = (((((i28 & 112) ^ 48) > 32 || !c0741q.m1462e(0)) && (i28 & 48) != 32) ? false : z11) | (((((i28 & 14) ^ 6) > 4 || !c0741q.m1465g(c3359d2)) && (i28 & 6) != 4) ? false : z11);
                objM1438J5 = c0741q.m1438J();
                if (z16) {
                    objM1438J5 = new C3368m(c3359d2);
                    c0741q.m1457b0(objM1438J5);
                } else {
                    objM1438J5 = new C3368m(c3359d2);
                    c0741q.m1457b0(objM1438J5);
                }
                c3368m = (C3368m) objM1438J5;
                c2387f = c3359d2.f11308u;
                abstractC0746s0 = AbstractC2943b0.f10081l;
                enumC0914j = (EnumC0914j) c0741q.m1470l(abstractC0746s0);
                i9 = 512 | i17 | ((i11 << 3) & 458752) | (i11 & 3670016);
                if (z4) {
                    c0741q.m1446S(-1890658823);
                    c0741q.m1476r(false);
                } else {
                    c0741q.m1446S(-1890632411);
                    zM1465g3 = c0741q.m1465g(c3368m) | c0741q.m1465g(c2387f) | (((((i9 & 7168) ^ 3072) > 2048 || !c0741q.m1466h(false)) && (i9 & 3072) != 2048) ? false : z11) | c0741q.m1465g(enumC0914j) | (((((i9 & 458752) ^ 196608) > 131072 || !c0741q.m1465g(obj2)) && (i9 & 196608) != 131072) ? false : z11);
                    objM1438J6 = c0741q.m1438J();
                    if (zM1465g3) {
                        objM1438J6 = new C3319l(c3368m, c2387f, enumC0914j);
                        c0741q.m1457b0(objM1438J6);
                    } else {
                        objM1438J6 = new C3319l(c3368m, c2387f, enumC0914j);
                        c0741q.m1457b0(objM1438J6);
                    }
                    interfaceC1364lMo2415d = interfaceC1364lMo2415d.mo2415d((C3319l) objM1438J6);
                    c0741q.m1476r(false);
                }
                C3182g c3182g7 = c3359d2.f11304q;
                context = (Context) c0741q.m1470l(AbstractC2915M.f9990b);
                c3031z = (C3031Z) c0741q.m1470l(AbstractC3033a0.f10401a);
                if (c3031z != null) {
                    c0741q.m1446S(1586021609);
                    zM1465g4 = c0741q.m1465g(context) | c0741q.m1465g(c3031z);
                    objM1438J7 = c0741q.m1438J();
                    if (zM1465g4) {
                        objM1438J7 = new C3046m(context, c3031z);
                        c0741q.m1457b0(objM1438J7);
                    } else {
                        objM1438J7 = new C3046m(context, c3031z);
                        c0741q.m1457b0(objM1438J7);
                    }
                    interfaceC3035b0 = (C3046m) objM1438J7;
                    z17 = false;
                    c0741q.m1476r(false);
                } else {
                    z17 = false;
                    c0741q.m1446S(1586120933);
                    c0741q.m1476r(false);
                    interfaceC3035b0 = C3029X.f10394j;
                }
                InterfaceC3035b0 interfaceC3035b7 = interfaceC3035b0;
                InterfaceC1364l interfaceC1364lMo2415d8 = interfaceC1364lMo2415d.mo2415d(AbstractC3057x.f10502b).mo2415d(interfaceC3035b7.mo5728c());
                if (((EnumC0914j) c0741q.m1470l(abstractC0746s0)) == EnumC0914j.f3547j) {
                    z18 = z17;
                } else {
                    z18 = z11;
                }
                c3359d3 = c3359d2;
                interfaceC2310a2 = interfaceC2310a;
                AbstractC2362y.m4632c(interfaceC0142c, AbstractC1663a.m3300a(AbstractC1653a.m3278b(interfaceC1364lMo2415d8, c3359d2, interfaceC3035b7, z4, z18, c3355k7, c3182g7, c3369n7).mo2415d(AbstractC2399r.m4717a(c1361i, c3359d3, new C3364i(c3359d3, null))), interfaceC2310a2), c3359d3.f11307t, interfaceC3206e7, c0741q, 0);
            } else {
                z9 = false;
            }
            if ((i21 & 196608) == 131072) {
                z10 = true;
            } else {
                z10 = z9;
            }
            zM1465g = zM1465g9 | z10 | c0741q.m1465g(c0983c2);
            objM1438J = c0741q.m1438J();
            if (zM1465g) {
                z11 = true;
                c3359d2 = c3359d;
                c0983c = c0983c2;
                i8 = 4;
                objM1438J = new C3377v(c3359d2, c3237x, f, c3367l2, interfaceC0142c2, interfaceC3202a, c1355c, c3171l2, c0983c);
                interfaceC0142c = interfaceC0142c2;
                c0741q.m1457b0(objM1438J);
            } else {
                z11 = true;
                c3359d2 = c3359d;
                c0983c = c0983c2;
                i8 = 4;
                objM1438J = new C3377v(c3359d2, c3237x, f, c3367l2, interfaceC0142c2, interfaceC3202a, c1355c, c3171l2, c0983c);
                interfaceC0142c = interfaceC0142c2;
                c0741q.m1457b0(objM1438J);
            }
            InterfaceC3206e interfaceC3206e8 = (InterfaceC3206e) objM1438J;
            zM1466h = c0741q.m1466h(false) | ((((i14 ^ 6) > i8 || !c0741q.m1465g(c3359d2)) && (i13 & 6) != i8) ? false : z11);
            objM1438J2 = c0741q.m1438J();
            if (zM1466h) {
                objM1438J2 = new C3365j(c3359d2, false);
                c0741q.m1457b0(objM1438J2);
            } else {
                objM1438J2 = new C3365j(c3359d2, false);
                c0741q.m1457b0(objM1438J2);
            }
            C3365j c3365j8 = (C3365j) objM1438J2;
            if (r34 == 32) {
                z12 = z11;
            } else {
                z12 = false;
            }
            if ((i11 & 458752) == 131072) {
                z13 = z11;
            } else {
                z13 = false;
            }
            z14 = z12 | z13;
            objM1438J3 = c0741q.m1438J();
            if (z14) {
                objM1438J3 = new C3355K(c3166g, c3359d2);
                c0741q.m1457b0(objM1438J3);
            } else {
                objM1438J3 = new C3355K(c3166g, c3359d2);
                c0741q.m1457b0(objM1438J3);
            }
            C3355K c3355k8 = (C3355K) objM1438J3;
            interfaceC3100d = (InterfaceC3100d) c0741q.m1470l(AbstractC3106g.f10636a);
            if (i12 == 32) {
                z15 = z11;
            } else {
                z15 = false;
            }
            zM1465g2 = z15 | c0741q.m1465g(interfaceC3100d);
            objM1438J4 = c0741q.m1438J();
            if (zM1465g2) {
                objM1438J4 = new C3369n(c3359d2, interfaceC3100d);
                c0741q.m1457b0(objM1438J4);
            } else {
                objM1438J4 = new C3369n(c3359d2, interfaceC3100d);
                c0741q.m1457b0(objM1438J4);
            }
            C3369n c3369n8 = (C3369n) objM1438J4;
            interfaceC1364l2 = interfaceC1364l;
            interfaceC1364lM3291a = AbstractC1658b.m3291a(interfaceC1364l2.mo2415d(c3359d2.f11311x).mo2415d(c3359d2.f11309v), interfaceC0142c, c3365j8, z4);
            c1361i = C1361i.f4901a;
            if (z4) {
                C3372q c3372q8 = new C3372q(false, c3359d2, c0983c);
                AtomicInteger atomicInteger8 = AbstractC3249j.f11034a;
                interfaceC1364lMo2415d = interfaceC1364lM3291a.mo2415d(new AppendedSemanticsElement(c3372q8, false));
            } else {
                interfaceC1364lMo2415d = interfaceC1364lM3291a.mo2415d(c1361i);
            }
            int i29 = i14 | ((i11 >> 18) & 112);
            if (((i29 & 14) ^ 6) > 4) {
            }
            z16 = (((((i29 & 112) ^ 48) > 32 || !c0741q.m1462e(0)) && (i29 & 48) != 32) ? false : z11) | (((((i29 & 14) ^ 6) > 4 || !c0741q.m1465g(c3359d2)) && (i29 & 6) != 4) ? false : z11);
            objM1438J5 = c0741q.m1438J();
            if (z16) {
                objM1438J5 = new C3368m(c3359d2);
                c0741q.m1457b0(objM1438J5);
            } else {
                objM1438J5 = new C3368m(c3359d2);
                c0741q.m1457b0(objM1438J5);
            }
            c3368m = (C3368m) objM1438J5;
            c2387f = c3359d2.f11308u;
            abstractC0746s0 = AbstractC2943b0.f10081l;
            enumC0914j = (EnumC0914j) c0741q.m1470l(abstractC0746s0);
            i9 = 512 | i17 | ((i11 << 3) & 458752) | (i11 & 3670016);
            if (z4) {
                c0741q.m1446S(-1890658823);
                c0741q.m1476r(false);
            } else {
                c0741q.m1446S(-1890632411);
                zM1465g3 = c0741q.m1465g(c3368m) | c0741q.m1465g(c2387f) | (((((i9 & 7168) ^ 3072) > 2048 || !c0741q.m1466h(false)) && (i9 & 3072) != 2048) ? false : z11) | c0741q.m1465g(enumC0914j) | (((((i9 & 458752) ^ 196608) > 131072 || !c0741q.m1465g(obj2)) && (i9 & 196608) != 131072) ? false : z11);
                objM1438J6 = c0741q.m1438J();
                if (zM1465g3) {
                    objM1438J6 = new C3319l(c3368m, c2387f, enumC0914j);
                    c0741q.m1457b0(objM1438J6);
                } else {
                    objM1438J6 = new C3319l(c3368m, c2387f, enumC0914j);
                    c0741q.m1457b0(objM1438J6);
                }
                interfaceC1364lMo2415d = interfaceC1364lMo2415d.mo2415d((C3319l) objM1438J6);
                c0741q.m1476r(false);
            }
            C3182g c3182g8 = c3359d2.f11304q;
            context = (Context) c0741q.m1470l(AbstractC2915M.f9990b);
            c3031z = (C3031Z) c0741q.m1470l(AbstractC3033a0.f10401a);
            if (c3031z != null) {
                c0741q.m1446S(1586021609);
                zM1465g4 = c0741q.m1465g(context) | c0741q.m1465g(c3031z);
                objM1438J7 = c0741q.m1438J();
                if (zM1465g4) {
                    objM1438J7 = new C3046m(context, c3031z);
                    c0741q.m1457b0(objM1438J7);
                } else {
                    objM1438J7 = new C3046m(context, c3031z);
                    c0741q.m1457b0(objM1438J7);
                }
                interfaceC3035b0 = (C3046m) objM1438J7;
                z17 = false;
                c0741q.m1476r(false);
            } else {
                z17 = false;
                c0741q.m1446S(1586120933);
                c0741q.m1476r(false);
                interfaceC3035b0 = C3029X.f10394j;
            }
            InterfaceC3035b0 interfaceC3035b8 = interfaceC3035b0;
            InterfaceC1364l interfaceC1364lMo2415d9 = interfaceC1364lMo2415d.mo2415d(AbstractC3057x.f10502b).mo2415d(interfaceC3035b8.mo5728c());
            if (((EnumC0914j) c0741q.m1470l(abstractC0746s0)) == EnumC0914j.f3547j) {
                z18 = z17;
            } else {
                z18 = z11;
            }
            c3359d3 = c3359d2;
            interfaceC2310a2 = interfaceC2310a;
            AbstractC2362y.m4632c(interfaceC0142c, AbstractC1663a.m3300a(AbstractC1653a.m3278b(interfaceC1364lMo2415d9, c3359d2, interfaceC3035b8, z4, z18, c3355k8, c3182g8, c3369n8).mo2415d(AbstractC2399r.m4717a(c1361i, c3359d3, new C3364i(c3359d3, null))), interfaceC2310a2), c3359d3.f11307t, interfaceC3206e8, c0741q, 0);
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C3360e(interfaceC1364l2, c3359d3, c3237x, c3166g, z4, f, c3367l, interfaceC2310a2, c1355c, c3171l, c1192b, i4, i5);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m4573b(C0741q c0741q, InterfaceC1364l interfaceC1364l) {
        C3224k c3224k = C3224k.f10951c;
        int i4 = c0741q.f2999P;
        InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q, interfaceC1364l);
        InterfaceC0740p0 interfaceC0740p0M1472n = c0741q.m1472n();
        InterfaceC2773g.f9532h.getClass();
        C2781k c2781k = C2771f.f9527b;
        C2488j0 c2488j0 = c0741q.f3000a;
        c0741q.m1449V();
        if (c0741q.f2998O) {
            c0741q.m1471m(c2781k);
        } else {
            c0741q.m1463e0();
        }
        C0713d.m1376N(c0741q, c3224k, C2771f.f9530e);
        C0713d.m1376N(c0741q, interfaceC0740p0M1472n, C2771f.f9529d);
        C0713d.m1376N(c0741q, interfaceC1364lM2429b, C2771f.f9528c);
        C2769e c2769e = C2771f.f9531f;
        if (c0741q.f2998O || !AbstractC3284h.m5894a(c0741q.m1438J(), Integer.valueOf(i4))) {
            AbstractC1489d.m2670t(i4, c0741q, i4, c2769e);
        }
        c0741q.m1476r(true);
    }

    /* JADX INFO: renamed from: c */
    public static final long m4574c(int i4, int i5) {
        if (i4 < 0) {
            throw new IllegalArgumentException(("start cannot be negative. [start: " + i4 + ", end: " + i5 + ']').toString());
        }
        if (i5 >= 0) {
            long j4 = (((long) i5) & 4294967295L) | (((long) i4) << 32);
            int i6 = C3410z.f11607c;
            return j4;
        }
        throw new IllegalArgumentException(("end cannot be negative. [start: " + i4 + ", end: " + i5 + ']').toString());
    }

    /* JADX INFO: renamed from: d */
    public static final void m4575d(C3376u c3376u, Object obj, int i4, Object obj2, C0741q c0741q, int i5) {
        int i6;
        c0741q.m1447T(1439843069);
        if ((i5 & 6) == 0) {
            i6 = (c0741q.m1465g(c3376u) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0741q.m1465g(obj) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0741q.m1462e(i4) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0741q.m1465g(obj2) ? 2048 : 1024;
        }
        if ((i6 & 1171) == 1170 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else {
            ((InterfaceC1246c) obj).mo2247c(obj2, AbstractC1197g.m2143b(980966366, new C3322o(i4, obj2, c3376u), c0741q), c0741q, 48);
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C3323p(c3376u, obj, i4, obj2, i5);
        }
    }

    /* JADX INFO: renamed from: e */
    public static ArrayList m4576e(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new C2346i(objArr, true));
    }

    /* JADX INFO: renamed from: f */
    public static C2443b m4577f(C2443b c2443b) {
        c2443b.m4789h();
        c2443b.f8470k = true;
        return c2443b.f8469j > 0 ? c2443b : C2443b.f8467l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [j3.t] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: g */
    public static final boolean m4578g(ArrayList arrayList) {
        ?? arrayList2;
        long j4;
        if (arrayList.size() >= 2) {
            if (arrayList.size() == 0 || arrayList.size() == 1) {
                arrayList2 = C2357t.f8136i;
            } else {
                arrayList2 = new ArrayList();
                Object obj = arrayList.get(0);
                int iM4588q = m4588q(arrayList);
                int i4 = 0;
                while (i4 < iM4588q) {
                    i4++;
                    Object obj2 = arrayList.get(i4);
                    C3252m c3252m = (C3252m) obj2;
                    C3252m c3252m2 = (C3252m) obj;
                    arrayList2.add(new C1506c(AbstractC2686a.m5193e(Math.abs(C1506c.m2722d(c3252m2.m5842e().m2729a()) - C1506c.m2722d(c3252m.m5842e().m2729a())), Math.abs(C1506c.m2723e(c3252m2.m5842e().m2729a()) - C1506c.m2723e(c3252m.m5842e().m2729a())))));
                    obj = obj2;
                }
            }
            if (arrayList2.size() == 1) {
                j4 = ((C1506c) AbstractC2349l.m4547S(arrayList2)).f5254a;
            } else {
                if (arrayList2.isEmpty()) {
                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                }
                Object objM4547S = AbstractC2349l.m4547S(arrayList2);
                int iM4588q2 = m4588q(arrayList2);
                if (1 <= iM4588q2) {
                    int i5 = 1;
                    while (true) {
                        objM4547S = new C1506c(C1506c.m2726h(((C1506c) objM4547S).f5254a, ((C1506c) arrayList2.get(i5)).f5254a));
                        if (i5 == iM4588q2) {
                            break;
                        }
                        i5++;
                    }
                }
                j4 = ((C1506c) objM4547S).f5254a;
            }
            if (C1506c.m2723e(j4) >= C1506c.m2722d(j4)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static Bundle m4579h(Parcel parcel, int i4) {
        int iM4596y = m4596y(parcel, i4);
        int iDataPosition = parcel.dataPosition();
        if (iM4596y == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iM4596y);
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public static InterfaceC2542c m4580i(InterfaceC2542c interfaceC2542c, InterfaceC2542c interfaceC2542c2, InterfaceC3206e interfaceC3206e) {
        AbstractC3284h.m5898e(interfaceC3206e, "<this>");
        if (interfaceC3206e instanceof AbstractC2664a) {
            return ((AbstractC2664a) interfaceC3206e).mo584k(interfaceC2542c, interfaceC2542c2);
        }
        InterfaceC2547h context = interfaceC2542c2.getContext();
        return context == C2548i.f8781i ? new C2578b(interfaceC2542c2, interfaceC2542c, interfaceC3206e) : new C2579c(interfaceC2542c2, context, interfaceC3206e, interfaceC2542c);
    }

    /* JADX INFO: renamed from: j */
    public static Parcelable m4581j(Parcel parcel, int i4, Parcelable.Creator creator) {
        int iM4596y = m4596y(parcel, i4);
        int iDataPosition = parcel.dataPosition();
        if (iM4596y == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iM4596y);
        return parcelable;
    }

    /* JADX INFO: renamed from: k */
    public static String m4582k(Parcel parcel, int i4) {
        int iM4596y = m4596y(parcel, i4);
        int iDataPosition = parcel.dataPosition();
        if (iM4596y == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iM4596y);
        return string;
    }

    /* JADX INFO: renamed from: l */
    public static Object[] m4583l(Parcel parcel, int i4, Parcelable.Creator creator) {
        int iM4596y = m4596y(parcel, i4);
        int iDataPosition = parcel.dataPosition();
        if (iM4596y == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iM4596y);
        return objArrCreateTypedArray;
    }

    /* JADX INFO: renamed from: m */
    public static ArrayList m4584m(Parcel parcel, int i4, Parcelable.Creator creator) {
        int iM4596y = m4596y(parcel, i4);
        int iDataPosition = parcel.dataPosition();
        if (iM4596y == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iM4596y);
        return arrayListCreateTypedArrayList;
    }

    /* JADX INFO: renamed from: n */
    public static final float m4585n(AbstractC3348D abstractC3348D) {
        return abstractC3348D.m5939h().f11422e == EnumC3080L.f10572j ? C1506c.m2722d(abstractC3348D.m5943l()) : C1506c.m2723e(abstractC3348D.m5943l());
    }

    /* JADX INFO: renamed from: o */
    public static void m4586o(Parcel parcel, int i4) {
        if (parcel.dataPosition() != i4) {
            throw new C0017c(AbstractC1489d.m2665o(i4, "Overread allowed size end="), parcel);
        }
    }

    /* JADX INFO: renamed from: p */
    public static C0044d m4587p(Collection collection) {
        AbstractC3284h.m5898e(collection, "<this>");
        return new C0044d(0, collection.size() - 1, 1);
    }

    /* JADX INFO: renamed from: q */
    public static int m4588q(List list) {
        AbstractC3284h.m5898e(list, "<this>");
        return list.size() - 1;
    }

    /* JADX INFO: renamed from: r */
    public static InterfaceC2542c m4589r(InterfaceC2542c interfaceC2542c) {
        AbstractC3284h.m5898e(interfaceC2542c, "<this>");
        AbstractC2666c abstractC2666c = interfaceC2542c instanceof AbstractC2666c ? (AbstractC2666c) interfaceC2542c : null;
        if (abstractC2666c == null || (interfaceC2542c = abstractC2666c.f9070k) != null) {
            return interfaceC2542c;
        }
        InterfaceC2544e interfaceC2544e = (InterfaceC2544e) abstractC2666c.getContext().mo1163s(C2543d.f8780i);
        InterfaceC2542c c0986f = interfaceC2544e != null ? new C0986f((AbstractC0612r) interfaceC2544e, abstractC2666c) : abstractC2666c;
        abstractC2666c.f9070k = c0986f;
        return c0986f;
    }

    /* JADX INFO: renamed from: s */
    public static final boolean m4590s(AbstractC3348D abstractC3348D) {
        abstractC3348D.m5939h().getClass();
        m4585n(abstractC3348D);
        return m4585n(abstractC3348D) <= 0.0f;
    }

    /* JADX INFO: renamed from: t */
    public static List m4591t(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        AbstractC3284h.m5897d(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    /* JADX INFO: renamed from: u */
    public static List m4592u(Object... objArr) {
        return objArr.length > 0 ? AbstractC2348k.m4531m0(objArr) : C2357t.f8136i;
    }

    /* JADX INFO: renamed from: v */
    public static ArrayList m4593v(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new C2346i(objArr, true));
    }

    /* JADX INFO: renamed from: w */
    public static boolean m4594w(Parcel parcel, int i4) {
        m4571I(parcel, i4, 4);
        return parcel.readInt() != 0;
    }

    /* JADX INFO: renamed from: x */
    public static int m4595x(Parcel parcel, int i4) {
        m4571I(parcel, i4, 4);
        return parcel.readInt();
    }

    /* JADX INFO: renamed from: y */
    public static int m4596y(Parcel parcel, int i4) {
        return (i4 & (-65536)) != -65536 ? (char) (i4 >> 16) : parcel.readInt();
    }

    /* JADX INFO: renamed from: z */
    public static final void m4597z(C1833h c1833h, C3252m c3252m) {
        Object obj = c3252m.m5845i().f11031i.get(C3255p.f11068g);
        if (obj == null) {
            obj = null;
        }
        if (obj != null) {
            throw new ClassCastException();
        }
        C3252m c3252mM5846j = c3252m.m5846j();
        if (c3252mM5846j == null) {
            return;
        }
        Object obj2 = c3252mM5846j.m5845i().f11031i.get(C3255p.f11066e);
        if (obj2 == null) {
            obj2 = null;
        }
        if (obj2 != null) {
            Object obj3 = c3252mM5846j.m5845i().f11031i.get(C3255p.f11067f);
            C3241b c3241b = (C3241b) (obj3 != null ? obj3 : null);
            if (c3241b == null || (c3241b.f10996a >= 0 && c3241b.f10997b >= 0)) {
                if (c3252m.m5845i().f11031i.containsKey(C3255p.f11086y)) {
                    ArrayList arrayList = new ArrayList();
                    List listM5837h = C3252m.m5837h(c3252mM5846j, 4);
                    int size = listM5837h.size();
                    int i4 = 0;
                    for (int i5 = 0; i5 < size; i5++) {
                        C3252m c3252m2 = (C3252m) listM5837h.get(i5);
                        if (c3252m2.m5845i().f11031i.containsKey(C3255p.f11086y)) {
                            arrayList.add(c3252m2);
                            if (c3252m2.f11038c.m5258r() < c3252m.f11038c.m5258r()) {
                                i4++;
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    boolean zM4578g = m4578g(arrayList);
                    int i6 = zM4578g ? 0 : i4;
                    int i7 = zM4578g ? i4 : 0;
                    Object obj4 = c3252m.m5845i().f11031i.get(C3255p.f11086y);
                    if (obj4 == null) {
                        obj4 = Boolean.FALSE;
                    }
                    c1833h.f6412a.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i6, 1, i7, 1, false, ((Boolean) obj4).booleanValue()));
                }
            }
        }
    }
}
