package com.google.android.gms.internal.play_billing;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p080R0.AbstractC1312d;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.t */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1978t extends AbstractC1969q implements List, RandomAccess {

    /* JADX INFO: renamed from: j */
    public static final C1972r f6712j = new C1972r(C1990x.f6726m, 0);

    /* JADX INFO: renamed from: j */
    public static C1990x m4040j(int i4, Object[] objArr) {
        return i4 == 0 ? C1990x.f6726m : new C1990x(i4, objArr);
    }

    /* JADX INFO: renamed from: k */
    public static AbstractC1978t m4041k(ArrayList arrayList) {
        Object[] array = arrayList.toArray();
        int length = array.length;
        AbstractC1312d.m2372U(length, array);
        return m4040j(length, array);
    }

    @Override // java.util.List
    public final void add(int i4, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1969q
    /* JADX INFO: renamed from: b */
    public int mo3803b(Object[] objArr) {
        int size = size();
        for (int i4 = 0; i4 < size; i4++) {
            objArr[i4] = get(i4);
        }
        return size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        Object next;
        Object next2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i4 = 0; i4 < size; i4++) {
                        Object obj2 = get(i4);
                        Object obj3 = list.get(i4);
                        if (obj2 == obj3 || (obj2 != null && obj2.equals(obj3))) {
                        }
                    }
                    return true;
                }
                C1972r c1972rListIterator = listIterator(0);
                Iterator it = list.iterator();
                while (c1972rListIterator.hasNext()) {
                    if (it.hasNext() && ((next = c1972rListIterator.next()) == (next2 = it.next()) || (next != null && next.equals(next2)))) {
                    }
                }
                if (!it.hasNext()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1969q
    /* JADX INFO: renamed from: f */
    public final AbstractC1978t mo3804f() {
        return this;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i4 = 0; i4 < size; i4++) {
            iHashCode = (iHashCode * 31) + get(i4).hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: i */
    public AbstractC1978t subList(int i4, int i5) {
        AbstractC1541a.m2823d0(i4, i5, size());
        int i6 = i5 - i4;
        if (i6 == size()) {
            return this;
        }
        return i6 == 0 ? C1990x.f6726m : new C1975s(this, i4, i6);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i4 = 0; i4 < size; i4++) {
            if (obj.equals(get(i4))) {
                return i4;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final C1972r listIterator(int i4) {
        AbstractC1541a.m2820b0(i4, size());
        return isEmpty() ? f6712j : new C1972r(this, i4);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final Object remove(int i4) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i4, Object obj) {
        throw new UnsupportedOperationException();
    }
}
