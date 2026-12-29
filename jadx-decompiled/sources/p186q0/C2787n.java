package p186q0;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import p079R.C1306x;
import p087T.AbstractC1363k;
import p216w3.AbstractC3283g;
import p216w3.AbstractC3284h;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: q0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C2787n implements List, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public final int f9548i;

    /* JADX INFO: renamed from: j */
    public final int f9549j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C2789o f9550k;

    public C2787n(C2789o c2789o, int i4, int i5) {
        this.f9550k = c2789o;
        this.f9548i = i4;
        this.f9549j = i5;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i4, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof AbstractC1363k) && indexOf((AbstractC1363k) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((AbstractC1363k) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        Object obj = this.f9550k.f9552i[i4 + this.f9548i];
        AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (AbstractC1363k) obj;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof AbstractC1363k)) {
            return -1;
        }
        AbstractC1363k abstractC1363k = (AbstractC1363k) obj;
        int i4 = this.f9548i;
        int i5 = this.f9549j;
        if (i4 <= i5) {
            int i6 = i4;
            while (!AbstractC3284h.m5894a(this.f9550k.f9552i[i6], abstractC1363k)) {
                if (i6 != i5) {
                    i6++;
                }
            }
            return i6 - i4;
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i4 = this.f9548i;
        return new C1306x(this.f9550k, i4, i4, this.f9549j);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof AbstractC1363k)) {
            return -1;
        }
        AbstractC1363k abstractC1363k = (AbstractC1363k) obj;
        int i4 = this.f9549j;
        int i5 = this.f9548i;
        if (i5 <= i4) {
            while (!AbstractC3284h.m5894a(this.f9550k.f9552i[i4], abstractC1363k)) {
                if (i4 != i5) {
                    i4--;
                }
            }
            return i4 - i5;
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        int i4 = this.f9548i;
        return new C1306x(this.f9550k, i4, i4, this.f9549j);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i4) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i4, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f9549j - this.f9548i;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i4, int i5) {
        int i6 = this.f9548i;
        return new C2787n(this.f9550k, i4 + i6, i6 + i5);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return AbstractC3283g.m5892a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i4) {
        int i5 = this.f9548i;
        int i6 = this.f9549j;
        return new C1306x(this.f9550k, i4 + i5, i5, i6);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC3283g.m5893b(this, objArr);
    }
}
