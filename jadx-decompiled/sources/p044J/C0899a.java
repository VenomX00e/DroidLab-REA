package p044J;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p216w3.AbstractC3283g;
import p216w3.AbstractC3284h;
import p221x3.InterfaceC3342c;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: J.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0899a implements List, InterfaceC3342c {

    /* JADX INFO: renamed from: i */
    public final C0902d f3511i;

    public C0899a(C0902d c0902d) {
        this.f3511i = c0902d;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.f3511i.m1675c(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        C0902d c0902d = this.f3511i;
        return c0902d.m1678f(c0902d.f3519k, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f3511i.m1680h();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f3511i.m1681i(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        C0902d c0902d = this.f3511i;
        c0902d.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!c0902d.m1681i(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        AbstractC3457a.m6050j(i4, this);
        return this.f3511i.f3517i[i4];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.f3511i.m1683k(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f3511i.m1684l();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C0901c(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        C0902d c0902d = this.f3511i;
        int i4 = c0902d.f3519k;
        if (i4 <= 0) {
            return -1;
        }
        int i5 = i4 - 1;
        Object[] objArr = c0902d.f3517i;
        while (!AbstractC3284h.m5894a(obj, objArr[i5])) {
            i5--;
            if (i5 < 0) {
                return -1;
            }
        }
        return i5;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C0901c(0, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f3511i.m1686n(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        C0902d c0902d = this.f3511i;
        c0902d.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        int i4 = c0902d.f3519k;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            c0902d.m1686n(it.next());
        }
        return i4 != c0902d.f3519k;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        C0902d c0902d = this.f3511i;
        int i4 = c0902d.f3519k;
        for (int i5 = i4 - 1; -1 < i5; i5--) {
            if (!collection.contains(c0902d.f3517i[i5])) {
                c0902d.m1687o(i5);
            }
        }
        return i4 != c0902d.f3519k;
    }

    @Override // java.util.List
    public final Object set(int i4, Object obj) {
        AbstractC3457a.m6050j(i4, this);
        Object[] objArr = this.f3511i.f3517i;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f3511i.f3519k;
    }

    @Override // java.util.List
    public final List subList(int i4, int i5) {
        AbstractC3457a.m6052k(this, i4, i5);
        return new C0900b(this, i4, i5);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return AbstractC3283g.m5892a(this);
    }

    @Override // java.util.List
    public final void add(int i4, Object obj) {
        this.f3511i.m1674b(i4, obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i4) {
        return new C0901c(i4, this);
    }

    @Override // java.util.List
    public final Object remove(int i4) {
        AbstractC3457a.m6050j(i4, this);
        return this.f3511i.m1687o(i4);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC3283g.m5893b(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        return this.f3511i.m1678f(i4, collection);
    }
}
