package p156j3;

import android.view.View;
import androidx.compose.foundation.lazy.layout.C1657a;
import androidx.compose.p116ui.draw.AbstractC1659a;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import p023E2.C0417j;
import p035H.C0713d;
import p035H.C0741q;
import p035H.C0752v0;
import p035H.C0755x;
import p044J.C0902d;
import p045J0.C0912h;
import p045J0.EnumC0914j;
import p071P.AbstractC1197g;
import p072P0.AbstractC1223s;
import p087T.C1354b;
import p087T.C1355c;
import p087T.InterfaceC1364l;
import p107Z.C1507d;
import p163l0.AbstractC2517d;
import p177o0.AbstractC2639e;
import p177o0.InterfaceC2657w;
import p181p0.C2678e;
import p186q0.AbstractC2760Z;
import p192r1.C2993b;
import p199t.EnumC3080L;
import p208v0.C3196k;
import p208v0.C3198m;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p213w0.AbstractC3247h;
import p213w0.C3246g;
import p213w0.C3248i;
import p213w0.C3252m;
import p213w0.C3255p;
import p213w0.C3259t;
import p217x.C3324q;
import p217x.C3325r;
import p217x.C3330w;
import p222y.C3366k;
import p222y.C3376u;
import p224y1.AbstractC3443t;
import p224y1.C3412B;
import p224y1.C3444u;

/* JADX INFO: renamed from: j3.y */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2362y {
    /* JADX INFO: renamed from: a */
    public static final void m4630a(InterfaceC1364l interfaceC1364l, InterfaceC3204c interfaceC3204c, C0741q c0741q, int i4) {
        int i5;
        c0741q.m1447T(-932836462);
        if ((i4 & 6) == 0) {
            i5 = (c0741q.m1465g(interfaceC1364l) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0741q.m1467i(interfaceC3204c) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else {
            AbstractC2350m.m4573b(c0741q, AbstractC1659a.m3292a(interfaceC1364l, interfaceC3204c));
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0755x(i4, 5, interfaceC1364l, interfaceC3204c);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final C2993b m4631b(float f, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        return new C2993b(new float[]{f, f4, f5, f6, f7, f8, f9, f10});
    }

    /* JADX INFO: renamed from: c */
    public static final void m4632c(InterfaceC3202a interfaceC3202a, InterfaceC1364l interfaceC1364l, C3330w c3330w, InterfaceC3206e interfaceC3206e, C0741q c0741q, int i4) {
        c0741q.m1447T(2002163445);
        if ((((c0741q.m1467i(interfaceC3202a) ? 4 : 2) | i4 | (c0741q.m1465g(interfaceC1364l) ? 32 : 16) | (c0741q.m1465g(c3330w) ? 256 : 128) | (c0741q.m1467i(interfaceC3206e) ? 2048 : 1024)) & 1171) == 1170 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else {
            AbstractC2517d.m4912e(AbstractC1197g.m2143b(-1488997347, new C1657a(c3330w, interfaceC1364l, interfaceC3206e, C0713d.m1372J(interfaceC3202a, c0741q)), c0741q), c0741q, 6);
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C3324q(interfaceC3202a, interfaceC1364l, c3330w, interfaceC3206e, i4);
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m4633d(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    /* JADX INFO: renamed from: e */
    public static int m4634e(C3412B c3412b, AbstractC1223s abstractC1223s, View view, View view2, AbstractC3443t abstractC3443t, boolean z4) {
        if (abstractC3443t.m6000p() == 0 || c3412b.m5975a() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (z4) {
            return Math.min(abstractC1223s.mo2194h(), abstractC1223s.mo2190d(view2) - abstractC1223s.mo2191e(view));
        }
        ((C3444u) view.getLayoutParams()).getClass();
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public static int m4635f(C3412B c3412b, AbstractC1223s abstractC1223s, View view, View view2, AbstractC3443t abstractC3443t, boolean z4) {
        if (abstractC3443t.m6000p() == 0 || c3412b.m5975a() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z4) {
            return c3412b.m5975a();
        }
        abstractC1223s.mo2190d(view2);
        abstractC1223s.mo2191e(view);
        ((C3444u) view.getLayoutParams()).getClass();
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public static final long m4636h(FileInputStream fileInputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        int i4 = fileInputStream.read(bArr);
        long j4 = 0;
        while (i4 >= 0) {
            outputStream.write(bArr, 0, i4);
            j4 += (long) i4;
            i4 = fileInputStream.read(bArr);
        }
        return j4;
    }

    /* JADX INFO: renamed from: j */
    public static final C3366k m4637j(C3325r c3325r, int i4, long j4, C3376u c3376u, long j5, EnumC3080L enumC3080L, C1354b c1354b, C1355c c1355c, EnumC0914j enumC0914j, boolean z4, int i5) {
        Object objM5953d = c3376u.m5953d(i4);
        C3376u c3376u2 = c3325r.f11244k;
        HashMap map = c3325r.f11245l;
        List list = (List) map.get(Integer.valueOf(i4));
        List list2 = list;
        if (list == null) {
            Object objM5953d2 = c3376u2.m5953d(i4);
            c3376u2.getClass();
            List listMo5094n0 = c3325r.f11243j.mo5094n0(objM5953d2, c3325r.f11242i.m5924a(i4, objM5953d2));
            int size = listMo5094n0.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i6 = 0; i6 < size; i6++) {
                arrayList.add(((InterfaceC2657w) listMo5094n0.get(i6)).mo5123d(j4));
            }
            map.put(Integer.valueOf(i4), arrayList);
            list2 = arrayList;
        }
        return new C3366k(i4, i5, list2, j5, objM5953d, enumC3080L, c1354b, c1355c, enumC0914j, z4);
    }

    /* JADX INFO: renamed from: k */
    public static final Object m4638k(C3248i c3248i, C3259t c3259t) {
        Object obj = c3248i.f11031i.get(c3259t);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: n */
    public static final void m4639n(C3252m c3252m, int i4, C3196k c3196k) {
        C0902d c0902d = new C0902d(new C3252m[16]);
        List listM5844g = c3252m.m5844g(false, false);
        while (true) {
            c0902d.m1677e(c0902d.f3519k, listM5844g);
            while (c0902d.m1685m()) {
                C3252m c3252m2 = (C3252m) c0902d.m1687o(c0902d.f3519k - 1);
                AbstractC2760Z abstractC2760ZM5840c = c3252m2.m5840c();
                C3248i c3248i = c3252m2.f11039d;
                boolean zM5376N0 = abstractC2760ZM5840c != null ? abstractC2760ZM5840c.m5376N0() : false;
                LinkedHashMap linkedHashMap = c3248i.f11031i;
                if (!zM5376N0 && !linkedHashMap.containsKey(C3255p.f11074m) && !linkedHashMap.containsKey(C3255p.f11070i)) {
                    AbstractC2760Z abstractC2760ZM5840c2 = c3252m2.m5840c();
                    if (abstractC2760ZM5840c2 == null) {
                        AbstractC2350m.m4567E("Expected semantics node to have a coordinator.");
                        throw null;
                    }
                    C1507d c1507dM5100e = AbstractC2639e.m5100e(abstractC2760ZM5840c2);
                    int iRound = Math.round(c1507dM5100e.f5256a);
                    int iRound2 = Math.round(c1507dM5100e.f5257b);
                    int iRound3 = Math.round(c1507dM5100e.f5258c);
                    int iRound4 = Math.round(c1507dM5100e.f5259d);
                    C0912h c0912h = new C0912h(iRound, iRound2, iRound3, iRound4);
                    if (iRound < iRound3 && iRound2 < iRound4) {
                        Object obj = c3248i.f11031i.get(AbstractC3247h.f11009e);
                        if (obj == null) {
                            obj = null;
                        }
                        InterfaceC3206e interfaceC3206e = (InterfaceC3206e) obj;
                        Object obj2 = linkedHashMap.get(C3255p.f11077p);
                        C3246g c3246g = (C3246g) (obj2 != null ? obj2 : null);
                        if (interfaceC3206e == null || c3246g == null || ((Number) c3246g.f11004b.mo135a()).floatValue() <= 0.0f) {
                            listM5844g = c3252m2.m5844g(false, false);
                        } else {
                            int i5 = i4 + 1;
                            c3196k.mo64h(new C3198m(c3252m2, i5, c0912h, abstractC2760ZM5840c2));
                            m4639n(c3252m2, i5, c3196k);
                        }
                    }
                }
            }
            return;
        }
    }

    /* JADX INFO: renamed from: g */
    public abstract boolean mo4640g(C2678e c2678e);

    /* JADX INFO: renamed from: i */
    public abstract Object mo4641i();

    /* JADX INFO: renamed from: l */
    public abstract void mo4642l(Throwable th);

    /* JADX INFO: renamed from: m */
    public abstract void mo4643m(C0417j c0417j);
}
