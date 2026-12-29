package p058M0;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.p116ui.layout.AbstractC1665a;
import java.util.UUID;
import p019D3.AbstractC0388i;
import p035H.C0655B;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0721g;
import p035H.C0733m;
import p035H.C0737o;
import p035H.C0741q;
import p035H.C0752v0;
import p035H.InterfaceC0717e0;
import p035H.InterfaceC0740p0;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p071P.C1192b;
import p087T.AbstractC1365m;
import p087T.C1356d;
import p087T.InterfaceC1364l;
import p106Y2.AbstractC1489d;
import p177o0.InterfaceC2658x;
import p183p2.AbstractC2686a;
import p186q0.C2769e;
import p186q0.C2771f;
import p186q0.C2781k;
import p186q0.InterfaceC2773g;
import p191r0.AbstractC2915M;
import p191r0.AbstractC2943b0;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: M0.p */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1065p {

    /* JADX INFO: renamed from: a */
    public static final C0655B f3960a = new C0655B(C1051b.f3915k);

    /* JADX WARN: Code duplicated, block: B:59:0x0146  */
    /* JADX WARN: Code duplicated, block: B:60:0x0148  */
    /* JADX WARN: Code duplicated, block: B:63:0x014d  */
    /* JADX WARN: Code duplicated, block: B:64:0x014f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0164  */
    /* JADX WARN: Code duplicated, block: B:71:0x0181  */
    /* JADX WARN: Code duplicated, block: B:72:0x0183  */
    /* JADX WARN: Code duplicated, block: B:76:0x018f  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:91:0x0205  */
    /* JADX WARN: Code duplicated, block: B:92:0x0209  */
    /* JADX WARN: Code duplicated, block: B:97:0x022a  */
    /* JADX INFO: renamed from: a */
    public static final void m1932a(InterfaceC1074y interfaceC1074y, InterfaceC3202a interfaceC3202a, C1075z c1075z, C1192b c1192b, C0741q c0741q, int i4) {
        int i5;
        C0741q c0741q2;
        boolean z4;
        String str;
        C0702Z c0702z;
        Object c1054e;
        String str2;
        int i6;
        C1071v c1071v;
        C0741q c0741q3;
        boolean z5;
        boolean z6;
        boolean zM1465g;
        Object objM1438J;
        boolean z7;
        boolean z8;
        Object objM1438J2;
        boolean zM1467i;
        Object objM1438J3;
        boolean zM1467i2;
        Object objM1438J4;
        boolean zM1467i3;
        Object objM1438J5;
        int i7;
        C2781k c2781k;
        C2769e c2769e;
        InterfaceC1074y interfaceC1074y2 = interfaceC1074y;
        c0741q.m1447T(-830247068);
        if ((i4 & 6) == 0) {
            i5 = (c0741q.m1465g(interfaceC1074y2) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0741q.m1467i(interfaceC3202a) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= c0741q.m1465g(c1075z) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0741q.m1467i(c1192b) ? 2048 : 1024;
        }
        int i8 = i5;
        if ((i8 & 1171) == 1170 && c0741q.m1429A()) {
            c0741q.m1442O();
            c0741q3 = c0741q;
        } else {
            View view = (View) c0741q.m1470l(AbstractC2915M.f9994f);
            InterfaceC0906b interfaceC0906b = (InterfaceC0906b) c0741q.m1470l(AbstractC2943b0.f10075f);
            String str3 = (String) c0741q.m1470l(f3960a);
            EnumC0914j enumC0914j = (EnumC0914j) c0741q.m1470l(AbstractC2943b0.f10081l);
            C0737o c0737oM1371I = C0713d.m1371I(c0741q);
            InterfaceC0717e0 interfaceC0717e0M1372J = C0713d.m1372J(c1192b, c0741q);
            UUID uuid = (UUID) AbstractC0388i.m916O(new Object[0], null, C1051b.f3916l, c0741q, 3072, 6);
            Object objM1438J6 = c0741q.m1438J();
            C0702Z c0702z2 = C0733m.f2959a;
            if (objM1438J6 == c0702z2) {
                str = str3;
                z4 = true;
                c0741q2 = c0741q;
                C1071v c1071v2 = new C1071v(interfaceC3202a, c1075z, str, view, interfaceC0906b, interfaceC1074y2, uuid);
                interfaceC1074y2 = interfaceC1074y2;
                c1071v2.m1942h(c0737oM1371I, new C1192b(1302892335, true, new C1062m(c1071v2, 0, interfaceC0717e0M1372J)));
                c0741q2.m1457b0(c1071v2);
                objM1438J6 = c1071v2;
            } else {
                c0741q2 = c0741q;
                z4 = true;
                str = str3;
            }
            C1071v c1071v3 = (C1071v) objM1438J6;
            int i9 = i8 & 112;
            int i10 = i8 & 896;
            boolean zM1467i4 = c0741q2.m1467i(c1071v3) | (i9 == 32 ? z4 : false) | (i10 == 256 ? z4 : false) | c0741q2.m1465g(str) | c0741q2.m1465g(enumC0914j);
            Object objM1438J7 = c0741q2.m1438J();
            if (zM1467i4) {
                c0702z = c0702z2;
            } else {
                c0702z = c0702z2;
                if (objM1438J7 != c0702z) {
                    str2 = str;
                    i6 = i8;
                    c1071v = c1071v3;
                    c1054e = objM1438J7;
                    c0741q3 = c0741q2;
                }
                C0713d.m1383c(c1071v, (InterfaceC3204c) c1054e, c0741q3);
                boolean zM1467i5 = c0741q3.m1467i(c1071v);
                if (i9 == 32) {
                    z5 = z4;
                } else {
                    z5 = false;
                }
                boolean z9 = z5 | zM1467i5;
                if (i10 == 256) {
                    z6 = z4;
                } else {
                    z6 = false;
                }
                zM1465g = z9 | z6 | c0741q3.m1465g(str2) | c0741q3.m1465g(enumC0914j);
                objM1438J = c0741q3.m1438J();
                if (zM1465g || objM1438J == c0702z) {
                    C1055f c1055f = new C1055f(c1071v, interfaceC3202a, c1075z, str2, enumC0914j);
                    c0741q3.m1457b0(c1055f);
                    objM1438J = c1055f;
                }
                C0713d.m1386f((InterfaceC3202a) objM1438J, c0741q3);
                boolean zM1467i6 = c0741q3.m1467i(c1071v);
                if ((i6 & 14) == 4) {
                    z7 = z4;
                } else {
                    z7 = false;
                }
                z8 = zM1467i6 | z7;
                objM1438J2 = c0741q3.m1438J();
                if (z8 || objM1438J2 == c0702z) {
                    objM1438J2 = new C0721g(c1071v, 4, interfaceC1074y2);
                    c0741q3.m1457b0(objM1438J2);
                }
                C0713d.m1383c(interfaceC1074y2, (InterfaceC3204c) objM1438J2, c0741q3);
                zM1467i = c0741q3.m1467i(c1071v);
                objM1438J3 = c0741q3.m1438J();
                if (zM1467i || objM1438J3 == c0702z) {
                    objM1438J3 = new C1058i(c1071v, null);
                    c0741q3.m1457b0(objM1438J3);
                }
                C0713d.m1384d(c0741q3, c1071v, (InterfaceC3206e) objM1438J3);
                zM1467i2 = c0741q3.m1467i(c1071v);
                objM1438J4 = c0741q3.m1438J();
                if (zM1467i2 || objM1438J4 == c0702z) {
                    objM1438J4 = new C1059j(c1071v, 0);
                    c0741q3.m1457b0(objM1438J4);
                }
                InterfaceC1364l interfaceC1364lM3303b = AbstractC1665a.m3303b((InterfaceC3204c) objM1438J4);
                zM1467i3 = c0741q3.m1467i(c1071v) | c0741q3.m1465g(enumC0914j);
                objM1438J5 = c0741q3.m1438J();
                if (zM1467i3 || objM1438J5 == c0702z) {
                    objM1438J5 = new C1060k(c1071v, enumC0914j);
                    c0741q3.m1457b0(objM1438J5);
                }
                InterfaceC2658x interfaceC2658x = (InterfaceC2658x) objM1438J5;
                i7 = c0741q3.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n = c0741q3.m1472n();
                InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q3, interfaceC1364lM3303b);
                InterfaceC2773g.f9532h.getClass();
                c2781k = C2771f.f9527b;
                c0741q3.m1449V();
                if (c0741q3.f2998O) {
                    c0741q3.m1471m(c2781k);
                } else {
                    c0741q3.m1463e0();
                }
                C0713d.m1376N(c0741q3, interfaceC2658x, C2771f.f9530e);
                C0713d.m1376N(c0741q3, interfaceC0740p0M1472n, C2771f.f9529d);
                c2769e = C2771f.f9531f;
                if (c0741q3.f2998O || !AbstractC3284h.m5894a(c0741q3.m1438J(), Integer.valueOf(i7))) {
                    AbstractC1489d.m2670t(i7, c0741q3, i7, c2769e);
                }
                C0713d.m1376N(c0741q3, interfaceC1364lM2429b, C2771f.f9528c);
                c0741q3.m1476r(z4);
            }
            str2 = str;
            i6 = i8;
            c1071v = c1071v3;
            c0741q3 = c0741q2;
            c1054e = new C1054e(c1071v, interfaceC3202a, c1075z, str2, enumC0914j);
            c0741q3.m1457b0(c1054e);
            C0713d.m1383c(c1071v, (InterfaceC3204c) c1054e, c0741q3);
            boolean zM1467i7 = c0741q3.m1467i(c1071v);
            if (i9 == 32) {
                z5 = z4;
            } else {
                z5 = false;
            }
            boolean z10 = z5 | zM1467i7;
            if (i10 == 256) {
                z6 = z4;
            } else {
                z6 = false;
            }
            zM1465g = z10 | z6 | c0741q3.m1465g(str2) | c0741q3.m1465g(enumC0914j);
            objM1438J = c0741q3.m1438J();
            if (zM1465g) {
                C1055f c1055f2 = new C1055f(c1071v, interfaceC3202a, c1075z, str2, enumC0914j);
                c0741q3.m1457b0(c1055f2);
                objM1438J = c1055f2;
            } else {
                C1055f c1055f3 = new C1055f(c1071v, interfaceC3202a, c1075z, str2, enumC0914j);
                c0741q3.m1457b0(c1055f3);
                objM1438J = c1055f3;
            }
            C0713d.m1386f((InterfaceC3202a) objM1438J, c0741q3);
            boolean zM1467i8 = c0741q3.m1467i(c1071v);
            if ((i6 & 14) == 4) {
                z7 = z4;
            } else {
                z7 = false;
            }
            z8 = zM1467i8 | z7;
            objM1438J2 = c0741q3.m1438J();
            if (z8) {
                objM1438J2 = new C0721g(c1071v, 4, interfaceC1074y2);
                c0741q3.m1457b0(objM1438J2);
            } else {
                objM1438J2 = new C0721g(c1071v, 4, interfaceC1074y2);
                c0741q3.m1457b0(objM1438J2);
            }
            C0713d.m1383c(interfaceC1074y2, (InterfaceC3204c) objM1438J2, c0741q3);
            zM1467i = c0741q3.m1467i(c1071v);
            objM1438J3 = c0741q3.m1438J();
            if (zM1467i) {
                objM1438J3 = new C1058i(c1071v, null);
                c0741q3.m1457b0(objM1438J3);
            } else {
                objM1438J3 = new C1058i(c1071v, null);
                c0741q3.m1457b0(objM1438J3);
            }
            C0713d.m1384d(c0741q3, c1071v, (InterfaceC3206e) objM1438J3);
            zM1467i2 = c0741q3.m1467i(c1071v);
            objM1438J4 = c0741q3.m1438J();
            if (zM1467i2) {
                objM1438J4 = new C1059j(c1071v, 0);
                c0741q3.m1457b0(objM1438J4);
            } else {
                objM1438J4 = new C1059j(c1071v, 0);
                c0741q3.m1457b0(objM1438J4);
            }
            InterfaceC1364l interfaceC1364lM3303b2 = AbstractC1665a.m3303b((InterfaceC3204c) objM1438J4);
            zM1467i3 = c0741q3.m1467i(c1071v) | c0741q3.m1465g(enumC0914j);
            objM1438J5 = c0741q3.m1438J();
            if (zM1467i3) {
                objM1438J5 = new C1060k(c1071v, enumC0914j);
                c0741q3.m1457b0(objM1438J5);
            } else {
                objM1438J5 = new C1060k(c1071v, enumC0914j);
                c0741q3.m1457b0(objM1438J5);
            }
            InterfaceC2658x interfaceC2658x2 = (InterfaceC2658x) objM1438J5;
            i7 = c0741q3.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q3.m1472n();
            InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q3, interfaceC1364lM3303b2);
            InterfaceC2773g.f9532h.getClass();
            c2781k = C2771f.f9527b;
            c0741q3.m1449V();
            if (c0741q3.f2998O) {
                c0741q3.m1471m(c2781k);
            } else {
                c0741q3.m1463e0();
            }
            C0713d.m1376N(c0741q3, interfaceC2658x2, C2771f.f9530e);
            C0713d.m1376N(c0741q3, interfaceC0740p0M1472n2, C2771f.f9529d);
            c2769e = C2771f.f9531f;
            if (c0741q3.f2998O) {
                AbstractC1489d.m2670t(i7, c0741q3, i7, c2769e);
            } else {
                AbstractC1489d.m2670t(i7, c0741q3, i7, c2769e);
            }
            C0713d.m1376N(c0741q3, interfaceC1364lM2429b2, C2771f.f9528c);
            c0741q3.m1476r(z4);
        }
        C0752v0 c0752v0M1478t = c0741q3.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C1061l(interfaceC1074y2, interfaceC3202a, c1075z, c1192b, i4);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m1933b(C1356d c1356d, long j4, InterfaceC3202a interfaceC3202a, C1075z c1075z, C1192b c1192b, C0741q c0741q, int i4) {
        C1075z c1075z2;
        c0741q.m1447T(295309329);
        if (((i4 | 3120) & 9363) == 9362 && c0741q.m1429A()) {
            c0741q.m1442O();
            c1075z2 = c1075z;
        } else {
            j4 = AbstractC2686a.m5192d(0, 0);
            C1075z c1075z3 = new C1075z();
            Object objM1438J = c0741q.m1438J();
            if (objM1438J == C0733m.f2959a) {
                objM1438J = new C1050a(c1356d, j4);
                c0741q.m1457b0(objM1438J);
            }
            m1932a((C1050a) objM1438J, interfaceC3202a, c1075z3, c1192b, c0741q, 3504);
            c1075z2 = c1075z3;
        }
        long j5 = j4;
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C1052c(c1356d, j5, interfaceC3202a, c1075z2, c1192b, i4);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m1934c(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}
