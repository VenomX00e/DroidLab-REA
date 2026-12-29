package p020E;

import androidx.compose.foundation.layout.AbstractC1656c;
import androidx.compose.p116ui.layout.AbstractC1665a;
import androidx.compose.p116ui.semantics.AppendedSemanticsElement;
import java.util.concurrent.atomic.AtomicInteger;
import p009B3.C0041a;
import p010C.C0051g;
import p011C0.C0058e;
import p030G.AbstractC0626a;
import p035H.C0733m;
import p035H.C0741q;
import p035H.C0752v0;
import p045J0.EnumC0914j;
import p087T.InterfaceC1364l;
import p107Z.C1509f;
import p123c0.InterfaceC1850d;
import p156j3.AbstractC2362y;
import p183p2.AbstractC2686a;
import p190r.C2885u;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p213w0.AbstractC3249j;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: E.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0401j {

    /* JADX INFO: renamed from: a */
    public static final float f1942a;

    /* JADX INFO: renamed from: b */
    public static final InterfaceC1364l f1943b;

    /* JADX INFO: renamed from: c */
    public static final float f1944c = 240;

    /* JADX INFO: renamed from: d */
    public static final float f1945d = AbstractC0626a.f2614c;

    static {
        float f = 10;
        f1942a = f;
        f1943b = AbstractC1656c.m3285f(AbstractC1665a.m3302a(C0396e.f1925j).mo2415d(new AppendedSemanticsElement(C0397f.f1926j, true)), 0.0f, f, 1);
        new C2885u(0.2f, 0.0f, 0.8f);
        new C2885u(0.4f, 0.0f, 1.0f);
        new C2885u(0.0f, 0.0f, 0.65f);
        new C2885u(0.1f, 0.0f, 0.45f);
        new C2885u(0.4f, 0.0f, 0.2f);
    }

    /* JADX INFO: renamed from: a */
    public static final void m956a(InterfaceC3202a interfaceC3202a, InterfaceC1364l interfaceC1364l, long j4, long j5, int i4, float f, InterfaceC3204c interfaceC3204c, C0741q c0741q, int i5) {
        int i6;
        InterfaceC3204c interfaceC3204c2;
        int i7;
        float f4;
        int i8;
        InterfaceC3204c interfaceC3204c3;
        int i9;
        float f5;
        InterfaceC3204c interfaceC3204c4;
        c0741q.m1447T(-339970038);
        int i10 = i5 | (c0741q.m1467i(interfaceC3202a) ? 4 : 2) | (c0741q.m1465g(interfaceC1364l) ? 32 : 16) | 745472;
        if ((599187 & i10) == 599186 && c0741q.m1429A()) {
            c0741q.m1442O();
            i9 = i4;
            f5 = f;
            interfaceC3204c4 = interfaceC3204c;
        } else {
            c0741q.m1443P(-127, 0, null, null);
            int i11 = i5 & 1;
            Object obj = C0733m.f2959a;
            if (i11 == 0 || c0741q.m1484z()) {
                i6 = AbstractC0394c.f1919a;
                float f6 = AbstractC0394c.f1921c;
                Object objM1438J = c0741q.m1438J();
                if (objM1438J == obj) {
                    objM1438J = new C0398g(j4, i6);
                    c0741q.m1457b0(objM1438J);
                }
                interfaceC3204c2 = (InterfaceC3204c) objM1438J;
                i7 = i10 & (-3670017);
                f4 = f6;
            } else {
                c0741q.m1442O();
                i7 = i10 & (-3670017);
                i6 = i4;
                f4 = f;
                interfaceC3204c2 = interfaceC3204c;
            }
            c0741q.m1477s();
            int i12 = 1;
            boolean z4 = (i7 & 14) == 4;
            Object objM1438J2 = c0741q.m1438J();
            if (z4 || objM1438J2 == obj) {
                objM1438J2 = new C0051g(3, interfaceC3202a);
                c0741q.m1457b0(objM1438J2);
            }
            InterfaceC3202a interfaceC3202a2 = (InterfaceC3202a) objM1438J2;
            InterfaceC1364l interfaceC1364lMo2415d = interfaceC1364l.mo2415d(f1943b);
            boolean zM1465g = c0741q.m1465g(interfaceC3202a2);
            Object objM1438J3 = c0741q.m1438J();
            if (zM1465g || objM1438J3 == obj) {
                objM1438J3 = new C0058e(i12, interfaceC3202a2);
                c0741q.m1457b0(objM1438J3);
            }
            AtomicInteger atomicInteger = AbstractC3249j.f11034a;
            InterfaceC1364l interfaceC1364lM3288i = AbstractC1656c.m3288i(interfaceC1364lMo2415d.mo2415d(new AppendedSemanticsElement((InterfaceC3204c) objM1438J3, true)), f1944c, f1945d);
            boolean zM1465g2 = c0741q.m1465g(interfaceC3202a2) | c0741q.m1465g(interfaceC3204c2);
            Object objM1438J4 = c0741q.m1438J();
            if (zM1465g2 || objM1438J4 == obj) {
                i8 = i6;
                interfaceC3204c3 = interfaceC3204c2;
                Object c0399h = new C0399h(i8, f4, interfaceC3202a2, j5, j4, interfaceC3204c3);
                c0741q.m1457b0(c0399h);
                objM1438J4 = c0399h;
            } else {
                i8 = i6;
                interfaceC3204c3 = interfaceC3204c2;
            }
            AbstractC2362y.m4630a(interfaceC1364lM3288i, (InterfaceC3204c) objM1438J4, c0741q, 0);
            i9 = i8;
            f5 = f4;
            interfaceC3204c4 = interfaceC3204c3;
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0400i(interfaceC3202a, interfaceC1364l, j4, j5, i9, f5, interfaceC3204c4, i5);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m957b(float f, float f4, float f5, int i4, long j4, InterfaceC1850d interfaceC1850d) {
        float fM2739d = C1509f.m2739d(interfaceC1850d.mo3767c());
        float fM2737b = C1509f.m2737b(interfaceC1850d.mo3767c());
        float f6 = 2;
        float f7 = fM2737b / f6;
        boolean z4 = interfaceC1850d.getLayoutDirection() == EnumC0914j.f3546i;
        float f8 = (z4 ? f : 1.0f - f4) * fM2739d;
        float f9 = (z4 ? f4 : 1.0f - f) * fM2739d;
        if (i4 == 0 || fM2737b > fM2739d) {
            interfaceC1850d.mo3746N(j4, AbstractC2686a.m5193e(f8, f7), AbstractC2686a.m5193e(f9, f7), f5, (496 & 16) != 0 ? 0 : 0);
            return;
        }
        float f10 = f5 / f6;
        C0041a c0041a = new C0041a(f10, fM2739d - f10);
        float fFloatValue = ((Number) AbstractC3457a.m6061r(Float.valueOf(f8), c0041a)).floatValue();
        float fFloatValue2 = ((Number) AbstractC3457a.m6061r(Float.valueOf(f9), c0041a)).floatValue();
        if (Math.abs(f4 - f) > 0.0f) {
            interfaceC1850d.mo3746N(j4, AbstractC2686a.m5193e(fFloatValue, f7), AbstractC2686a.m5193e(fFloatValue2, f7), f5, (496 & 16) != 0 ? 0 : i4);
        }
    }
}
