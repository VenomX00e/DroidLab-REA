package p167m;

import android.view.View;
import androidx.compose.foundation.C1651b;
import java.io.Closeable;
import java.io.Serializable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;
import p019D3.AbstractC0387h;
import p019D3.AbstractC0388i;
import p035H.AbstractC0746s0;
import p035H.C0713d;
import p035H.C0726i0;
import p035H.C0732l0;
import p035H.C0733m;
import p035H.C0741q;
import p035H.C0752v0;
import p044J.C0902d;
import p058M0.C1062m;
import p071P.C1192b;
import p079R.AbstractC1290h;
import p079R.AbstractC1302t;
import p087T.AbstractC1363k;
import p087T.C1353a;
import p087T.C1356d;
import p087T.C1359g;
import p087T.InterfaceC1364l;
import p156j3.AbstractC2344g;
import p176o.C2598g;
import p177o0.AbstractC2622E;
import p177o0.AbstractC2639e;
import p177o0.InterfaceC2658x;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2779j;
import p186q0.C2736A;
import p186q0.InterfaceC2786m0;
import p191r0.C2909J;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p212w.AbstractC3225l;
import p213w0.C3248i;
import p213w0.C3252m;
import p213w0.C3257r;
import p216w3.AbstractC3284h;
import p217x.C3323p;
import p217x.C3327t;
import p217x.C3328u;
import p223y0.C3394j;
import p229z1.C3495g;
import p229z1.InterfaceC3494f;

/* JADX INFO: renamed from: m.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2528a {

    /* JADX INFO: renamed from: b */
    public static volatile C2528a f8743b;

    /* JADX INFO: renamed from: a */
    public final Object f8744a;

    public C2528a(int i4) {
        switch (i4) {
            case 1:
                this.f8744a = new Object();
                Executors.newFixedThreadPool(4, new ThreadFactoryC2529b());
                break;
            default:
                this.f8744a = new C2528a(1);
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m4932a(InterfaceC1364l interfaceC1364l, C1356d c1356d, C1192b c1192b, C0741q c0741q, int i4) {
        c0741q.m1447T(1781813501);
        if (((i4 | 432) & 1171) == 1170 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else {
            c1356d = C1353a.f4877i;
            InterfaceC2658x interfaceC2658xM5830e = AbstractC3225l.m5830e(c1356d);
            boolean zM1465g = c0741q.m1465g(interfaceC2658xM5830e);
            Object objM1438J = c0741q.m1438J();
            if (zM1465g || objM1438J == C0733m.f2959a) {
                objM1438J = new C1062m(interfaceC2658xM5830e, 5, c1192b);
                c0741q.m1457b0(objM1438J);
            }
            AbstractC2639e.m5097b(interfaceC1364l, (InterfaceC3206e) objM1438J, c0741q, 6);
        }
        C1356d c1356d2 = c1356d;
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C2909J(interfaceC1364l, c1356d2, c1192b, i4, 3);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m4933b(Object obj, int i4, C3328u c3328u, C1192b c1192b, C0741q c0741q, int i5) {
        int i6;
        c0741q.m1447T(-2079116560);
        if ((i5 & 6) == 0) {
            i6 = (c0741q.m1467i(obj) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0741q.m1462e(i4) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0741q.m1467i(c3328u) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0741q.m1467i(c1192b) ? 2048 : 1024;
        }
        if ((i6 & 1171) == 1170 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else {
            boolean zM1465g = c0741q.m1465g(obj) | c0741q.m1465g(c3328u);
            Object objM1438J = c0741q.m1438J();
            Object obj2 = C0733m.f2959a;
            if (zM1465g || objM1438J == obj2) {
                objM1438J = new C3327t(obj, c3328u);
                c0741q.m1457b0(objM1438J);
            }
            C3327t c3327t = (C3327t) objM1438J;
            C0726i0 c0726i0 = c3327t.f11250c;
            C0732l0 c0732l0 = c3327t.f11252e;
            C0732l0 c0732l1 = c3327t.f11253f;
            c0726i0.m1413h(i4);
            AbstractC0746s0 abstractC0746s0 = AbstractC2622E.f8984a;
            C3327t c3327t2 = (C3327t) c0741q.m1470l(abstractC0746s0);
            AbstractC1290h abstractC1290hM2330c = AbstractC1302t.m2330c();
            InterfaceC3204c interfaceC3204cMo2270f = abstractC1290hM2330c != null ? abstractC1290hM2330c.mo2270f() : null;
            AbstractC1290h abstractC1290hM2331d = AbstractC1302t.m2331d(abstractC1290hM2330c);
            try {
                if (c3327t2 != ((C3327t) c0732l1.getValue())) {
                    c0732l1.setValue(c3327t2);
                    if (c3327t.f11251d.m1412g() > 0) {
                        C3327t c3327t3 = (C3327t) c0732l0.getValue();
                        if (c3327t3 != null) {
                            c3327t3.m5927b();
                        }
                        if (c3327t2 != null) {
                            c3327t2.m5926a();
                        } else {
                            c3327t2 = null;
                        }
                        c0732l0.setValue(c3327t2);
                    }
                }
                AbstractC1302t.m2333f(abstractC1290hM2330c, abstractC1290hM2331d, interfaceC3204cMo2270f);
                boolean zM1465g2 = c0741q.m1465g(c3327t);
                Object objM1438J2 = c0741q.m1438J();
                if (zM1465g2 || objM1438J2 == obj2) {
                    objM1438J2 = new C3257r(2, c3327t);
                    c0741q.m1457b0(objM1438J2);
                }
                C0713d.m1383c(c3327t, (InterfaceC3204c) objM1438J2, c0741q);
                C0713d.m1381a(abstractC0746s0.mo1258a(c3327t), c1192b, c0741q, ((i6 >> 6) & 112) | 8);
            } catch (Throwable th) {
                AbstractC1302t.m2333f(abstractC1290hM2330c, abstractC1290hM2331d, interfaceC3204cMo2270f);
                throw th;
            }
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C3323p(obj, i4, c3328u, c1192b, i5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0063 A[LOOP:0: B:4:0x000d->B:35:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0066 A[EDGE_INSN: B:40:0x0066->B:36:0x0066 BREAK  A[LOOP:0: B:4:0x000d->B:35:0x0063], SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static final C3252m m4934c(C2736A c2736a, boolean z4) {
        AbstractC1363k abstractC1363k = (AbstractC1363k) c2736a.f9309C.f3046f;
        Object obj = null;
        if ((abstractC1363k.f4905l & 8) != 0) {
            loop0: while (abstractC1363k != null) {
                if ((abstractC1363k.f4904k & 8) == 0) {
                    if ((abstractC1363k.f4905l & 8) != 0) {
                        break;
                        break;
                    }
                    abstractC1363k = abstractC1363k.f4907n;
                } else {
                    AbstractC1363k abstractC1363kM5282f = abstractC1363k;
                    C0902d c0902d = null;
                    while (abstractC1363kM5282f != null) {
                        if (abstractC1363kM5282f instanceof InterfaceC2786m0) {
                            obj = abstractC1363kM5282f;
                            break loop0;
                        }
                        if ((abstractC1363kM5282f.f4904k & 8) != 0 && (abstractC1363kM5282f instanceof AbstractC2779j)) {
                            int i4 = 0;
                            for (AbstractC1363k abstractC1363k2 = ((AbstractC2779j) abstractC1363kM5282f).f9542w; abstractC1363k2 != null; abstractC1363k2 = abstractC1363k2.f4907n) {
                                if ((abstractC1363k2.f4904k & 8) != 0) {
                                    i4++;
                                    if (i4 == 1) {
                                        abstractC1363kM5282f = abstractC1363k2;
                                    } else {
                                        if (c0902d == null) {
                                            c0902d = new C0902d(new AbstractC1363k[16]);
                                        }
                                        if (abstractC1363kM5282f != null) {
                                            c0902d.m1675c(abstractC1363kM5282f);
                                            abstractC1363kM5282f = null;
                                        }
                                        c0902d.m1675c(abstractC1363k2);
                                    }
                                }
                            }
                            if (i4 == 1) {
                            }
                        }
                        abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d);
                    }
                    if ((abstractC1363k.f4905l & 8) != 0) {
                        break;
                    }
                    abstractC1363k = abstractC1363k.f4907n;
                }
            }
        }
        AbstractC3284h.m5895b(obj);
        AbstractC1363k abstractC1363k3 = ((AbstractC1363k) ((InterfaceC2786m0) obj)).f4902i;
        C3248i c3248iM5254n = c2736a.m5254n();
        AbstractC3284h.m5895b(c3248iM5254n);
        return new C3252m(abstractC1363k3, z4, c2736a, c3248iM5254n);
    }

    /* JADX INFO: renamed from: d */
    public static final String m4935d(Object[] objArr, int i4, int i5, AbstractC2344g abstractC2344g) {
        StringBuilder sb = new StringBuilder((i5 * 3) + 2);
        sb.append("[");
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i4 + i6];
            if (obj == abstractC2344g) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        String string = sb.toString();
        AbstractC3284h.m5897d(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC1364l m4936e(InterfaceC1364l interfaceC1364l, InterfaceC3202a interfaceC3202a) {
        return interfaceC1364l.mo2415d(new C1359g(new C1651b(interfaceC3202a)));
    }

    /* JADX INFO: renamed from: f */
    public static final void m4937f(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                AbstractC0388i.m942n(th, th2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static long[] m4938g(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i4 = 0; i4 < iArr.length; i4++) {
            jArr[i4] = iArr[i4];
        }
        return jArr;
    }

    /* JADX INFO: renamed from: h */
    public static final long m4939h(float f, long j4) {
        return C2598g.m5017a(m4948q(j4) / f, m4949r(j4) / f);
    }

    /* JADX INFO: renamed from: i */
    public static final float m4940i(long j4, long j5) {
        return (m4949r(j5) * m4949r(j4)) + (m4948q(j5) * m4948q(j4));
    }

    /* JADX INFO: renamed from: j */
    public static final int m4941j(int i4, List list) {
        byte b4;
        int size = list.size() - 1;
        int i5 = 0;
        while (i5 <= size) {
            int i6 = (i5 + size) >>> 1;
            C3394j c3394j = (C3394j) list.get(i6);
            if (c3394j.f11478b > i4) {
                b4 = 1;
            } else {
                b4 = c3394j.f11479c <= i4 ? (byte) -1 : (byte) 0;
            }
            if (b4 < 0) {
                i5 = i6 + 1;
            } else {
                if (b4 <= 0) {
                    return i6;
                }
                size = i6 - 1;
            }
        }
        return -(i5 + 1);
    }

    /* JADX INFO: renamed from: k */
    public static final int m4942k(int i4, List list) {
        byte b4;
        int size = list.size() - 1;
        int i5 = 0;
        while (i5 <= size) {
            int i6 = (i5 + size) >>> 1;
            C3394j c3394j = (C3394j) list.get(i6);
            if (c3394j.f11480d > i4) {
                b4 = 1;
            } else {
                b4 = c3394j.f11481e <= i4 ? (byte) -1 : (byte) 0;
            }
            if (b4 < 0) {
                i5 = i6 + 1;
            } else {
                if (b4 <= 0) {
                    return i6;
                }
                size = i6 - 1;
            }
        }
        return -(i5 + 1);
    }

    /* JADX INFO: renamed from: l */
    public static final InterfaceC3494f m4943l(View view) {
        AbstractC3284h.m5898e(view, "<this>");
        return (InterfaceC3494f) AbstractC0387h.m898b0(AbstractC0387h.m900d0(AbstractC0387h.m899c0(view, C3495g.f11817k), C3495g.f11818l));
    }

    /* JADX INFO: renamed from: m */
    public static final long m4944m(long j4) {
        float fSqrt = (float) Math.sqrt((m4949r(j4) * m4949r(j4)) + (m4948q(j4) * m4948q(j4)));
        if (fSqrt > 0.0f) {
            return m4939h(fSqrt, j4);
        }
        throw new IllegalArgumentException("Can't get the direction of a 0-length vector");
    }

    /* JADX INFO: renamed from: n */
    public static Set m4945n() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    /* JADX INFO: renamed from: o */
    public static C2528a m4946o() {
        if (f8743b != null) {
            return f8743b;
        }
        synchronized (C2528a.class) {
            try {
                if (f8743b == null) {
                    f8743b = new C2528a(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f8743b;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006c A[LOOP:0: B:4:0x000d->B:37:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x006f A[EDGE_INSN: B:42:0x006f->B:38:0x006f BREAK  A[LOOP:0: B:4:0x000d->B:37:0x006c], SYNTHETIC] */
    /* JADX INFO: renamed from: p */
    public static final InterfaceC2786m0 m4947p(C2736A c2736a) {
        AbstractC1363k abstractC1363k = (AbstractC1363k) c2736a.f9309C.f3046f;
        Object obj = null;
        if ((abstractC1363k.f4905l & 8) != 0) {
            loop0: while (abstractC1363k != null) {
                if ((abstractC1363k.f4904k & 8) == 0) {
                    if ((abstractC1363k.f4905l & 8) != 0) {
                        break;
                        break;
                    }
                    abstractC1363k = abstractC1363k.f4907n;
                } else {
                    AbstractC1363k abstractC1363kM5282f = abstractC1363k;
                    C0902d c0902d = null;
                    while (abstractC1363kM5282f != null) {
                        if (abstractC1363kM5282f instanceof InterfaceC2786m0) {
                            if (((InterfaceC2786m0) abstractC1363kM5282f).mo5425c0()) {
                                obj = abstractC1363kM5282f;
                                break loop0;
                            }
                        } else if ((abstractC1363kM5282f.f4904k & 8) != 0 && (abstractC1363kM5282f instanceof AbstractC2779j)) {
                            int i4 = 0;
                            for (AbstractC1363k abstractC1363k2 = ((AbstractC2779j) abstractC1363kM5282f).f9542w; abstractC1363k2 != null; abstractC1363k2 = abstractC1363k2.f4907n) {
                                if ((abstractC1363k2.f4904k & 8) != 0) {
                                    i4++;
                                    if (i4 == 1) {
                                        abstractC1363kM5282f = abstractC1363k2;
                                    } else {
                                        if (c0902d == null) {
                                            c0902d = new C0902d(new AbstractC1363k[16]);
                                        }
                                        if (abstractC1363kM5282f != null) {
                                            c0902d.m1675c(abstractC1363kM5282f);
                                            abstractC1363kM5282f = null;
                                        }
                                        c0902d.m1675c(abstractC1363k2);
                                    }
                                }
                            }
                            if (i4 == 1) {
                            }
                        }
                        abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d);
                    }
                    if ((abstractC1363k.f4905l & 8) != 0) {
                        break;
                    }
                    abstractC1363k = abstractC1363k.f4907n;
                }
            }
        }
        return (InterfaceC2786m0) obj;
    }

    /* JADX INFO: renamed from: q */
    public static final float m4948q(long j4) {
        return Float.intBitsToFloat((int) (j4 >> 32));
    }

    /* JADX INFO: renamed from: r */
    public static final float m4949r(long j4) {
        return Float.intBitsToFloat((int) (j4 & 4294967295L));
    }

    /* JADX INFO: renamed from: s */
    public static final long m4950s(long j4, long j5) {
        return C2598g.m5017a(m4948q(j4) - m4948q(j5), m4949r(j4) - m4949r(j5));
    }

    /* JADX INFO: renamed from: t */
    public static final long m4951t(long j4, long j5) {
        return C2598g.m5017a(m4948q(j5) + m4948q(j4), m4949r(j5) + m4949r(j4));
    }

    /* JADX INFO: renamed from: u */
    public static boolean m4952u(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null && bArr.length >= bArr2.length) {
            for (int i4 = 0; i4 < bArr2.length; i4++) {
                if (bArr[i4] == bArr2[i4]) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: v */
    public static final long m4953v(float f, long j4) {
        return C2598g.m5017a(m4948q(j4) * f, m4949r(j4) * f);
    }
}
