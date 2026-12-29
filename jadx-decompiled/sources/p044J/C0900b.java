package p044J;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p216w3.AbstractC3283g;
import p216w3.AbstractC3284h;
import p221x3.InterfaceC3342c;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: J.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0900b implements List, InterfaceC3342c {

    /* JADX INFO: renamed from: i */
    public final Object f3512i;

    /* JADX INFO: renamed from: j */
    public final int f3513j;

    /* JADX INFO: renamed from: k */
    public int f3514k;

    public C0900b(List list, int i4, int i5) {
        this.f3512i = list;
        this.f3513j = i4;
        this.f3514k = i5;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i4 = this.f3514k;
        this.f3514k = i4 + 1;
        this.f3512i.add(i4, obj);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        this.f3512i.addAll(i4 + this.f3513j, collection);
        this.f3514k = collection.size() + this.f3514k;
        return collection.size() > 0;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i4 = this.f3514k - 1;
        int i5 = this.f3513j;
        if (i5 <= i4) {
            while (true) {
                this.f3512i.remove(i4);
                if (i4 == i5) {
                    break;
                } else {
                    i4--;
                }
            }
        }
        this.f3514k = i5;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        int i4 = this.f3514k;
        for (int i5 = this.f3513j; i5 < i4; i5++) {
            if (AbstractC3284h.m5894a(this.f3512i.get(i5), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object get(int i4) {
        AbstractC3457a.m6050j(i4, this);
        return this.f3512i.get(i4 + this.f3513j);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final int indexOf(Object obj) {
        int i4 = this.f3514k;
        int i5 = this.f3513j;
        for (int i6 = i5; i6 < i4; i6++) {
            if (AbstractC3284h.m5894a(this.f3512i.get(i6), obj)) {
                return i6 - i5;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f3514k == this.f3513j;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C0901c(0, this);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i4 = this.f3514k - 1;
        int i5 = this.f3513j;
        if (i5 > i4) {
            return -1;
        }
        while (!AbstractC3284h.m5894a(this.f3512i.get(i4), obj)) {
            if (i4 == i5) {
                return -1;
            }
            i4--;
        }
        return i4 - i5;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C0901c(0, this);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i4 = this.f3514k;
        for (int i5 = this.f3513j; i5 < i4; i5++) {
            ?? r4 = this.f3512i;
            if (AbstractC3284h.m5894a(r4.get(i5), obj)) {
                r4.remove(i5);
                this.f3514k--;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i4 = this.f3514k;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return i4 != this.f3514k;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i4 = this.f3514k;
        int i5 = i4 - 1;
        int i6 = this.f3513j;
        if (i6 <= i5) {
            while (true) {
                ?? r4 = this.f3512i;
                if (!collection.contains(r4.get(i5))) {
                    r4.remove(i5);
                    this.f3514k--;
                }
                if (i5 == i6) {
                    break;
                }
                i5--;
            }
        }
        return i4 != this.f3514k;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object set(int i4, Object obj) {
        AbstractC3457a.m6050j(i4, this);
        return this.f3512i.set(i4 + this.f3513j, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f3514k - this.f3513j;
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

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final void add(int i4, Object obj) {
        this.f3512i.add(i4 + this.f3513j, obj);
        this.f3514k++;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i4) {
        return new C0901c(i4, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC3283g.m5893b(this, objArr);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        this.f3512i.addAll(this.f3514k, collection);
        this.f3514k = collection.size() + this.f3514k;
        return collection.size() > 0;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object remove(int i4) {
        AbstractC3457a.m6050j(i4, this);
        Object objRemove = this.f3512i.remove(i4 + this.f3513j);
        this.f3514k--;
        return objRemove;
    }
}
