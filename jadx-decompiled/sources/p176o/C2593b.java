package p176o;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: o.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2593b implements Set {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C2596e f8897i;

    public C2593b(C2596e c2596e) {
        this.f8897i = c2596e;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f8897i.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f8897i.containsKey(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f8897i.m5014i(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        C2596e c2596e = this.f8897i;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        try {
            return c2596e.f8888k == set.size() && c2596e.m5014i(set);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        C2596e c2596e = this.f8897i;
        int iHashCode = 0;
        for (int i4 = c2596e.f8888k - 1; i4 >= 0; i4--) {
            Object objM5006e = c2596e.m5006e(i4);
            iHashCode += objM5006e == null ? 0 : objM5006e.hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f8897i.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C2592a(this.f8897i, 0);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        C2596e c2596e = this.f8897i;
        int iM5004c = c2596e.m5004c(obj);
        if (iM5004c < 0) {
            return false;
        }
        c2596e.m5007f(iM5004c);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.f8897i.m5015j(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        C2596e c2596e = this.f8897i;
        int i4 = c2596e.f8888k;
        for (int i5 = i4 - 1; i5 >= 0; i5--) {
            if (!collection.contains(c2596e.m5006e(i5))) {
                c2596e.m5007f(i5);
            }
        }
        return i4 != c2596e.f8888k;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f8897i.f8888k;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        C2596e c2596e = this.f8897i;
        int i4 = c2596e.f8888k;
        Object[] objArr = new Object[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            objArr[i5] = c2596e.m5006e(i5);
        }
        return objArr;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C2596e c2596e = this.f8897i;
        int i4 = c2596e.f8888k;
        if (objArr.length < i4) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i4);
        }
        for (int i5 = 0; i5 < i4; i5++) {
            objArr[i5] = c2596e.m5006e(i5);
        }
        if (objArr.length > i4) {
            objArr[i4] = null;
        }
        return objArr;
    }
}
