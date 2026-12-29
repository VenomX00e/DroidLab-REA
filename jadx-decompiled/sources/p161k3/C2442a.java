package p161k3;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p005B.AbstractC0025a;
import p079R.C1306x;
import p156j3.AbstractC2344g;
import p156j3.AbstractC2348k;
import p167m.C2528a;
import p183p2.AbstractC2686a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: k3.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2442a extends AbstractC2344g implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: i */
    public Object[] f8462i;

    /* JADX INFO: renamed from: j */
    public final int f8463j;

    /* JADX INFO: renamed from: k */
    public int f8464k;

    /* JADX INFO: renamed from: l */
    public final C2442a f8465l;

    /* JADX INFO: renamed from: m */
    public final C2443b f8466m;

    public C2442a(Object[] objArr, int i4, int i5, C2442a c2442a, C2443b c2443b) {
        AbstractC3284h.m5898e(objArr, "backing");
        AbstractC3284h.m5898e(c2443b, "root");
        this.f8462i = objArr;
        this.f8463j = i4;
        this.f8464k = i5;
        this.f8465l = c2442a;
        this.f8466m = c2443b;
        ((AbstractList) this).modCount = ((AbstractList) c2443b).modCount;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m4782i();
        m4781h();
        m4780g(this.f8463j + this.f8464k, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        AbstractC3284h.m5898e(collection, "elements");
        m4782i();
        m4781h();
        int size = collection.size();
        m4779f(this.f8463j + this.f8464k, collection, size);
        return size > 0;
    }

    @Override // p156j3.AbstractC2344g
    /* JADX INFO: renamed from: b */
    public final int mo1846b() {
        m4781h();
        return this.f8464k;
    }

    @Override // p156j3.AbstractC2344g
    /* JADX INFO: renamed from: c */
    public final Object mo1847c(int i4) {
        m4782i();
        m4781h();
        int i5 = this.f8464k;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, i5, "index: ", ", size: "));
        }
        return m4783j(this.f8463j + i4);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m4782i();
        m4781h();
        m4784k(this.f8463j, this.f8464k);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        m4781h();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f8462i;
            int i4 = this.f8464k;
            if (i4 == list.size()) {
                for (int i5 = 0; i5 < i4; i5++) {
                    if (AbstractC3284h.m5894a(objArr[this.f8463j + i5], list.get(i5))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m4779f(int i4, Collection collection, int i5) {
        ((AbstractList) this).modCount++;
        C2443b c2443b = this.f8466m;
        C2442a c2442a = this.f8465l;
        if (c2442a != null) {
            c2442a.m4779f(i4, collection, i5);
        } else {
            C2443b c2443b2 = C2443b.f8467l;
            c2443b.m4787f(i4, collection, i5);
        }
        this.f8462i = c2443b.f8468i;
        this.f8464k += i5;
    }

    /* JADX INFO: renamed from: g */
    public final void m4780g(int i4, Object obj) {
        ((AbstractList) this).modCount++;
        C2443b c2443b = this.f8466m;
        C2442a c2442a = this.f8465l;
        if (c2442a != null) {
            c2442a.m4780g(i4, obj);
        } else {
            C2443b c2443b2 = C2443b.f8467l;
            c2443b.m4788g(i4, obj);
        }
        this.f8462i = c2443b.f8468i;
        this.f8464k++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        m4781h();
        int i5 = this.f8464k;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, i5, "index: ", ", size: "));
        }
        return this.f8462i[this.f8463j + i4];
    }

    /* JADX INFO: renamed from: h */
    public final void m4781h() {
        if (((AbstractList) this.f8466m).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        m4781h();
        Object[] objArr = this.f8462i;
        int i4 = this.f8464k;
        int iHashCode = 1;
        for (int i5 = 0; i5 < i4; i5++) {
            Object obj = objArr[this.f8463j + i5];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final void m4782i() {
        if (this.f8466m.f8470k) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        m4781h();
        for (int i4 = 0; i4 < this.f8464k; i4++) {
            if (AbstractC3284h.m5894a(this.f8462i[this.f8463j + i4], obj)) {
                return i4;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        m4781h();
        return this.f8464k == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: j */
    public final Object m4783j(int i4) {
        Object objM4791j;
        ((AbstractList) this).modCount++;
        C2442a c2442a = this.f8465l;
        if (c2442a != null) {
            objM4791j = c2442a.m4783j(i4);
        } else {
            C2443b c2443b = C2443b.f8467l;
            objM4791j = this.f8466m.m4791j(i4);
        }
        this.f8464k--;
        return objM4791j;
    }

    /* JADX INFO: renamed from: k */
    public final void m4784k(int i4, int i5) {
        if (i5 > 0) {
            ((AbstractList) this).modCount++;
        }
        C2442a c2442a = this.f8465l;
        if (c2442a != null) {
            c2442a.m4784k(i4, i5);
        } else {
            C2443b c2443b = C2443b.f8467l;
            this.f8466m.m4792k(i4, i5);
        }
        this.f8464k -= i5;
    }

    /* JADX INFO: renamed from: l */
    public final int m4785l(int i4, int i5, Collection collection, boolean z4) {
        int iM4793l;
        C2442a c2442a = this.f8465l;
        if (c2442a != null) {
            iM4793l = c2442a.m4785l(i4, i5, collection, z4);
        } else {
            C2443b c2443b = C2443b.f8467l;
            iM4793l = this.f8466m.m4793l(i4, i5, collection, z4);
        }
        if (iM4793l > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f8464k -= iM4793l;
        return iM4793l;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        m4781h();
        for (int i4 = this.f8464k - 1; i4 >= 0; i4--) {
            if (AbstractC3284h.m5894a(this.f8462i[this.f8463j + i4], obj)) {
                return i4;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m4782i();
        m4781h();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            mo1847c(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        AbstractC3284h.m5898e(collection, "elements");
        m4782i();
        m4781h();
        return m4785l(this.f8463j, this.f8464k, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        AbstractC3284h.m5898e(collection, "elements");
        m4782i();
        m4781h();
        return m4785l(this.f8463j, this.f8464k, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        m4782i();
        m4781h();
        int i5 = this.f8464k;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, i5, "index: ", ", size: "));
        }
        Object[] objArr = this.f8462i;
        int i6 = this.f8463j;
        Object obj2 = objArr[i6 + i4];
        objArr[i6 + i4] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i4, int i5) {
        AbstractC2686a.m5196k(i4, i5, this.f8464k);
        return new C2442a(this.f8462i, this.f8463j + i4, i5 - i4, this, this.f8466m);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        AbstractC3284h.m5898e(objArr, "array");
        m4781h();
        int length = objArr.length;
        int i4 = this.f8464k;
        int i5 = this.f8463j;
        if (length < i4) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f8462i, i5, i4 + i5, objArr.getClass());
            AbstractC3284h.m5897d(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        AbstractC2348k.m4533o0(this.f8462i, objArr, 0, i5, i4 + i5);
        int i6 = this.f8464k;
        if (i6 < objArr.length) {
            objArr[i6] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        m4781h();
        return C2528a.m4935d(this.f8462i, this.f8463j, this.f8464k, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i4) {
        m4781h();
        int i5 = this.f8464k;
        if (i4 < 0 || i4 > i5) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, i5, "index: ", ", size: "));
        }
        return new C1306x(this, i4);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        m4782i();
        m4781h();
        int i5 = this.f8464k;
        if (i4 >= 0 && i4 <= i5) {
            m4780g(this.f8463j + i4, obj);
            return;
        }
        throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, i5, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i4, Collection collection) {
        AbstractC3284h.m5898e(collection, "elements");
        m4782i();
        m4781h();
        int i5 = this.f8464k;
        if (i4 >= 0 && i4 <= i5) {
            int size = collection.size();
            m4779f(this.f8463j + i4, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, i5, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        m4781h();
        Object[] objArr = this.f8462i;
        int i4 = this.f8464k;
        int i5 = this.f8463j;
        return AbstractC2348k.m4536r0(objArr, i5, i4 + i5);
    }
}
