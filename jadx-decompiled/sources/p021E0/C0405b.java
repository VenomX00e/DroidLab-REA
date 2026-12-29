package p021E0;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import p156j3.C2357t;
import p216w3.AbstractC3283g;
import p216w3.AbstractC3284h;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: E0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0405b implements Collection, InterfaceC3340a {

    /* JADX INFO: renamed from: k */
    public static final C0405b f1965k = new C0405b(C2357t.f8136i);

    /* JADX INFO: renamed from: i */
    public final List f1966i;

    /* JADX INFO: renamed from: j */
    public final int f1967j;

    public C0405b(List list) {
        this.f1966i = list;
        this.f1967j = list.size();
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof C0404a)) {
            return false;
        }
        return this.f1966i.contains((C0404a) obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f1966i.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0405b) {
            return AbstractC3284h.m5894a(this.f1966i, ((C0405b) obj).f1966i);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return this.f1966i.hashCode();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f1966i.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f1966i.iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f1967j;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return AbstractC3283g.m5892a(this);
    }

    public final String toString() {
        return "LocaleList(localeList=" + this.f1966i + ')';
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC3283g.m5893b(this, objArr);
    }
}
