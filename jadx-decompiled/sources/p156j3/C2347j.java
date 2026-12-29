package p156j3;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p005B.AbstractC0025a;
import p183p2.AbstractC2686a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: j3.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2347j extends AbstractC2344g {

    /* JADX INFO: renamed from: l */
    public static final Object[] f8131l = new Object[0];

    /* JADX INFO: renamed from: i */
    public int f8132i;

    /* JADX INFO: renamed from: j */
    public Object[] f8133j = f8131l;

    /* JADX INFO: renamed from: k */
    public int f8134k;

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int length;
        int i5 = this.f8134k;
        if (i4 < 0 || i4 > i5) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, i5, "index: ", ", size: "));
        }
        if (i4 == i5) {
            addLast(obj);
            return;
        }
        if (i4 == 0) {
            addFirst(obj);
            return;
        }
        m4530k();
        m4525f(this.f8134k + 1);
        int iM4529j = m4529j(this.f8132i + i4);
        int i6 = this.f8134k;
        if (i4 < ((i6 + 1) >> 1)) {
            if (iM4529j == 0) {
                Object[] objArr = this.f8133j;
                AbstractC3284h.m5898e(objArr, "<this>");
                iM4529j = objArr.length;
            }
            int i7 = iM4529j - 1;
            int i8 = this.f8132i;
            if (i8 == 0) {
                Object[] objArr2 = this.f8133j;
                AbstractC3284h.m5898e(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i8 - 1;
            }
            int i9 = this.f8132i;
            if (i7 >= i9) {
                Object[] objArr3 = this.f8133j;
                objArr3[length] = objArr3[i9];
                AbstractC2348k.m4533o0(objArr3, objArr3, i9, i9 + 1, i7 + 1);
            } else {
                Object[] objArr4 = this.f8133j;
                AbstractC2348k.m4533o0(objArr4, objArr4, i9 - 1, i9, objArr4.length);
                Object[] objArr5 = this.f8133j;
                objArr5[objArr5.length - 1] = objArr5[0];
                AbstractC2348k.m4533o0(objArr5, objArr5, 0, 1, i7 + 1);
            }
            this.f8133j[i7] = obj;
            this.f8132i = length;
        } else {
            int iM4529j2 = m4529j(i6 + this.f8132i);
            if (iM4529j < iM4529j2) {
                Object[] objArr6 = this.f8133j;
                AbstractC2348k.m4533o0(objArr6, objArr6, iM4529j + 1, iM4529j, iM4529j2);
            } else {
                Object[] objArr7 = this.f8133j;
                AbstractC2348k.m4533o0(objArr7, objArr7, 1, 0, iM4529j2);
                Object[] objArr8 = this.f8133j;
                objArr8[0] = objArr8[objArr8.length - 1];
                AbstractC2348k.m4533o0(objArr8, objArr8, iM4529j + 1, iM4529j, objArr8.length - 1);
            }
            this.f8133j[iM4529j] = obj;
        }
        this.f8134k++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i4, Collection collection) {
        AbstractC3284h.m5898e(collection, "elements");
        int i5 = this.f8134k;
        if (i4 < 0 || i4 > i5) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, i5, "index: ", ", size: "));
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i4 == this.f8134k) {
            return addAll(collection);
        }
        m4530k();
        m4525f(collection.size() + this.f8134k);
        int iM4529j = m4529j(this.f8134k + this.f8132i);
        int iM4529j2 = m4529j(this.f8132i + i4);
        int size = collection.size();
        if (i4 >= ((this.f8134k + 1) >> 1)) {
            int i6 = iM4529j2 + size;
            if (iM4529j2 < iM4529j) {
                int i7 = size + iM4529j;
                Object[] objArr = this.f8133j;
                if (i7 <= objArr.length) {
                    AbstractC2348k.m4533o0(objArr, objArr, i6, iM4529j2, iM4529j);
                } else if (i6 >= objArr.length) {
                    AbstractC2348k.m4533o0(objArr, objArr, i6 - objArr.length, iM4529j2, iM4529j);
                } else {
                    int length = iM4529j - (i7 - objArr.length);
                    AbstractC2348k.m4533o0(objArr, objArr, 0, length, iM4529j);
                    Object[] objArr2 = this.f8133j;
                    AbstractC2348k.m4533o0(objArr2, objArr2, i6, iM4529j2, length);
                }
            } else {
                Object[] objArr3 = this.f8133j;
                AbstractC2348k.m4533o0(objArr3, objArr3, size, 0, iM4529j);
                Object[] objArr4 = this.f8133j;
                if (i6 >= objArr4.length) {
                    AbstractC2348k.m4533o0(objArr4, objArr4, i6 - objArr4.length, iM4529j2, objArr4.length);
                } else {
                    AbstractC2348k.m4533o0(objArr4, objArr4, 0, objArr4.length - size, objArr4.length);
                    Object[] objArr5 = this.f8133j;
                    AbstractC2348k.m4533o0(objArr5, objArr5, i6, iM4529j2, objArr5.length - size);
                }
            }
            m4524d(iM4529j2, collection);
            return true;
        }
        int i8 = this.f8132i;
        int length2 = i8 - size;
        if (iM4529j2 < i8) {
            Object[] objArr6 = this.f8133j;
            AbstractC2348k.m4533o0(objArr6, objArr6, length2, i8, objArr6.length);
            if (size >= iM4529j2) {
                Object[] objArr7 = this.f8133j;
                AbstractC2348k.m4533o0(objArr7, objArr7, objArr7.length - size, 0, iM4529j2);
            } else {
                Object[] objArr8 = this.f8133j;
                AbstractC2348k.m4533o0(objArr8, objArr8, objArr8.length - size, 0, size);
                Object[] objArr9 = this.f8133j;
                AbstractC2348k.m4533o0(objArr9, objArr9, 0, size, iM4529j2);
            }
        } else if (length2 >= 0) {
            Object[] objArr10 = this.f8133j;
            AbstractC2348k.m4533o0(objArr10, objArr10, length2, i8, iM4529j2);
        } else {
            Object[] objArr11 = this.f8133j;
            length2 += objArr11.length;
            int i9 = iM4529j2 - i8;
            int length3 = objArr11.length - length2;
            if (length3 >= i9) {
                AbstractC2348k.m4533o0(objArr11, objArr11, length2, i8, iM4529j2);
            } else {
                AbstractC2348k.m4533o0(objArr11, objArr11, length2, i8, i8 + length3);
                Object[] objArr12 = this.f8133j;
                AbstractC2348k.m4533o0(objArr12, objArr12, 0, this.f8132i + length3, iM4529j2);
            }
        }
        this.f8132i = length2;
        m4524d(m4527h(iM4529j2 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        m4530k();
        m4525f(this.f8134k + 1);
        int length = this.f8132i;
        if (length == 0) {
            Object[] objArr = this.f8133j;
            AbstractC3284h.m5898e(objArr, "<this>");
            length = objArr.length;
        }
        int i4 = length - 1;
        this.f8132i = i4;
        this.f8133j[i4] = obj;
        this.f8134k++;
    }

    public final void addLast(Object obj) {
        m4530k();
        m4525f(mo1846b() + 1);
        this.f8133j[m4529j(mo1846b() + this.f8132i)] = obj;
        this.f8134k = mo1846b() + 1;
    }

    @Override // p156j3.AbstractC2344g
    /* JADX INFO: renamed from: b */
    public final int mo1846b() {
        return this.f8134k;
    }

    @Override // p156j3.AbstractC2344g
    /* JADX INFO: renamed from: c */
    public final Object mo1847c(int i4) {
        int i5 = this.f8134k;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, i5, "index: ", ", size: "));
        }
        if (i4 == AbstractC2350m.m4588q(this)) {
            return removeLast();
        }
        if (i4 == 0) {
            return removeFirst();
        }
        m4530k();
        int iM4529j = m4529j(this.f8132i + i4);
        Object[] objArr = this.f8133j;
        Object obj = objArr[iM4529j];
        if (i4 < (this.f8134k >> 1)) {
            int i6 = this.f8132i;
            if (iM4529j >= i6) {
                AbstractC2348k.m4533o0(objArr, objArr, i6 + 1, i6, iM4529j);
            } else {
                AbstractC2348k.m4533o0(objArr, objArr, 1, 0, iM4529j);
                Object[] objArr2 = this.f8133j;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i7 = this.f8132i;
                AbstractC2348k.m4533o0(objArr2, objArr2, i7 + 1, i7, objArr2.length - 1);
            }
            Object[] objArr3 = this.f8133j;
            int i8 = this.f8132i;
            objArr3[i8] = null;
            this.f8132i = m4526g(i8);
        } else {
            int iM4529j2 = m4529j(AbstractC2350m.m4588q(this) + this.f8132i);
            if (iM4529j <= iM4529j2) {
                Object[] objArr4 = this.f8133j;
                AbstractC2348k.m4533o0(objArr4, objArr4, iM4529j, iM4529j + 1, iM4529j2 + 1);
            } else {
                Object[] objArr5 = this.f8133j;
                AbstractC2348k.m4533o0(objArr5, objArr5, iM4529j, iM4529j + 1, objArr5.length);
                Object[] objArr6 = this.f8133j;
                objArr6[objArr6.length - 1] = objArr6[0];
                AbstractC2348k.m4533o0(objArr6, objArr6, 0, 1, iM4529j2 + 1);
            }
            this.f8133j[iM4529j2] = null;
        }
        this.f8134k--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            m4530k();
            m4528i(this.f8132i, m4529j(mo1846b() + this.f8132i));
        }
        this.f8132i = 0;
        this.f8134k = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m4524d(int i4, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f8133j.length;
        while (i4 < length && it.hasNext()) {
            this.f8133j[i4] = it.next();
            i4++;
        }
        int i5 = this.f8132i;
        for (int i6 = 0; i6 < i5 && it.hasNext(); i6++) {
            this.f8133j[i6] = it.next();
        }
        this.f8134k = collection.size() + this.f8134k;
    }

    /* JADX INFO: renamed from: f */
    public final void m4525f(int i4) {
        if (i4 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f8133j;
        if (i4 <= objArr.length) {
            return;
        }
        if (objArr == f8131l) {
            if (i4 < 10) {
                i4 = 10;
            }
            this.f8133j = new Object[i4];
            return;
        }
        int length = objArr.length;
        int i5 = length + (length >> 1);
        if (i5 - i4 < 0) {
            i5 = i4;
        }
        if (i5 - 2147483639 > 0) {
            i5 = i4 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i5];
        AbstractC2348k.m4533o0(objArr, objArr2, 0, this.f8132i, objArr.length);
        Object[] objArr3 = this.f8133j;
        int length2 = objArr3.length;
        int i6 = this.f8132i;
        AbstractC2348k.m4533o0(objArr3, objArr2, length2 - i6, 0, i6);
        this.f8132i = 0;
        this.f8133j = objArr2;
    }

    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f8133j[this.f8132i];
    }

    /* JADX INFO: renamed from: g */
    public final int m4526g(int i4) {
        Object[] objArr = this.f8133j;
        AbstractC3284h.m5898e(objArr, "<this>");
        if (i4 == objArr.length - 1) {
            return 0;
        }
        return i4 + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        int iMo1846b = mo1846b();
        if (i4 < 0 || i4 >= iMo1846b) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, iMo1846b, "index: ", ", size: "));
        }
        return this.f8133j[m4529j(this.f8132i + i4)];
    }

    /* JADX INFO: renamed from: h */
    public final int m4527h(int i4) {
        return i4 < 0 ? i4 + this.f8133j.length : i4;
    }

    /* JADX INFO: renamed from: i */
    public final void m4528i(int i4, int i5) {
        if (i4 < i5) {
            AbstractC2348k.m4537s0(this.f8133j, i4, i5);
            return;
        }
        Object[] objArr = this.f8133j;
        AbstractC2348k.m4537s0(objArr, i4, objArr.length);
        AbstractC2348k.m4537s0(this.f8133j, 0, i5);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i4;
        int iM4529j = m4529j(mo1846b() + this.f8132i);
        int length = this.f8132i;
        if (length < iM4529j) {
            while (length < iM4529j) {
                if (AbstractC3284h.m5894a(obj, this.f8133j[length])) {
                    i4 = this.f8132i;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iM4529j) {
            return -1;
        }
        int length2 = this.f8133j.length;
        while (length < length2) {
            if (AbstractC3284h.m5894a(obj, this.f8133j[length])) {
                i4 = this.f8132i;
            } else {
                length++;
            }
        }
        for (int i5 = 0; i5 < iM4529j; i5++) {
            if (AbstractC3284h.m5894a(obj, this.f8133j[i5])) {
                length = i5 + this.f8133j.length;
                i4 = this.f8132i;
            }
        }
        return -1;
        return length - i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return mo1846b() == 0;
    }

    /* JADX INFO: renamed from: j */
    public final int m4529j(int i4) {
        Object[] objArr = this.f8133j;
        return i4 >= objArr.length ? i4 - objArr.length : i4;
    }

    /* JADX INFO: renamed from: k */
    public final void m4530k() {
        ((AbstractList) this).modCount++;
    }

    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f8133j[m4529j(AbstractC2350m.m4588q(this) + this.f8132i)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i4;
        int iM4529j = m4529j(this.f8134k + this.f8132i);
        int i5 = this.f8132i;
        if (i5 < iM4529j) {
            length = iM4529j - 1;
            if (i5 <= length) {
                while (!AbstractC3284h.m5894a(obj, this.f8133j[length])) {
                    if (length != i5) {
                        length--;
                    }
                }
                i4 = this.f8132i;
                return length - i4;
            }
            return -1;
        }
        if (i5 > iM4529j) {
            for (int i6 = iM4529j - 1; -1 < i6; i6--) {
                if (AbstractC3284h.m5894a(obj, this.f8133j[i6])) {
                    length = i6 + this.f8133j.length;
                    i4 = this.f8132i;
                    return length - i4;
                }
            }
            Object[] objArr = this.f8133j;
            AbstractC3284h.m5898e(objArr, "<this>");
            length = objArr.length - 1;
            int i7 = this.f8132i;
            if (i7 <= length) {
                while (!AbstractC3284h.m5894a(obj, this.f8133j[length])) {
                    if (length != i7) {
                        length--;
                    }
                }
                i4 = this.f8132i;
                return length - i4;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        mo1847c(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iM4529j;
        AbstractC3284h.m5898e(collection, "elements");
        boolean z4 = false;
        z4 = false;
        z4 = false;
        if (!isEmpty() && this.f8133j.length != 0) {
            int iM4529j2 = m4529j(this.f8134k + this.f8132i);
            int i4 = this.f8132i;
            if (i4 < iM4529j2) {
                iM4529j = i4;
                while (i4 < iM4529j2) {
                    Object obj = this.f8133j[i4];
                    if (collection.contains(obj)) {
                        z4 = true;
                    } else {
                        this.f8133j[iM4529j] = obj;
                        iM4529j++;
                    }
                    i4++;
                }
                AbstractC2348k.m4537s0(this.f8133j, iM4529j, iM4529j2);
            } else {
                int length = this.f8133j.length;
                boolean z5 = false;
                int i5 = i4;
                while (i4 < length) {
                    Object[] objArr = this.f8133j;
                    Object obj2 = objArr[i4];
                    objArr[i4] = null;
                    if (collection.contains(obj2)) {
                        z5 = true;
                    } else {
                        this.f8133j[i5] = obj2;
                        i5++;
                    }
                    i4++;
                }
                iM4529j = m4529j(i5);
                for (int i6 = 0; i6 < iM4529j2; i6++) {
                    Object[] objArr2 = this.f8133j;
                    Object obj3 = objArr2[i6];
                    objArr2[i6] = null;
                    if (collection.contains(obj3)) {
                        z5 = true;
                    } else {
                        this.f8133j[iM4529j] = obj3;
                        iM4529j = m4526g(iM4529j);
                    }
                }
                z4 = z5;
            }
            if (z4) {
                m4530k();
                this.f8134k = m4527h(iM4529j - this.f8132i);
            }
        }
        return z4;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m4530k();
        Object[] objArr = this.f8133j;
        int i4 = this.f8132i;
        Object obj = objArr[i4];
        objArr[i4] = null;
        this.f8132i = m4526g(i4);
        this.f8134k = mo1846b() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m4530k();
        int iM4529j = m4529j(AbstractC2350m.m4588q(this) + this.f8132i);
        Object[] objArr = this.f8133j;
        Object obj = objArr[iM4529j];
        objArr[iM4529j] = null;
        this.f8134k = mo1846b() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i4, int i5) {
        AbstractC2686a.m5196k(i4, i5, this.f8134k);
        int i6 = i5 - i4;
        if (i6 == 0) {
            return;
        }
        if (i6 == this.f8134k) {
            clear();
            return;
        }
        if (i6 == 1) {
            mo1847c(i4);
            return;
        }
        m4530k();
        if (i4 < this.f8134k - i5) {
            int iM4529j = m4529j(this.f8132i + (i4 - 1));
            int iM4529j2 = m4529j(this.f8132i + (i5 - 1));
            while (i4 > 0) {
                int i7 = iM4529j + 1;
                int iMin = Math.min(i4, Math.min(i7, iM4529j2 + 1));
                Object[] objArr = this.f8133j;
                int i8 = iM4529j2 - iMin;
                int i9 = iM4529j - iMin;
                AbstractC2348k.m4533o0(objArr, objArr, i8 + 1, i9 + 1, i7);
                iM4529j = m4527h(i9);
                iM4529j2 = m4527h(i8);
                i4 -= iMin;
            }
            int iM4529j3 = m4529j(this.f8132i + i6);
            m4528i(this.f8132i, iM4529j3);
            this.f8132i = iM4529j3;
        } else {
            int iM4529j4 = m4529j(this.f8132i + i5);
            int iM4529j5 = m4529j(this.f8132i + i4);
            int i10 = this.f8134k;
            while (true) {
                i10 -= i5;
                if (i10 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f8133j;
                i5 = Math.min(i10, Math.min(objArr2.length - iM4529j4, objArr2.length - iM4529j5));
                Object[] objArr3 = this.f8133j;
                int i11 = iM4529j4 + i5;
                AbstractC2348k.m4533o0(objArr3, objArr3, iM4529j5, iM4529j4, i11);
                iM4529j4 = m4529j(i11);
                iM4529j5 = m4529j(iM4529j5 + i5);
            }
            int iM4529j6 = m4529j(this.f8134k + this.f8132i);
            m4528i(m4527h(iM4529j6 - i6), iM4529j6);
        }
        this.f8134k -= i6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iM4529j;
        AbstractC3284h.m5898e(collection, "elements");
        boolean z4 = false;
        z4 = false;
        z4 = false;
        if (!isEmpty() && this.f8133j.length != 0) {
            int iM4529j2 = m4529j(this.f8134k + this.f8132i);
            int i4 = this.f8132i;
            if (i4 < iM4529j2) {
                iM4529j = i4;
                while (i4 < iM4529j2) {
                    Object obj = this.f8133j[i4];
                    if (collection.contains(obj)) {
                        this.f8133j[iM4529j] = obj;
                        iM4529j++;
                    } else {
                        z4 = true;
                    }
                    i4++;
                }
                AbstractC2348k.m4537s0(this.f8133j, iM4529j, iM4529j2);
            } else {
                int length = this.f8133j.length;
                boolean z5 = false;
                int i5 = i4;
                while (i4 < length) {
                    Object[] objArr = this.f8133j;
                    Object obj2 = objArr[i4];
                    objArr[i4] = null;
                    if (collection.contains(obj2)) {
                        this.f8133j[i5] = obj2;
                        i5++;
                    } else {
                        z5 = true;
                    }
                    i4++;
                }
                iM4529j = m4529j(i5);
                for (int i6 = 0; i6 < iM4529j2; i6++) {
                    Object[] objArr2 = this.f8133j;
                    Object obj3 = objArr2[i6];
                    objArr2[i6] = null;
                    if (collection.contains(obj3)) {
                        this.f8133j[iM4529j] = obj3;
                        iM4529j = m4526g(iM4529j);
                    } else {
                        z5 = true;
                    }
                }
                z4 = z5;
            }
            if (z4) {
                m4530k();
                this.f8134k = m4527h(iM4529j - this.f8132i);
            }
        }
        return z4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        int iMo1846b = mo1846b();
        if (i4 < 0 || i4 >= iMo1846b) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, iMo1846b, "index: ", ", size: "));
        }
        int iM4529j = m4529j(this.f8132i + i4);
        Object[] objArr = this.f8133j;
        Object obj2 = objArr[iM4529j];
        objArr[iM4529j] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[mo1846b()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        AbstractC3284h.m5898e(objArr, "array");
        int length = objArr.length;
        int i4 = this.f8134k;
        if (length < i4) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i4);
            AbstractC3284h.m5896c(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) objNewInstance;
        }
        int iM4529j = m4529j(this.f8134k + this.f8132i);
        int i5 = this.f8132i;
        if (i5 < iM4529j) {
            AbstractC2348k.m4535q0(this.f8133j, objArr, i5, iM4529j, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f8133j;
            AbstractC2348k.m4533o0(objArr2, objArr, 0, this.f8132i, objArr2.length);
            Object[] objArr3 = this.f8133j;
            AbstractC2348k.m4533o0(objArr3, objArr, objArr3.length - this.f8132i, 0, iM4529j);
        }
        int i6 = this.f8134k;
        if (i6 < objArr.length) {
            objArr[i6] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        AbstractC3284h.m5898e(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        m4530k();
        m4525f(collection.size() + mo1846b());
        m4524d(m4529j(mo1846b() + this.f8132i), collection);
        return true;
    }
}
