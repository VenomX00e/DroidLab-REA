package p035H;

import java.util.ArrayList;
import java.util.HashMap;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2349l;
import p159k1.C2412i;
import p176o.C2610s;
import p176o.C2616y;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: H.M0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0678M0 {

    /* JADX INFO: renamed from: a */
    public final C0674K0 f2826a;

    /* JADX INFO: renamed from: b */
    public int[] f2827b;

    /* JADX INFO: renamed from: c */
    public Object[] f2828c;

    /* JADX INFO: renamed from: d */
    public ArrayList f2829d;

    /* JADX INFO: renamed from: e */
    public HashMap f2830e;

    /* JADX INFO: renamed from: f */
    public C2610s f2831f;

    /* JADX INFO: renamed from: g */
    public int f2832g;

    /* JADX INFO: renamed from: h */
    public int f2833h;

    /* JADX INFO: renamed from: i */
    public int f2834i;

    /* JADX INFO: renamed from: j */
    public int f2835j;

    /* JADX INFO: renamed from: k */
    public int f2836k;

    /* JADX INFO: renamed from: l */
    public int f2837l;

    /* JADX INFO: renamed from: m */
    public int f2838m;

    /* JADX INFO: renamed from: n */
    public int f2839n;

    /* JADX INFO: renamed from: o */
    public int f2840o;

    /* JADX INFO: renamed from: p */
    public final C0685Q f2841p;

    /* JADX INFO: renamed from: q */
    public final C0685Q f2842q;

    /* JADX INFO: renamed from: r */
    public final C0685Q f2843r;

    /* JADX INFO: renamed from: s */
    public C2610s f2844s;

    /* JADX INFO: renamed from: t */
    public int f2845t;

    /* JADX INFO: renamed from: u */
    public int f2846u;

    /* JADX INFO: renamed from: v */
    public int f2847v;

    /* JADX INFO: renamed from: w */
    public boolean f2848w;

    /* JADX INFO: renamed from: x */
    public C0742q0 f2849x;

    public C0678M0(C0674K0 c0674k0) {
        this.f2826a = c0674k0;
        int[] iArr = c0674k0.f2812i;
        this.f2827b = iArr;
        Object[] objArr = c0674k0.f2814k;
        this.f2828c = objArr;
        this.f2829d = c0674k0.f2819p;
        this.f2830e = c0674k0.f2820q;
        this.f2831f = c0674k0.f2821r;
        int i4 = c0674k0.f2813j;
        this.f2832g = i4;
        this.f2833h = (iArr.length / 5) - i4;
        int i5 = c0674k0.f2815l;
        this.f2836k = i5;
        this.f2837l = objArr.length - i5;
        this.f2838m = i4;
        this.f2841p = new C0685Q();
        this.f2842q = new C0685Q();
        this.f2843r = new C0685Q();
        this.f2846u = i4;
        this.f2847v = -1;
    }

    /* JADX INFO: renamed from: h */
    public static int m1313h(int i4, int i5, int i6, int i7) {
        return i4 > i5 ? -(((i7 - i6) - i4) + 1) : i4;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m1314A() {
        C0710c c0710cM1322I;
        if (this.f2839n != 0) {
            C0713d.m1401u("Cannot remove group while inserting");
            throw null;
        }
        int i4 = this.f2845t;
        int i5 = this.f2834i;
        int iM1331f = m1331f(this.f2827b, m1340p(i4));
        int iM1340p = m1340p(this.f2845t);
        int iM1389i = C0713d.m1389i(this.f2827b, iM1340p) + this.f2845t;
        this.f2845t = iM1389i;
        this.f2834i = m1331f(this.f2827b, m1340p(iM1389i));
        int iM1394n = C0713d.m1392l(this.f2827b, iM1340p) ? 1 : C0713d.m1394n(this.f2827b, iM1340p);
        int i6 = this.f2847v;
        HashMap map = this.f2830e;
        if (map != null && (c0710cM1322I = m1322I(i6)) != null) {
        }
        C0742q0 c0742q0 = this.f2849x;
        if (c0742q0 != null) {
            ArrayList arrayList = c0742q0.f3026i;
            while (!arrayList.isEmpty() && ((Number) AbstractC2349l.m4547S(arrayList)).intValue() >= i4) {
                c0742q0.m1486b();
            }
        }
        boolean zM1315B = m1315B(i4, this.f2845t - i4);
        m1316C(iM1331f, this.f2834i - iM1331f, i4 - 1);
        this.f2845t = i4;
        this.f2834i = i5;
        this.f2840o -= iM1394n;
        return zM1315B;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m1315B(int i4, int i5) {
        boolean z4 = false;
        if (i5 > 0) {
            ArrayList arrayList = this.f2829d;
            m1345u(i4);
            if (!arrayList.isEmpty()) {
                HashMap map = this.f2830e;
                int i6 = i4 + i5;
                int iM1393m = C0713d.m1393m(this.f2829d, i6, m1337m() - this.f2833h);
                if (iM1393m >= this.f2829d.size()) {
                    iM1393m--;
                }
                int i7 = iM1393m + 1;
                int i8 = 0;
                while (iM1393m >= 0) {
                    C0710c c0710c = (C0710c) this.f2829d.get(iM1393m);
                    int iM1328c = m1328c(c0710c);
                    if (iM1328c < i4) {
                        break;
                    }
                    if (iM1328c < i6) {
                        c0710c.f2924a = Integer.MIN_VALUE;
                        if (map != null) {
                        }
                        if (i8 == 0) {
                            i8 = iM1393m + 1;
                        }
                        i7 = iM1393m;
                    }
                    iM1393m--;
                }
                z4 = i7 < i8;
                if (z4) {
                    this.f2829d.subList(i7, i8).clear();
                }
            }
            this.f2832g = i4;
            this.f2833h += i5;
            int i9 = this.f2838m;
            if (i9 > i4) {
                this.f2838m = Math.max(i4, i9 - i5);
            }
            int i10 = this.f2846u;
            if (i10 >= this.f2832g) {
                this.f2846u = i10 - i5;
            }
            int i11 = this.f2847v;
            if (i11 >= 0 && C0713d.m1387g(this.f2827b, m1340p(i11))) {
                m1324K(i11);
            }
        }
        return z4;
    }

    /* JADX INFO: renamed from: C */
    public final void m1316C(int i4, int i5, int i6) {
        if (i5 > 0) {
            int i7 = this.f2837l;
            int i8 = i4 + i5;
            m1346v(i8, i6);
            this.f2836k = i4;
            this.f2837l = i7 + i5;
            AbstractC2348k.m4537s0(this.f2828c, i4, i8);
            int i9 = this.f2835j;
            if (i9 >= i4) {
                this.f2835j = i9 - i5;
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m1317D() {
        int i4 = this.f2846u;
        this.f2845t = i4;
        this.f2834i = m1331f(this.f2827b, m1340p(i4));
    }

    /* JADX INFO: renamed from: E */
    public final int m1318E(int[] iArr, int i4) {
        if (i4 >= m1337m()) {
            return this.f2828c.length - this.f2837l;
        }
        int iM1397q = C0713d.m1397q(iArr, i4);
        return iM1397q < 0 ? (this.f2828c.length - this.f2837l) + iM1397q + 1 : iM1397q;
    }

    /* JADX INFO: renamed from: F */
    public final int m1319F(int i4, int i5) {
        int iM1318E = m1318E(this.f2827b, m1340p(i4));
        int i6 = iM1318E + i5;
        if (i6 >= iM1318E && i6 < m1331f(this.f2827b, m1340p(i4 + 1))) {
            return i6;
        }
        C0713d.m1401u("Write to an invalid slot index " + i5 + " for group " + i4);
        throw null;
    }

    /* JADX INFO: renamed from: G */
    public final void m1320G() {
        if (this.f2839n != 0) {
            C0713d.m1401u("Key must be supplied when inserting");
            throw null;
        }
        C0702Z c0702z = C0733m.f2959a;
        m1321H(0, c0702z, c0702z, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: H */
    public final void m1321H(int i4, Object obj, Object obj2, boolean z4) {
        int i5;
        HashMap map;
        C0710c c0710cM1322I;
        int i6 = this.f2847v;
        Object[] objArr = this.f2839n > 0;
        this.f2843r.m1355b(this.f2840o);
        C0702Z c0702z = C0733m.f2959a;
        if (objArr == true) {
            int i7 = this.f2845t;
            int iM1331f = m1331f(this.f2827b, m1340p(i7));
            m1342r(1);
            this.f2834i = iM1331f;
            this.f2835j = iM1331f;
            int iM1340p = m1340p(i7);
            int i8 = obj != c0702z ? 1 : 0;
            int i9 = (z4 || obj2 == c0702z) ? 0 : 1;
            int iM1313h = m1313h(iM1331f, this.f2836k, this.f2837l, this.f2828c.length);
            if (iM1313h >= 0 && this.f2838m < i7) {
                iM1313h = -(((this.f2828c.length - this.f2837l) - iM1313h) + 1);
            }
            int[] iArr = this.f2827b;
            int i10 = this.f2847v;
            int i11 = z4 ? 1073741824 : 0;
            int i12 = i8 != 0 ? 536870912 : 0;
            int i13 = i9 != 0 ? 268435456 : 0;
            int i14 = iM1340p * 5;
            iArr[i14] = i4;
            iArr[i14 + 1] = i11 | i12 | i13;
            iArr[i14 + 2] = i10;
            iArr[i14 + 3] = 0;
            iArr[i14 + 4] = iM1313h;
            int i15 = (z4 ? 1 : 0) + i8 + i9;
            if (i15 > 0) {
                m1343s(i15, i7);
                Object[] objArr2 = this.f2828c;
                int i16 = this.f2834i;
                if (z4) {
                    objArr2[i16] = obj2;
                    i16++;
                }
                if (i8 != 0) {
                    objArr2[i16] = obj;
                    i16++;
                }
                if (i9 != 0) {
                    objArr2[i16] = obj2;
                    i16++;
                }
                this.f2834i = i16;
            }
            this.f2840o = 0;
            i5 = i7 + 1;
            this.f2847v = i7;
            this.f2845t = i5;
            if (i6 >= 0 && (map = this.f2830e) != null && (c0710cM1322I = m1322I(i6)) != null) {
            }
        } else {
            this.f2841p.m1355b(i6);
            this.f2842q.m1355b((m1337m() - this.f2833h) - this.f2846u);
            int i17 = this.f2845t;
            int iM1340p2 = m1340p(i17);
            if (!AbstractC3284h.m5894a(obj2, c0702z)) {
                if (z4) {
                    m1325L(this.f2845t, obj2);
                } else {
                    m1323J(obj2);
                }
            }
            this.f2834i = m1318E(this.f2827b, iM1340p2);
            this.f2835j = m1331f(this.f2827b, m1340p(this.f2845t + 1));
            this.f2840o = C0713d.m1394n(this.f2827b, iM1340p2);
            this.f2847v = i17;
            this.f2845t = i17 + 1;
            i5 = i17 + this.f2827b[(iM1340p2 * 5) + 3];
        }
        this.f2846u = i5;
    }

    /* JADX INFO: renamed from: I */
    public final C0710c m1322I(int i4) {
        ArrayList arrayList;
        int iM1375M;
        if (i4 < 0 || i4 >= m1338n() || (iM1375M = C0713d.m1375M((arrayList = this.f2829d), i4, m1338n())) < 0) {
            return null;
        }
        return (C0710c) arrayList.get(iM1375M);
    }

    /* JADX INFO: renamed from: J */
    public final void m1323J(Object obj) {
        int iM1340p = m1340p(this.f2845t);
        if (!C0713d.m1390j(this.f2827b, iM1340p)) {
            C0713d.m1401u("Updating the data of a group that was not created with a data slot");
            throw null;
        }
        Object[] objArr = this.f2828c;
        int[] iArr = this.f2827b;
        int iM1331f = m1331f(iArr, iM1340p);
        int i4 = 1;
        switch (iArr[(iM1340p * 5) + 1] >> 29) {
            case 0:
                i4 = 0;
                break;
            case 1:
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                i4 = 2;
                break;
            default:
                i4 = 3;
                break;
        }
        objArr[m1332g(i4 + iM1331f)] = obj;
    }

    /* JADX INFO: renamed from: K */
    public final void m1324K(int i4) {
        if (i4 >= 0) {
            C0742q0 c0742q0 = this.f2849x;
            if (c0742q0 == null) {
                c0742q0 = new C0742q0(0);
                this.f2849x = c0742q0;
            }
            c0742q0.m1485a(i4);
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m1325L(int i4, Object obj) {
        int iM1340p = m1340p(i4);
        int[] iArr = this.f2827b;
        if (iM1340p < iArr.length && C0713d.m1392l(iArr, iM1340p)) {
            this.f2828c[m1332g(m1331f(this.f2827b, iM1340p))] = obj;
            return;
        }
        C0713d.m1401u("Updating the node of a group at " + i4 + " that was not created with as a node group");
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final void m1326a(int i4) {
        boolean z4 = false;
        if (!(i4 >= 0)) {
            C0713d.m1401u("Cannot seek backwards");
            throw null;
        }
        if (!(this.f2839n <= 0)) {
            C0713d.m1378P("Cannot call seek() while inserting");
            throw null;
        }
        if (i4 == 0) {
            return;
        }
        int i5 = this.f2845t + i4;
        if (i5 >= this.f2847v && i5 <= this.f2846u) {
            z4 = true;
        }
        if (z4) {
            this.f2845t = i5;
            int iM1331f = m1331f(this.f2827b, m1340p(i5));
            this.f2834i = iM1331f;
            this.f2835j = iM1331f;
            return;
        }
        C0713d.m1401u("Cannot seek outside the current group (" + this.f2847v + '-' + this.f2846u + ')');
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final C0710c m1327b(int i4) {
        ArrayList arrayList = this.f2829d;
        int iM1375M = C0713d.m1375M(arrayList, i4, m1338n());
        if (iM1375M >= 0) {
            return (C0710c) arrayList.get(iM1375M);
        }
        if (i4 > this.f2832g) {
            i4 = -(m1338n() - i4);
        }
        C0710c c0710c = new C0710c(i4);
        arrayList.add(-(iM1375M + 1), c0710c);
        return c0710c;
    }

    /* JADX INFO: renamed from: c */
    public final int m1328c(C0710c c0710c) {
        int i4 = c0710c.f2924a;
        return i4 < 0 ? m1338n() + i4 : i4;
    }

    /* JADX INFO: renamed from: d */
    public final void m1329d() {
        int i4 = this.f2839n;
        this.f2839n = i4 + 1;
        if (i4 == 0) {
            this.f2842q.m1355b((m1337m() - this.f2833h) - this.f2846u);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1330e(boolean z4) {
        this.f2848w = true;
        if (z4 && this.f2841p.f2863b == 0) {
            m1345u(m1338n());
            m1346v(this.f2828c.length - this.f2837l, this.f2832g);
            int i4 = this.f2836k;
            AbstractC2348k.m4537s0(this.f2828c, i4, this.f2837l + i4);
            m1350z();
        }
        int[] iArr = this.f2827b;
        int i5 = this.f2832g;
        Object[] objArr = this.f2828c;
        int i6 = this.f2836k;
        ArrayList arrayList = this.f2829d;
        HashMap map = this.f2830e;
        C2610s c2610s = this.f2831f;
        C0674K0 c0674k0 = this.f2826a;
        if (!c0674k0.f2817n) {
            C0713d.m1377O("Unexpected writer close()");
            throw null;
        }
        c0674k0.f2817n = false;
        c0674k0.f2812i = iArr;
        c0674k0.f2813j = i5;
        c0674k0.f2814k = objArr;
        c0674k0.f2815l = i6;
        c0674k0.f2819p = arrayList;
        c0674k0.f2820q = map;
        c0674k0.f2821r = c2610s;
    }

    /* JADX INFO: renamed from: f */
    public final int m1331f(int[] iArr, int i4) {
        if (i4 >= m1337m()) {
            return this.f2828c.length - this.f2837l;
        }
        int iM1388h = C0713d.m1388h(iArr, i4);
        return iM1388h < 0 ? (this.f2828c.length - this.f2837l) + iM1388h + 1 : iM1388h;
    }

    /* JADX INFO: renamed from: g */
    public final int m1332g(int i4) {
        return i4 < this.f2836k ? i4 : i4 + this.f2837l;
    }

    /* JADX INFO: renamed from: i */
    public final void m1333i() {
        C2616y c2616y;
        boolean z4 = this.f2839n > 0;
        int i4 = this.f2845t;
        int i5 = this.f2846u;
        int i6 = this.f2847v;
        int iM1340p = m1340p(i6);
        int i7 = this.f2840o;
        int i8 = i4 - i6;
        boolean zM1392l = C0713d.m1392l(this.f2827b, iM1340p);
        C0685Q c0685q = this.f2843r;
        if (z4) {
            C2610s c2610s = this.f2844s;
            if (c2610s != null && (c2616y = (C2616y) c2610s.m5044e(i6)) != null) {
                Object[] objArr = c2616y.f8972a;
                int i9 = c2616y.f8973b;
                for (int i10 = 0; i10 < i9; i10++) {
                    m1349y(objArr[i10]);
                }
            }
            C0713d.m1398r(iM1340p, i8, this.f2827b);
            C0713d.m1399s(iM1340p, i7, this.f2827b);
            int iM1354a = c0685q.m1354a();
            if (zM1392l) {
                i7 = 1;
            }
            this.f2840o = iM1354a + i7;
            int iM1348x = m1348x(this.f2827b, i6);
            this.f2847v = iM1348x;
            int iM1338n = iM1348x < 0 ? m1338n() : m1340p(iM1348x + 1);
            int iM1331f = iM1338n >= 0 ? m1331f(this.f2827b, iM1338n) : 0;
            this.f2834i = iM1331f;
            this.f2835j = iM1331f;
            return;
        }
        if (i4 != i5) {
            C0713d.m1401u("Expected to be at the end of a group");
            throw null;
        }
        int[] iArr = this.f2827b;
        int i11 = iArr[(iM1340p * 5) + 3];
        int iM1394n = C0713d.m1394n(iArr, iM1340p);
        C0713d.m1398r(iM1340p, i8, this.f2827b);
        C0713d.m1399s(iM1340p, i7, this.f2827b);
        int iM1354a2 = this.f2841p.m1354a();
        this.f2846u = (m1337m() - this.f2833h) - this.f2842q.m1354a();
        this.f2847v = iM1354a2;
        int iM1348x2 = m1348x(this.f2827b, i6);
        int iM1354a3 = c0685q.m1354a();
        this.f2840o = iM1354a3;
        if (iM1348x2 == iM1354a2) {
            this.f2840o = iM1354a3 + (zM1392l ? 0 : i7 - iM1394n);
            return;
        }
        int i12 = i8 - i11;
        int i13 = zM1392l ? 0 : i7 - iM1394n;
        if (i12 != 0 || i13 != 0) {
            while (iM1348x2 != 0 && iM1348x2 != iM1354a2 && (i13 != 0 || i12 != 0)) {
                int iM1340p2 = m1340p(iM1348x2);
                if (i12 != 0) {
                    int[] iArr2 = this.f2827b;
                    C0713d.m1398r(iM1340p2, iArr2[(iM1340p2 * 5) + 3] + i12, iArr2);
                }
                if (i13 != 0) {
                    int[] iArr3 = this.f2827b;
                    C0713d.m1399s(iM1340p2, C0713d.m1394n(iArr3, iM1340p2) + i13, iArr3);
                }
                if (C0713d.m1392l(this.f2827b, iM1340p2)) {
                    i13 = 0;
                }
                iM1348x2 = m1348x(this.f2827b, iM1348x2);
            }
        }
        this.f2840o += i13;
    }

    /* JADX INFO: renamed from: j */
    public final void m1334j() {
        int i4 = this.f2839n;
        if (i4 <= 0) {
            C0713d.m1378P("Unbalanced begin/end insert");
            throw null;
        }
        int i5 = i4 - 1;
        this.f2839n = i5;
        if (i5 == 0) {
            if (this.f2843r.f2863b == this.f2841p.f2863b) {
                this.f2846u = (m1337m() - this.f2833h) - this.f2842q.m1354a();
            } else {
                C0713d.m1401u("startGroup/endGroup mismatch while inserting");
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m1335k(int i4) {
        boolean z4 = false;
        if (!(this.f2839n <= 0)) {
            C0713d.m1401u("Cannot call ensureStarted() while inserting");
            throw null;
        }
        int i5 = this.f2847v;
        if (i5 != i4) {
            if (i4 >= i5 && i4 < this.f2846u) {
                z4 = true;
            }
            if (!z4) {
                C0713d.m1401u("Started group at " + i4 + " must be a subgroup of the group at " + i5);
                throw null;
            }
            int i6 = this.f2845t;
            int i7 = this.f2834i;
            int i8 = this.f2835j;
            this.f2845t = i4;
            m1320G();
            this.f2845t = i6;
            this.f2834i = i7;
            this.f2835j = i8;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m1336l(int i4, int i5, int i6) {
        if (i4 >= this.f2832g) {
            i4 = -((m1338n() - i4) + 2);
        }
        while (i6 < i5) {
            this.f2827b[(m1340p(i6) * 5) + 2] = i4;
            int i7 = this.f2827b[(m1340p(i6) * 5) + 3] + i6;
            m1336l(i6, i7, i6 + 1);
            i6 = i7;
        }
    }

    /* JADX INFO: renamed from: m */
    public final int m1337m() {
        return this.f2827b.length / 5;
    }

    /* JADX INFO: renamed from: n */
    public final int m1338n() {
        return m1337m() - this.f2833h;
    }

    /* JADX INFO: renamed from: o */
    public final int m1339o() {
        return this.f2828c.length - this.f2837l;
    }

    /* JADX INFO: renamed from: p */
    public final int m1340p(int i4) {
        return i4 < this.f2832g ? i4 : i4 + this.f2833h;
    }

    /* JADX INFO: renamed from: q */
    public final int m1341q(int i4) {
        return C0713d.m1389i(this.f2827b, m1340p(i4));
    }

    /* JADX INFO: renamed from: r */
    public final void m1342r(int i4) {
        if (i4 > 0) {
            int i5 = this.f2845t;
            m1345u(i5);
            int i6 = this.f2832g;
            int i7 = this.f2833h;
            int[] iArr = this.f2827b;
            int length = iArr.length / 5;
            int i8 = length - i7;
            if (i7 < i4) {
                int iMax = Math.max(Math.max(length * 2, i8 + i4), 32);
                int[] iArr2 = new int[iMax * 5];
                int i9 = iMax - i8;
                AbstractC2348k.m4532n0(0, 0, i6 * 5, iArr, iArr2);
                AbstractC2348k.m4532n0((i6 + i9) * 5, (i7 + i6) * 5, length * 5, iArr, iArr2);
                this.f2827b = iArr2;
                i7 = i9;
            }
            int i10 = this.f2846u;
            if (i10 >= i6) {
                this.f2846u = i10 + i4;
            }
            int i11 = i6 + i4;
            this.f2832g = i11;
            this.f2833h = i7 - i4;
            int iM1313h = m1313h(i8 > 0 ? m1331f(this.f2827b, m1340p(i5 + i4)) : 0, this.f2838m >= i6 ? this.f2836k : 0, this.f2837l, this.f2828c.length);
            for (int i12 = i6; i12 < i11; i12++) {
                this.f2827b[(i12 * 5) + 4] = iM1313h;
            }
            int i13 = this.f2838m;
            if (i13 >= i6) {
                this.f2838m = i13 + i4;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m1343s(int i4, int i5) {
        if (i4 > 0) {
            m1346v(this.f2834i, i5);
            int i6 = this.f2836k;
            int i7 = this.f2837l;
            if (i7 < i4) {
                Object[] objArr = this.f2828c;
                int length = objArr.length;
                int i8 = length - i7;
                int iMax = Math.max(Math.max(length * 2, i8 + i4), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i9 = 0; i9 < iMax; i9++) {
                    objArr2[i9] = null;
                }
                int i10 = iMax - i8;
                AbstractC2348k.m4533o0(objArr, objArr2, 0, 0, i6);
                AbstractC2348k.m4533o0(objArr, objArr2, i6 + i10, i7 + i6, length);
                this.f2828c = objArr2;
                i7 = i10;
            }
            int i11 = this.f2835j;
            if (i11 >= i6) {
                this.f2835j = i11 + i4;
            }
            this.f2836k = i6 + i4;
            this.f2837l = i7 - i4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public final void m1344t(C0674K0 c0674k0, int i4) {
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        boolean z4 = false;
        C0713d.m1374L(this.f2839n > 0);
        if (i4 == 0 && this.f2845t == 0 && this.f2826a.f2813j == 0) {
            int[] iArr = c0674k0.f2812i;
            int i5 = iArr[(i4 * 5) + 3];
            int i6 = c0674k0.f2813j;
            if (i5 == i6) {
                int[] iArr2 = this.f2827b;
                Object[] objArr3 = this.f2828c;
                ArrayList arrayList = this.f2829d;
                HashMap map = this.f2830e;
                C2610s c2610s = this.f2831f;
                Object[] objArr4 = c0674k0.f2814k;
                int i7 = c0674k0.f2815l;
                HashMap map2 = c0674k0.f2820q;
                C2610s c2610s2 = c0674k0.f2821r;
                this.f2827b = iArr;
                this.f2828c = objArr4;
                this.f2829d = c0674k0.f2819p;
                this.f2832g = i6;
                this.f2833h = (iArr.length / 5) - i6;
                this.f2836k = i7;
                this.f2837l = objArr4.length - i7;
                this.f2838m = i6;
                this.f2830e = map2;
                this.f2831f = c2610s2;
                c0674k0.f2812i = iArr2;
                c0674k0.f2813j = objArr2 == true ? 1 : 0;
                c0674k0.f2814k = objArr3;
                c0674k0.f2815l = objArr == true ? 1 : 0;
                c0674k0.f2819p = arrayList;
                c0674k0.f2820q = map;
                c0674k0.f2821r = c2610s;
                return;
            }
        }
        C0678M0 c0678m0M1312f = c0674k0.m1312f();
        try {
            C0713d.m1366D(c0678m0M1312f, i4, this, true, true, false);
        } finally {
            c0678m0M1312f.m1330e(z4);
        }
    }

    public final String toString() {
        return "SlotWriter(current = " + this.f2845t + " end=" + this.f2846u + " size = " + m1338n() + " gap=" + this.f2832g + '-' + (this.f2832g + this.f2833h) + ')';
    }

    /* JADX INFO: renamed from: u */
    public final void m1345u(int i4) {
        C0710c c0710c;
        int i5;
        C0710c c0710c2;
        int i6;
        int i7;
        int i8 = this.f2833h;
        int i9 = this.f2832g;
        if (i9 != i4) {
            if (!this.f2829d.isEmpty()) {
                int iM1337m = m1337m() - this.f2833h;
                if (i9 < i4) {
                    for (int iM1393m = C0713d.m1393m(this.f2829d, i9, iM1337m); iM1393m < this.f2829d.size() && (i6 = (c0710c2 = (C0710c) this.f2829d.get(iM1393m)).f2924a) < 0 && (i7 = i6 + iM1337m) < i4; iM1393m++) {
                        c0710c2.f2924a = i7;
                    }
                } else {
                    for (int iM1393m2 = C0713d.m1393m(this.f2829d, i4, iM1337m); iM1393m2 < this.f2829d.size() && (i5 = (c0710c = (C0710c) this.f2829d.get(iM1393m2)).f2924a) >= 0; iM1393m2++) {
                        c0710c.f2924a = -(iM1337m - i5);
                    }
                }
            }
            if (i8 > 0) {
                int[] iArr = this.f2827b;
                int i10 = i4 * 5;
                int i11 = i8 * 5;
                int i12 = i9 * 5;
                if (i4 < i9) {
                    AbstractC2348k.m4532n0(i11 + i10, i10, i12, iArr, iArr);
                } else {
                    AbstractC2348k.m4532n0(i12, i12 + i11, i10 + i11, iArr, iArr);
                }
            }
            if (i4 < i9) {
                i9 = i4 + i8;
            }
            int iM1337m2 = m1337m();
            C0713d.m1374L(i9 < iM1337m2);
            while (i9 < iM1337m2) {
                int i13 = (i9 * 5) + 2;
                int i14 = this.f2827b[i13];
                int iM1338n = i14 > -2 ? i14 : (m1338n() + i14) - (-2);
                if (iM1338n >= i4) {
                    iM1338n = -((m1338n() - iM1338n) - (-2));
                }
                if (iM1338n != i14) {
                    this.f2827b[i13] = iM1338n;
                }
                i9++;
                if (i9 == i4) {
                    i9 += i8;
                }
            }
        }
        this.f2832g = i4;
    }

    /* JADX INFO: renamed from: v */
    public final void m1346v(int i4, int i5) {
        int i6 = this.f2837l;
        int i7 = this.f2836k;
        int i8 = this.f2838m;
        if (i7 != i4) {
            Object[] objArr = this.f2828c;
            if (i4 < i7) {
                AbstractC2348k.m4533o0(objArr, objArr, i4 + i6, i4, i7);
            } else {
                AbstractC2348k.m4533o0(objArr, objArr, i7, i7 + i6, i4 + i6);
            }
        }
        int iMin = Math.min(i5 + 1, m1338n());
        if (i8 != iMin) {
            int length = this.f2828c.length - i6;
            if (iMin < i8) {
                int iM1340p = m1340p(iMin);
                int iM1340p2 = m1340p(i8);
                int i9 = this.f2832g;
                while (iM1340p < iM1340p2) {
                    int[] iArr = this.f2827b;
                    int i10 = (iM1340p * 5) + 4;
                    int i11 = iArr[i10];
                    if (i11 < 0) {
                        C0713d.m1401u("Unexpected anchor value, expected a positive anchor");
                        throw null;
                    }
                    iArr[i10] = -((length - i11) + 1);
                    iM1340p++;
                    if (iM1340p == i9) {
                        iM1340p += this.f2833h;
                    }
                }
            } else {
                int iM1340p3 = m1340p(i8);
                int iM1340p4 = m1340p(iMin);
                while (iM1340p3 < iM1340p4) {
                    int[] iArr2 = this.f2827b;
                    int i12 = (iM1340p3 * 5) + 4;
                    int i13 = iArr2[i12];
                    if (i13 >= 0) {
                        C0713d.m1401u("Unexpected anchor value, expected a negative anchor");
                        throw null;
                    }
                    iArr2[i12] = i13 + length + 1;
                    iM1340p3++;
                    if (iM1340p3 == this.f2832g) {
                        iM1340p3 += this.f2833h;
                    }
                }
            }
            this.f2838m = iMin;
        }
        this.f2836k = i4;
    }

    /* JADX INFO: renamed from: w */
    public final Object m1347w(int i4) {
        int iM1340p = m1340p(i4);
        if (C0713d.m1392l(this.f2827b, iM1340p)) {
            return this.f2828c[m1332g(m1331f(this.f2827b, iM1340p))];
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    public final int m1348x(int[] iArr, int i4) {
        int iM1395o = C0713d.m1395o(iArr, m1340p(i4));
        return iM1395o > -2 ? iM1395o : (m1338n() + iM1395o) - (-2);
    }

    /* JADX INFO: renamed from: y */
    public final Object m1349y(Object obj) {
        if (this.f2839n > 0) {
            m1343s(1, this.f2847v);
        }
        Object[] objArr = this.f2828c;
        int i4 = this.f2834i;
        this.f2834i = i4 + 1;
        Object obj2 = objArr[m1332g(i4)];
        int i5 = this.f2834i;
        if (i5 <= this.f2835j) {
            this.f2828c[m1332g(i5 - 1)] = obj;
            return obj2;
        }
        C0713d.m1401u("Writing to an invalid slot");
        throw null;
    }

    /* JADX INFO: renamed from: z */
    public final void m1350z() {
        boolean z4;
        C0742q0 c0742q0 = this.f2849x;
        if (c0742q0 != null) {
            while (!c0742q0.f3026i.isEmpty()) {
                int iM1486b = c0742q0.m1486b();
                int iM1340p = m1340p(iM1486b);
                int iM1341q = iM1486b + 1;
                int iM1341q2 = m1341q(iM1486b) + iM1486b;
                while (true) {
                    if (iM1341q >= iM1341q2) {
                        z4 = false;
                        break;
                    } else {
                        if ((this.f2827b[(m1340p(iM1341q) * 5) + 1] & 201326592) != 0) {
                            z4 = true;
                            break;
                        }
                        iM1341q += m1341q(iM1341q);
                    }
                }
                if (C0713d.m1387g(this.f2827b, iM1340p) != z4) {
                    int[] iArr = this.f2827b;
                    int i4 = (iM1340p * 5) + 1;
                    if (z4) {
                        iArr[i4] = iArr[i4] | 67108864;
                    } else {
                        iArr[i4] = iArr[i4] & (-67108865);
                    }
                    int iM1348x = m1348x(iArr, iM1486b);
                    if (iM1348x >= 0) {
                        c0742q0.m1485a(iM1348x);
                    }
                }
            }
        }
    }
}
