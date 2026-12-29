package p161k3;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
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

/* JADX INFO: renamed from: k3.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2443b extends AbstractC2344g implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: l */
    public static final C2443b f8467l;

    /* JADX INFO: renamed from: i */
    public Object[] f8468i;

    /* JADX INFO: renamed from: j */
    public int f8469j;

    /* JADX INFO: renamed from: k */
    public boolean f8470k;

    static {
        C2443b c2443b = new C2443b(0);
        c2443b.f8470k = true;
        f8467l = c2443b;
    }

    public C2443b(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        this.f8468i = new Object[i4];
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m4789h();
        int i4 = this.f8469j;
        ((AbstractList) this).modCount++;
        m4790i(i4, 1);
        this.f8468i[i4] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        AbstractC3284h.m5898e(collection, "elements");
        m4789h();
        int size = collection.size();
        m4787f(this.f8469j, collection, size);
        return size > 0;
    }

    @Override // p156j3.AbstractC2344g
    /* JADX INFO: renamed from: b */
    public final int mo1846b() {
        return this.f8469j;
    }

    @Override // p156j3.AbstractC2344g
    /* JADX INFO: renamed from: c */
    public final Object mo1847c(int i4) {
        m4789h();
        int i5 = this.f8469j;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, i5, "index: ", ", size: "));
        }
        return m4791j(i4);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m4789h();
        m4792k(0, this.f8469j);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f8468i;
            int i4 = this.f8469j;
            if (i4 == list.size()) {
                for (int i5 = 0; i5 < i4; i5++) {
                    if (AbstractC3284h.m5894a(objArr[i5], list.get(i5))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m4787f(int i4, Collection collection, int i5) {
        ((AbstractList) this).modCount++;
        m4790i(i4, i5);
        Iterator it = collection.iterator();
        for (int i6 = 0; i6 < i5; i6++) {
            this.f8468i[i4 + i6] = it.next();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m4788g(int i4, Object obj) {
        ((AbstractList) this).modCount++;
        m4790i(i4, 1);
        this.f8468i[i4] = obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        int i5 = this.f8469j;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, i5, "index: ", ", size: "));
        }
        return this.f8468i[i4];
    }

    /* JADX INFO: renamed from: h */
    public final void m4789h() {
        if (this.f8470k) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.f8468i;
        int i4 = this.f8469j;
        int iHashCode = 1;
        for (int i5 = 0; i5 < i4; i5++) {
            Object obj = objArr[i5];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final void m4790i(int i4, int i5) {
        int i6 = this.f8469j + i5;
        if (i6 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f8468i;
        if (i6 > objArr.length) {
            int length = objArr.length;
            int i7 = length + (length >> 1);
            if (i7 - i6 < 0) {
                i7 = i6;
            }
            if (i7 - 2147483639 > 0) {
                i7 = i6 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i7);
            AbstractC3284h.m5897d(objArrCopyOf, "copyOf(...)");
            this.f8468i = objArrCopyOf;
        }
        Object[] objArr2 = this.f8468i;
        AbstractC2348k.m4533o0(objArr2, objArr2, i4 + i5, i4, this.f8469j);
        this.f8469j += i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i4 = 0; i4 < this.f8469j; i4++) {
            if (AbstractC3284h.m5894a(this.f8468i[i4], obj)) {
                return i4;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f8469j == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: j */
    public final Object m4791j(int i4) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.f8468i;
        Object obj = objArr[i4];
        AbstractC2348k.m4533o0(objArr, objArr, i4, i4 + 1, this.f8469j);
        Object[] objArr2 = this.f8468i;
        int i5 = this.f8469j - 1;
        AbstractC3284h.m5898e(objArr2, "<this>");
        objArr2[i5] = null;
        this.f8469j--;
        return obj;
    }

    /* JADX INFO: renamed from: k */
    public final void m4792k(int i4, int i5) {
        if (i5 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.f8468i;
        AbstractC2348k.m4533o0(objArr, objArr, i4, i4 + i5, this.f8469j);
        Object[] objArr2 = this.f8468i;
        int i6 = this.f8469j;
        AbstractC3284h.m5898e(objArr2, "<this>");
        for (int i7 = i6 - i5; i7 < i6; i7++) {
            objArr2[i7] = null;
        }
        this.f8469j -= i5;
    }

    /* JADX INFO: renamed from: l */
    public final int m4793l(int i4, int i5, Collection collection, boolean z4) {
        int i6 = 0;
        int i7 = 0;
        while (i6 < i5) {
            int i8 = i4 + i6;
            if (collection.contains(this.f8468i[i8]) == z4) {
                Object[] objArr = this.f8468i;
                i6++;
                objArr[i7 + i4] = objArr[i8];
                i7++;
            } else {
                i6++;
            }
        }
        int i9 = i5 - i7;
        Object[] objArr2 = this.f8468i;
        AbstractC2348k.m4533o0(objArr2, objArr2, i4 + i7, i5 + i4, this.f8469j);
        Object[] objArr3 = this.f8468i;
        int i10 = this.f8469j;
        AbstractC3284h.m5898e(objArr3, "<this>");
        for (int i11 = i10 - i9; i11 < i10; i11++) {
            objArr3[i11] = null;
        }
        if (i9 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f8469j -= i9;
        return i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i4 = this.f8469j - 1; i4 >= 0; i4--) {
            if (AbstractC3284h.m5894a(this.f8468i[i4], obj)) {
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
        m4789h();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            mo1847c(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        AbstractC3284h.m5898e(collection, "elements");
        m4789h();
        return m4793l(0, this.f8469j, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        AbstractC3284h.m5898e(collection, "elements");
        m4789h();
        return m4793l(0, this.f8469j, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        m4789h();
        int i5 = this.f8469j;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, i5, "index: ", ", size: "));
        }
        Object[] objArr = this.f8468i;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i4, int i5) {
        AbstractC2686a.m5196k(i4, i5, this.f8469j);
        return new C2442a(this.f8468i, i4, i5 - i4, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        AbstractC3284h.m5898e(objArr, "array");
        int length = objArr.length;
        int i4 = this.f8469j;
        if (length < i4) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f8468i, 0, i4, objArr.getClass());
            AbstractC3284h.m5897d(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        AbstractC2348k.m4533o0(this.f8468i, objArr, 0, 0, i4);
        int i5 = this.f8469j;
        if (i5 < objArr.length) {
            objArr[i5] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return C2528a.m4935d(this.f8468i, 0, this.f8469j, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i4) {
        int i5 = this.f8469j;
        if (i4 < 0 || i4 > i5) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, i5, "index: ", ", size: "));
        }
        return new C1306x(this, i4);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i4, Collection collection) {
        AbstractC3284h.m5898e(collection, "elements");
        m4789h();
        int i5 = this.f8469j;
        if (i4 >= 0 && i4 <= i5) {
            int size = collection.size();
            m4787f(i4, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, i5, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        m4789h();
        int i5 = this.f8469j;
        if (i4 >= 0 && i4 <= i5) {
            ((AbstractList) this).modCount++;
            m4790i(i4, 1);
            this.f8468i[i4] = obj;
            return;
        }
        throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, i5, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return AbstractC2348k.m4536r0(this.f8468i, 0, this.f8469j);
    }
}
