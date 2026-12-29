package p054L;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import p019D3.AbstractC0388i;
import p035H.C0713d;
import p066O.C1120b;
import p080R0.AbstractC1312d;
import p156j3.AbstractC2344g;
import p156j3.AbstractC2348k;
import p156j3.C2339b;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p221x3.InterfaceC3341b;

/* JADX INFO: renamed from: L.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1010g extends AbstractC2344g implements Collection, InterfaceC3341b {

    /* JADX INFO: renamed from: i */
    public AbstractC1006c f3823i;

    /* JADX INFO: renamed from: j */
    public Object[] f3824j;

    /* JADX INFO: renamed from: k */
    public Object[] f3825k;

    /* JADX INFO: renamed from: l */
    public int f3826l;

    /* JADX INFO: renamed from: m */
    public C1120b f3827m = new C1120b();

    /* JADX INFO: renamed from: n */
    public Object[] f3828n;

    /* JADX INFO: renamed from: o */
    public Object[] f3829o;

    /* JADX INFO: renamed from: p */
    public int f3830p;

    public C1010g(AbstractC1006c abstractC1006c, Object[] objArr, Object[] objArr2, int i4) {
        this.f3823i = abstractC1006c;
        this.f3824j = objArr;
        this.f3825k = objArr2;
        this.f3826l = i4;
        this.f3828n = objArr;
        this.f3829o = objArr2;
        this.f3830p = abstractC1006c.mo1002b();
    }

    /* JADX INFO: renamed from: f */
    public static void m1838f(Object[] objArr, int i4, Iterator it) {
        while (i4 < 32 && it.hasNext()) {
            objArr[i4] = it.next();
            i4++;
        }
    }

    /* JADX INFO: renamed from: A */
    public final boolean m1839A(InterfaceC3204c interfaceC3204c) {
        Object[] objArrM1862t;
        int i4;
        InterfaceC3204c interfaceC3204c2 = interfaceC3204c;
        int iM1845G = m1845G();
        Object[] objArrM1859q = null;
        C1008e c1008e = new C1008e(null);
        boolean z4 = false;
        if (this.f3828n != null) {
            AbstractC1004a abstractC1004aM1854l = m1854l(0);
            int iM1867y = 32;
            while (iM1867y == 32 && abstractC1004aM1854l.hasNext()) {
                iM1867y = m1867y(interfaceC3204c2, (Object[]) abstractC1004aM1854l.next(), 32, c1008e);
            }
            if (iM1867y == 32) {
                int iM1868z = m1868z(interfaceC3204c2, iM1845G, c1008e);
                if (iM1868z == 0) {
                    m1861s(this.f3828n, this.f3830p, this.f3826l);
                }
                if (iM1868z != iM1845G) {
                }
            } else {
                int i5 = (abstractC1004aM1854l.f3812i - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iM1866x = iM1867y;
                while (abstractC1004aM1854l.hasNext()) {
                    iM1866x = m1866x(interfaceC3204c2, (Object[]) abstractC1004aM1854l.next(), 32, iM1866x, c1008e, arrayList2, arrayList);
                    interfaceC3204c2 = interfaceC3204c;
                }
                int iM1866x2 = m1866x(interfaceC3204c, this.f3829o, iM1845G, iM1866x, c1008e, arrayList2, arrayList);
                Object obj = c1008e.f3818i;
                AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iM1866x2, 32, (Object) null);
                if (arrayList.isEmpty()) {
                    objArrM1862t = this.f3828n;
                    AbstractC3284h.m5895b(objArrM1862t);
                } else {
                    objArrM1862t = m1862t(this.f3828n, i5, this.f3826l, arrayList.iterator());
                }
                int size = i5 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    C0713d.m1377O("invalid size");
                    throw null;
                }
                if (size == 0) {
                    this.f3826l = 0;
                } else {
                    int i6 = size - 1;
                    while (true) {
                        i4 = this.f3826l;
                        if ((i6 >> i4) != 0) {
                            break;
                        }
                        this.f3826l = i4 - 5;
                        Object[] objArr2 = objArrM1862t[0];
                        AbstractC3284h.m5896c(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                        objArrM1862t = objArr2;
                    }
                    objArrM1859q = m1859q(objArrM1862t, i6, i4);
                }
                this.f3828n = objArrM1859q;
                this.f3829o = objArr;
                this.f3830p = size + iM1866x2;
            }
            z4 = true;
        } else if (m1868z(interfaceC3204c2, iM1845G, c1008e) != iM1845G) {
            z4 = true;
        }
        if (z4) {
            ((AbstractList) this).modCount++;
        }
        return z4;
    }

    /* JADX INFO: renamed from: B */
    public final Object[] m1840B(Object[] objArr, int i4, int i5, C1008e c1008e) {
        int iM902A = AbstractC0388i.m902A(i5, i4);
        if (i4 == 0) {
            Object obj = objArr[iM902A];
            Object[] objArrM1855m = m1855m(objArr);
            AbstractC2348k.m4533o0(objArr, objArrM1855m, iM902A, iM902A + 1, 32);
            objArrM1855m[31] = c1008e.f3818i;
            c1008e.f3818i = obj;
            return objArrM1855m;
        }
        int iM902A2 = objArr[31] == null ? AbstractC0388i.m902A(m1842D() - 1, i4) : 31;
        Object[] objArrM1855m2 = m1855m(objArr);
        int i6 = i4 - 5;
        int i7 = iM902A + 1;
        if (i7 <= iM902A2) {
            while (true) {
                Object obj2 = objArrM1855m2[iM902A2];
                AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrM1855m2[iM902A2] = m1840B((Object[]) obj2, i6, 0, c1008e);
                if (iM902A2 == i7) {
                    break;
                }
                iM902A2--;
            }
        }
        Object obj3 = objArrM1855m2[iM902A];
        AbstractC3284h.m5896c(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrM1855m2[iM902A] = m1840B((Object[]) obj3, i6, i5, c1008e);
        return objArrM1855m2;
    }

    /* JADX INFO: renamed from: C */
    public final Object m1841C(Object[] objArr, int i4, int i5, int i6) {
        int i7 = this.f3830p - i4;
        if (i7 == 1) {
            Object obj = this.f3829o[0];
            m1861s(objArr, i4, i5);
            return obj;
        }
        Object[] objArr2 = this.f3829o;
        Object obj2 = objArr2[i6];
        Object[] objArrM1855m = m1855m(objArr2);
        AbstractC2348k.m4533o0(objArr2, objArrM1855m, i6, i6 + 1, i7);
        objArrM1855m[i7 - 1] = null;
        this.f3828n = objArr;
        this.f3829o = objArrM1855m;
        this.f3830p = (i4 + i7) - 1;
        this.f3826l = i5;
        return obj2;
    }

    /* JADX INFO: renamed from: D */
    public final int m1842D() {
        int i4 = this.f3830p;
        if (i4 <= 32) {
            return 0;
        }
        return (i4 - 1) & (-32);
    }

    /* JADX INFO: renamed from: E */
    public final Object[] m1843E(Object[] objArr, int i4, int i5, Object obj, C1008e c1008e) {
        int iM902A = AbstractC0388i.m902A(i5, i4);
        Object[] objArrM1855m = m1855m(objArr);
        if (i4 != 0) {
            Object obj2 = objArrM1855m[iM902A];
            AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrM1855m[iM902A] = m1843E((Object[]) obj2, i4 - 5, i5, obj, c1008e);
            return objArrM1855m;
        }
        if (objArrM1855m != objArr) {
            ((AbstractList) this).modCount++;
        }
        c1008e.f3818i = objArrM1855m[iM902A];
        objArrM1855m[iM902A] = obj;
        return objArrM1855m;
    }

    /* JADX INFO: renamed from: F */
    public final void m1844F(Collection collection, int i4, Object[] objArr, int i5, Object[][] objArr2, int i6, Object[] objArr3) {
        Object[] objArrM1857o;
        if (i6 < 1) {
            C0713d.m1377O("requires at least one nullBuffer");
            throw null;
        }
        Object[] objArrM1855m = m1855m(objArr);
        objArr2[0] = objArrM1855m;
        int i7 = i4 & 31;
        int size = ((collection.size() + i4) - 1) & 31;
        int i8 = (i5 - i7) + size;
        if (i8 < 32) {
            AbstractC2348k.m4533o0(objArrM1855m, objArr3, size + 1, i7, i5);
        } else {
            int i9 = i8 - 31;
            if (i6 == 1) {
                objArrM1857o = objArrM1855m;
            } else {
                objArrM1857o = m1857o();
                i6--;
                objArr2[i6] = objArrM1857o;
            }
            int i10 = i5 - i9;
            AbstractC2348k.m4533o0(objArrM1855m, objArr3, 0, i10, i5);
            AbstractC2348k.m4533o0(objArrM1855m, objArrM1857o, size + 1, i7, i10);
            objArr3 = objArrM1857o;
        }
        Iterator it = collection.iterator();
        m1838f(objArrM1855m, i7, it);
        for (int i11 = 1; i11 < i6; i11++) {
            Object[] objArrM1857o2 = m1857o();
            m1838f(objArrM1857o2, 0, it);
            objArr2[i11] = objArrM1857o2;
        }
        m1838f(objArr3, 0, it);
    }

    /* JADX INFO: renamed from: G */
    public final int m1845G() {
        int i4 = this.f3830p;
        return i4 <= 32 ? i4 : i4 - ((i4 - 1) & (-32));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        AbstractC1312d.m2380h(i4, mo1846b());
        if (i4 == mo1846b()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iM1842D = m1842D();
        if (i4 >= iM1842D) {
            m1852j(i4 - iM1842D, obj, this.f3828n);
            return;
        }
        C1008e c1008e = new C1008e(null);
        Object[] objArr = this.f3828n;
        AbstractC3284h.m5895b(objArr);
        m1852j(0, c1008e.f3818i, m1851i(objArr, this.f3826l, i4, obj, c1008e));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i4, Collection collection) {
        Collection collection2;
        C1010g c1010g;
        Object[] objArrM1857o;
        AbstractC1312d.m2380h(i4, this.f3830p);
        if (i4 == this.f3830p) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i5 = (i4 >> 5) << 5;
        int size = ((collection.size() + (this.f3830p - i5)) - 1) / 32;
        if (size == 0) {
            int i6 = i4 & 31;
            int size2 = ((collection.size() + i4) - 1) & 31;
            Object[] objArr = this.f3829o;
            Object[] objArrM1855m = m1855m(objArr);
            AbstractC2348k.m4533o0(objArr, objArrM1855m, size2 + 1, i6, m1845G());
            m1838f(objArrM1855m, i6, collection.iterator());
            this.f3829o = objArrM1855m;
            this.f3830p = collection.size() + this.f3830p;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iM1845G = m1845G();
        int size3 = collection.size() + this.f3830p;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i4 >= m1842D()) {
            objArrM1857o = m1857o();
            collection2 = collection;
            m1844F(collection2, i4, this.f3829o, iM1845G, objArr2, size, objArrM1857o);
            c1010g = this;
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            c1010g = this;
            if (size3 > iM1845G) {
                int i7 = size3 - iM1845G;
                Object[] objArrM1856n = m1856n(i7, c1010g.f3829o);
                c1010g.m1850h(collection2, i4, i7, objArr2, size, objArrM1856n);
                objArr2 = objArr2;
                objArrM1857o = objArrM1856n;
            } else {
                Object[] objArr3 = c1010g.f3829o;
                objArrM1857o = m1857o();
                int i8 = iM1845G - size3;
                AbstractC2348k.m4533o0(objArr3, objArrM1857o, 0, i8, iM1845G);
                int i9 = 32 - i8;
                Object[] objArrM1856n2 = m1856n(i9, c1010g.f3829o);
                int i10 = size - 1;
                objArr2[i10] = objArrM1856n2;
                c1010g.m1850h(collection2, i4, i9, objArr2, i10, objArrM1856n2);
                collection2 = collection2;
            }
        }
        c1010g.f3828n = m1863u(c1010g.f3828n, i5, objArr2);
        c1010g.f3829o = objArrM1857o;
        c1010g.f3830p = collection2.size() + c1010g.f3830p;
        return true;
    }

    @Override // p156j3.AbstractC2344g
    /* JADX INFO: renamed from: b */
    public final int mo1846b() {
        return this.f3830p;
    }

    @Override // p156j3.AbstractC2344g
    /* JADX INFO: renamed from: c */
    public final Object mo1847c(int i4) {
        AbstractC1312d.m2379g(i4, mo1846b());
        ((AbstractList) this).modCount++;
        int iM1842D = m1842D();
        if (i4 >= iM1842D) {
            return m1841C(this.f3828n, iM1842D, this.f3826l, i4 - iM1842D);
        }
        C1008e c1008e = new C1008e(this.f3829o[0]);
        Object[] objArr = this.f3828n;
        AbstractC3284h.m5895b(objArr);
        m1841C(m1840B(objArr, this.f3826l, i4, c1008e), iM1842D, this.f3826l, 0);
        return c1008e.f3818i;
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC1006c m1848d() {
        AbstractC1006c c1009f;
        Object[] objArr = this.f3828n;
        if (objArr == this.f3824j && this.f3829o == this.f3825k) {
            c1009f = this.f3823i;
        } else {
            this.f3827m = new C1120b();
            this.f3824j = objArr;
            Object[] objArr2 = this.f3829o;
            this.f3825k = objArr2;
            if (objArr != null) {
                c1009f = new C1009f(objArr, objArr2, this.f3830p, this.f3826l);
            } else if (objArr2.length == 0) {
                c1009f = C1013j.f3837j;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr2, this.f3830p);
                AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
                c1009f = new C1013j(objArrCopyOf);
            }
        }
        this.f3823i = c1009f;
        return c1009f;
    }

    /* JADX INFO: renamed from: g */
    public final int m1849g() {
        return ((AbstractList) this).modCount;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        Object[] objArr;
        AbstractC1312d.m2379g(i4, mo1846b());
        if (m1842D() <= i4) {
            objArr = this.f3829o;
        } else {
            objArr = this.f3828n;
            AbstractC3284h.m5895b(objArr);
            for (int i5 = this.f3826l; i5 > 0; i5 -= 5) {
                Object obj = objArr[AbstractC0388i.m902A(i4, i5)];
                AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return objArr[i4 & 31];
    }

    /* JADX INFO: renamed from: h */
    public final void m1850h(Collection collection, int i4, int i5, Object[][] objArr, int i6, Object[] objArr2) {
        if (this.f3828n == null) {
            throw new IllegalStateException("root is null");
        }
        int i7 = i4 >> 5;
        AbstractC1004a abstractC1004aM1854l = m1854l(m1842D() >> 5);
        int i8 = i6;
        Object[] objArrM1856n = objArr2;
        while (abstractC1004aM1854l.f3812i - 1 != i7) {
            Object[] objArr3 = (Object[]) abstractC1004aM1854l.previous();
            AbstractC2348k.m4533o0(objArr3, objArrM1856n, 0, 32 - i5, 32);
            objArrM1856n = m1856n(i5, objArr3);
            i8--;
            objArr[i8] = objArrM1856n;
        }
        Object[] objArr4 = (Object[]) abstractC1004aM1854l.previous();
        int iM1842D = i6 - (((m1842D() >> 5) - 1) - i7);
        if (iM1842D < i6) {
            objArr2 = objArr[iM1842D];
            AbstractC3284h.m5895b(objArr2);
        }
        m1844F(collection, i4, objArr4, 32, objArr, iM1842D, objArr2);
    }

    /* JADX INFO: renamed from: i */
    public final Object[] m1851i(Object[] objArr, int i4, int i5, Object obj, C1008e c1008e) {
        Object obj2;
        int iM902A = AbstractC0388i.m902A(i5, i4);
        if (i4 == 0) {
            c1008e.f3818i = objArr[31];
            Object[] objArrM1855m = m1855m(objArr);
            AbstractC2348k.m4533o0(objArr, objArrM1855m, iM902A + 1, iM902A, 31);
            objArrM1855m[iM902A] = obj;
            return objArrM1855m;
        }
        Object[] objArrM1855m2 = m1855m(objArr);
        int i6 = i4 - 5;
        Object obj3 = objArrM1855m2[iM902A];
        AbstractC3284h.m5896c(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrM1855m2[iM902A] = m1851i((Object[]) obj3, i6, i5, obj, c1008e);
        while (true) {
            iM902A++;
            if (iM902A >= 32 || (obj2 = objArrM1855m2[iM902A]) == null) {
                break;
            }
            objArrM1855m2[iM902A] = m1851i((Object[]) obj2, i6, 0, c1008e.f3818i, c1008e);
        }
        return objArrM1855m2;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: j */
    public final void m1852j(int i4, Object obj, Object[] objArr) {
        int iM1845G = m1845G();
        Object[] objArrM1855m = m1855m(this.f3829o);
        if (iM1845G < 32) {
            AbstractC2348k.m4533o0(this.f3829o, objArrM1855m, i4 + 1, i4, iM1845G);
            objArrM1855m[i4] = obj;
            this.f3828n = objArr;
            this.f3829o = objArrM1855m;
            this.f3830p++;
            return;
        }
        Object[] objArr2 = this.f3829o;
        Object obj2 = objArr2[31];
        AbstractC2348k.m4533o0(objArr2, objArrM1855m, i4 + 1, i4, 31);
        objArrM1855m[i4] = obj;
        m1864v(objArr, objArrM1855m, m1858p(obj2));
    }

    /* JADX INFO: renamed from: k */
    public final boolean m1853k(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f3827m;
    }

    /* JADX INFO: renamed from: l */
    public final AbstractC1004a m1854l(int i4) {
        Object[] objArr = this.f3828n;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root");
        }
        int iM1842D = m1842D() >> 5;
        AbstractC1312d.m2380h(i4, iM1842D);
        int i5 = this.f3826l;
        return i5 == 0 ? new C1007d(i4, objArr) : new C1014k(objArr, i4, iM1842D, i5 / 5);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i4) {
        AbstractC1312d.m2380h(i4, this.f3830p);
        return new C1012i(this, i4);
    }

    /* JADX INFO: renamed from: m */
    public final Object[] m1855m(Object[] objArr) {
        if (objArr == null) {
            return m1857o();
        }
        if (m1853k(objArr)) {
            return objArr;
        }
        Object[] objArrM1857o = m1857o();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        AbstractC2348k.m4535q0(objArr, objArrM1857o, 0, length, 6);
        return objArrM1857o;
    }

    /* JADX INFO: renamed from: n */
    public final Object[] m1856n(int i4, Object[] objArr) {
        if (m1853k(objArr)) {
            AbstractC2348k.m4533o0(objArr, objArr, i4, 0, 32 - i4);
            return objArr;
        }
        Object[] objArrM1857o = m1857o();
        AbstractC2348k.m4533o0(objArr, objArrM1857o, i4, 0, 32 - i4);
        return objArrM1857o;
    }

    /* JADX INFO: renamed from: o */
    public final Object[] m1857o() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f3827m;
        return objArr;
    }

    /* JADX INFO: renamed from: p */
    public final Object[] m1858p(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f3827m;
        return objArr;
    }

    /* JADX INFO: renamed from: q */
    public final Object[] m1859q(Object[] objArr, int i4, int i5) {
        if (i5 < 0) {
            C0713d.m1377O("shift should be positive");
            throw null;
        }
        if (i5 == 0) {
            return objArr;
        }
        int iM902A = AbstractC0388i.m902A(i4, i5);
        Object obj = objArr[iM902A];
        AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objM1859q = m1859q((Object[]) obj, i4, i5 - 5);
        if (iM902A < 31) {
            int i6 = iM902A + 1;
            if (objArr[i6] != null) {
                if (m1853k(objArr)) {
                    Arrays.fill(objArr, i6, 32, (Object) null);
                }
                Object[] objArrM1857o = m1857o();
                AbstractC2348k.m4533o0(objArr, objArrM1857o, 0, 0, i6);
                objArr = objArrM1857o;
            }
        }
        if (objM1859q == objArr[iM902A]) {
            return objArr;
        }
        Object[] objArrM1855m = m1855m(objArr);
        objArrM1855m[iM902A] = objM1859q;
        return objArrM1855m;
    }

    /* JADX INFO: renamed from: r */
    public final Object[] m1860r(Object[] objArr, int i4, int i5, C1008e c1008e) {
        Object[] objArrM1860r;
        int iM902A = AbstractC0388i.m902A(i5 - 1, i4);
        if (i4 == 5) {
            c1008e.f3818i = objArr[iM902A];
            objArrM1860r = null;
        } else {
            Object obj = objArr[iM902A];
            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrM1860r = m1860r((Object[]) obj, i4 - 5, i5, c1008e);
        }
        if (objArrM1860r == null && iM902A == 0) {
            return null;
        }
        Object[] objArrM1855m = m1855m(objArr);
        objArrM1855m[iM902A] = objArrM1860r;
        return objArrM1855m;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return m1839A(new C1005b(1, collection));
    }

    /* JADX INFO: renamed from: s */
    public final void m1861s(Object[] objArr, int i4, int i5) {
        if (i5 == 0) {
            this.f3828n = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f3829o = objArr;
            this.f3830p = i4;
            this.f3826l = i5;
            return;
        }
        C1008e c1008e = new C1008e(null);
        AbstractC3284h.m5895b(objArr);
        Object[] objArrM1860r = m1860r(objArr, i5, i4, c1008e);
        AbstractC3284h.m5895b(objArrM1860r);
        Object obj = c1008e.f3818i;
        AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.f3829o = (Object[]) obj;
        this.f3830p = i4;
        if (objArrM1860r[1] == null) {
            this.f3828n = (Object[]) objArrM1860r[0];
            this.f3826l = i5 - 5;
        } else {
            this.f3828n = objArrM1860r;
            this.f3826l = i5;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        AbstractC1312d.m2379g(i4, mo1846b());
        if (m1842D() > i4) {
            C1008e c1008e = new C1008e(null);
            Object[] objArr = this.f3828n;
            AbstractC3284h.m5895b(objArr);
            this.f3828n = m1843E(objArr, this.f3826l, i4, obj, c1008e);
            return c1008e.f3818i;
        }
        Object[] objArrM1855m = m1855m(this.f3829o);
        if (objArrM1855m != this.f3829o) {
            ((AbstractList) this).modCount++;
        }
        int i5 = i4 & 31;
        Object obj2 = objArrM1855m[i5];
        objArrM1855m[i5] = obj;
        this.f3829o = objArrM1855m;
        return obj2;
    }

    /* JADX INFO: renamed from: t */
    public final Object[] m1862t(Object[] objArr, int i4, int i5, Iterator it) {
        if (!it.hasNext()) {
            C0713d.m1377O("invalid buffersIterator");
            throw null;
        }
        if (!(i5 >= 0)) {
            C0713d.m1377O("negative shift");
            throw null;
        }
        if (i5 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrM1855m = m1855m(objArr);
        int iM902A = AbstractC0388i.m902A(i4, i5);
        int i6 = i5 - 5;
        objArrM1855m[iM902A] = m1862t((Object[]) objArrM1855m[iM902A], i4, i6, it);
        while (true) {
            iM902A++;
            if (iM902A >= 32 || !it.hasNext()) {
                break;
            }
            objArrM1855m[iM902A] = m1862t((Object[]) objArrM1855m[iM902A], 0, i6, it);
        }
        return objArrM1855m;
    }

    /* JADX INFO: renamed from: u */
    public final Object[] m1863u(Object[] objArr, int i4, Object[][] objArr2) {
        C2339b c2339b = new C2339b(1, objArr2);
        int i5 = i4 >> 5;
        int i6 = this.f3826l;
        Object[] objArrM1862t = i5 < (1 << i6) ? m1862t(objArr, i4, i6, c2339b) : m1855m(objArr);
        while (c2339b.hasNext()) {
            this.f3826l += 5;
            objArrM1862t = m1858p(objArrM1862t);
            int i7 = this.f3826l;
            m1862t(objArrM1862t, 1 << i7, i7, c2339b);
        }
        return objArrM1862t;
    }

    /* JADX INFO: renamed from: v */
    public final void m1864v(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i4 = this.f3830p;
        int i5 = i4 >> 5;
        int i6 = this.f3826l;
        if (i5 > (1 << i6)) {
            this.f3828n = m1865w(this.f3826l + 5, m1858p(objArr), objArr2);
            this.f3829o = objArr3;
            this.f3826l += 5;
            this.f3830p++;
            return;
        }
        if (objArr == null) {
            this.f3828n = objArr2;
            this.f3829o = objArr3;
            this.f3830p = i4 + 1;
        } else {
            this.f3828n = m1865w(i6, objArr, objArr2);
            this.f3829o = objArr3;
            this.f3830p++;
        }
    }

    /* JADX INFO: renamed from: w */
    public final Object[] m1865w(int i4, Object[] objArr, Object[] objArr2) {
        int iM902A = AbstractC0388i.m902A(mo1846b() - 1, i4);
        Object[] objArrM1855m = m1855m(objArr);
        if (i4 == 5) {
            objArrM1855m[iM902A] = objArr2;
            return objArrM1855m;
        }
        objArrM1855m[iM902A] = m1865w(i4 - 5, (Object[]) objArrM1855m[iM902A], objArr2);
        return objArrM1855m;
    }

    /* JADX INFO: renamed from: x */
    public final int m1866x(InterfaceC3204c interfaceC3204c, Object[] objArr, int i4, int i5, C1008e c1008e, ArrayList arrayList, ArrayList arrayList2) {
        if (m1853k(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = c1008e.f3818i;
        AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrM1857o = objArr2;
        for (int i6 = 0; i6 < i4; i6++) {
            Object obj2 = objArr[i6];
            if (!((Boolean) interfaceC3204c.mo64h(obj2)).booleanValue()) {
                if (i5 == 32) {
                    objArrM1857o = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : m1857o();
                    i5 = 0;
                }
                objArrM1857o[i5] = obj2;
                i5++;
            }
        }
        c1008e.f3818i = objArrM1857o;
        if (objArr2 != objArrM1857o) {
            arrayList2.add(objArr2);
        }
        return i5;
    }

    /* JADX INFO: renamed from: y */
    public final int m1867y(InterfaceC3204c interfaceC3204c, Object[] objArr, int i4, C1008e c1008e) {
        Object[] objArrM1855m = objArr;
        int i5 = i4;
        boolean z4 = false;
        for (int i6 = 0; i6 < i4; i6++) {
            Object obj = objArr[i6];
            if (((Boolean) interfaceC3204c.mo64h(obj)).booleanValue()) {
                if (!z4) {
                    objArrM1855m = m1855m(objArr);
                    z4 = true;
                    i5 = i6;
                }
            } else if (z4) {
                objArrM1855m[i5] = obj;
                i5++;
            }
        }
        c1008e.f3818i = objArrM1855m;
        return i5;
    }

    /* JADX INFO: renamed from: z */
    public final int m1868z(InterfaceC3204c interfaceC3204c, int i4, C1008e c1008e) {
        int iM1867y = m1867y(interfaceC3204c, this.f3829o, i4, c1008e);
        if (iM1867y == i4) {
            return i4;
        }
        Object obj = c1008e.f3818i;
        AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iM1867y, i4, (Object) null);
        this.f3829o = objArr;
        this.f3830p -= i4 - iM1867y;
        return iM1867y;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iM1845G = m1845G();
        if (iM1845G < 32) {
            Object[] objArrM1855m = m1855m(this.f3829o);
            objArrM1855m[iM1845G] = obj;
            this.f3829o = objArrM1855m;
            this.f3830p = mo1846b() + 1;
        } else {
            m1864v(this.f3828n, this.f3829o, m1858p(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iM1845G = m1845G();
        Iterator it = collection.iterator();
        if (32 - iM1845G >= collection.size()) {
            Object[] objArrM1855m = m1855m(this.f3829o);
            m1838f(objArrM1855m, iM1845G, it);
            this.f3829o = objArrM1855m;
            this.f3830p = collection.size() + this.f3830p;
            return true;
        }
        int size = ((collection.size() + iM1845G) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] objArrM1855m2 = m1855m(this.f3829o);
        m1838f(objArrM1855m2, iM1845G, it);
        objArr[0] = objArrM1855m2;
        for (int i4 = 1; i4 < size; i4++) {
            Object[] objArrM1857o = m1857o();
            m1838f(objArrM1857o, 0, it);
            objArr[i4] = objArrM1857o;
        }
        this.f3828n = m1863u(this.f3828n, m1842D(), objArr);
        Object[] objArrM1857o2 = m1857o();
        m1838f(objArrM1857o2, 0, it);
        this.f3829o = objArrM1857o2;
        this.f3830p = collection.size() + this.f3830p;
        return true;
    }
}
