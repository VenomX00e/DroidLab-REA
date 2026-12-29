package p057M;

import java.util.Arrays;
import p009B3.C0042b;
import p019D3.AbstractC0388i;
import p035H.C0713d;
import p066O.C1119a;
import p066O.C1120b;
import p068O1.C1125D;
import p071P.C1194d;
import p156j3.AbstractC2348k;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: M.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1046m {

    /* JADX INFO: renamed from: e */
    public static final C1046m f3903e = new C1046m(0, 0, new Object[0], null);

    /* JADX INFO: renamed from: a */
    public int f3904a;

    /* JADX INFO: renamed from: b */
    public int f3905b;

    /* JADX INFO: renamed from: c */
    public final C1120b f3906c;

    /* JADX INFO: renamed from: d */
    public Object[] f3907d;

    public C1046m(int i4, int i5, Object[] objArr, C1120b c1120b) {
        this.f3904a = i4;
        this.f3905b = i5;
        this.f3906c = c1120b;
        this.f3907d = objArr;
    }

    /* JADX INFO: renamed from: j */
    public static C1046m m1907j(int i4, Object obj, Object obj2, int i5, Object obj3, Object obj4, int i6, C1120b c1120b) {
        if (i6 > 30) {
            return new C1046m(0, 0, new Object[]{obj, obj2, obj3, obj4}, c1120b);
        }
        int iM903B = AbstractC0388i.m903B(i4, i6);
        int iM903B2 = AbstractC0388i.m903B(i5, i6);
        if (iM903B != iM903B2) {
            return new C1046m((1 << iM903B) | (1 << iM903B2), 0, iM903B < iM903B2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, c1120b);
        }
        return new C1046m(0, 1 << iM903B, new Object[]{m1907j(i4, obj, obj2, i5, obj3, obj4, i6 + 5, c1120b)}, c1120b);
    }

    /* JADX INFO: renamed from: a */
    public final Object[] m1908a(int i4, int i5, int i6, Object obj, Object obj2, int i7, C1120b c1120b) {
        Object obj3 = this.f3907d[i4];
        C1046m c1046mM1907j = m1907j(obj3 != null ? obj3.hashCode() : 0, obj3, m1930x(i4), i6, obj, obj2, i7 + 5, c1120b);
        int iM1926t = m1926t(i5);
        int i8 = iM1926t + 1;
        Object[] objArr = this.f3907d;
        Object[] objArr2 = new Object[objArr.length - 1];
        AbstractC2348k.m4535q0(objArr, objArr2, 0, i4, 6);
        AbstractC2348k.m4533o0(objArr, objArr2, i4, i4 + 2, i8);
        objArr2[iM1926t - 1] = c1046mM1907j;
        AbstractC2348k.m4533o0(objArr, objArr2, iM1926t, i8, objArr.length);
        return objArr2;
    }

    /* JADX INFO: renamed from: b */
    public final int m1909b() {
        if (this.f3905b == 0) {
            return this.f3907d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.f3904a);
        int length = this.f3907d.length;
        for (int i4 = iBitCount * 2; i4 < length; i4++) {
            iBitCount += m1925s(i4).m1909b();
        }
        return iBitCount;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m1910c(Object obj) {
        C0042b c0042bM6025T = AbstractC3457a.m6025T(AbstractC3457a.m6028W(0, this.f3907d.length), 2);
        int i4 = c0042bM6025T.f107i;
        int i5 = c0042bM6025T.f108j;
        int i6 = c0042bM6025T.f109k;
        if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
            while (!AbstractC3284h.m5894a(obj, this.f3907d[i4])) {
                if (i4 != i5) {
                    i4 += i6;
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m1911d(int i4, int i5, Object obj) {
        int iM903B = 1 << AbstractC0388i.m903B(i4, i5);
        if (m1915h(iM903B)) {
            return AbstractC3284h.m5894a(obj, this.f3907d[m1913f(iM903B)]);
        }
        if (!m1916i(iM903B)) {
            return false;
        }
        C1046m c1046mM1925s = m1925s(m1926t(iM903B));
        return i5 == 30 ? c1046mM1925s.m1910c(obj) : c1046mM1925s.m1911d(i4, i5 + 5, obj);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m1912e(C1046m c1046m) {
        if (this == c1046m) {
            return true;
        }
        if (this.f3905b == c1046m.f3905b && this.f3904a == c1046m.f3904a) {
            int length = this.f3907d.length;
            for (int i4 = 0; i4 < length; i4++) {
                if (this.f3907d[i4] == c1046m.f3907d[i4]) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final int m1913f(int i4) {
        return Integer.bitCount((i4 - 1) & this.f3904a) * 2;
    }

    /* JADX INFO: renamed from: g */
    public final Object m1914g(int i4, int i5, Object obj) {
        int iM903B = 1 << AbstractC0388i.m903B(i4, i5);
        if (m1915h(iM903B)) {
            int iM1913f = m1913f(iM903B);
            if (AbstractC3284h.m5894a(obj, this.f3907d[iM1913f])) {
                return m1930x(iM1913f);
            }
            return null;
        }
        if (!m1916i(iM903B)) {
            return null;
        }
        C1046m c1046mM1925s = m1925s(m1926t(iM903B));
        if (i5 != 30) {
            return c1046mM1925s.m1914g(i4, i5 + 5, obj);
        }
        C0042b c0042bM6025T = AbstractC3457a.m6025T(AbstractC3457a.m6028W(0, c1046mM1925s.f3907d.length), 2);
        int i6 = c0042bM6025T.f107i;
        int i7 = c0042bM6025T.f108j;
        int i8 = c0042bM6025T.f109k;
        if ((i8 <= 0 || i6 > i7) && (i8 >= 0 || i7 > i6)) {
            return null;
        }
        while (!AbstractC3284h.m5894a(obj, c1046mM1925s.f3907d[i6])) {
            if (i6 == i7) {
                return null;
            }
            i6 += i8;
        }
        return c1046mM1925s.m1930x(i6);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m1915h(int i4) {
        return (i4 & this.f3904a) != 0;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m1916i(int i4) {
        return (i4 & this.f3905b) != 0;
    }

    /* JADX INFO: renamed from: k */
    public final C1046m m1917k(int i4, C1194d c1194d) {
        c1194d.m2139e(c1194d.f4447m - 1);
        c1194d.f4445k = m1930x(i4);
        Object[] objArr = this.f3907d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f3906c != c1194d.f4443i) {
            return new C1046m(0, 0, AbstractC0388i.m940l(i4, objArr), c1194d.f4443i);
        }
        this.f3907d = AbstractC0388i.m940l(i4, objArr);
        return this;
    }

    /* JADX INFO: renamed from: l */
    public final C1046m m1918l(int i4, Object obj, Object obj2, int i5, C1194d c1194d) {
        C1194d c1194d2;
        C1046m c1046mM1918l;
        int iM903B = 1 << AbstractC0388i.m903B(i4, i5);
        boolean zM1915h = m1915h(iM903B);
        C1120b c1120b = this.f3906c;
        if (zM1915h) {
            int iM1913f = m1913f(iM903B);
            if (!AbstractC3284h.m5894a(obj, this.f3907d[iM1913f])) {
                c1194d.m2139e(c1194d.f4447m + 1);
                C1120b c1120b2 = c1194d.f4443i;
                if (c1120b != c1120b2) {
                    return new C1046m(this.f3904a ^ iM903B, this.f3905b | iM903B, m1908a(iM1913f, iM903B, i4, obj, obj2, i5, c1120b2), c1120b2);
                }
                this.f3907d = m1908a(iM1913f, iM903B, i4, obj, obj2, i5, c1120b2);
                this.f3904a ^= iM903B;
                this.f3905b |= iM903B;
                return this;
            }
            c1194d.f4445k = m1930x(iM1913f);
            if (m1930x(iM1913f) == obj2) {
                return this;
            }
            if (c1120b == c1194d.f4443i) {
                this.f3907d[iM1913f + 1] = obj2;
                return this;
            }
            c1194d.f4446l++;
            Object[] objArr = this.f3907d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[iM1913f + 1] = obj2;
            return new C1046m(this.f3904a, this.f3905b, objArrCopyOf, c1194d.f4443i);
        }
        if (!m1916i(iM903B)) {
            c1194d.m2139e(c1194d.f4447m + 1);
            C1120b c1120b3 = c1194d.f4443i;
            int iM1913f2 = m1913f(iM903B);
            if (c1120b != c1120b3) {
                return new C1046m(this.f3904a | iM903B, this.f3905b, AbstractC0388i.m939k(this.f3907d, iM1913f2, obj, obj2), c1120b3);
            }
            this.f3907d = AbstractC0388i.m939k(this.f3907d, iM1913f2, obj, obj2);
            this.f3904a |= iM903B;
            return this;
        }
        int iM1926t = m1926t(iM903B);
        C1046m c1046mM1925s = m1925s(iM1926t);
        if (i5 == 30) {
            C0042b c0042bM6025T = AbstractC3457a.m6025T(AbstractC3457a.m6028W(0, c1046mM1925s.f3907d.length), 2);
            int i6 = c0042bM6025T.f107i;
            int i7 = c0042bM6025T.f108j;
            int i8 = c0042bM6025T.f109k;
            if ((i8 > 0 && i6 <= i7) || (i8 < 0 && i7 <= i6)) {
                while (true) {
                    if (!AbstractC3284h.m5894a(obj, c1046mM1925s.f3907d[i6])) {
                        if (i6 == i7) {
                            c1194d.m2139e(c1194d.f4447m + 1);
                            c1046mM1918l = new C1046m(0, 0, AbstractC0388i.m939k(c1046mM1925s.f3907d, 0, obj, obj2), c1194d.f4443i);
                            break;
                        }
                        i6 += i8;
                    } else {
                        c1194d.f4445k = c1046mM1925s.m1930x(i6);
                        if (c1046mM1925s.f3906c != c1194d.f4443i) {
                            c1194d.f4446l++;
                            Object[] objArr2 = c1046mM1925s.f3907d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                            AbstractC3284h.m5897d(objArrCopyOf2, "copyOf(this, size)");
                            objArrCopyOf2[i6 + 1] = obj2;
                            c1046mM1918l = new C1046m(0, 0, objArrCopyOf2, c1194d.f4443i);
                            break;
                        }
                        c1046mM1925s.f3907d[i6 + 1] = obj2;
                        c1046mM1918l = c1046mM1925s;
                        break;
                    }
                }
            } else {
                c1194d.m2139e(c1194d.f4447m + 1);
                c1046mM1918l = new C1046m(0, 0, AbstractC0388i.m939k(c1046mM1925s.f3907d, 0, obj, obj2), c1194d.f4443i);
                break;
            }
            c1194d2 = c1194d;
        } else {
            c1194d2 = c1194d;
            c1046mM1918l = c1046mM1925s.m1918l(i4, obj, obj2, i5 + 5, c1194d2);
        }
        return c1046mM1925s == c1046mM1918l ? this : m1924r(iM1926t, c1046mM1918l, c1194d2.f4443i);
    }

    /* JADX INFO: renamed from: m */
    public final C1046m m1919m(C1046m c1046m, int i4, C1119a c1119a, C1194d c1194d) {
        C1046m c1046m2;
        Object[] objArr;
        C1046m c1046mM1907j;
        if (this == c1046m) {
            c1119a.f4134a += m1909b();
            return this;
        }
        int i5 = 0;
        if (i4 > 30) {
            C1120b c1120b = c1194d.f4443i;
            int i6 = c1046m.f3905b;
            Object[] objArr2 = this.f3907d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + c1046m.f3907d.length);
            AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
            int length = this.f3907d.length;
            C0042b c0042bM6025T = AbstractC3457a.m6025T(AbstractC3457a.m6028W(0, c1046m.f3907d.length), 2);
            int i7 = c0042bM6025T.f107i;
            int i8 = c0042bM6025T.f108j;
            int i9 = c0042bM6025T.f109k;
            if ((i9 > 0 && i7 <= i8) || (i9 < 0 && i8 <= i7)) {
                while (true) {
                    if (m1910c(c1046m.f3907d[i7])) {
                        c1119a.f4134a++;
                    } else {
                        Object[] objArr3 = c1046m.f3907d;
                        objArrCopyOf[length] = objArr3[i7];
                        objArrCopyOf[length + 1] = objArr3[i7 + 1];
                        length += 2;
                    }
                    if (i7 == i8) {
                        break;
                    }
                    i7 += i9;
                }
            }
            if (length != this.f3907d.length) {
                if (length == c1046m.f3907d.length) {
                    return c1046m;
                }
                if (length == objArrCopyOf.length) {
                    return new C1046m(0, 0, objArrCopyOf, c1120b);
                }
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
                AbstractC3284h.m5897d(objArrCopyOf2, "copyOf(this, newSize)");
                return new C1046m(0, 0, objArrCopyOf2, c1120b);
            }
        } else {
            int i10 = this.f3905b | c1046m.f3905b;
            int i11 = this.f3904a;
            int i12 = c1046m.f3904a;
            int i13 = (i11 ^ i12) & (~i10);
            int i14 = i11 & i12;
            int i15 = i13;
            while (i14 != 0) {
                int iLowestOneBit = Integer.lowestOneBit(i14);
                if (AbstractC3284h.m5894a(this.f3907d[m1913f(iLowestOneBit)], c1046m.f3907d[c1046m.m1913f(iLowestOneBit)])) {
                    i15 |= iLowestOneBit;
                } else {
                    i10 |= iLowestOneBit;
                }
                i14 ^= iLowestOneBit;
            }
            if ((i10 & i15) != 0) {
                C0713d.m1378P("Check failed.");
                throw null;
            }
            if (AbstractC3284h.m5894a(this.f3906c, c1194d.f4443i) && this.f3904a == i15 && this.f3905b == i10) {
                c1046m2 = this;
            } else {
                c1046m2 = new C1046m(i15, i10, new Object[Integer.bitCount(i10) + (Integer.bitCount(i15) * 2)], null);
            }
            int i16 = i10;
            int i17 = 0;
            while (i16 != 0) {
                int iLowestOneBit2 = Integer.lowestOneBit(i16);
                Object[] objArr4 = c1046m2.f3907d;
                int length2 = (objArr4.length - 1) - i17;
                if (m1916i(iLowestOneBit2)) {
                    c1046mM1907j = m1925s(m1926t(iLowestOneBit2));
                    if (c1046m.m1916i(iLowestOneBit2)) {
                        c1046mM1907j = c1046mM1907j.m1919m(c1046m.m1925s(c1046m.m1926t(iLowestOneBit2)), i4 + 5, c1119a, c1194d);
                        objArr = objArr4;
                    } else if (c1046m.m1915h(iLowestOneBit2)) {
                        int iM1913f = c1046m.m1913f(iLowestOneBit2);
                        Object obj = c1046m.f3907d[iM1913f];
                        Object objM1930x = c1046m.m1930x(iM1913f);
                        int i18 = c1194d.f4447m;
                        objArr = objArr4;
                        c1046mM1907j = c1046mM1907j.m1918l(obj != null ? obj.hashCode() : i5, obj, objM1930x, i4 + 5, c1194d);
                        if (c1194d.f4447m == i18) {
                            c1119a.f4134a++;
                        }
                    } else {
                        objArr = objArr4;
                    }
                } else {
                    objArr = objArr4;
                    if (c1046m.m1916i(iLowestOneBit2)) {
                        C1046m c1046mM1925s = c1046m.m1925s(c1046m.m1926t(iLowestOneBit2));
                        if (m1915h(iLowestOneBit2)) {
                            int iM1913f2 = m1913f(iLowestOneBit2);
                            Object obj2 = this.f3907d[iM1913f2];
                            int i19 = i4 + 5;
                            if (c1046mM1925s.m1911d(obj2 != null ? obj2.hashCode() : 0, i19, obj2)) {
                                c1119a.f4134a++;
                                c1046mM1907j = c1046mM1925s;
                            } else {
                                c1046mM1907j = c1046mM1925s.m1918l(obj2 != null ? obj2.hashCode() : 0, obj2, m1930x(iM1913f2), i19, c1194d);
                            }
                        } else {
                            c1046mM1907j = c1046mM1925s;
                        }
                    } else {
                        int iM1913f3 = m1913f(iLowestOneBit2);
                        Object obj3 = this.f3907d[iM1913f3];
                        Object objM1930x2 = m1930x(iM1913f3);
                        int iM1913f4 = c1046m.m1913f(iLowestOneBit2);
                        Object obj4 = c1046m.f3907d[iM1913f4];
                        c1046mM1907j = m1907j(obj3 != null ? obj3.hashCode() : 0, obj3, objM1930x2, obj4 != null ? obj4.hashCode() : 0, obj4, c1046m.m1930x(iM1913f4), i4 + 5, c1194d.f4443i);
                    }
                }
                objArr[length2] = c1046mM1907j;
                i17++;
                i16 ^= iLowestOneBit2;
                i5 = 0;
            }
            int i20 = 0;
            while (i15 != 0) {
                int iLowestOneBit3 = Integer.lowestOneBit(i15);
                int i21 = i20 * 2;
                if (c1046m.m1915h(iLowestOneBit3)) {
                    int iM1913f5 = c1046m.m1913f(iLowestOneBit3);
                    Object[] objArr5 = c1046m2.f3907d;
                    objArr5[i21] = c1046m.f3907d[iM1913f5];
                    objArr5[i21 + 1] = c1046m.m1930x(iM1913f5);
                    if (m1915h(iLowestOneBit3)) {
                        c1119a.f4134a++;
                    }
                } else {
                    int iM1913f6 = m1913f(iLowestOneBit3);
                    Object[] objArr6 = c1046m2.f3907d;
                    objArr6[i21] = this.f3907d[iM1913f6];
                    objArr6[i21 + 1] = m1930x(iM1913f6);
                }
                i20++;
                i15 ^= iLowestOneBit3;
            }
            if (!m1912e(c1046m2)) {
                return c1046m.m1912e(c1046m2) ? c1046m : c1046m2;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: n */
    public final C1046m m1920n(int i4, Object obj, int i5, C1194d c1194d) {
        C1046m c1046mM1920n;
        int iM903B = 1 << AbstractC0388i.m903B(i4, i5);
        if (m1915h(iM903B)) {
            int iM1913f = m1913f(iM903B);
            if (AbstractC3284h.m5894a(obj, this.f3907d[iM1913f])) {
                return m1922p(iM1913f, iM903B, c1194d);
            }
        } else if (m1916i(iM903B)) {
            int iM1926t = m1926t(iM903B);
            C1046m c1046mM1925s = m1925s(iM1926t);
            if (i5 == 30) {
                C0042b c0042bM6025T = AbstractC3457a.m6025T(AbstractC3457a.m6028W(0, c1046mM1925s.f3907d.length), 2);
                int i6 = c0042bM6025T.f107i;
                int i7 = c0042bM6025T.f108j;
                int i8 = c0042bM6025T.f109k;
                if ((i8 > 0 && i6 <= i7) || (i8 < 0 && i7 <= i6)) {
                    while (true) {
                        if (!AbstractC3284h.m5894a(obj, c1046mM1925s.f3907d[i6])) {
                            if (i6 == i7) {
                                c1046mM1920n = c1046mM1925s;
                                break;
                            }
                            i6 += i8;
                        } else {
                            c1046mM1920n = c1046mM1925s.m1917k(i6, c1194d);
                            break;
                        }
                    }
                } else {
                    c1046mM1920n = c1046mM1925s;
                    break;
                }
            } else {
                c1046mM1920n = c1046mM1925s.m1920n(i4, obj, i5 + 5, c1194d);
            }
            return m1923q(c1046mM1925s, c1046mM1920n, iM1926t, iM903B, c1194d.f4443i);
        }
        return this;
    }

    /* JADX INFO: renamed from: o */
    public final C1046m m1921o(int i4, Object obj, Object obj2, int i5, C1194d c1194d) {
        C1046m c1046m;
        C1046m c1046mM1921o;
        int iM903B = 1 << AbstractC0388i.m903B(i4, i5);
        if (m1915h(iM903B)) {
            int iM1913f = m1913f(iM903B);
            if (AbstractC3284h.m5894a(obj, this.f3907d[iM1913f]) && AbstractC3284h.m5894a(obj2, m1930x(iM1913f))) {
                return m1922p(iM1913f, iM903B, c1194d);
            }
        } else if (m1916i(iM903B)) {
            int iM1926t = m1926t(iM903B);
            C1046m c1046mM1925s = m1925s(iM1926t);
            if (i5 == 30) {
                C0042b c0042bM6025T = AbstractC3457a.m6025T(AbstractC3457a.m6028W(0, c1046mM1925s.f3907d.length), 2);
                int i6 = c0042bM6025T.f107i;
                int i7 = c0042bM6025T.f108j;
                int i8 = c0042bM6025T.f109k;
                if ((i8 > 0 && i6 <= i7) || (i8 < 0 && i7 <= i6)) {
                    while (true) {
                        if (!AbstractC3284h.m5894a(obj, c1046mM1925s.f3907d[i6]) || !AbstractC3284h.m5894a(obj2, c1046mM1925s.m1930x(i6))) {
                            if (i6 == i7) {
                                c1046mM1921o = c1046mM1925s;
                                break;
                            }
                            i6 += i8;
                        } else {
                            c1046mM1921o = c1046mM1925s.m1917k(i6, c1194d);
                            break;
                        }
                    }
                } else {
                    c1046mM1921o = c1046mM1925s;
                    break;
                }
                c1046m = c1046mM1925s;
            } else {
                c1046m = c1046mM1925s;
                c1046mM1921o = c1046m.m1921o(i4, obj, obj2, i5 + 5, c1194d);
            }
            return m1923q(c1046m, c1046mM1921o, iM1926t, iM903B, c1194d.f4443i);
        }
        return this;
    }

    /* JADX INFO: renamed from: p */
    public final C1046m m1922p(int i4, int i5, C1194d c1194d) {
        c1194d.m2139e(c1194d.f4447m - 1);
        c1194d.f4445k = m1930x(i4);
        Object[] objArr = this.f3907d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f3906c != c1194d.f4443i) {
            return new C1046m(i5 ^ this.f3904a, this.f3905b, AbstractC0388i.m940l(i4, objArr), c1194d.f4443i);
        }
        this.f3907d = AbstractC0388i.m940l(i4, objArr);
        this.f3904a ^= i5;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public final C1046m m1923q(C1046m c1046m, C1046m c1046m2, int i4, int i5, C1120b c1120b) {
        C1120b c1120b2 = this.f3906c;
        if (c1046m2 != null) {
            return (c1120b2 == c1120b || c1046m != c1046m2) ? m1924r(i4, c1046m2, c1120b) : this;
        }
        Object[] objArr = this.f3907d;
        if (objArr.length == 1) {
            return null;
        }
        if (c1120b2 != c1120b) {
            return new C1046m(this.f3904a, i5 ^ this.f3905b, AbstractC0388i.m941m(i4, objArr), c1120b);
        }
        this.f3907d = AbstractC0388i.m941m(i4, objArr);
        this.f3905b ^= i5;
        return this;
    }

    /* JADX INFO: renamed from: r */
    public final C1046m m1924r(int i4, C1046m c1046m, C1120b c1120b) {
        Object[] objArr = this.f3907d;
        if (objArr.length == 1 && c1046m.f3907d.length == 2 && c1046m.f3905b == 0) {
            c1046m.f3904a = this.f3905b;
            return c1046m;
        }
        if (this.f3906c == c1120b) {
            objArr[i4] = c1046m;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i4] = c1046m;
        return new C1046m(this.f3904a, this.f3905b, objArrCopyOf, c1120b);
    }

    /* JADX INFO: renamed from: s */
    public final C1046m m1925s(int i4) {
        Object obj = this.f3907d[i4];
        AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (C1046m) obj;
    }

    /* JADX INFO: renamed from: t */
    public final int m1926t(int i4) {
        return (this.f3907d.length - 1) - Integer.bitCount((i4 - 1) & this.f3905b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d1, code lost:
    
        if (r14 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00da, code lost:
    
        if (r14 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00dd, code lost:
    
        r14.f4149b = m1929w(r12, r4, (p057M.C1046m) r14.f4149b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e7, code lost:
    
        return r14;
     */
    /* JADX INFO: renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1125D m1927u(int i4, int i5, Object obj, Object obj2) {
        C1125D c1125dM1927u;
        int i6 = 1;
        int iM903B = 1 << AbstractC0388i.m903B(i4, i5);
        int i7 = 0;
        if (m1915h(iM903B)) {
            int iM1913f = m1913f(iM903B);
            if (!AbstractC3284h.m5894a(obj, this.f3907d[iM1913f])) {
                return new C1125D(i6, new C1046m(this.f3904a ^ iM903B, this.f3905b | iM903B, m1908a(iM1913f, iM903B, i4, obj, obj2, i5, null), null));
            }
            if (m1930x(iM1913f) != obj2) {
                Object[] objArr = this.f3907d;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, size)");
                objArrCopyOf[iM1913f + 1] = obj2;
                return new C1125D(i7, new C1046m(this.f3904a, this.f3905b, objArrCopyOf, null));
            }
        } else {
            if (!m1916i(iM903B)) {
                return new C1125D(i6, new C1046m(this.f3904a | iM903B, this.f3905b, AbstractC0388i.m939k(this.f3907d, m1913f(iM903B), obj, obj2), null));
            }
            int iM1926t = m1926t(iM903B);
            C1046m c1046mM1925s = m1925s(iM1926t);
            if (i5 == 30) {
                C0042b c0042bM6025T = AbstractC3457a.m6025T(AbstractC3457a.m6028W(0, c1046mM1925s.f3907d.length), 2);
                int i8 = c0042bM6025T.f107i;
                int i9 = c0042bM6025T.f108j;
                int i10 = c0042bM6025T.f109k;
                if ((i10 > 0 && i8 <= i9) || (i10 < 0 && i9 <= i8)) {
                    while (true) {
                        if (!AbstractC3284h.m5894a(obj, c1046mM1925s.f3907d[i8])) {
                            if (i8 == i9) {
                                c1125dM1927u = new C1125D(i6, new C1046m(0, 0, AbstractC0388i.m939k(c1046mM1925s.f3907d, 0, obj, obj2), null));
                                break;
                            }
                            i8 += i10;
                        } else {
                            if (obj2 != c1046mM1925s.m1930x(i8)) {
                                Object[] objArr2 = c1046mM1925s.f3907d;
                                Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                                AbstractC3284h.m5897d(objArrCopyOf2, "copyOf(this, size)");
                                objArrCopyOf2[i8 + 1] = obj2;
                                c1125dM1927u = new C1125D(i7, new C1046m(0, 0, objArrCopyOf2, null));
                                break;
                            }
                            c1125dM1927u = null;
                            break;
                        }
                    }
                } else {
                    c1125dM1927u = new C1125D(i6, new C1046m(0, 0, AbstractC0388i.m939k(c1046mM1925s.f3907d, 0, obj, obj2), null));
                    break;
                }
            } else {
                c1125dM1927u = c1046mM1925s.m1927u(i4, i5 + 5, obj, obj2);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public final C1046m m1928v(int i4, int i5, Object obj) {
        C1046m c1046mM1928v;
        int iM903B = 1 << AbstractC0388i.m903B(i4, i5);
        if (m1915h(iM903B)) {
            int iM1913f = m1913f(iM903B);
            if (AbstractC3284h.m5894a(obj, this.f3907d[iM1913f])) {
                Object[] objArr = this.f3907d;
                if (objArr.length != 2) {
                    return new C1046m(this.f3904a ^ iM903B, this.f3905b, AbstractC0388i.m940l(iM1913f, objArr), null);
                }
                return null;
            }
            return this;
        }
        if (m1916i(iM903B)) {
            int iM1926t = m1926t(iM903B);
            C1046m c1046mM1925s = m1925s(iM1926t);
            if (i5 == 30) {
                C0042b c0042bM6025T = AbstractC3457a.m6025T(AbstractC3457a.m6028W(0, c1046mM1925s.f3907d.length), 2);
                int i6 = c0042bM6025T.f107i;
                int i7 = c0042bM6025T.f108j;
                int i8 = c0042bM6025T.f109k;
                if ((i8 > 0 && i6 <= i7) || (i8 < 0 && i7 <= i6)) {
                    while (true) {
                        if (!AbstractC3284h.m5894a(obj, c1046mM1925s.f3907d[i6])) {
                            if (i6 == i7) {
                                c1046mM1928v = c1046mM1925s;
                                break;
                            }
                            i6 += i8;
                        } else {
                            Object[] objArr2 = c1046mM1925s.f3907d;
                            if (objArr2.length != 2) {
                                c1046mM1928v = new C1046m(0, 0, AbstractC0388i.m940l(i6, objArr2), null);
                                break;
                            }
                            c1046mM1928v = null;
                            break;
                        }
                    }
                } else {
                    c1046mM1928v = c1046mM1925s;
                    break;
                }
            } else {
                c1046mM1928v = c1046mM1925s.m1928v(i4, i5 + 5, obj);
            }
            if (c1046mM1928v == null) {
                Object[] objArr3 = this.f3907d;
                if (objArr3.length != 1) {
                    return new C1046m(this.f3904a, iM903B ^ this.f3905b, AbstractC0388i.m941m(iM1926t, objArr3), null);
                }
                return null;
            }
            if (c1046mM1925s != c1046mM1928v) {
                return m1929w(iM1926t, iM903B, c1046mM1928v);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: w */
    public final C1046m m1929w(int i4, int i5, C1046m c1046m) {
        Object[] objArr = c1046m.f3907d;
        if (objArr.length != 2 || c1046m.f3905b != 0) {
            Object[] objArr2 = this.f3907d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
            objArrCopyOf[i4] = c1046m;
            return new C1046m(this.f3904a, this.f3905b, objArrCopyOf, null);
        }
        if (this.f3907d.length == 1) {
            c1046m.f3904a = this.f3905b;
            return c1046m;
        }
        int iM1913f = m1913f(i5);
        Object[] objArr3 = this.f3907d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        AbstractC3284h.m5897d(objArrCopyOf2, "copyOf(this, newSize)");
        AbstractC2348k.m4533o0(objArrCopyOf2, objArrCopyOf2, i4 + 2, i4 + 1, objArr3.length);
        AbstractC2348k.m4533o0(objArrCopyOf2, objArrCopyOf2, iM1913f + 2, iM1913f, i4);
        objArrCopyOf2[iM1913f] = obj;
        objArrCopyOf2[iM1913f + 1] = obj2;
        return new C1046m(this.f3904a ^ i5, i5 ^ this.f3905b, objArrCopyOf2, null);
    }

    /* JADX INFO: renamed from: x */
    public final Object m1930x(int i4) {
        return this.f3907d[i4 + 1];
    }
}
