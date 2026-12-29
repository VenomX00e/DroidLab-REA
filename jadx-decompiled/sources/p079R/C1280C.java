package p079R;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p009B3.C0043c;
import p035H.C0713d;
import p054L.AbstractC1006c;
import p054L.C1010g;
import p216w3.AbstractC3283g;
import p216w3.AbstractC3284h;
import p216w3.C3293q;
import p221x3.InterfaceC3342c;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: R.C */
/* JADX INFO: loaded from: classes.dex */
public final class C1280C implements List, InterfaceC3342c {

    /* JADX INFO: renamed from: i */
    public final C1301s f4643i;

    /* JADX INFO: renamed from: j */
    public final int f4644j;

    /* JADX INFO: renamed from: k */
    public int f4645k;

    /* JADX INFO: renamed from: l */
    public int f4646l;

    public C1280C(C1301s c1301s, int i4, int i5) {
        this.f4643i = c1301s;
        this.f4644j = i4;
        this.f4645k = c1301s.m2326g();
        this.f4646l = i5 - i4;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        m2263b();
        int i4 = this.f4644j + this.f4646l;
        C1301s c1301s = this.f4643i;
        c1301s.add(i4, obj);
        this.f4646l++;
        this.f4645k = c1301s.m2326g();
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.f4646l, collection);
    }

    /* JADX INFO: renamed from: b */
    public final void m2263b() {
        if (this.f4643i.m2326g() != this.f4645k) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i4;
        AbstractC1006c abstractC1006c;
        AbstractC1290h abstractC1290hM2312k;
        boolean z4;
        if (this.f4646l > 0) {
            m2263b();
            C1301s c1301s = this.f4643i;
            int i5 = this.f4644j;
            int i6 = this.f4646l + i5;
            do {
                Object obj = AbstractC1302t.f4719a;
                synchronized (obj) {
                    C1300r c1300r = c1301s.f4718i;
                    AbstractC3284h.m5896c(c1300r, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                    C1300r c1300r2 = (C1300r) AbstractC1298p.m2310i(c1300r);
                    i4 = c1300r2.f4716d;
                    abstractC1006c = c1300r2.f4715c;
                }
                AbstractC3284h.m5895b(abstractC1006c);
                C1010g c1010gMo1825g = abstractC1006c.mo1825g();
                c1010gMo1825g.subList(i5, i6).clear();
                AbstractC1006c abstractC1006cM1848d = c1010gMo1825g.m1848d();
                if (AbstractC3284h.m5894a(abstractC1006cM1848d, abstractC1006c)) {
                    break;
                }
                C1300r c1300r3 = c1301s.f4718i;
                AbstractC3284h.m5896c(c1300r3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                synchronized (AbstractC1298p.f4705b) {
                    abstractC1290hM2312k = AbstractC1298p.m2312k();
                    C1300r c1300r4 = (C1300r) AbstractC1298p.m2324w(c1300r3, c1301s, abstractC1290hM2312k);
                    synchronized (obj) {
                        int i7 = c1300r4.f4716d;
                        if (i7 == i4) {
                            c1300r4.f4715c = abstractC1006cM1848d;
                            c1300r4.f4716d = i7 + 1;
                            z4 = true;
                            c1300r4.f4717e++;
                        } else {
                            z4 = false;
                        }
                    }
                }
                AbstractC1298p.m2315n(abstractC1290hM2312k, c1301s);
            } while (!z4);
            this.f4646l = 0;
            this.f4645k = this.f4643i.m2326g();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        m2263b();
        AbstractC1302t.m2328a(i4, this.f4646l);
        return this.f4643i.get(this.f4644j + i4);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        m2263b();
        int i4 = this.f4646l;
        int i5 = this.f4644j;
        Iterator it = AbstractC3457a.m6028W(i5, i4 + i5).iterator();
        while (it.hasNext()) {
            int iNextInt = ((C0043c) it).nextInt();
            if (AbstractC3284h.m5894a(obj, this.f4643i.get(iNextInt))) {
                return iNextInt - i5;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f4646l == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        m2263b();
        int i4 = this.f4646l;
        int i5 = this.f4644j;
        for (int i6 = (i4 + i5) - 1; i6 >= i5; i6--) {
            if (AbstractC3284h.m5894a(obj, this.f4643i.get(i6))) {
                return i6 - i5;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z4 = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z4) {
                    z4 = true;
                }
            }
            return z4;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i4;
        AbstractC1006c abstractC1006c;
        AbstractC1290h abstractC1290hM2312k;
        boolean z4;
        m2263b();
        C1301s c1301s = this.f4643i;
        int i5 = this.f4644j;
        int i6 = this.f4646l + i5;
        int size = c1301s.size();
        do {
            Object obj = AbstractC1302t.f4719a;
            synchronized (obj) {
                C1300r c1300r = c1301s.f4718i;
                AbstractC3284h.m5896c(c1300r, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C1300r c1300r2 = (C1300r) AbstractC1298p.m2310i(c1300r);
                i4 = c1300r2.f4716d;
                abstractC1006c = c1300r2.f4715c;
            }
            AbstractC3284h.m5895b(abstractC1006c);
            C1010g c1010gMo1825g = abstractC1006c.mo1825g();
            c1010gMo1825g.subList(i5, i6).retainAll(collection);
            AbstractC1006c abstractC1006cM1848d = c1010gMo1825g.m1848d();
            if (AbstractC3284h.m5894a(abstractC1006cM1848d, abstractC1006c)) {
                break;
            }
            C1300r c1300r3 = c1301s.f4718i;
            AbstractC3284h.m5896c(c1300r3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC1298p.f4705b) {
                abstractC1290hM2312k = AbstractC1298p.m2312k();
                C1300r c1300r4 = (C1300r) AbstractC1298p.m2324w(c1300r3, c1301s, abstractC1290hM2312k);
                synchronized (obj) {
                    int i7 = c1300r4.f4716d;
                    if (i7 == i4) {
                        c1300r4.f4715c = abstractC1006cM1848d;
                        c1300r4.f4716d = i7 + 1;
                        c1300r4.f4717e++;
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
            }
            AbstractC1298p.m2315n(abstractC1290hM2312k, c1301s);
        } while (!z4);
        int size2 = size - c1301s.size();
        if (size2 > 0) {
            this.f4645k = this.f4643i.m2326g();
            this.f4646l -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i4, Object obj) {
        AbstractC1302t.m2328a(i4, this.f4646l);
        m2263b();
        int i5 = i4 + this.f4644j;
        C1301s c1301s = this.f4643i;
        Object obj2 = c1301s.set(i5, obj);
        this.f4645k = c1301s.m2326g();
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f4646l;
    }

    @Override // java.util.List
    public final List subList(int i4, int i5) {
        if (!(i4 >= 0 && i4 <= i5 && i5 <= this.f4646l)) {
            C0713d.m1377O("fromIndex or toIndex are out of bounds");
            throw null;
        }
        m2263b();
        int i6 = this.f4644j;
        return new C1280C(this.f4643i, i4 + i6, i5 + i6);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return AbstractC3283g.m5892a(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i4) {
        m2263b();
        C3293q c3293q = new C3293q();
        c3293q.f11162i = i4 - 1;
        return new C1279B(c3293q, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC3283g.m5893b(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        m2263b();
        int i5 = i4 + this.f4644j;
        C1301s c1301s = this.f4643i;
        boolean zAddAll = c1301s.addAll(i5, collection);
        if (zAddAll) {
            this.f4646l = collection.size() + this.f4646l;
            this.f4645k = c1301s.m2326g();
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final Object remove(int i4) {
        m2263b();
        int i5 = this.f4644j + i4;
        C1301s c1301s = this.f4643i;
        Object objRemove = c1301s.remove(i5);
        this.f4646l--;
        this.f4645k = c1301s.m2326g();
        return objRemove;
    }

    @Override // java.util.List
    public final void add(int i4, Object obj) {
        m2263b();
        int i5 = this.f4644j + i4;
        C1301s c1301s = this.f4643i;
        c1301s.add(i5, obj);
        this.f4646l++;
        this.f4645k = c1301s.m2326g();
    }
}
