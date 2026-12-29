package p176o;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: o.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2595d implements Collection {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C2596e f8902i;

    public C2595d(C2596e c2596e) {
        this.f8902i = c2596e;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f8902i.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f8902i.m5002a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f8902i.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C2592a(this.f8902i, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        C2596e c2596e = this.f8902i;
        int iM5002a = c2596e.m5002a(obj);
        if (iM5002a < 0) {
            return false;
        }
        c2596e.m5007f(iM5002a);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        C2596e c2596e = this.f8902i;
        int i4 = c2596e.f8888k;
        int i5 = 0;
        boolean z4 = false;
        while (i5 < i4) {
            if (collection.contains(c2596e.m5009h(i5))) {
                c2596e.m5007f(i5);
                i5--;
                i4--;
                z4 = true;
            }
            i5++;
        }
        return z4;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        C2596e c2596e = this.f8902i;
        int i4 = c2596e.f8888k;
        int i5 = 0;
        boolean z4 = false;
        while (i5 < i4) {
            if (!collection.contains(c2596e.m5009h(i5))) {
                c2596e.m5007f(i5);
                i5--;
                i4--;
                z4 = true;
            }
            i5++;
        }
        return z4;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f8902i.f8888k;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        C2596e c2596e = this.f8902i;
        int i4 = c2596e.f8888k;
        Object[] objArr = new Object[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            objArr[i5] = c2596e.m5009h(i5);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C2596e c2596e = this.f8902i;
        int i4 = c2596e.f8888k;
        if (objArr.length < i4) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i4);
        }
        for (int i5 = 0; i5 < i4; i5++) {
            objArr[i5] = c2596e.m5009h(i5);
        }
        if (objArr.length > i4) {
            objArr[i4] = null;
        }
        return objArr;
    }
}
