package p028F2;

import android.graphics.Bitmap;
import androidx.compose.foundation.AbstractC1650a;
import androidx.compose.foundation.layout.AbstractC1656c;
import p000A.AbstractC0004e;
import p011C0.C0065l;
import p013C2.C0128o;
import p020E.AbstractC0403l;
import p024E3.AbstractC0437g;
import p035H.C0713d;
import p035H.C0741q;
import p035H.InterfaceC0717e0;
import p035H.InterfaceC0740p0;
import p065N3.C1111b;
import p065N3.C1112c;
import p065N3.C1116g;
import p080R0.AbstractC1312d;
import p087T.AbstractC1365m;
import p087T.C1353a;
import p087T.C1361i;
import p087T.InterfaceC1364l;
import p106Y2.AbstractC1489d;
import p112a0.C1563g;
import p112a0.C1574r;
import p152i3.C2246m;
import p156j3.AbstractC2350m;
import p159k1.C2412i;
import p163l0.AbstractC2517d;
import p185q.InterfaceC2729t;
import p186q0.C2769e;
import p186q0.C2771f;
import p186q0.C2781k;
import p186q0.InterfaceC2773g;
import p211v3.InterfaceC3207f;
import p212w.AbstractC3210A;
import p212w.AbstractC3220g;
import p212w.AbstractC3230q;
import p212w.C3211B;
import p212w.C3232s;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F2.e0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0510e0 implements InterfaceC3207f {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2366i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f2367j;

    public /* synthetic */ C0510e0(int i4, Object obj) {
        this.f2366i = i4;
        this.f2367j = obj;
    }

    @Override // p211v3.InterfaceC3207f
    /* JADX INFO: renamed from: c */
    public final Object mo955c(Object obj, Object obj2, Object obj3) {
        C2769e c2769e;
        C2769e c2769e2;
        C2769e c2769e3;
        int i4;
        switch (this.f2366i) {
            case 0:
                InterfaceC0717e0 interfaceC0717e0 = (InterfaceC0717e0) this.f2367j;
                C0741q c0741q = (C0741q) obj2;
                ((Integer) obj3).getClass();
                AbstractC3284h.m5898e((InterfaceC2729t) obj, "$this$AnimatedVisibility");
                C0488M c0488m = (C0488M) interfaceC0717e0.getValue();
                boolean z4 = false;
                if (c0488m == null) {
                    c0741q.m1446S(-1744793479);
                } else {
                    String str = c0488m.f2297e;
                    c0741q.m1446S(-1744793478);
                    C1361i c1361i = C1361i.f4901a;
                    InterfaceC1364l interfaceC1364lM3290k = AbstractC1656c.m3290k(c1361i, 420);
                    long j4 = C1574r.f5399c;
                    float f = 20;
                    float f4 = 10;
                    InterfaceC1364l interfaceC1364lM3284e = AbstractC1656c.m3284e(AbstractC1650a.m3276b(interfaceC1364lM3290k, C1574r.m2986b(0.1f, j4), AbstractC0004e.m3b(f)), 16, f4);
                    C3211B c3211bM5813a = AbstractC3210A.m5813a(AbstractC3220g.f10938a, C1353a.f4887s, c0741q, 48);
                    int i5 = c0741q.f2999P;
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
                    C2769e c2769e4 = C2771f.f9530e;
                    C0713d.m1376N(c0741q, c3211bM5813a, c2769e4);
                    C2769e c2769e5 = C2771f.f9529d;
                    C0713d.m1376N(c0741q, interfaceC0740p0M1472n, c2769e5);
                    C2769e c2769e6 = C2771f.f9531f;
                    if (c0741q.f2998O || !AbstractC3284h.m5894a(c0741q.m1438J(), Integer.valueOf(i5))) {
                        AbstractC1489d.m2670t(i5, c0741q, i5, c2769e6);
                    }
                    C2769e c2769e7 = C2771f.f9528c;
                    C0713d.m1376N(c0741q, interfaceC1364lM2429b, c2769e7);
                    Bitmap bitmap = c0488m.f2299g;
                    if (bitmap == null) {
                        c0741q.m1446S(1532809678);
                        c0741q.m1476r(false);
                        i4 = 0;
                        c2769e3 = c2769e4;
                        c2769e = c2769e5;
                        c2769e2 = c2769e6;
                    } else {
                        c0741q.m1446S(1532809679);
                        c2769e = c2769e5;
                        c2769e2 = c2769e6;
                        c2769e3 = c2769e4;
                        AbstractC2517d.m4911d(new C1563g(bitmap), null, AbstractC1656c.m3287h(c1361i, f), null, c0741q, 432, 248);
                        AbstractC2350m.m4573b(c0741q, AbstractC1656c.m3289j(f4));
                        i4 = 0;
                        c0741q.m1476r(false);
                    }
                    C3232s c3232sM5831a = AbstractC3230q.m5831a(AbstractC3220g.f10939b, C1353a.f4889u, c0741q, i4);
                    int i6 = c0741q.f2999P;
                    InterfaceC0740p0 interfaceC0740p0M1472n2 = c0741q.m1472n();
                    InterfaceC1364l interfaceC1364lM2429b2 = AbstractC1365m.m2429b(c0741q, c1361i);
                    c0741q.m1449V();
                    if (c0741q.f2998O) {
                        c0741q.m1471m(c2781k);
                    } else {
                        c0741q.m1463e0();
                    }
                    C0713d.m1376N(c0741q, c3232sM5831a, c2769e3);
                    C0713d.m1376N(c0741q, interfaceC0740p0M1472n2, c2769e);
                    if (c0741q.f2998O || !AbstractC3284h.m5894a(c0741q.m1438J(), Integer.valueOf(i6))) {
                        AbstractC1489d.m2670t(i6, c0741q, i6, c2769e2);
                    }
                    C0713d.m1376N(c0741q, interfaceC1364lM2429b2, c2769e7);
                    String str2 = c0488m.f2296d;
                    if (AbstractC0437g.m1019r0(str2)) {
                        str2 = c0488m.f2295c;
                    }
                    AbstractC0403l.m958a(str2, null, j4, AbstractC1312d.m2390v(14), null, C0065l.f181o, null, 0L, 0L, 2, false, 1, 0, null, c0741q, 200064, 3120, 120786);
                    c0741q = c0741q;
                    if (AbstractC0437g.m1019r0(str)) {
                        z4 = false;
                        c0741q.m1446S(1591990099);
                    } else {
                        c0741q.m1446S(1604947293);
                        AbstractC0403l.m958a(str, null, C1574r.m2986b(0.75f, j4), AbstractC1312d.m2390v(13), null, null, null, 0L, 0L, 2, false, 1, 0, null, c0741q, 3456, 3120, 120818);
                        c0741q = c0741q;
                        z4 = false;
                    }
                    c0741q.m1476r(z4);
                    c0741q.m1476r(true);
                    c0741q.m1476r(true);
                }
                c0741q.m1476r(z4);
                return C2246m.f7694a;
            case 1:
                ((C0128o) this.f2367j).mo64h((Throwable) obj);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C1112c c1112c = (C1112c) this.f2367j;
                C1112c.f4117g.set(c1112c, null);
                c1112c.m2001e(null);
                break;
            default:
                ((C1116g) this.f2367j).m2003b();
                break;
        }
        return C2246m.f7694a;
    }

    public /* synthetic */ C0510e0(C1112c c1112c, C1111b c1111b) {
        this.f2366i = 2;
        this.f2367j = c1112c;
    }
}
