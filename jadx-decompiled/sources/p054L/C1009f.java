package p054L;

import java.util.Arrays;
import java.util.ListIterator;
import p019D3.AbstractC0388i;
import p035H.C0713d;
import p080R0.AbstractC1312d;
import p156j3.AbstractC2348k;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: L.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1009f extends AbstractC1006c {

    /* JADX INFO: renamed from: i */
    public final Object[] f3819i;

    /* JADX INFO: renamed from: j */
    public final Object[] f3820j;

    /* JADX INFO: renamed from: k */
    public final int f3821k;

    /* JADX INFO: renamed from: l */
    public final int f3822l;

    public C1009f(Object[] objArr, Object[] objArr2, int i4, int i5) {
        this.f3819i = objArr;
        this.f3820j = objArr2;
        this.f3821k = i4;
        this.f3822l = i5;
        if (mo1002b() > 32) {
            int length = objArr2.length;
            return;
        }
        C0713d.m1377O("Trie-based persistent vector should have at least 33 elements, got " + mo1002b());
        throw null;
    }

    /* JADX INFO: renamed from: k */
    public static Object[] m1829k(Object[] objArr, int i4, int i5, Object obj, C1008e c1008e) {
        Object[] objArrCopyOf;
        int iM902A = AbstractC0388i.m902A(i5, i4);
        if (i4 == 0) {
            if (iM902A == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
            }
            AbstractC2348k.m4533o0(objArr, objArrCopyOf, iM902A + 1, iM902A, 31);
            c1008e.f3818i = objArr[31];
            objArrCopyOf[iM902A] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        AbstractC3284h.m5897d(objArrCopyOf2, "copyOf(this, newSize)");
        int i6 = i4 - 5;
        Object obj2 = objArr[iM902A];
        AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iM902A] = m1829k((Object[]) obj2, i6, i5, obj, c1008e);
        while (true) {
            iM902A++;
            if (iM902A >= 32 || objArrCopyOf2[iM902A] == null) {
                break;
            }
            Object obj3 = objArr[iM902A];
            AbstractC3284h.m5896c(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf2[iM902A] = m1829k((Object[]) obj3, i6, 0, c1008e.f3818i, c1008e);
        }
        return objArrCopyOf2;
    }

    /* JADX INFO: renamed from: m */
    public static Object[] m1830m(Object[] objArr, int i4, int i5, C1008e c1008e) {
        Object[] objArrM1830m;
        int iM902A = AbstractC0388i.m902A(i5, i4);
        if (i4 == 5) {
            c1008e.f3818i = objArr[iM902A];
            objArrM1830m = null;
        } else {
            Object obj = objArr[iM902A];
            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrM1830m = m1830m((Object[]) obj, i4 - 5, i5, c1008e);
        }
        if (objArrM1830m == null && iM902A == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[iM902A] = objArrM1830m;
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: s */
    public static Object[] m1831s(Object[] objArr, int i4, int i5, Object obj) {
        int iM902A = AbstractC0388i.m902A(i5, i4);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
        if (i4 == 0) {
            objArrCopyOf[iM902A] = obj;
            return objArrCopyOf;
        }
        Object obj2 = objArrCopyOf[iM902A];
        AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf[iM902A] = m1831s((Object[]) obj2, i4 - 5, i5, obj);
        return objArrCopyOf;
    }

    @Override // p156j3.AbstractC2338a
    /* JADX INFO: renamed from: b */
    public final int mo1002b() {
        return this.f3821k;
    }

    @Override // p054L.AbstractC1006c
    /* JADX INFO: renamed from: c */
    public final AbstractC1006c mo1822c(int i4, Object obj) {
        int i5 = this.f3821k;
        AbstractC1312d.m2380h(i4, i5);
        if (i4 == i5) {
            return mo1823d(obj);
        }
        int iM1837r = m1837r();
        Object[] objArr = this.f3819i;
        if (i4 >= iM1837r) {
            return m1832l(i4 - iM1837r, obj, objArr);
        }
        C1008e c1008e = new C1008e(null);
        return m1832l(0, c1008e.f3818i, m1829k(objArr, this.f3822l, i4, obj, c1008e));
    }

    @Override // p054L.AbstractC1006c
    /* JADX INFO: renamed from: d */
    public final AbstractC1006c mo1823d(Object obj) {
        int iM1837r = m1837r();
        int i4 = this.f3821k;
        int i5 = i4 - iM1837r;
        Object[] objArr = this.f3819i;
        Object[] objArr2 = this.f3820j;
        if (i5 >= 32) {
            Object[] objArr3 = new Object[32];
            objArr3[0] = obj;
            return m1833n(objArr, objArr2, objArr3);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[i5] = obj;
        return new C1009f(objArr, objArrCopyOf, i4 + 1, this.f3822l);
    }

    @Override // p054L.AbstractC1006c
    /* JADX INFO: renamed from: g */
    public final C1010g mo1825g() {
        return new C1010g(this, this.f3819i, this.f3820j, this.f3822l);
    }

    @Override // java.util.List
    public final Object get(int i4) {
        Object[] objArr;
        AbstractC1312d.m2379g(i4, mo1002b());
        if (m1837r() <= i4) {
            objArr = this.f3820j;
        } else {
            objArr = this.f3819i;
            for (int i5 = this.f3822l; i5 > 0; i5 -= 5) {
                Object obj = objArr[AbstractC0388i.m902A(i4, i5)];
                AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return objArr[i4 & 31];
    }

    @Override // p054L.AbstractC1006c
    /* JADX INFO: renamed from: h */
    public final AbstractC1006c mo1826h(C1005b c1005b) {
        C1010g c1010g = new C1010g(this, this.f3819i, this.f3820j, this.f3822l);
        c1010g.m1839A(c1005b);
        return c1010g.m1848d();
    }

    @Override // p054L.AbstractC1006c
    /* JADX INFO: renamed from: i */
    public final AbstractC1006c mo1827i(int i4) {
        AbstractC1312d.m2379g(i4, this.f3821k);
        int iM1837r = m1837r();
        Object[] objArr = this.f3819i;
        int i5 = this.f3822l;
        return i4 >= iM1837r ? m1836q(objArr, iM1837r, i5, i4 - iM1837r) : m1836q(m1835p(objArr, i5, i4, new C1008e(this.f3820j[0])), iM1837r, i5, 0);
    }

    @Override // p054L.AbstractC1006c
    /* JADX INFO: renamed from: j */
    public final AbstractC1006c mo1828j(int i4, Object obj) {
        int i5 = this.f3821k;
        AbstractC1312d.m2379g(i4, i5);
        int iM1837r = m1837r();
        Object[] objArr = this.f3819i;
        Object[] objArr2 = this.f3820j;
        int i6 = this.f3822l;
        if (iM1837r > i4) {
            return new C1009f(m1831s(objArr, i6, i4, obj), objArr2, i5, i6);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[i4 & 31] = obj;
        return new C1009f(objArr, objArrCopyOf, i5, i6);
    }

    /* JADX INFO: renamed from: l */
    public final C1009f m1832l(int i4, Object obj, Object[] objArr) {
        int iM1837r = m1837r();
        int i5 = this.f3821k;
        int i6 = i5 - iM1837r;
        Object[] objArr2 = this.f3820j;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
        if (i6 < 32) {
            AbstractC2348k.m4533o0(objArr2, objArrCopyOf, i4 + 1, i4, i6);
            objArrCopyOf[i4] = obj;
            return new C1009f(objArr, objArrCopyOf, i5 + 1, this.f3822l);
        }
        Object obj2 = objArr2[31];
        AbstractC2348k.m4533o0(objArr2, objArrCopyOf, i4 + 1, i4, i6 - 1);
        objArrCopyOf[i4] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return m1833n(objArr, objArrCopyOf, objArr3);
    }

    @Override // p156j3.AbstractC2342e, java.util.List
    public final ListIterator listIterator(int i4) {
        AbstractC1312d.m2380h(i4, this.f3821k);
        return new C1011h(this.f3819i, this.f3820j, i4, this.f3821k, (this.f3822l / 5) + 1);
    }

    /* JADX INFO: renamed from: n */
    public final C1009f m1833n(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i4 = this.f3821k;
        int i5 = i4 >> 5;
        int i6 = this.f3822l;
        if (i5 <= (1 << i6)) {
            return new C1009f(m1834o(i6, objArr, objArr2), objArr3, i4 + 1, i6);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i7 = i6 + 5;
        return new C1009f(m1834o(i7, objArr4, objArr2), objArr3, i4 + 1, i7);
    }

    /* JADX INFO: renamed from: o */
    public final Object[] m1834o(int i4, Object[] objArr, Object[] objArr2) {
        Object[] objArrCopyOf;
        int iM902A = AbstractC0388i.m902A(mo1002b() - 1, i4);
        if (objArr != null) {
            objArrCopyOf = Arrays.copyOf(objArr, 32);
            AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
        } else {
            objArrCopyOf = new Object[32];
        }
        if (i4 == 5) {
            objArrCopyOf[iM902A] = objArr2;
            return objArrCopyOf;
        }
        objArrCopyOf[iM902A] = m1834o(i4 - 5, (Object[]) objArrCopyOf[iM902A], objArr2);
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: p */
    public final Object[] m1835p(Object[] objArr, int i4, int i5, C1008e c1008e) {
        Object[] objArrCopyOf;
        int iM902A = AbstractC0388i.m902A(i5, i4);
        if (i4 == 0) {
            if (iM902A == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
            }
            AbstractC2348k.m4533o0(objArr, objArrCopyOf, iM902A, iM902A + 1, 32);
            objArrCopyOf[31] = c1008e.f3818i;
            c1008e.f3818i = objArr[iM902A];
            return objArrCopyOf;
        }
        int iM902A2 = objArr[31] == null ? AbstractC0388i.m902A(m1837r() - 1, i4) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        AbstractC3284h.m5897d(objArrCopyOf2, "copyOf(this, newSize)");
        int i6 = i4 - 5;
        int i7 = iM902A + 1;
        if (i7 <= iM902A2) {
            while (true) {
                Object obj = objArrCopyOf2[iM902A2];
                AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrCopyOf2[iM902A2] = m1835p((Object[]) obj, i6, 0, c1008e);
                if (iM902A2 == i7) {
                    break;
                }
                iM902A2--;
            }
        }
        Object obj2 = objArrCopyOf2[iM902A];
        AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iM902A] = m1835p((Object[]) obj2, i6, i5, c1008e);
        return objArrCopyOf2;
    }

    /* JADX INFO: renamed from: q */
    public final AbstractC1006c m1836q(Object[] objArr, int i4, int i5, int i6) {
        int i7 = this.f3821k - i4;
        if (i7 != 1) {
            Object[] objArr2 = this.f3820j;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
            int i8 = i7 - 1;
            if (i6 < i8) {
                AbstractC2348k.m4533o0(objArr2, objArrCopyOf, i6, i6 + 1, i7);
            }
            objArrCopyOf[i8] = null;
            return new C1009f(objArr, objArrCopyOf, (i4 + i7) - 1, i5);
        }
        if (i5 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                AbstractC3284h.m5897d(objArr, "copyOf(this, newSize)");
            }
            return new C1013j(objArr);
        }
        C1008e c1008e = new C1008e(null);
        Object[] objArrM1830m = m1830m(objArr, i5, i4 - 1, c1008e);
        AbstractC3284h.m5895b(objArrM1830m);
        Object obj = c1008e.f3818i;
        AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr3 = (Object[]) obj;
        if (objArrM1830m[1] != null) {
            return new C1009f(objArrM1830m, objArr3, i4, i5);
        }
        Object obj2 = objArrM1830m[0];
        AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return new C1009f((Object[]) obj2, objArr3, i4, i5 - 5);
    }

    /* JADX INFO: renamed from: r */
    public final int m1837r() {
        return (this.f3821k - 1) & (-32);
    }
}
