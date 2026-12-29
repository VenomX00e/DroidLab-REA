package p028F2;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import androidx.compose.foundation.AbstractC1650a;
import androidx.compose.foundation.layout.AbstractC1656c;
import androidx.compose.foundation.layout.C1655b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p116ui.graphics.AbstractC1661a;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import p000A.AbstractC0004e;
import p000A.C0003d;
import p005B.AbstractC0025a;
import p011C0.AbstractC0070q;
import p011C0.C0063j;
import p011C0.C0065l;
import p011C0.C0067n;
import p018D2.C0344r;
import p019D3.AbstractC0388i;
import p020E.AbstractC0403l;
import p024E3.AbstractC0437g;
import p035H.C0696W;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0726i0;
import p035H.C0733m;
import p035H.C0741q;
import p035H.C0752v0;
import p035H.InterfaceC0717e0;
import p035H.InterfaceC0740p0;
import p045J0.C0905a;
import p045J0.InterfaceC0906b;
import p052K2.C0980f;
import p071P.AbstractC1197g;
import p080R0.AbstractC1312d;
import p087T.AbstractC1365m;
import p087T.C1353a;
import p087T.C1354b;
import p087T.C1355c;
import p087T.C1356d;
import p087T.C1361i;
import p087T.InterfaceC1364l;
import p105Y1.C1485d;
import p106Y2.AbstractC1489d;
import p107Z.C1506c;
import p107Z.C1509f;
import p112a0.AbstractC1570n;
import p112a0.C1551J;
import p112a0.C1563g;
import p112a0.C1574r;
import p112a0.C1582z;
import p123c0.C1853g;
import p123c0.InterfaceC1850d;
import p152i3.C2246m;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2360w;
import p156j3.AbstractC2362y;
import p163l0.AbstractC2517d;
import p167m.C2528a;
import p171m3.InterfaceC2547h;
import p177o0.InterfaceC2658x;
import p183p2.AbstractC2686a;
import p186q0.C2769e;
import p186q0.C2771f;
import p186q0.C2781k;
import p186q0.InterfaceC2773g;
import p190r.AbstractC2854d;
import p190r.AbstractC2889y;
import p190r.C2827E;
import p190r.C2852c;
import p191r0.AbstractC2915M;
import p191r0.AbstractC2943b0;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p211v3.InterfaceC3207f;
import p212w.AbstractC3210A;
import p212w.AbstractC3220g;
import p212w.AbstractC3225l;
import p212w.AbstractC3230q;
import p212w.C3211B;
import p212w.C3216c;
import p212w.C3232s;
import p212w.InterfaceC3229p;
import p216w3.AbstractC3284h;
import p223y0.C3382A;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F2.E0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0476E0 {

    /* JADX INFO: renamed from: a */
    public static final long f2228a = AbstractC1570n.m2962b(4294943309L);

    /* JADX INFO: renamed from: b */
    public static final long f2229b = AbstractC1570n.m2962b(4294932992L);

    /* JADX INFO: renamed from: c */
    public static final long f2230c = AbstractC1570n.m2962b(4281991022L);

    /* JADX INFO: renamed from: d */
    public static final long f2231d = AbstractC1570n.m2962b(4280187451L);

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f2232e = 0;

    /* JADX WARN: Code duplicated, block: B:38:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:40:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:45:0x01db  */
    /* JADX WARN: Code duplicated, block: B:50:0x0238  */
    /* JADX WARN: Code duplicated, block: B:52:0x0243  */
    /* JADX WARN: Code duplicated, block: B:67:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:69:0x03df  */
    /* JADX WARN: Code duplicated, block: B:74:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:79:0x045a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0466  */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x0243, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:81:0x0466, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public static final void m1055a(InterfaceC3229p interfaceC3229p, C0497W c0497w, C0741q c0741q, int i4) {
        int i5;
        String str;
        long j4;
        String str2;
        int i6;
        InterfaceC3229p interfaceC3229p2;
        C1355c c1355c;
        long j5;
        int i7;
        C0497W c0497w2 = c0497w;
        C0741q c0741q2 = c0741q;
        C1355c c1355c2 = C1353a.f4886r;
        C1354b c1354b = C1353a.f4890v;
        C1356d c1356d = C1353a.f4881m;
        c0741q2.m1447T(2130981711);
        if ((i4 & 6) == 0) {
            i5 = i4 | (c0741q2.m1465g(interfaceC3229p) ? 4 : 2);
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0741q2.m1467i(c0497w2) ? 32 : 16;
        }
        int i8 = i5;
        if ((i8 & 19) == 18 && c0741q2.m1429A()) {
            c0741q2.m1442O();
            interfaceC3229p2 = interfaceC3229p;
        } else {
            C1551J c1551j = new C1551J(C1574r.m2986b(0.85f, C1574r.f5398b), AbstractC2686a.m5193e(0.0f, 4.0f), 14.0f);
            boolean z4 = c0497w2.f2329f;
            C0482H0 c0482h0 = c0497w2.f2327d;
            boolean z5 = c0497w2.f2325b;
            Calendar calendar = c0497w2.f2324a;
            C1361i c1361i = C1361i.f4901a;
            if (z4) {
                c0741q2.m1446S(164770513);
                InterfaceC1364l interfaceC1364lM3283d = AbstractC1656c.m3283d(interfaceC3229p.mo3279a(c1356d), 24);
                C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10940c, c1354b, c0741q2, 54);
                int i9 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3283d);
                InterfaceC2773g.f9532h.getClass();
                C2781k c2781k = C2771f.f9527b;
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C2769e c2769e = C2771f.f9530e;
                C0713d.m1376N(c0741q2, c3232sM5831a, c2769e);
                C2769e c2769e2 = C2771f.f9529d;
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, c2769e2);
                C2769e c2769e3 = C2771f.f9531f;
                if (c0741q2.f2998O) {
                    c1355c = c1355c2;
                } else {
                    c1355c = c1355c2;
                    if (!AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i9))) {
                    }
                    C2769e c2769e4 = C2771f.f9528c;
                    C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e4);
                    String strM954z = AbstractC0388i.m954z(calendar, z5);
                    long jM2390v = AbstractC1312d.m2390v(110);
                    C0065l c0065l = C0065l.f177k;
                    long jM2390v2 = AbstractC1312d.m2390v(2);
                    j5 = C1574r.f5399c;
                    AbstractC0403l.m958a(strM954z, null, j5, jM2390v, null, c0065l, null, jM2390v2, 0L, 0, false, 0, 0, new C3382A(c1551j, 16769023), c0741q, 12782976, 1572864, 65362);
                    AbstractC0403l.m958a(AbstractC0388i.m910I(calendar), null, C1574r.m2986b(0.9f, j5), AbstractC1312d.m2390v(110), null, c0065l, null, AbstractC1312d.m2390v(2), 0L, 0, false, 0, 0, new C3382A(c1551j, 16769023), c0741q, 12782976, 1572864, 65362);
                    AbstractC2350m.m4573b(c0741q, AbstractC1656c.m3281b(c1361i, 16));
                    C3211B c3211bM5813a = AbstractC3210A.m5813a(AbstractC3220g.f10938a, c1355c, c0741q, 0);
                    i7 = c0741q.f2999P;
                    InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q.m1472n();
                    InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q, c1361i);
                    c0741q.m1449V();
                    if (c0741q.f2998O) {
                        c0741q.m1471m(c2781k);
                    } else {
                        c0741q.m1463e0();
                    }
                    C0713d.m1376N(c0741q, c3211bM5813a, c2769e);
                    C0713d.m1376N(c0741q, interfaceC0740p0M1472n2, c2769e2);
                    if (c0741q.f2998O || !AbstractC3284h.m5894a(c0741q.m1438J(), Integer.valueOf(i7))) {
                        AbstractC1489d.m2670t(i7, c0741q, i7, c2769e3);
                    }
                    C0713d.m1376N(c0741q, interfaceC1364lM2429b2, c2769e4);
                    AbstractC0403l.m958a(AbstractC0388i.m950v(calendar), null, C1574r.m2986b(0.85f, j5), AbstractC1312d.m2390v(16), null, null, null, 0L, 0L, 0, false, 0, 0, new C3382A(c1551j, 16769023), c0741q, 3456, 1572864, 65522);
                    c0741q2 = c0741q;
                    if (c0482h0 == null) {
                        c0741q2.m1446S(-373968711);
                    } else {
                        c0741q2.m1446S(-373968710);
                        AbstractC0403l.m958a("   " + c0482h0.f2255c + " " + c0482h0.f2253a + "°", null, C1574r.m2986b(0.85f, j5), AbstractC1312d.m2390v(16), null, null, null, 0L, 0L, 0, false, 0, 0, new C3382A(c1551j, 16769023), c0741q, 3456, 1572864, 65522);
                        c0741q2 = c0741q;
                    }
                    c0741q2.m1476r(false);
                    c0741q2.m1476r(true);
                    AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3281b(c1361i, 20));
                    c0497w2 = c0497w;
                    AbstractC3457a.m6034b(c0497w2, null, 0L, c0741q2, (i8 >> 3) & 14, 6);
                    c0741q2.m1476r(true);
                    c0741q2.m1476r(false);
                    interfaceC3229p2 = interfaceC3229p;
                }
                AbstractC1489d.m2670t(i9, c0741q2, i9, c2769e3);
                C2769e c2769e5 = C2771f.f9528c;
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e5);
                String strM954z2 = AbstractC0388i.m954z(calendar, z5);
                long jM2390v3 = AbstractC1312d.m2390v(110);
                C0065l c0065l2 = C0065l.f177k;
                long jM2390v4 = AbstractC1312d.m2390v(2);
                j5 = C1574r.f5399c;
                AbstractC0403l.m958a(strM954z2, null, j5, jM2390v3, null, c0065l2, null, jM2390v4, 0L, 0, false, 0, 0, new C3382A(c1551j, 16769023), c0741q, 12782976, 1572864, 65362);
                AbstractC0403l.m958a(AbstractC0388i.m910I(calendar), null, C1574r.m2986b(0.9f, j5), AbstractC1312d.m2390v(110), null, c0065l2, null, AbstractC1312d.m2390v(2), 0L, 0, false, 0, 0, new C3382A(c1551j, 16769023), c0741q, 12782976, 1572864, 65362);
                AbstractC2350m.m4573b(c0741q, AbstractC1656c.m3281b(c1361i, 16));
                C3211B c3211bM5813a2 = AbstractC3210A.m5813a(AbstractC3220g.f10938a, c1355c, c0741q, 0);
                i7 = c0741q.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n3 = c0741q.m1472n();
                InterfaceC1364l interfaceC1364lM2429b3 = AbstractC1365m.m2429b(c0741q, c1361i);
                c0741q.m1449V();
                if (c0741q.f2998O) {
                    c0741q.m1471m(c2781k);
                } else {
                    c0741q.m1463e0();
                }
                C0713d.m1376N(c0741q, c3211bM5813a2, c2769e);
                C0713d.m1376N(c0741q, interfaceC0740p0M1472n3, c2769e2);
                if (c0741q.f2998O) {
                    AbstractC1489d.m2670t(i7, c0741q, i7, c2769e3);
                } else {
                    AbstractC1489d.m2670t(i7, c0741q, i7, c2769e3);
                }
                C0713d.m1376N(c0741q, interfaceC1364lM2429b3, c2769e5);
                AbstractC0403l.m958a(AbstractC0388i.m950v(calendar), null, C1574r.m2986b(0.85f, j5), AbstractC1312d.m2390v(16), null, null, null, 0L, 0L, 0, false, 0, 0, new C3382A(c1551j, 16769023), c0741q, 3456, 1572864, 65522);
                c0741q2 = c0741q;
                if (c0482h0 == null) {
                    c0741q2.m1446S(-373968711);
                } else {
                    c0741q2.m1446S(-373968710);
                    AbstractC0403l.m958a("   " + c0482h0.f2255c + " " + c0482h0.f2253a + "°", null, C1574r.m2986b(0.85f, j5), AbstractC1312d.m2390v(16), null, null, null, 0L, 0L, 0, false, 0, 0, new C3382A(c1551j, 16769023), c0741q, 3456, 1572864, 65522);
                    c0741q2 = c0741q;
                }
                c0741q2.m1476r(false);
                c0741q2.m1476r(true);
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3281b(c1361i, 20));
                c0497w2 = c0497w;
                AbstractC3457a.m6034b(c0497w2, null, 0L, c0741q2, (i8 >> 3) & 14, 6);
                c0741q2.m1476r(true);
                c0741q2.m1476r(false);
                interfaceC3229p2 = interfaceC3229p;
            } else {
                c0741q2.m1446S(166076636);
                float f = 24;
                InterfaceC1364l interfaceC1364lM3283d2 = AbstractC1656c.m3283d(interfaceC3229p.mo3279a(c1356d), f);
                C3232s c3232sM5831a2 = AbstractC3230q.m5831a(AbstractC3220g.f10940c, c1354b, c0741q2, 54);
                int i10 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n4 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b4 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3283d2);
                InterfaceC2773g.f9532h.getClass();
                C2781k c2781k2 = C2771f.f9527b;
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k2);
                } else {
                    c0741q2.m1463e0();
                }
                C2769e c2769e6 = C2771f.f9530e;
                C0713d.m1376N(c0741q2, c3232sM5831a2, c2769e6);
                C2769e c2769e7 = C2771f.f9529d;
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n4, c2769e7);
                C2769e c2769e8 = C2771f.f9531f;
                if (c0741q2.f2998O) {
                    str = " ";
                } else {
                    str = " ";
                    if (!AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i10))) {
                    }
                    C2769e c2769e9 = C2771f.f9528c;
                    C0713d.m1376N(c0741q2, interfaceC1364lM2429b4, c2769e9);
                    String strM59u = AbstractC0025a.m59u(AbstractC0388i.m954z(calendar, z5), ":", AbstractC0388i.m910I(calendar));
                    long jM2390v5 = AbstractC1312d.m2390v(130);
                    C0065l c0065l3 = C0065l.f177k;
                    long jM2390v6 = AbstractC1312d.m2390v(2);
                    j4 = C1574r.f5399c;
                    str2 = str;
                    AbstractC0403l.m958a(strM59u, null, j4, jM2390v5, null, c0065l3, null, jM2390v6, 0L, 0, false, 0, 0, new C3382A(c1551j, 16769023), c0741q, 12782976, 1572864, 65362);
                    C3211B c3211bM5813a3 = AbstractC3210A.m5813a(AbstractC3220g.f10938a, c1355c2, c0741q, 0);
                    i6 = c0741q.f2999P;
                    InterfaceC0740p0 interfaceC0740p0M1472n5 = c0741q.m1472n();
                    InterfaceC1364l interfaceC1364lM2429b5 = AbstractC1365m.m2429b(c0741q, c1361i);
                    c0741q.m1449V();
                    if (c0741q.f2998O) {
                        c0741q.m1471m(c2781k2);
                    } else {
                        c0741q.m1463e0();
                    }
                    C0713d.m1376N(c0741q, c3211bM5813a3, c2769e6);
                    C0713d.m1376N(c0741q, interfaceC0740p0M1472n5, c2769e7);
                    if (c0741q.f2998O || !AbstractC3284h.m5894a(c0741q.m1438J(), Integer.valueOf(i6))) {
                        AbstractC1489d.m2670t(i6, c0741q, i6, c2769e8);
                    }
                    C0713d.m1376N(c0741q, interfaceC1364lM2429b5, c2769e9);
                    AbstractC0403l.m958a(AbstractC0388i.m950v(calendar), null, C1574r.m2986b(0.85f, j4), AbstractC1312d.m2390v(16), null, null, null, 0L, 0L, 0, false, 0, 0, new C3382A(c1551j, 16769023), c0741q, 3456, 1572864, 65522);
                    c0741q2 = c0741q;
                    if (c0482h0 == null) {
                        c0741q2.m1446S(446180418);
                    } else {
                        c0741q2.m1446S(446180419);
                        AbstractC0403l.m958a("   " + c0482h0.f2255c + str2 + c0482h0.f2253a + "°", null, C1574r.m2986b(0.85f, j4), AbstractC1312d.m2390v(16), null, null, null, 0L, 0L, 0, false, 0, 0, new C3382A(c1551j, 16769023), c0741q, 3456, 1572864, 65522);
                        c0741q2 = c0741q;
                    }
                    c0741q2.m1476r(false);
                    c0741q2.m1476r(true);
                    c0741q2.m1476r(true);
                    interfaceC3229p2 = interfaceC3229p;
                    c0497w2 = c0497w;
                    AbstractC3457a.m6034b(c0497w2, AbstractC1656c.m3283d(interfaceC3229p2.mo3279a(C1353a.f4879k), f), 0L, c0741q2, (i8 >> 3) & 14, 4);
                    c0741q2.m1476r(false);
                }
                AbstractC1489d.m2670t(i10, c0741q2, i10, c2769e8);
                C2769e c2769e10 = C2771f.f9528c;
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b4, c2769e10);
                String strM59u2 = AbstractC0025a.m59u(AbstractC0388i.m954z(calendar, z5), ":", AbstractC0388i.m910I(calendar));
                long jM2390v7 = AbstractC1312d.m2390v(130);
                C0065l c0065l4 = C0065l.f177k;
                long jM2390v8 = AbstractC1312d.m2390v(2);
                j4 = C1574r.f5399c;
                str2 = str;
                AbstractC0403l.m958a(strM59u2, null, j4, jM2390v7, null, c0065l4, null, jM2390v8, 0L, 0, false, 0, 0, new C3382A(c1551j, 16769023), c0741q, 12782976, 1572864, 65362);
                C3211B c3211bM5813a4 = AbstractC3210A.m5813a(AbstractC3220g.f10938a, c1355c2, c0741q, 0);
                i6 = c0741q.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n6 = c0741q.m1472n();
                InterfaceC1364l interfaceC1364lM2429b6 = AbstractC1365m.m2429b(c0741q, c1361i);
                c0741q.m1449V();
                if (c0741q.f2998O) {
                    c0741q.m1471m(c2781k2);
                } else {
                    c0741q.m1463e0();
                }
                C0713d.m1376N(c0741q, c3211bM5813a4, c2769e6);
                C0713d.m1376N(c0741q, interfaceC0740p0M1472n6, c2769e7);
                if (c0741q.f2998O) {
                    AbstractC1489d.m2670t(i6, c0741q, i6, c2769e8);
                } else {
                    AbstractC1489d.m2670t(i6, c0741q, i6, c2769e8);
                }
                C0713d.m1376N(c0741q, interfaceC1364lM2429b6, c2769e10);
                AbstractC0403l.m958a(AbstractC0388i.m950v(calendar), null, C1574r.m2986b(0.85f, j4), AbstractC1312d.m2390v(16), null, null, null, 0L, 0L, 0, false, 0, 0, new C3382A(c1551j, 16769023), c0741q, 3456, 1572864, 65522);
                c0741q2 = c0741q;
                if (c0482h0 == null) {
                    c0741q2.m1446S(446180418);
                } else {
                    c0741q2.m1446S(446180419);
                    AbstractC0403l.m958a("   " + c0482h0.f2255c + str2 + c0482h0.f2253a + "°", null, C1574r.m2986b(0.85f, j4), AbstractC1312d.m2390v(16), null, null, null, 0L, 0L, 0, false, 0, 0, new C3382A(c1551j, 16769023), c0741q, 3456, 1572864, 65522);
                    c0741q2 = c0741q;
                }
                c0741q2.m1476r(false);
                c0741q2.m1476r(true);
                c0741q2.m1476r(true);
                interfaceC3229p2 = interfaceC3229p;
                c0497w2 = c0497w;
                AbstractC3457a.m6034b(c0497w2, AbstractC1656c.m3283d(interfaceC3229p2.mo3279a(C1353a.f4879k), f), 0L, c0741q2, (i8 >> 3) & 14, 4);
                c0741q2.m1476r(false);
            }
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0546w0(i4, 1, interfaceC3229p2, c0497w2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m1056b(InterfaceC3229p interfaceC3229p, C0497W c0497w, C0741q c0741q, int i4) {
        int i5;
        InterfaceC3229p interfaceC3229p2;
        C0497W c0497w2 = c0497w;
        C0741q c0741q2 = c0741q;
        C1485d c1485d = AbstractC1570n.f5392a;
        C1354b c1354b = C1353a.f4890v;
        C1356d c1356d = C1353a.f4881m;
        c0741q2.m1447T(256036518);
        if ((i4 & 6) == 0) {
            i5 = i4 | (c0741q2.m1465g(interfaceC3229p) ? 4 : 2);
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0741q2.m1467i(c0497w2) ? 32 : 16;
        }
        int i6 = i5;
        if ((i6 & 19) == 18 && c0741q2.m1429A()) {
            c0741q2.m1442O();
            interfaceC3229p2 = interfaceC3229p;
        } else {
            C1551J c1551j = new C1551J(C1574r.m2986b(0.9f, C1574r.f5398b), AbstractC2686a.m5193e(0.0f, 6.0f), 16.0f);
            boolean z4 = c0497w2.f2329f;
            boolean z5 = c0497w2.f2325b;
            Calendar calendar = c0497w2.f2324a;
            C1361i c1361i = C1361i.f4901a;
            if (z4) {
                c0741q2.m1446S(-277782385);
                InterfaceC1364l interfaceC1364lM3283d = AbstractC1656c.m3283d(interfaceC3229p.mo3279a(c1356d), 24);
                C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10940c, c1354b, c0741q2, 54);
                int i7 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3283d);
                InterfaceC2773g.f9532h.getClass();
                C2781k c2781k = C2771f.f9527b;
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, c3232sM5831a, C2771f.f9530e);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, C2771f.f9529d);
                C2769e c2769e = C2771f.f9531f;
                if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i7))) {
                    AbstractC1489d.m2670t(i7, c0741q2, i7, c2769e);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b, C2771f.f9528c);
                String strM954z = AbstractC0388i.m954z(calendar, z5);
                long jM2390v = AbstractC1312d.m2390v(100);
                C0065l c0065l = C0065l.f184r;
                AbstractC0403l.m958a(strM954z, null, AbstractC1570n.m2962b(4294308328L), jM2390v, null, c0065l, null, 0L, AbstractC1312d.m2390v(90), 0, false, 0, 0, new C3382A(c1551j, 16769023), c0741q, 200064, 1572870, 64466);
                AbstractC0403l.m958a(AbstractC0388i.m910I(calendar), null, C1574r.m2986b(0.9f, AbstractC1570n.m2962b(4294308328L)), AbstractC1312d.m2390v(100), null, c0065l, null, 0L, AbstractC1312d.m2390v(90), 0, false, 0, 0, new C3382A(c1551j, 16769023), c0741q, 200064, 1572870, 64466);
                AbstractC2350m.m4573b(c0741q, AbstractC1656c.m3281b(c1361i, 8));
                AbstractC3225l.m5826a(AbstractC1650a.m3276b(AbstractC1656c.m3281b(AbstractC1656c.m3289j(130), 6), AbstractC1570n.m2962b(4293212469L), c1485d), c0741q, 6);
                AbstractC2350m.m4573b(c0741q, AbstractC1656c.m3281b(c1361i, 14));
                String upperCase = AbstractC0388i.m949u(calendar).toUpperCase(Locale.ROOT);
                AbstractC3284h.m5897d(upperCase, "toUpperCase(...)");
                AbstractC0403l.m958a(upperCase, null, C1574r.m2986b(0.85f, AbstractC1570n.m2962b(4294308328L)), AbstractC1312d.m2390v(13), null, C0065l.f182p, null, AbstractC1312d.m2390v(2), 0L, 0, false, 0, 0, new C3382A(c1551j, 16769023), c0741q, 12782976, 1572864, 65362);
                c0741q2 = c0741q;
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3281b(c1361i, 16));
                c0497w2 = c0497w;
                AbstractC3457a.m6034b(c0497w2, null, 0L, c0741q2, (i6 >> 3) & 14, 6);
                c0741q2.m1476r(true);
                c0741q2.m1476r(false);
                interfaceC3229p2 = interfaceC3229p;
            } else {
                c0741q2.m1446S(-276378891);
                float f = 24;
                InterfaceC1364l interfaceC1364lM3283d2 = AbstractC1656c.m3283d(interfaceC3229p.mo3279a(c1356d), f);
                C0980f c0980f = AbstractC3220g.f10940c;
                C3232s c3232sM5831a2 = AbstractC3230q.m5831a(c0980f, c1354b, c0741q2, 54);
                int i8 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3283d2);
                InterfaceC2773g.f9532h.getClass();
                C2781k c2781k2 = C2771f.f9527b;
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k2);
                } else {
                    c0741q2.m1463e0();
                }
                C2769e c2769e2 = C2771f.f9530e;
                C0713d.m1376N(c0741q2, c3232sM5831a2, c2769e2);
                C2769e c2769e3 = C2771f.f9529d;
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n2, c2769e3);
                C2769e c2769e4 = C2771f.f9531f;
                if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i8))) {
                    AbstractC1489d.m2670t(i8, c0741q2, i8, c2769e4);
                }
                C2769e c2769e5 = C2771f.f9528c;
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b2, c2769e5);
                C3211B c3211bM5813a = AbstractC3210A.m5813a(c0980f, C1353a.f4887s, c0741q2, 54);
                int i9 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n3 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b3 = AbstractC1365m.m2429b(c0741q2, c1361i);
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k2);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, c3211bM5813a, c2769e2);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n3, c2769e3);
                if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i9))) {
                    AbstractC1489d.m2670t(i9, c0741q2, i9, c2769e4);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b3, c2769e5);
                String strM954z2 = AbstractC0388i.m954z(calendar, z5);
                long jM2390v2 = AbstractC1312d.m2390v(110);
                C0065l c0065l2 = C0065l.f184r;
                AbstractC0403l.m958a(strM954z2, null, AbstractC1570n.m2962b(4294308328L), jM2390v2, null, c0065l2, null, 0L, 0L, 0, false, 0, 0, new C3382A(c1551j, 16769023), c0741q, 200064, 1572864, 65490);
                AbstractC0403l.m958a(":", AbstractC1656c.m3285f(c1361i, 4, 0.0f, 2), AbstractC1570n.m2962b(4293212469L), AbstractC1312d.m2390v(100), null, c0065l2, null, 0L, 0L, 0, false, 0, 0, new C3382A(c1551j, 16769023), c0741q, 200118, 1572864, 65488);
                AbstractC0403l.m958a(AbstractC0388i.m910I(calendar), null, AbstractC1570n.m2962b(4294308328L), AbstractC1312d.m2390v(110), null, c0065l2, null, 0L, 0L, 0, false, 0, 0, new C3382A(c1551j, 16769023), c0741q, 200064, 1572864, 65490);
                c0741q.m1476r(true);
                AbstractC3225l.m5826a(AbstractC1650a.m3276b(AbstractC1656c.m3281b(AbstractC1656c.m3289j(180), 6), AbstractC1570n.m2962b(4293212469L), c1485d), c0741q, 6);
                AbstractC2350m.m4573b(c0741q, AbstractC1656c.m3281b(c1361i, 12));
                String upperCase2 = AbstractC0388i.m949u(calendar).toUpperCase(Locale.ROOT);
                AbstractC3284h.m5897d(upperCase2, "toUpperCase(...)");
                AbstractC0403l.m958a(upperCase2, null, C1574r.m2986b(0.85f, AbstractC1570n.m2962b(4294308328L)), AbstractC1312d.m2390v(13), null, C0065l.f182p, null, AbstractC1312d.m2390v(2), 0L, 0, false, 0, 0, new C3382A(c1551j, 16769023), c0741q, 12782976, 1572864, 65362);
                c0741q2 = c0741q;
                c0741q2.m1476r(true);
                interfaceC3229p2 = interfaceC3229p;
                c0497w2 = c0497w;
                AbstractC3457a.m6034b(c0497w2, AbstractC1656c.m3283d(interfaceC3229p2.mo3279a(C1353a.f4879k), f), 0L, c0741q2, (i6 >> 3) & 14, 4);
                c0741q2.m1476r(false);
            }
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0546w0(i4, 6, interfaceC3229p2, c0497w2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m1057c(int i4, C0741q c0741q, int i5) {
        c0741q.m1447T(623218598);
        if (((i5 | (c0741q.m1462e(i4) ? 4 : 2)) & 3) == 2 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else {
            AbstractC0403l.m958a(":", AbstractC1656c.m3286g(C1361i.f4901a, 0.0f, 0.0f, 8, 7), C1574r.m2986b(i4 % 2 == 0 ? 1.0f : 0.25f, C1574r.f5399c), AbstractC1312d.m2390v(64), null, C0065l.f182p, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 199734, 0, 131024);
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0547x(i4, i5, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0086 A[PHI: r4
      0x0086: PHI (r4v9 java.lang.String) = (r4v8 java.lang.String), (r4v11 java.lang.String) binds: [B:29:0x0077, B:33:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static final void m1058d(C0497W c0497w, C0741q c0741q, final int i4) {
        int i5;
        Throwable th;
        int i6;
        float f;
        int i7;
        float f4;
        int i8;
        float f5;
        int i9;
        float f6;
        final C0497W c0497w2 = c0497w;
        boolean z4 = c0497w2.f2329f;
        c0741q.m1447T(-628073116);
        if ((i4 & 6) == 0) {
            i5 = (c0741q.m1467i(c0497w2) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i5 & 3) == 2 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else {
            final Context context = (Context) c0741q.m1470l(AbstractC2915M.f9990b);
            boolean zM1466h = c0741q.m1466h(z4);
            Object objM1438J = c0741q.m1438J();
            C0702Z c0702z = C0733m.f2959a;
            if (zM1466h || objM1438J == c0702z) {
                objM1438J = C0713d.m1369G(null, C0702Z.f2914n);
                c0741q.m1457b0(objM1438J);
            }
            final InterfaceC0717e0 interfaceC0717e0 = (InterfaceC0717e0) objM1438J;
            boolean zM1466h2 = c0741q.m1466h(z4);
            Object objM1438J2 = c0741q.m1438J();
            if (zM1466h2 || objM1438J2 == c0702z) {
                String str = z4 ? "_portrait" : "_landscape";
                SharedPreferences sharedPreferences = AbstractC1312d.f4762d;
                if (sharedPreferences == null) {
                    AbstractC3284h.m5903j("mainSp");
                    throw null;
                }
                String string = sharedPreferences.getString("feature_config_standby_wallpaper_style".concat(str), null);
                if (string == null) {
                    SharedPreferences sharedPreferences2 = AbstractC1312d.f4762d;
                    if (sharedPreferences2 == null) {
                        AbstractC3284h.m5903j("mainSp");
                        throw null;
                    }
                    string = sharedPreferences2.getString("feature_config_standby_wallpaper_style", "aurora");
                    objM1438J2 = string != null ? string : "aurora";
                }
                c0741q.m1457b0(objM1438J2);
            }
            final String str2 = (String) objM1438J2;
            boolean zM1466h3 = c0741q.m1466h(z4);
            Object objM1438J3 = c0741q.m1438J();
            if (zM1466h3 || objM1438J3 == c0702z) {
                String strConcat = "feature_config_standby_wallpaper_pos_x".concat(z4 ? "_portrait" : "_landscape");
                th = null;
                SharedPreferences sharedPreferences3 = AbstractC1312d.f4762d;
                if (sharedPreferences3 == null) {
                    AbstractC3284h.m5903j("mainSp");
                    throw null;
                }
                if (sharedPreferences3.contains(strConcat)) {
                    try {
                        SharedPreferences sharedPreferences4 = AbstractC1312d.f4762d;
                        if (sharedPreferences4 == null) {
                            AbstractC3284h.m5903j("mainSp");
                            throw null;
                        }
                        f = sharedPreferences4.getFloat(strConcat, 0.0f);
                    } catch (Exception unused) {
                        SharedPreferences sharedPreferences5 = AbstractC1312d.f4762d;
                        if (sharedPreferences5 == null) {
                            AbstractC3284h.m5903j("mainSp");
                            throw null;
                        }
                        i6 = sharedPreferences5.getInt(strConcat, 0);
                        f = i6;
                    }
                } else {
                    try {
                        SharedPreferences sharedPreferences6 = AbstractC1312d.f4762d;
                        if (sharedPreferences6 == null) {
                            AbstractC3284h.m5903j("mainSp");
                            throw null;
                        }
                        f = sharedPreferences6.getFloat("feature_config_standby_wallpaper_pos_x", 0.0f);
                    } catch (Exception unused2) {
                        SharedPreferences sharedPreferences7 = AbstractC1312d.f4762d;
                        if (sharedPreferences7 == null) {
                            AbstractC3284h.m5903j("mainSp");
                            throw null;
                        }
                        i6 = sharedPreferences7.getInt("feature_config_standby_wallpaper_pos_x", 0);
                        f = i6;
                    }
                }
                objM1438J3 = Float.valueOf(f);
                c0741q.m1457b0(objM1438J3);
            } else {
                th = null;
            }
            final float fFloatValue = ((Number) objM1438J3).floatValue();
            boolean zM1466h4 = c0741q.m1466h(z4);
            Object objM1438J4 = c0741q.m1438J();
            if (zM1466h4 || objM1438J4 == c0702z) {
                String strConcat2 = "feature_config_standby_wallpaper_pos_y".concat(z4 ? "_portrait" : "_landscape");
                SharedPreferences sharedPreferences8 = AbstractC1312d.f4762d;
                if (sharedPreferences8 == null) {
                    Throwable th2 = th;
                    AbstractC3284h.m5903j("mainSp");
                    throw th2;
                }
                if (sharedPreferences8.contains(strConcat2)) {
                    try {
                        SharedPreferences sharedPreferences9 = AbstractC1312d.f4762d;
                        if (sharedPreferences9 == null) {
                            AbstractC3284h.m5903j("mainSp");
                            throw th;
                        }
                        f4 = sharedPreferences9.getFloat(strConcat2, 0.0f);
                    } catch (Exception unused3) {
                        SharedPreferences sharedPreferences10 = AbstractC1312d.f4762d;
                        if (sharedPreferences10 == null) {
                            AbstractC3284h.m5903j("mainSp");
                            throw th;
                        }
                        i7 = sharedPreferences10.getInt(strConcat2, 0);
                        f4 = i7;
                    }
                } else {
                    try {
                        SharedPreferences sharedPreferences11 = AbstractC1312d.f4762d;
                        if (sharedPreferences11 == null) {
                            AbstractC3284h.m5903j("mainSp");
                            throw th;
                        }
                        f4 = sharedPreferences11.getFloat("feature_config_standby_wallpaper_pos_y", 0.0f);
                    } catch (Exception unused4) {
                        SharedPreferences sharedPreferences12 = AbstractC1312d.f4762d;
                        if (sharedPreferences12 == null) {
                            Throwable th3 = th;
                            AbstractC3284h.m5903j("mainSp");
                            throw th3;
                        }
                        i7 = sharedPreferences12.getInt("feature_config_standby_wallpaper_pos_y", 0);
                        f4 = i7;
                    }
                }
                objM1438J4 = Float.valueOf(f4);
                c0741q.m1457b0(objM1438J4);
            }
            final float fFloatValue2 = ((Number) objM1438J4).floatValue();
            boolean zM1466h5 = c0741q.m1466h(z4);
            Object objM1438J5 = c0741q.m1438J();
            if (zM1466h5 || objM1438J5 == c0702z) {
                String strConcat3 = "feature_config_standby_wallpaper_zoom".concat(z4 ? "_portrait" : "_landscape");
                SharedPreferences sharedPreferences13 = AbstractC1312d.f4762d;
                if (sharedPreferences13 == null) {
                    Throwable th4 = th;
                    AbstractC3284h.m5903j("mainSp");
                    throw th4;
                }
                if (sharedPreferences13.contains(strConcat3)) {
                    try {
                        SharedPreferences sharedPreferences14 = AbstractC1312d.f4762d;
                        if (sharedPreferences14 == null) {
                            AbstractC3284h.m5903j("mainSp");
                            throw th;
                        }
                        f5 = sharedPreferences14.getFloat(strConcat3, 1.0f);
                    } catch (Exception unused5) {
                        SharedPreferences sharedPreferences15 = AbstractC1312d.f4762d;
                        if (sharedPreferences15 == null) {
                            AbstractC3284h.m5903j("mainSp");
                            throw th;
                        }
                        i8 = sharedPreferences15.getInt(strConcat3, 1);
                        f5 = i8;
                    }
                } else {
                    try {
                        SharedPreferences sharedPreferences16 = AbstractC1312d.f4762d;
                        if (sharedPreferences16 == null) {
                            AbstractC3284h.m5903j("mainSp");
                            throw th;
                        }
                        f5 = sharedPreferences16.getFloat("feature_config_standby_wallpaper_zoom", 1.0f);
                    } catch (Exception unused6) {
                        SharedPreferences sharedPreferences17 = AbstractC1312d.f4762d;
                        if (sharedPreferences17 == null) {
                            Throwable th5 = th;
                            AbstractC3284h.m5903j("mainSp");
                            throw th5;
                        }
                        i8 = sharedPreferences17.getInt("feature_config_standby_wallpaper_zoom", 1);
                        f5 = i8;
                    }
                }
                objM1438J5 = Float.valueOf(AbstractC3457a.m6058o(f5, 1.0f, 3.0f));
                c0741q.m1457b0(objM1438J5);
            }
            final float fFloatValue3 = ((Number) objM1438J5).floatValue();
            boolean zM1466h6 = c0741q.m1466h(z4);
            Object objM1438J6 = c0741q.m1438J();
            if (zM1466h6 || objM1438J6 == c0702z) {
                String strConcat4 = "feature_config_standby_wallpaper_scrim".concat(z4 ? "_portrait" : "_landscape");
                SharedPreferences sharedPreferences18 = AbstractC1312d.f4762d;
                if (sharedPreferences18 == null) {
                    Throwable th6 = th;
                    AbstractC3284h.m5903j("mainSp");
                    throw th6;
                }
                if (sharedPreferences18.contains(strConcat4)) {
                    try {
                        SharedPreferences sharedPreferences19 = AbstractC1312d.f4762d;
                        if (sharedPreferences19 == null) {
                            AbstractC3284h.m5903j("mainSp");
                            throw th;
                        }
                        f6 = sharedPreferences19.getFloat(strConcat4, 32.0f);
                    } catch (Exception unused7) {
                        SharedPreferences sharedPreferences20 = AbstractC1312d.f4762d;
                        if (sharedPreferences20 == null) {
                            AbstractC3284h.m5903j("mainSp");
                            throw th;
                        }
                        i9 = sharedPreferences20.getInt(strConcat4, 32);
                        f6 = i9;
                    }
                } else {
                    try {
                        SharedPreferences sharedPreferences21 = AbstractC1312d.f4762d;
                        if (sharedPreferences21 == null) {
                            AbstractC3284h.m5903j("mainSp");
                            throw th;
                        }
                        f6 = sharedPreferences21.getFloat("feature_config_standby_wallpaper_scrim", 32.0f);
                    } catch (Exception unused8) {
                        SharedPreferences sharedPreferences22 = AbstractC1312d.f4762d;
                        if (sharedPreferences22 == null) {
                            Throwable th7 = th;
                            AbstractC3284h.m5903j("mainSp");
                            throw th7;
                        }
                        i9 = sharedPreferences22.getInt("feature_config_standby_wallpaper_scrim", 32);
                        f6 = i9;
                    }
                }
                objM1438J6 = Float.valueOf(AbstractC3457a.m6058o(f6, 0.0f, 80.0f));
                c0741q.m1457b0(objM1438J6);
            }
            final float fFloatValue4 = ((Number) objM1438J6).floatValue();
            c0497w2 = c0497w;
            C2528a.m4932a(AbstractC1656c.f5790b, th, AbstractC1197g.m2143b(1820045902, new InterfaceC3207f() { // from class: F2.v0
                /* JADX WARN: Code duplicated, block: B:71:0x0294 A[PHI: r3
                  0x0294: PHI (r3v24 boolean) = 
                  (r3v14 boolean)
                  (r3v15 boolean)
                  (r3v16 boolean)
                  (r3v17 boolean)
                  (r3v18 boolean)
                  (r3v19 boolean)
                  (r3v20 boolean)
                  (r3v21 boolean)
                  (r3v25 boolean)
                 binds: [B:70:0x0292, B:66:0x0279, B:62:0x0260, B:58:0x0247, B:54:0x022d, B:50:0x0212, B:46:0x01f7, B:42:0x01dc, B:36:0x01b8] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // p211v3.InterfaceC3207f
                /* JADX INFO: renamed from: c */
                public final Object mo955c(Object obj, Object obj2, Object obj3) {
                    int i10;
                    boolean z5;
                    C1655b c1655b = (C1655b) obj;
                    C0741q c0741q2 = (C0741q) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    AbstractC3284h.m5898e(c1655b, "$this$BoxWithConstraints");
                    long j4 = c1655b.f5788b;
                    InterfaceC0906b interfaceC0906b = c1655b.f5787a;
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= c0741q2.m1465g(c1655b) ? 4 : 2;
                    }
                    int i11 = iIntValue;
                    if ((i11 & 19) != 18 || !c0741q2.m1429A()) {
                        InterfaceC0906b interfaceC0906b2 = (InterfaceC0906b) c0741q2.m1470l(AbstractC2943b0.f10075f);
                        int iMo1702K = interfaceC0906b2.mo1702K(C0905a.m1693d(j4) ? interfaceC0906b.mo1708k0(C0905a.m1697h(j4)) : Float.POSITIVE_INFINITY);
                        int iMo1702K2 = interfaceC0906b2.mo1702K(C0905a.m1692c(j4) ? interfaceC0906b.mo1708k0(C0905a.m1696g(j4)) : Float.POSITIVE_INFINITY);
                        Integer numValueOf = Integer.valueOf(iMo1702K);
                        Integer numValueOf2 = Integer.valueOf(iMo1702K2);
                        C0497W c0497w3 = c0497w2;
                        Boolean boolValueOf = Boolean.valueOf(c0497w3.f2329f);
                        Context context2 = context;
                        boolean zM1467i = c0741q2.m1467i(context2) | c0741q2.m1467i(c0497w3) | c0741q2.m1462e(iMo1702K) | c0741q2.m1462e(iMo1702K2);
                        InterfaceC0717e0 interfaceC0717e1 = interfaceC0717e0;
                        boolean zM1465g = zM1467i | c0741q2.m1465g(interfaceC0717e1);
                        Object objM1438J7 = c0741q2.m1438J();
                        C0702Z c0702z2 = C0733m.f2959a;
                        if (zM1465g || objM1438J7 == c0702z2) {
                            C0470B0 c0470b0 = new C0470B0(context2, c0497w3, iMo1702K, iMo1702K2, interfaceC0717e1, null);
                            c0741q2.m1457b0(c0470b0);
                            objM1438J7 = c0470b0;
                        }
                        InterfaceC3206e interfaceC3206e = (InterfaceC3206e) objM1438J7;
                        InterfaceC2547h interfaceC2547hMo1273h = c0741q2.f3001b.mo1273h();
                        boolean zM1465g2 = c0741q2.m1465g(numValueOf) | c0741q2.m1465g(numValueOf2) | c0741q2.m1465g(boolValueOf);
                        Object objM1438J8 = c0741q2.m1438J();
                        if (zM1465g2 || objM1438J8 == c0702z2) {
                            objM1438J8 = new C0696W(interfaceC2547hMo1273h, interfaceC3206e);
                            c0741q2.m1457b0(objM1438J8);
                        }
                        Bitmap bitmap = (Bitmap) interfaceC0717e1.getValue();
                        FillElement fillElement = AbstractC1656c.f5790b;
                        if (bitmap != null) {
                            c0741q2.m1446S(1321092068);
                            C1563g c1563g = new C1563g(bitmap);
                            C1356d c1356d = new C1356d(fFloatValue, fFloatValue2);
                            FillElement fillElement2 = AbstractC1656c.f5790b;
                            float f7 = fFloatValue3;
                            AbstractC2517d.m4911d(c1563g, null, AbstractC1661a.m3298b(fillElement2, f7, f7, 0.0f, null, 131068), c1356d, c0741q2, 24624, 224);
                            c0741q2.m1476r(false);
                            i10 = 6;
                        } else {
                            c0741q2.m1446S(1321537693);
                            i10 = 6;
                            AbstractC3225l.m5826a(AbstractC1650a.m3275a(fillElement, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(AbstractC1570n.m2962b(4280166715L)), new C1574r(AbstractC1570n.m2962b(4279179050L)), new C1574r(AbstractC1570n.m2962b(4278322711L))}), 0L, 0.0f, 14), null, 6), c0741q2, 6);
                            c0741q2.m1476r(false);
                        }
                        long j5 = C1574r.f5398b;
                        AbstractC3225l.m5826a(AbstractC1650a.m3276b(fillElement, C1574r.m2986b(fFloatValue4 / 100.0f, j5), AbstractC1570n.f5392a), c0741q2, 0);
                        AbstractC3225l.m5826a(AbstractC1650a.m3275a(fillElement, C1485d.m2642m(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(C1574r.m2986b(0.35f, j5)), new C1574r(C1574r.f5402f), new C1574r(C1574r.m2986b(0.45f, j5))}), 0.0f, 0.0f, 14), null, i10), c0741q2, i10);
                        String str3 = str2;
                        switch (str3.hashCode()) {
                            case -1181248900:
                                z5 = false;
                                if (!str3.equals("terminal")) {
                                    c0741q2.m1446S(1012517704);
                                    AbstractC0476E0.m1055a(c1655b, c0497w3, c0741q2, i11 & 14);
                                    c0741q2.m1476r(z5);
                                } else {
                                    c0741q2.m1446S(1012506410);
                                    AbstractC0476E0.m1067m(c1655b, c0497w3, c0741q2, i11 & 14);
                                    c0741q2.m1476r(false);
                                }
                                break;
                            case -1102567108:
                                z5 = false;
                                if (!str3.equals("liquid")) {
                                    c0741q2.m1446S(1012517704);
                                    AbstractC0476E0.m1055a(c1655b, c0497w3, c0741q2, i11 & 14);
                                    c0741q2.m1476r(z5);
                                } else {
                                    c0741q2.m1446S(1012514632);
                                    AbstractC0476E0.m1062h(c1655b, c0497w3, c0741q2, i11 & 14);
                                    c0741q2.m1476r(false);
                                }
                                break;
                            case -330677651:
                                z5 = false;
                                if (!str3.equals("bauhaus")) {
                                    c0741q2.m1446S(1012517704);
                                    AbstractC0476E0.m1055a(c1655b, c0497w3, c0741q2, i11 & 14);
                                    c0741q2.m1476r(z5);
                                } else {
                                    c0741q2.m1446S(1012508137);
                                    AbstractC0476E0.m1056b(c1655b, c0497w3, c0741q2, i11 & 14);
                                    c0741q2.m1476r(false);
                                }
                                break;
                            case 3145837:
                                z5 = false;
                                if (!str3.equals("flip")) {
                                    c0741q2.m1446S(1012517704);
                                    AbstractC0476E0.m1055a(c1655b, c0497w3, c0741q2, i11 & 14);
                                    c0741q2.m1476r(z5);
                                } else {
                                    c0741q2.m1446S(1012503206);
                                    AbstractC0476E0.m1060f(c1655b, c0497w3, c0741q2, i11 & 14);
                                    c0741q2.m1476r(false);
                                }
                                break;
                            case 3357441:
                                z5 = false;
                                if (!str3.equals("moon")) {
                                    c0741q2.m1446S(1012517704);
                                    AbstractC0476E0.m1055a(c1655b, c0497w3, c0741q2, i11 & 14);
                                    c0741q2.m1476r(z5);
                                } else {
                                    c0741q2.m1446S(1012513062);
                                    AbstractC0476E0.m1063i(c1655b, c0497w3, c0741q2, i11 & 14);
                                    c0741q2.m1476r(false);
                                }
                                break;
                            case 3655434:
                                z5 = false;
                                if (!str3.equals("word")) {
                                    c0741q2.m1446S(1012517704);
                                    AbstractC0476E0.m1055a(c1655b, c0497w3, c0741q2, i11 & 14);
                                    c0741q2.m1476r(z5);
                                } else {
                                    c0741q2.m1446S(1012509734);
                                    AbstractC0476E0.m1068n(c1655b, c0497w3, c0741q2, i11 & 14);
                                    c0741q2.m1476r(false);
                                }
                                break;
                            case 98228420:
                                z5 = false;
                                if (!str3.equals("gears")) {
                                    c0741q2.m1446S(1012517704);
                                    AbstractC0476E0.m1055a(c1655b, c0497w3, c0741q2, i11 & 14);
                                    c0741q2.m1476r(z5);
                                } else {
                                    c0741q2.m1446S(1012516231);
                                    AbstractC0476E0.m1061g(c1655b, c0497w3, c0741q2, i11 & 14);
                                    c0741q2.m1476r(false);
                                }
                                break;
                            case 104834041:
                                z5 = false;
                                if (!str3.equals("nixie")) {
                                    c0741q2.m1446S(1012517704);
                                    AbstractC0476E0.m1055a(c1655b, c0497w3, c0741q2, i11 & 14);
                                    c0741q2.m1476r(z5);
                                } else {
                                    c0741q2.m1446S(1012504743);
                                    AbstractC0476E0.m1064j(c1655b, c0497w3, c0741q2, i11 & 14);
                                    c0741q2.m1476r(false);
                                }
                                break;
                            case 989646901:
                                if (str3.equals("synthwave")) {
                                    c0741q2.m1446S(1012511403);
                                    AbstractC0476E0.m1066l(c1655b, c0497w3, c0741q2, i11 & 14);
                                    c0741q2.m1476r(false);
                                    break;
                                }
                            default:
                                z5 = false;
                                c0741q2.m1446S(1012517704);
                                AbstractC0476E0.m1055a(c1655b, c0497w3, c0741q2, i11 & 14);
                                c0741q2.m1476r(z5);
                                break;
                        }
                    } else {
                        c0741q2.m1442O();
                    }
                    return C2246m.f7694a;
                }
            }, c0741q), c0741q, 3078);
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new InterfaceC3206e() { // from class: F2.x0
                @Override // p211v3.InterfaceC3206e
                /* JADX INFO: renamed from: f */
                public final Object mo63f(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM1379Q = C0713d.m1379Q(i4 | 1);
                    AbstractC0476E0.m1058d(c0497w2, (C0741q) obj, iM1379Q);
                    return C2246m.f7694a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m1059e(char c2, C0741q c0741q, int i4) {
        C0741q c0741q2 = c0741q;
        c0741q2.m1447T(715867287);
        int i5 = i4 | (c0741q2.m1458c(c2) ? 4 : 2);
        if ((i5 & 3) == 2 && c0741q2.m1429A()) {
            c0741q2.m1442O();
        } else {
            Object objM1438J = c0741q2.m1438J();
            C0702Z c0702z = C0733m.f2959a;
            if (objM1438J == c0702z) {
                objM1438J = C0713d.m1369G(Character.valueOf(c2), C0702Z.f2914n);
                c0741q2.m1457b0(objM1438J);
            }
            InterfaceC0717e0 interfaceC0717e0 = (InterfaceC0717e0) objM1438J;
            Object objM1438J2 = c0741q2.m1438J();
            if (objM1438J2 == c0702z) {
                objM1438J2 = AbstractC2854d.m5474a();
                c0741q2.m1457b0(objM1438J2);
            }
            C2852c c2852c = (C2852c) objM1438J2;
            Character chValueOf = Character.valueOf(c2);
            boolean zM1467i = ((i5 & 14) == 4) | c0741q2.m1467i(c2852c);
            Object objM1438J3 = c0741q2.m1438J();
            if (zM1467i || objM1438J3 == c0702z) {
                objM1438J3 = new C0472C0(c2, c2852c, interfaceC0717e0, null);
                c0741q2.m1457b0(objM1438J3);
            }
            C0713d.m1384d(c0741q2, chValueOf, (InterfaceC3206e) objM1438J3);
            C1361i c1361i = C1361i.f4901a;
            InterfaceC1364l interfaceC1364lM3288i = AbstractC1656c.m3288i(c1361i, 86, 126);
            boolean zM1467i2 = c0741q2.m1467i(c2852c);
            Object objM1438J4 = c0741q2.m1438J();
            if (zM1467i2 || objM1438J4 == c0702z) {
                objM1438J4 = new C0543v(c2852c, 1);
                c0741q2.m1457b0(objM1438J4);
            }
            float f = 10;
            InterfaceC1364l interfaceC1364lM5198m = AbstractC2686a.m5198m(AbstractC1661a.m3297a(interfaceC1364lM3288i, (InterfaceC3204c) objM1438J4), AbstractC0004e.m3b(f));
            long jM2986b = C1574r.m2986b(0.88f, AbstractC1570n.m2962b(4279505944L));
            C1485d c1485d = AbstractC1570n.f5392a;
            InterfaceC1364l interfaceC1364lM4605d = AbstractC2360w.m4605d(AbstractC1650a.m3276b(interfaceC1364lM5198m, jM2986b, c1485d), 1, C1574r.m2986b(0.18f, C1574r.f5399c), AbstractC0004e.m3b(f));
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(C1353a.f4881m);
            int i6 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM4605d);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e, C2771f.f9530e);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, C2771f.f9529d);
            C2769e c2769e = C2771f.f9531f;
            if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i6))) {
                AbstractC1489d.m2670t(i6, c0741q2, i6, c2769e);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b, C2771f.f9528c);
            AbstractC0403l.m958a(String.valueOf(((Character) interfaceC0717e0.getValue()).charValue()), null, AbstractC1570n.m2962b(4293783026L), AbstractC1312d.m2390v(76), null, C0065l.f181o, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 131026);
            c0741q2 = c0741q;
            AbstractC3225l.m5826a(AbstractC1650a.m3276b(AbstractC1656c.m3281b(AbstractC1656c.m3280a(c1361i, 1.0f), (float) 1.5d), C1574r.m2986b(0.6f, C1574r.f5398b), c1485d), c0741q2, 6);
            c0741q2.m1476r(true);
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0545w(c2, i4, 3);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m1060f(InterfaceC3229p interfaceC3229p, C0497W c0497w, C0741q c0741q, int i4) {
        int i5;
        C1355c c1355c;
        C2769e c2769e;
        C2769e c2769e2;
        C2769e c2769e3;
        String str;
        float f;
        int i6;
        Calendar calendar;
        C1361i c1361i;
        C2781k c2781k;
        C2769e c2769e4;
        InterfaceC3229p interfaceC3229p2 = interfaceC3229p;
        C0497W c0497w2 = c0497w;
        C0741q c0741q2 = c0741q;
        C1355c c1355c2 = C1353a.f4887s;
        C1356d c1356d = C1353a.f4881m;
        c0741q2.m1447T(627518236);
        if ((i4 & 6) == 0) {
            i5 = i4 | (c0741q2.m1465g(interfaceC3229p2) ? 4 : 2);
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0741q2.m1467i(c0497w2) ? 32 : 16;
        }
        int i7 = i5;
        if ((i7 & 19) == 18 && c0741q2.m1429A()) {
            c0741q2.m1442O();
        } else {
            Calendar calendar2 = c0497w2.f2324a;
            String strM954z = AbstractC0388i.m954z(calendar2, c0497w2.f2325b);
            String strM910I = AbstractC0388i.m910I(calendar2);
            int i8 = calendar2.get(13);
            if (c0497w2.f2329f) {
                c0741q2.m1446S(-1596643053);
                float f4 = 24;
                InterfaceC1364l interfaceC1364lM3283d = AbstractC1656c.m3283d(interfaceC3229p2.mo3279a(c1356d), f4);
                C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10940c, C1353a.f4890v, c0741q2, 54);
                int i9 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3283d);
                InterfaceC2773g.f9532h.getClass();
                C2781k c2781k2 = C2771f.f9527b;
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k2);
                } else {
                    c0741q2.m1463e0();
                }
                C2769e c2769e5 = C2771f.f9530e;
                C0713d.m1376N(c0741q2, c3232sM5831a, c2769e5);
                C2769e c2769e6 = C2771f.f9529d;
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, c2769e6);
                C2769e c2769e7 = C2771f.f9531f;
                if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i9))) {
                    AbstractC1489d.m2670t(i9, c0741q2, i9, c2769e7);
                }
                C2769e c2769e8 = C2771f.f9528c;
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e8);
                C0482H0 c0482h0 = c0497w2.f2327d;
                C1361i c1361i2 = C1361i.f4901a;
                if (c0482h0 == null) {
                    c0741q2.m1446S(-1368018616);
                    c0741q2.m1476r(false);
                    c1355c = c1355c2;
                    calendar = calendar2;
                    c2769e = c2769e6;
                    c2769e2 = c2769e8;
                    c1361i = c1361i2;
                    c2769e3 = c2769e7;
                    str = strM910I;
                    f = f4;
                    i6 = 16;
                } else {
                    c0741q2.m1446S(-1368018615);
                    c1355c = c1355c2;
                    c2769e = c2769e6;
                    c2769e2 = c2769e8;
                    c2769e3 = c2769e7;
                    str = strM910I;
                    f = f4;
                    i6 = 16;
                    calendar = calendar2;
                    c1361i = c1361i2;
                    AbstractC0403l.m958a(c0482h0.f2255c + "  " + c0482h0.f2253a + "°", null, C1574r.m2986b(0.8f, C1574r.f5399c), AbstractC1312d.m2390v(15), null, null, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 131058);
                    c0741q2 = c0741q;
                    AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3281b(c1361i, (float) 16));
                    c0741q2.m1476r(false);
                }
                C3216c c3216c = AbstractC3220g.f10938a;
                C1355c c1355c3 = c1355c;
                C3211B c3211bM5813a = AbstractC3210A.m5813a(c3216c, c1355c3, c0741q2, 48);
                int i10 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q2, c1361i);
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c2781k = c2781k2;
                    c0741q2.m1471m(c2781k);
                } else {
                    c2781k = c2781k2;
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, c3211bM5813a, c2769e5);
                C2769e c2769e9 = c2769e;
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n2, c2769e9);
                if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i10))) {
                    c2769e4 = c2769e3;
                    AbstractC1489d.m2670t(i10, c0741q2, i10, c2769e4);
                } else {
                    c2769e4 = c2769e3;
                }
                C2769e c2769e10 = c2769e2;
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b2, c2769e10);
                m1059e(strM954z.charAt(0), c0741q2, 0);
                float f5 = 8;
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3289j(f5));
                m1059e(strM954z.charAt(1), c0741q2, 0);
                c0741q2.m1476r(true);
                float f6 = i6;
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3281b(c1361i, f6));
                C3211B c3211bM5813a2 = AbstractC3210A.m5813a(c3216c, c1355c3, c0741q2, 48);
                int i11 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n3 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b3 = AbstractC1365m.m2429b(c0741q2, c1361i);
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, c3211bM5813a2, c2769e5);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n3, c2769e9);
                if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i11))) {
                    AbstractC1489d.m2670t(i11, c0741q2, i11, c2769e4);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b3, c2769e10);
                String str2 = str;
                m1059e(str2.charAt(0), c0741q2, 0);
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3289j(f5));
                m1059e(str2.charAt(1), c0741q2, 0);
                c0741q2.m1476r(true);
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3281b(c1361i, f));
                AbstractC0403l.m958a(AbstractC0388i.m949u(calendar), null, C1574r.m2986b(0.85f, C1574r.f5399c), AbstractC1312d.m2390v(i6), null, null, null, AbstractC1312d.m2390v(2), 0L, 0, false, 0, 0, null, c0741q, 12586368, 0, 130930);
                c0741q2 = c0741q;
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3281b(c1361i, f6));
                c0497w2 = c0497w;
                AbstractC3457a.m6034b(c0497w2, null, 0L, c0741q2, (i7 >> 3) & 14, 6);
                c0741q2.m1476r(true);
                c0741q2.m1476r(false);
                interfaceC3229p2 = interfaceC3229p;
            } else {
                c0741q2.m1446S(-1595570298);
                float f7 = 24;
                InterfaceC1364l interfaceC1364lM3283d2 = AbstractC1656c.m3283d(interfaceC3229p.mo3279a(c1356d), f7);
                C3211B c3211bM5813a3 = AbstractC3210A.m5813a(AbstractC3220g.f10940c, c1355c2, c0741q2, 54);
                int i12 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n4 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b4 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3283d2);
                InterfaceC2773g.f9532h.getClass();
                C2781k c2781k3 = C2771f.f9527b;
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k3);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, c3211bM5813a3, C2771f.f9530e);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n4, C2771f.f9529d);
                C2769e c2769e11 = C2771f.f9531f;
                if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i12))) {
                    AbstractC1489d.m2670t(i12, c0741q2, i12, c2769e11);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b4, C2771f.f9528c);
                m1059e(strM954z.charAt(0), c0741q2, 0);
                float f8 = 8;
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3289j(f8));
                m1059e(strM954z.charAt(1), c0741q2, 0);
                float f9 = 14;
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3289j(f9));
                m1057c(i8, c0741q2, 0);
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3289j(f9));
                m1059e(strM910I.charAt(0), c0741q2, 0);
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3289j(f8));
                m1059e(strM910I.charAt(1), c0741q2, 0);
                c0741q2.m1476r(true);
                interfaceC3229p2 = interfaceC3229p;
                AbstractC0403l.m958a(AbstractC0388i.m949u(calendar2), AbstractC1656c.m3286g(interfaceC3229p.mo3279a(C1353a.f4884p), 0.0f, 0.0f, 36, 7), C1574r.m2986b(0.85f, C1574r.f5399c), AbstractC1312d.m2390v(16), null, null, null, AbstractC1312d.m2390v(2), 0L, 0, false, 0, 0, null, c0741q, 12586368, 0, 130928);
                c0497w2 = c0497w;
                c0741q2 = c0741q;
                AbstractC3457a.m6034b(c0497w2, AbstractC1656c.m3283d(interfaceC3229p2.mo3279a(C1353a.f4879k), f7), 0L, c0741q2, (i7 >> 3) & 14, 4);
                c0741q2.m1476r(false);
            }
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0546w0(i4, 8, interfaceC3229p2, c0497w2);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m1061g(InterfaceC3229p interfaceC3229p, C0497W c0497w, C0741q c0741q, int i4) {
        int i5;
        c0741q.m1447T(-95075779);
        if ((i4 & 6) == 0) {
            i5 = (c0741q.m1465g(interfaceC3229p) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0741q.m1467i(c0497w) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else {
            Calendar calendar = c0497w.f2324a;
            final int i6 = calendar.get(10);
            final int i7 = calendar.get(12);
            final int i8 = calendar.get(13);
            C1356d c1356d = C1353a.f4881m;
            float f = 24;
            InterfaceC1364l interfaceC1364lM3283d = AbstractC1656c.m3283d(interfaceC3229p.mo3279a(c1356d), f);
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(c1356d);
            int i9 = c0741q.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q, interfaceC1364lM3283d);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q.m1449V();
            if (c0741q.f2998O) {
                c0741q.m1471m(c2781k);
            } else {
                c0741q.m1463e0();
            }
            C0713d.m1376N(c0741q, interfaceC2658xM5830e, C2771f.f9530e);
            C0713d.m1376N(c0741q, interfaceC0740p0M1472n, C2771f.f9529d);
            C2769e c2769e = C2771f.f9531f;
            if (c0741q.f2998O || !AbstractC3284h.m5894a(c0741q.m1438J(), Integer.valueOf(i9))) {
                AbstractC1489d.m2670t(i9, c0741q, i9, c2769e);
            }
            C0713d.m1376N(c0741q, interfaceC1364lM2429b, C2771f.f9528c);
            InterfaceC1364l interfaceC1364lM3287h = AbstractC1656c.m3287h(C1361i.f4901a, c0497w.f2329f ? 220 : 240);
            boolean zM1462e = c0741q.m1462e(i6) | c0741q.m1462e(i7) | c0741q.m1462e(i8);
            Object objM1438J = c0741q.m1438J();
            if (zM1462e || objM1438J == C0733m.f2959a) {
                objM1438J = new InterfaceC3204c() { // from class: F2.y0
                    @Override // p211v3.InterfaceC3204c
                    /* JADX INFO: renamed from: h */
                    public final Object mo64h(Object obj) {
                        InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
                        AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                        long jM5193e = AbstractC2686a.m5193e(C1509f.m2739d(interfaceC1850d.mo3767c()) / 2.0f, C1509f.m2737b(interfaceC1850d.mo3767c()) / 2.0f);
                        float fM2739d = C1509f.m2739d(interfaceC1850d.mo3767c()) / 2.0f;
                        InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.5f, C1574r.f5398b), fM2739d, jM5193e, null, 120);
                        float f4 = 2;
                        InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.3f, C1574r.f5399c), fM2739d, jM5193e, new C1853g(interfaceC1850d.mo1711r(f4), 30), 104);
                        long j4 = jM5193e;
                        int i10 = 0;
                        while (i10 < 12) {
                            double radians = Math.toRadians((i10 * 30) - 90);
                            double dMo1711r = fM2739d - interfaceC1850d.mo1711r(12);
                            float f5 = 4;
                            long j5 = j4;
                            interfaceC1850d.mo3746N(C1574r.m2986b(0.7f, C1574r.f5399c), AbstractC2686a.m5193e((float) ((Math.cos(radians) * dMo1711r) + ((double) C1506c.m2722d(j4))), (float) ((Math.sin(radians) * dMo1711r) + ((double) C1506c.m2723e(j4)))), AbstractC2686a.m5193e((float) ((Math.cos(radians) * ((double) (fM2739d - interfaceC1850d.mo1711r(f5)))) + ((double) C1506c.m2722d(j4))), (float) ((Math.sin(radians) * ((double) (fM2739d - interfaceC1850d.mo1711r(f5)))) + ((double) C1506c.m2723e(j5)))), interfaceC1850d.mo1711r(f4), (496 & 16) != 0 ? 0 : 1);
                            i10++;
                            j4 = j5;
                        }
                        long j6 = j4;
                        float f6 = i6;
                        float f7 = i7;
                        float f8 = 90;
                        double radians2 = Math.toRadians((((f7 / 60.0f) + f6) * 30) - f8);
                        long j7 = C1574r.f5399c;
                        double d3 = fM2739d * 0.5f;
                        float f9 = 4;
                        interfaceC1850d.mo3746N(j7, j6, AbstractC2686a.m5193e((float) ((Math.cos(radians2) * d3) + ((double) C1506c.m2722d(j6))), (float) ((Math.sin(radians2) * d3) + ((double) C1506c.m2723e(j6)))), interfaceC1850d.mo1711r(f9), (496 & 16) != 0 ? 0 : 1);
                        double radians3 = Math.toRadians((((i8 / 60.0f) + f7) * 6) - f8);
                        double d4 = 0.75f * fM2739d;
                        interfaceC1850d.mo3746N(C1574r.m2986b(0.9f, j7), j6, AbstractC2686a.m5193e((float) ((Math.cos(radians3) * d4) + ((double) C1506c.m2722d(j6))), (float) ((Math.sin(radians3) * d4) + ((double) C1506c.m2723e(j6)))), interfaceC1850d.mo1711r(2.5f), (496 & 16) != 0 ? 0 : 1);
                        InterfaceC1850d.m3756A(interfaceC1850d, AbstractC1570n.m2962b(4293212469L), interfaceC1850d.mo1711r(f9), j6, null, 120);
                        return C2246m.f7694a;
                    }
                };
                c0741q.m1457b0(objM1438J);
            }
            AbstractC2362y.m4630a(interfaceC1364lM3287h, (InterfaceC3204c) objM1438J, c0741q, 0);
            c0741q.m1476r(true);
            AbstractC3457a.m6034b(c0497w, AbstractC1656c.m3283d(interfaceC3229p.mo3279a(C1353a.f4879k), f), 0L, c0741q, (i5 >> 3) & 14, 4);
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0546w0(i4, 0, interfaceC3229p, c0497w);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m1062h(InterfaceC3229p interfaceC3229p, C0497W c0497w, C0741q c0741q, int i4) {
        int i5;
        InterfaceC3229p interfaceC3229p2;
        C0497W c0497w2 = c0497w;
        c0741q.m1447T(2094315819);
        if ((i4 & 6) == 0) {
            i5 = i4 | (c0741q.m1465g(interfaceC3229p) ? 4 : 2);
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0741q.m1467i(c0497w2) ? 32 : 16;
        }
        int i6 = i5;
        if ((i6 & 19) == 18 && c0741q.m1429A()) {
            c0741q.m1442O();
            interfaceC3229p2 = interfaceC3229p;
        } else {
            float f = 24;
            float f4 = 32;
            InterfaceC1364l interfaceC1364lM3284e = AbstractC1656c.m3284e(AbstractC2360w.m4605d(AbstractC1650a.m3275a(AbstractC2686a.m5198m(AbstractC1656c.m3283d(interfaceC3229p.mo3279a(C1353a.f4881m), f), AbstractC0004e.m3b(f4)), new C1582z(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(C1574r.m2986b(0.75f, AbstractC1570n.m2962b(4279179050L))), new C1574r(C1574r.m2986b(0.75f, AbstractC1570n.m2962b(4280163147L)))}), AbstractC2686a.m5193e(0.0f, 0.0f), AbstractC2686a.m5193e(Float.POSITIVE_INFINITY, 0.0f)), null, 6), 1, C1574r.m2986b(0.35f, AbstractC1570n.m2962b(4284704497L)), AbstractC0004e.m3b(f4)), f4, 20);
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(C1353a.f4877i);
            int i7 = c0741q.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q, interfaceC1364lM3284e);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q.m1449V();
            if (c0741q.f2998O) {
                c0741q.m1471m(c2781k);
            } else {
                c0741q.m1463e0();
            }
            C2769e c2769e = C2771f.f9530e;
            C0713d.m1376N(c0741q, interfaceC2658xM5830e, c2769e);
            C2769e c2769e2 = C2771f.f9529d;
            C0713d.m1376N(c0741q, interfaceC0740p0M1472n, c2769e2);
            C2769e c2769e3 = C2771f.f9531f;
            if (c0741q.f2998O || !AbstractC3284h.m5894a(c0741q.m1438J(), Integer.valueOf(i7))) {
                AbstractC1489d.m2670t(i7, c0741q, i7, c2769e3);
            }
            C2769e c2769e4 = C2771f.f9528c;
            C0713d.m1376N(c0741q, interfaceC1364lM2429b, c2769e4);
            C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4890v, c0741q, 48);
            int i8 = c0741q.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q.m1472n();
            C1361i c1361i = C1361i.f4901a;
            InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q, c1361i);
            c0741q.m1449V();
            if (c0741q.f2998O) {
                c0741q.m1471m(c2781k);
            } else {
                c0741q.m1463e0();
            }
            C0713d.m1376N(c0741q, c3232sM5831a, c2769e);
            C0713d.m1376N(c0741q, interfaceC0740p0M1472n2, c2769e2);
            if (c0741q.f2998O || !AbstractC3284h.m5894a(c0741q.m1438J(), Integer.valueOf(i8))) {
                AbstractC1489d.m2670t(i8, c0741q, i8, c2769e3);
            }
            C0713d.m1376N(c0741q, interfaceC1364lM2429b2, c2769e4);
            Calendar calendar = c0497w2.f2324a;
            AbstractC0403l.m958a(AbstractC0025a.m59u(AbstractC0388i.m954z(calendar, c0497w2.f2325b), ":", AbstractC0388i.m910I(calendar)), null, AbstractC1570n.m2962b(4292929535L), AbstractC1312d.m2390v(c0497w2.f2329f ? 72 : 88), null, C0065l.f182p, null, 0L, 0L, 0, false, 0, 0, new C3382A(new C1551J(AbstractC1570n.m2962b(4284704497L), 16.0f, 2), 16769023), c0741q, 196992, 1572864, 65490);
            AbstractC2350m.m4573b(c0741q, AbstractC1656c.m3281b(c1361i, 4));
            AbstractC0403l.m958a(AbstractC0388i.m949u(calendar), null, AbstractC1570n.m2962b(4289049852L), AbstractC1312d.m2390v(12), null, C0065l.f180n, null, 0L, 0L, 0, false, 0, 0, null, c0741q, 200064, 0, 131026);
            c0741q.m1476r(true);
            c0741q.m1476r(true);
            interfaceC3229p2 = interfaceC3229p;
            c0497w2 = c0497w;
            AbstractC3457a.m6034b(c0497w2, AbstractC1656c.m3283d(interfaceC3229p2.mo3279a(C1353a.f4879k), f), AbstractC1570n.m2962b(4289049852L), c0741q, ((i6 >> 3) & 14) | 384, 0);
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0546w0(i4, 2, interfaceC3229p2, c0497w2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m1063i(InterfaceC3229p interfaceC3229p, C0497W c0497w, C0741q c0741q, int i4) {
        int i5;
        InterfaceC3229p interfaceC3229p2;
        C0497W c0497w2 = c0497w;
        c0741q.m1447T(-652446288);
        if ((i4 & 6) == 0) {
            i5 = i4 | (c0741q.m1465g(interfaceC3229p) ? 4 : 2);
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0741q.m1467i(c0497w2) ? 32 : 16;
        }
        int i6 = i5;
        if ((i6 & 19) == 18 && c0741q.m1429A()) {
            c0741q.m1442O();
            interfaceC3229p2 = interfaceC3229p;
        } else {
            C1551J c1551j = new C1551J(C1574r.m2986b(0.8f, C1574r.f5398b), 14.0f, 2);
            float f = 24;
            InterfaceC1364l interfaceC1364lM3283d = AbstractC1656c.m3283d(interfaceC3229p.mo3279a(C1353a.f4881m), f);
            C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10940c, C1353a.f4890v, c0741q, 54);
            int i7 = c0741q.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q, interfaceC1364lM3283d);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q.m1449V();
            if (c0741q.f2998O) {
                c0741q.m1471m(c2781k);
            } else {
                c0741q.m1463e0();
            }
            C0713d.m1376N(c0741q, c3232sM5831a, C2771f.f9530e);
            C0713d.m1376N(c0741q, interfaceC0740p0M1472n, C2771f.f9529d);
            C2769e c2769e = C2771f.f9531f;
            if (c0741q.f2998O || !AbstractC3284h.m5894a(c0741q.m1438J(), Integer.valueOf(i7))) {
                AbstractC1489d.m2670t(i7, c0741q, i7, c2769e);
            }
            C0713d.m1376N(c0741q, interfaceC1364lM2429b, C2771f.f9528c);
            C1361i c1361i = C1361i.f4901a;
            InterfaceC1364l interfaceC1364lM3287h = AbstractC1656c.m3287h(c1361i, 48);
            long jM2986b = C1574r.m2986b(0.9f, AbstractC1570n.m2962b(4293060848L));
            C0003d c0003d = AbstractC0004e.f6a;
            AbstractC3225l.m5826a(AbstractC2360w.m4605d(AbstractC1650a.m3276b(interfaceC1364lM3287h, jM2986b, c0003d), 1, C1574r.m2986b(0.4f, C1574r.f5399c), c0003d), c0741q, 0);
            AbstractC2350m.m4573b(c0741q, AbstractC1656c.m3281b(c1361i, 16));
            Calendar calendar = c0497w2.f2324a;
            AbstractC0403l.m958a(AbstractC0025a.m59u(AbstractC0388i.m954z(calendar, c0497w2.f2325b), ":", AbstractC0388i.m910I(calendar)), null, AbstractC1570n.m2962b(4294507260L), AbstractC1312d.m2390v(c0497w2.f2329f ? 80 : 100), null, C0065l.f178l, null, AbstractC1312d.m2390v(4), 0L, 0, false, 0, 0, new C3382A(c1551j, 16769023), c0741q, 12779904, 1572864, 65362);
            AbstractC2350m.m4573b(c0741q, AbstractC1656c.m3281b(c1361i, 8));
            AbstractC0403l.m958a(AbstractC0388i.m950v(calendar), null, AbstractC1570n.m2962b(4287931320L), AbstractC1312d.m2390v(13), null, null, null, AbstractC1312d.m2390v(2), 0L, 0, false, 0, 0, new C3382A(c1551j, 16769023), c0741q, 12586368, 1572864, 65394);
            c0741q.m1476r(true);
            interfaceC3229p2 = interfaceC3229p;
            c0497w2 = c0497w;
            AbstractC3457a.m6034b(c0497w2, AbstractC1656c.m3283d(interfaceC3229p2.mo3279a(C1353a.f4879k), f), 0L, c0741q, (i6 >> 3) & 14, 4);
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0546w0(i4, 7, interfaceC3229p2, c0497w2);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m1064j(InterfaceC3229p interfaceC3229p, C0497W c0497w, C0741q c0741q, int i4) {
        int i5;
        InterfaceC3229p interfaceC3229p2 = interfaceC3229p;
        C0497W c0497w2 = c0497w;
        C0741q c0741q2 = c0741q;
        C1355c c1355c = C1353a.f4887s;
        C1356d c1356d = C1353a.f4881m;
        c0741q2.m1447T(1910755698);
        if ((i4 & 6) == 0) {
            i5 = i4 | (c0741q2.m1465g(interfaceC3229p2) ? 4 : 2);
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0741q2.m1467i(c0497w2) ? 32 : 16;
        }
        int i6 = i5;
        if ((i6 & 19) == 18 && c0741q2.m1429A()) {
            c0741q2.m1442O();
        } else {
            boolean z4 = c0497w2.f2329f;
            boolean z5 = c0497w2.f2325b;
            Calendar calendar = c0497w2.f2324a;
            if (z4) {
                c0741q2.m1446S(2121547093);
                float f = 24;
                InterfaceC1364l interfaceC1364lM3283d = AbstractC1656c.m3283d(interfaceC3229p2.mo3279a(c1356d), f);
                C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10940c, C1353a.f4890v, c0741q2, 54);
                int i7 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3283d);
                InterfaceC2773g.f9532h.getClass();
                C2781k c2781k = C2771f.f9527b;
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C2769e c2769e = C2771f.f9530e;
                C0713d.m1376N(c0741q2, c3232sM5831a, c2769e);
                C2769e c2769e2 = C2771f.f9529d;
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, c2769e2);
                C2769e c2769e3 = C2771f.f9531f;
                if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i7))) {
                    AbstractC1489d.m2670t(i7, c0741q2, i7, c2769e3);
                }
                C2769e c2769e4 = C2771f.f9528c;
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e4);
                String strM954z = AbstractC0388i.m954z(calendar, z5);
                String strM910I = AbstractC0388i.m910I(calendar);
                C3216c c3216c = AbstractC3220g.f10938a;
                C3211B c3211bM5813a = AbstractC3210A.m5813a(c3216c, c1355c, c0741q2, 48);
                int i8 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q2.m1472n();
                C1361i c1361i = C1361i.f4901a;
                InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q2, c1361i);
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, c3211bM5813a, c2769e);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n2, c2769e2);
                if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i8))) {
                    AbstractC1489d.m2670t(i8, c0741q2, i8, c2769e3);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b2, c2769e4);
                m1065k(strM954z.charAt(0), c0741q2, 0);
                float f4 = 10;
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3289j(f4));
                m1065k(strM954z.charAt(1), c0741q2, 0);
                c0741q2.m1476r(true);
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3281b(c1361i, 18));
                C3211B c3211bM5813a2 = AbstractC3210A.m5813a(c3216c, c1355c, c0741q2, 48);
                int i9 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n3 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b3 = AbstractC1365m.m2429b(c0741q2, c1361i);
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, c3211bM5813a2, c2769e);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n3, c2769e2);
                if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i9))) {
                    AbstractC1489d.m2670t(i9, c0741q2, i9, c2769e3);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b3, c2769e4);
                m1065k(strM910I.charAt(0), c0741q2, 0);
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3289j(f4));
                m1065k(strM910I.charAt(1), c0741q2, 0);
                c0741q2.m1476r(true);
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3281b(c1361i, f));
                String strM59u = AbstractC0025a.m59u(AbstractC0388i.m921T(calendar), "  ·  ", AbstractC0388i.m949u(calendar));
                long j4 = f2228a;
                AbstractC0403l.m958a(strM59u, null, C1574r.m2986b(0.8f, j4), AbstractC1312d.m2390v(15), null, null, null, AbstractC1312d.m2390v(2), 0L, 0, false, 0, 0, null, c0741q, 12586368, 0, 130930);
                c0741q2 = c0741q;
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3281b(c1361i, 16));
                c0497w2 = c0497w;
                AbstractC3457a.m6034b(c0497w2, null, j4, c0741q2, ((i6 >> 3) & 14) | 384, 2);
                c0741q2.m1476r(true);
                c0741q2.m1476r(false);
                interfaceC3229p2 = interfaceC3229p;
            } else {
                c0741q2.m1446S(2122635906);
                float f5 = 24;
                InterfaceC1364l interfaceC1364lM3283d2 = AbstractC1656c.m3283d(interfaceC3229p.mo3279a(c1356d), f5);
                C3211B c3211bM5813a3 = AbstractC3210A.m5813a(AbstractC3220g.f10940c, c1355c, c0741q2, 54);
                int i10 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n4 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b4 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3283d2);
                InterfaceC2773g.f9532h.getClass();
                C2781k c2781k2 = C2771f.f9527b;
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k2);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, c3211bM5813a3, C2771f.f9530e);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n4, C2771f.f9529d);
                C2769e c2769e5 = C2771f.f9531f;
                if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i10))) {
                    AbstractC1489d.m2670t(i10, c0741q2, i10, c2769e5);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b4, C2771f.f9528c);
                String strM954z2 = AbstractC0388i.m954z(calendar, z5);
                String strM910I2 = AbstractC0388i.m910I(calendar);
                m1065k(strM954z2.charAt(0), c0741q2, 0);
                float f6 = 8;
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3289j(f6));
                m1065k(strM954z2.charAt(1), c0741q2, 0);
                float f7 = 14;
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3289j(f7));
                long j5 = f2228a;
                AbstractC0403l.m958a(":", null, C1574r.m2986b(0.9f, j5), AbstractC1312d.m2390v(52), null, null, null, 0L, 0L, 0, false, 0, 0, new C3382A(new C1551J(f2229b, 24.0f, 2), 16769023), c0741q, 3462, 1572864, 65522);
                AbstractC2350m.m4573b(c0741q, AbstractC1656c.m3289j(f7));
                m1065k(strM910I2.charAt(0), c0741q, 0);
                AbstractC2350m.m4573b(c0741q, AbstractC1656c.m3289j(f6));
                m1065k(strM910I2.charAt(1), c0741q, 0);
                c0741q.m1476r(true);
                interfaceC3229p2 = interfaceC3229p;
                AbstractC0403l.m958a(AbstractC0025a.m59u(AbstractC0388i.m921T(calendar), "  ·  ", AbstractC0388i.m949u(calendar)), AbstractC1656c.m3286g(interfaceC3229p.mo3279a(C1353a.f4884p), 0.0f, 0.0f, 36, 7), C1574r.m2986b(0.8f, j5), AbstractC1312d.m2390v(15), null, null, null, AbstractC1312d.m2390v(2), 0L, 0, false, 0, 0, null, c0741q, 12586368, 0, 130928);
                c0497w2 = c0497w;
                c0741q2 = c0741q;
                AbstractC3457a.m6034b(c0497w2, AbstractC1656c.m3283d(interfaceC3229p2.mo3279a(C1353a.f4879k), f5), j5, c0741q2, ((i6 >> 3) & 14) | 384, 0);
                c0741q2.m1476r(false);
            }
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0546w0(i4, 5, interfaceC3229p2, c0497w2);
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m1065k(char c2, C0741q c0741q, int i4) {
        C0741q c0741q2;
        c0741q.m1447T(-1314178641);
        int i5 = (c0741q.m1458c(c2) ? 4 : 2) | i4;
        if ((i5 & 3) == 2 && c0741q.m1429A()) {
            c0741q.m1442O();
            c0741q2 = c0741q;
        } else {
            c0741q2 = c0741q;
            C2827E c2827eM5479f = AbstractC2854d.m5479f(AbstractC2854d.m5485l("flick", c0741q), 0.92f, 1.0f, AbstractC2854d.m5484k(AbstractC2854d.m5487n(90, 2, AbstractC2889y.f9879d)), "flick", c0741q2);
            float f = 40;
            InterfaceC1364l interfaceC1364lM4605d = AbstractC2360w.m4605d(AbstractC1650a.m3275a(AbstractC1656c.m3288i(C1361i.f4901a, 82, 126), C1485d.m2642m(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(C1574r.m2986b(0.88f, AbstractC1570n.m2962b(4280029962L))), new C1574r(C1574r.m2986b(0.88f, AbstractC1570n.m2962b(4279044100L)))}), 0.0f, 0.0f, 14), AbstractC0004e.m3b(f), 4), 1, AbstractC1570n.m2962b(4283052574L), AbstractC0004e.m3b(f));
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(C1353a.f4881m);
            int i6 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM4605d);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, interfaceC2658xM5830e, C2771f.f9530e);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n, C2771f.f9529d);
            C2769e c2769e = C2771f.f9531f;
            if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i6))) {
                AbstractC1489d.m2670t(i6, c0741q2, i6, c2769e);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b, C2771f.f9528c);
            Character chValueOf = Character.valueOf(c2);
            Object objM1438J = c0741q2.m1438J();
            if (objM1438J == C0733m.f2959a) {
                objM1438J = new C0344r(10);
                c0741q2.m1457b0(objM1438J);
            }
            AbstractC2517d.m4908a(chValueOf, null, (InterfaceC3204c) objM1438J, null, "nixieDigit", null, AbstractC1197g.m2143b(2115979162, new C0486K(c2827eM5479f, 1), c0741q2), c0741q2, (i5 & 14) | 1597824);
            c0741q2.m1476r(true);
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0545w(c2, i4, 2);
        }
    }

    /* JADX INFO: renamed from: l */
    public static final void m1066l(InterfaceC3229p interfaceC3229p, C0497W c0497w, C0741q c0741q, int i4) {
        int i5;
        C0497W c0497w2 = c0497w;
        c0741q.m1447T(133831470);
        if ((i4 & 6) == 0) {
            i5 = i4 | (c0741q.m1465g(interfaceC3229p) ? 4 : 2);
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0741q.m1467i(c0497w2) ? 32 : 16;
        }
        int i6 = i5;
        if ((i6 & 19) == 18 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else {
            C1551J c1551j = new C1551J(AbstractC1570n.m2962b(4294901887L), 24.0f, 2);
            float f = 24;
            InterfaceC1364l interfaceC1364lM3283d = AbstractC1656c.m3283d(interfaceC3229p.mo3279a(C1353a.f4881m), f);
            C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10940c, C1353a.f4890v, c0741q, 54);
            int i7 = c0741q.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q, interfaceC1364lM3283d);
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q.m1449V();
            if (c0741q.f2998O) {
                c0741q.m1471m(c2781k);
            } else {
                c0741q.m1463e0();
            }
            C0713d.m1376N(c0741q, c3232sM5831a, C2771f.f9530e);
            C0713d.m1376N(c0741q, interfaceC0740p0M1472n, C2771f.f9529d);
            C2769e c2769e = C2771f.f9531f;
            if (c0741q.f2998O || !AbstractC3284h.m5894a(c0741q.m1438J(), Integer.valueOf(i7))) {
                AbstractC1489d.m2670t(i7, c0741q, i7, c2769e);
            }
            C0713d.m1376N(c0741q, interfaceC1364lM2429b, C2771f.f9528c);
            Calendar calendar = c0497w2.f2324a;
            AbstractC0403l.m958a(AbstractC0025a.m59u(AbstractC0388i.m954z(calendar, c0497w2.f2325b), ":", AbstractC0388i.m910I(calendar)), null, AbstractC1570n.m2962b(4294930894L), AbstractC1312d.m2390v(c0497w2.f2329f ? 96 : 120), new C0063j(1), C0065l.f184r, null, AbstractC1312d.m2390v(3), 0L, 0, false, 0, 0, new C3382A(c1551j, 16769023), c0741q, 12779904, 1572864, 65346);
            String upperCase = AbstractC0388i.m949u(calendar).toUpperCase(Locale.ROOT);
            AbstractC3284h.m5897d(upperCase, "toUpperCase(...)");
            AbstractC0403l.m958a(upperCase, null, AbstractC1570n.m2962b(4278308350L), AbstractC1312d.m2390v(14), new C0063j(1), C0065l.f182p, null, AbstractC1312d.m2390v(3), 0L, 0, false, 0, 0, new C3382A(new C1551J(AbstractC1570n.m2962b(4278308350L), 14.0f, 2), 16769023), c0741q, 12782976, 1572864, 65346);
            c0741q.m1476r(true);
            c0497w2 = c0497w;
            AbstractC3457a.m6034b(c0497w2, AbstractC1656c.m3283d(interfaceC3229p.mo3279a(C1353a.f4879k), f), AbstractC1570n.m2962b(4278308350L), c0741q, ((i6 >> 3) & 14) | 384, 0);
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0546w0(i4, 9, interfaceC3229p, c0497w2);
        }
    }

    /* JADX INFO: renamed from: m */
    public static final void m1067m(InterfaceC3229p interfaceC3229p, C0497W c0497w, C0741q c0741q, int i4) {
        int i5;
        boolean z4;
        boolean z5;
        C0497W c0497w2 = c0497w;
        C0741q c0741q2 = c0741q;
        c0741q2.m1447T(1596337067);
        if ((i4 & 6) == 0) {
            i5 = i4 | (c0741q2.m1465g(interfaceC3229p) ? 4 : 2);
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0741q2.m1467i(c0497w2) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0741q2.m1429A()) {
            c0741q2.m1442O();
        } else {
            Object objM1438J = c0741q2.m1438J();
            C0702Z c0702z = C0733m.f2959a;
            if (objM1438J == c0702z) {
                objM1438J = C0713d.m1368F(0);
                c0741q2.m1457b0(objM1438J);
            }
            C0726i0 c0726i0 = (C0726i0) objM1438J;
            Object objM1438J2 = c0741q2.m1438J();
            if (objM1438J2 == c0702z) {
                objM1438J2 = new C0474D0(c0726i0, null);
                c0741q2.m1457b0(objM1438J2);
            }
            C0713d.m1384d(c0741q2, C2246m.f7694a, (InterfaceC3206e) objM1438J2);
            String str = ((Number) AbstractC2854d.m5479f(AbstractC2854d.m5485l("cursor", c0741q2), 1.0f, 0.0f, AbstractC2854d.m5484k(AbstractC2854d.m5487n(480, 6, null)), "cursor", c0741q2).f9637k.getValue()).floatValue() > 0.5f ? "█" : " ";
            long j4 = f2230c;
            C3382A c3382a = new C3382A(new C1551J(C1574r.m2986b(0.7f, j4), 14.0f, 2), 16769023);
            C1356d c1356d = C1353a.f4881m;
            InterfaceC1364l interfaceC1364lM3283d = AbstractC1656c.m3283d(interfaceC3229p.mo3279a(c1356d), 32);
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(c1356d);
            int i6 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3283d);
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
            if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i6))) {
                AbstractC1489d.m2670t(i6, c0741q2, i6, c2769e3);
            }
            C2769e c2769e4 = C2771f.f9528c;
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e4);
            float f = 12;
            C0003d c0003dM3b = AbstractC0004e.m3b(f);
            C1361i c1361i = C1361i.f4901a;
            InterfaceC1364l interfaceC1364lM3283d2 = AbstractC1656c.m3283d(AbstractC2360w.m4605d(AbstractC1650a.m3276b(AbstractC2686a.m5198m(c1361i, c0003dM3b), C1574r.m2986b(0.82f, AbstractC1570n.m2962b(4278323203L)), AbstractC1570n.f5392a), 1, C1574r.m2986b(0.25f, j4), AbstractC0004e.m3b(f)), 20);
            C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4889u, c0741q2, 0);
            int i7 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3283d2);
            c0741q2.m1449V();
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, c3232sM5831a, c2769e);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n2, c2769e2);
            if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i7))) {
                AbstractC1489d.m2670t(i7, c0741q2, i7, c2769e3);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b2, c2769e4);
            long jM2390v = AbstractC1312d.m2390v(13);
            long j5 = f2231d;
            C0067n c0067n = AbstractC0070q.f192c;
            AbstractC0403l.m958a("nightstand — tty1", null, j5, jM2390v, null, null, c0067n, 0L, 0L, 0, false, 0, 0, null, c0741q, 3462, 0, 130994);
            String strM1007D0 = AbstractC0437g.m1007D0(c0726i0.m1412g(), "watch status");
            if (c0726i0.m1412g() >= 12) {
                str = "";
            }
            AbstractC0403l.m958a(AbstractC0025a.m48j("$ ", strM1007D0, str), null, j4, AbstractC1312d.m2390v(15), null, null, c0067n, 0L, 0L, 0, false, 0, 0, c3382a, c0741q, 3456, 1572864, 65458);
            c0741q2 = c0741q;
            if (c0726i0.m1412g() >= 12) {
                c0741q2.m1446S(-1312680028);
                float f4 = 14;
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3281b(c1361i, f4));
                C3211B c3211bM5813a = AbstractC3210A.m5813a(AbstractC3220g.f10938a, C1353a.f4888t, c0741q2, 48);
                int i8 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n3 = c0741q2.m1472n();
                InterfaceC1364l interfaceC1364lM2429b3 = AbstractC1365m.m2429b(c0741q2, c1361i);
                c0741q2.m1449V();
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, c3211bM5813a, c2769e);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n3, c2769e2);
                if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i8))) {
                    AbstractC1489d.m2670t(i8, c0741q2, i8, c2769e3);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b3, c2769e4);
                Calendar calendar = c0497w.f2324a;
                boolean z6 = c0497w.f2329f;
                AbstractC0403l.m958a(AbstractC0025a.m59u(AbstractC0388i.m954z(calendar, c0497w.f2325b), ":", AbstractC0388i.m910I(calendar)), null, j4, AbstractC1312d.m2390v(z6 ? 54 : 68), null, null, c0067n, 0L, 0L, 0, false, 0, 0, c3382a, c0741q, 384, 1572864, 65458);
                AbstractC0403l.m958a(":".concat(AbstractC0388i.m921T(calendar)), AbstractC1656c.m3286g(c1361i, 0.0f, 0.0f, 6, 7), j5, AbstractC1312d.m2390v(z6 ? 28 : 34), null, null, c0067n, 0L, 0L, 0, false, 0, 0, c3382a, c0741q, 432, 1572864, 65456);
                z4 = true;
                c0741q.m1476r(true);
                AbstractC2350m.m4573b(c0741q, AbstractC1656c.m3281b(c1361i, f4));
                AbstractC0403l.m958a("  [sys.date]    ".concat(AbstractC0388i.m949u(calendar)), null, j4, AbstractC1312d.m2390v(13), null, null, c0067n, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 130994);
                AbstractC2350m.m4573b(c0741q, AbstractC1656c.m3281b(c1361i, 4));
                c0497w2 = c0497w;
                AbstractC0403l.m958a(AbstractC0025a.m46h(c0497w2.f2326c.f2353a, "  [sys.pwr]     ", "%"), null, j4, AbstractC1312d.m2390v(13), null, null, c0067n, 0L, 0L, 0, false, 0, 0, null, c0741q, 3456, 0, 130994);
                c0741q2 = c0741q;
                z5 = false;
            } else {
                c0497w2 = c0497w;
                z4 = true;
                z5 = false;
                c0741q2.m1446S(-1331789389);
            }
            c0741q2.m1476r(z5);
            c0741q2.m1476r(z4);
            c0741q2.m1476r(z4);
        }
        C0752v0 c0752v0M1478t = c0741q2.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0546w0(i4, 4, interfaceC3229p, c0497w2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x025b  */
    /* JADX WARN: Code duplicated, block: B:103:0x0263  */
    /* JADX WARN: Code duplicated, block: B:89:0x021c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0220  */
    /* JADX WARN: Code duplicated, block: B:95:0x023b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0251  */
    /* JADX INFO: renamed from: n */
    public static final void m1068n(InterfaceC3229p interfaceC3229p, C0497W c0497w, C0741q c0741q, int i4) {
        List listM4531m0;
        int i5;
        int i6;
        C1361i c1361i;
        Calendar calendar;
        InterfaceC3229p interfaceC3229p2;
        int i7;
        C0497W c0497w2 = c0497w;
        C0741q c0741q2 = c0741q;
        c0741q2.m1447T(-2029922887);
        int i8 = (i4 & 6) == 0 ? i4 | (c0741q2.m1465g(interfaceC3229p) ? 4 : 2) : i4;
        if ((i4 & 48) == 0) {
            i8 |= c0741q2.m1467i(c0497w2) ? 32 : 16;
        }
        int i9 = i8;
        if ((i9 & 19) == 18 && c0741q2.m1429A()) {
            c0741q2.m1442O();
            interfaceC3229p2 = interfaceC3229p;
        } else {
            Calendar calendar2 = c0497w2.f2324a;
            int i10 = calendar2.get(10);
            int i11 = calendar2.get(12);
            boolean zM1462e = c0741q2.m1462e(i10) | c0741q2.m1462e(i11);
            Object objM1438J = c0741q2.m1438J();
            if (zM1462e || objM1438J == C0733m.f2959a) {
                List listM4531m1 = AbstractC2348k.m4531m0(new String[]{"TWELVE", "ONE", "TWO", "THREE", "FOUR", "FIVE", "SIX", "SEVEN", "EIGHT", "NINE", "TEN", "ELEVEN", "TWELVE"});
                String str = (String) listM4531m1.get(i10 % 12);
                String str2 = (String) listM4531m1.get((i10 + 1) % 12);
                if (i11 < 0 || i11 >= 3) {
                    if (3 <= i11 && i11 < 8) {
                        listM4531m0 = AbstractC2348k.m4531m0(new String[]{"IT IS FIVE PAST", str});
                    } else if (8 <= i11 && i11 < 13) {
                        listM4531m0 = AbstractC2348k.m4531m0(new String[]{"IT IS TEN PAST", str});
                    } else if (13 <= i11 && i11 < 18) {
                        listM4531m0 = AbstractC2348k.m4531m0(new String[]{"IT IS QUARTER PAST", str});
                    } else if (18 <= i11 && i11 < 23) {
                        listM4531m0 = AbstractC2348k.m4531m0(new String[]{"IT IS TWENTY PAST", str});
                    } else if (23 <= i11 && i11 < 28) {
                        listM4531m0 = AbstractC2348k.m4531m0(new String[]{"TWENTY FIVE PAST", str});
                    } else if (28 <= i11 && i11 < 33) {
                        listM4531m0 = AbstractC2348k.m4531m0(new String[]{"IT IS HALF PAST", str});
                    } else if (33 <= i11 && i11 < 38) {
                        listM4531m0 = AbstractC2348k.m4531m0(new String[]{"TWENTY FIVE TO", str2});
                    } else if (38 <= i11 && i11 < 43) {
                        listM4531m0 = AbstractC2348k.m4531m0(new String[]{"IT IS TWENTY TO", str2});
                    } else if (43 <= i11 && i11 < 48) {
                        listM4531m0 = AbstractC2348k.m4531m0(new String[]{"IT IS QUARTER TO", str2});
                    } else if (48 > i11 || i11 >= 53) {
                        listM4531m0 = (53 > i11 || i11 >= 58) ? AbstractC2348k.m4531m0(new String[]{"IT IS NEARLY", AbstractC0025a.m47i(str2, " O'CLOCK")}) : AbstractC2348k.m4531m0(new String[]{"IT IS FIVE TO", str2});
                    } else {
                        listM4531m0 = AbstractC2348k.m4531m0(new String[]{"IT IS TEN TO", str2});
                    }
                    objM1438J = listM4531m0;
                } else {
                    objM1438J = AbstractC2348k.m4531m0(new String[]{"IT IS", AbstractC0025a.m47i(str, " O'CLOCK")});
                }
                c0741q2.m1457b0(objM1438J);
            }
            List<String> list = (List) objM1438J;
            C1356d c1356d = C1353a.f4881m;
            float f = 24;
            InterfaceC1364l interfaceC1364lM3283d = AbstractC1656c.m3283d(AbstractC1650a.m3276b(AbstractC2686a.m5198m(AbstractC1656c.m3283d(interfaceC3229p.mo3279a(c1356d), f), AbstractC0004e.m3b(16)), C1574r.m2986b(0.65f, C1574r.f5398b), AbstractC1570n.f5392a), 20);
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(c1356d);
            int i12 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q2.m1472n();
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q2, interfaceC1364lM3283d);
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
            if (c0741q2.f2998O) {
                i5 = 3;
            } else {
                i5 = 3;
                if (!AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i12))) {
                }
                C2769e c2769e4 = C2771f.f9528c;
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e4);
                C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4890v, c0741q2, 48);
                i6 = c0741q2.f2999P;
                InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q2.m1472n();
                c1361i = C1361i.f4901a;
                InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q2, c1361i);
                c0741q2.m1449V();
                calendar = calendar2;
                if (c0741q2.f2998O) {
                    c0741q2.m1471m(c2781k);
                } else {
                    c0741q2.m1463e0();
                }
                C0713d.m1376N(c0741q2, c3232sM5831a, c2769e);
                C0713d.m1376N(c0741q2, interfaceC0740p0M1472n2, c2769e2);
                if (c0741q2.f2998O || !AbstractC3284h.m5894a(c0741q2.m1438J(), Integer.valueOf(i6))) {
                    AbstractC1489d.m2670t(i6, c0741q2, i6, c2769e3);
                }
                C0713d.m1376N(c0741q2, interfaceC1364lM2429b2, c2769e4);
                c0741q2.m1446S(923502138);
                for (String str3 : list) {
                    if (c0497w2.f2329f) {
                        i7 = 22;
                    } else {
                        i7 = 26;
                    }
                    C1361i c1361i2 = c1361i;
                    AbstractC0403l.m958a(str3, null, AbstractC1570n.m2962b(4292929535L), AbstractC1312d.m2390v(i7), null, C0065l.f182p, null, AbstractC1312d.m2390v(i5), 0L, 0, false, 0, 0, new C3382A(new C1551J(AbstractC1570n.m2962b(4286680312L), 12.0f, 2), 16769023), c0741q, 12779904, 1572864, 65362);
                    c0741q2 = c0741q;
                    AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3281b(c1361i2, 4));
                    c1361i = c1361i2;
                    f = f;
                    i5 = i5;
                    calendar = calendar;
                    c0497w2 = c0497w;
                }
                float f4 = f;
                c0741q2.m1476r(false);
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3281b(c1361i, 12));
                C0741q c0741q3 = c0741q2;
                AbstractC0403l.m958a(AbstractC0388i.m949u(calendar), null, C1574r.m2986b(0.7f, C1574r.f5399c), AbstractC1312d.m2390v(12), null, null, null, AbstractC1312d.m2357C((float) 1.5d, 4294967296L), 0L, 0, false, 0, 0, null, c0741q3, 12586368, 0, 130930);
                c0741q3.m1476r(true);
                c0741q3.m1476r(true);
                interfaceC3229p2 = interfaceC3229p;
                c0497w2 = c0497w;
                AbstractC3457a.m6034b(c0497w2, AbstractC1656c.m3283d(interfaceC3229p2.mo3279a(C1353a.f4879k), f4), 0L, c0741q3, (i9 >> 3) & 14, 4);
            }
            AbstractC1489d.m2670t(i12, c0741q2, i12, c2769e3);
            C2769e c2769e5 = C2771f.f9528c;
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b, c2769e5);
            C3232s c3232sM5831a2 = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4890v, c0741q2, 48);
            i6 = c0741q2.f2999P;
            InterfaceC0740p0 interfaceC0740p0M1472n3 = c0741q2.m1472n();
            c1361i = C1361i.f4901a;
            InterfaceC1364l interfaceC1364lM2429b3 = AbstractC1365m.m2429b(c0741q2, c1361i);
            c0741q2.m1449V();
            calendar = calendar2;
            if (c0741q2.f2998O) {
                c0741q2.m1471m(c2781k);
            } else {
                c0741q2.m1463e0();
            }
            C0713d.m1376N(c0741q2, c3232sM5831a2, c2769e);
            C0713d.m1376N(c0741q2, interfaceC0740p0M1472n3, c2769e2);
            if (c0741q2.f2998O) {
                AbstractC1489d.m2670t(i6, c0741q2, i6, c2769e3);
            } else {
                AbstractC1489d.m2670t(i6, c0741q2, i6, c2769e3);
            }
            C0713d.m1376N(c0741q2, interfaceC1364lM2429b3, c2769e5);
            c0741q2.m1446S(923502138);
            while (r25.hasNext()) {
                if (c0497w2.f2329f) {
                    i7 = 22;
                } else {
                    i7 = 26;
                }
                C1361i c1361i3 = c1361i;
                AbstractC0403l.m958a(str3, null, AbstractC1570n.m2962b(4292929535L), AbstractC1312d.m2390v(i7), null, C0065l.f182p, null, AbstractC1312d.m2390v(i5), 0L, 0, false, 0, 0, new C3382A(new C1551J(AbstractC1570n.m2962b(4286680312L), 12.0f, 2), 16769023), c0741q, 12779904, 1572864, 65362);
                c0741q2 = c0741q;
                AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3281b(c1361i3, 4));
                c1361i = c1361i3;
                f = f;
                i5 = i5;
                calendar = calendar;
                c0497w2 = c0497w;
            }
            float f5 = f;
            c0741q2.m1476r(false);
            AbstractC2350m.m4573b(c0741q2, AbstractC1656c.m3281b(c1361i, 12));
            C0741q c0741q4 = c0741q2;
            AbstractC0403l.m958a(AbstractC0388i.m949u(calendar), null, C1574r.m2986b(0.7f, C1574r.f5399c), AbstractC1312d.m2390v(12), null, null, null, AbstractC1312d.m2357C((float) 1.5d, 4294967296L), 0L, 0, false, 0, 0, null, c0741q4, 12586368, 0, 130930);
            c0741q4.m1476r(true);
            c0741q4.m1476r(true);
            interfaceC3229p2 = interfaceC3229p;
            c0497w2 = c0497w;
            AbstractC3457a.m6034b(c0497w2, AbstractC1656c.m3283d(interfaceC3229p2.mo3279a(C1353a.f4879k), f5), 0L, c0741q4, (i9 >> 3) & 14, 4);
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0546w0(i4, 3, interfaceC3229p2, c0497w2);
        }
    }
}
