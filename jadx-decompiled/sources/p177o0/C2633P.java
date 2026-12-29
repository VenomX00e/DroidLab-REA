package p177o0;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.function.Predicate;
import p216w3.AbstractC3283g;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: o0.P */
/* JADX INFO: loaded from: classes.dex */
public final class C2633P implements Collection, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public final LinkedHashSet f9005i = new LinkedHashSet();

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        return this.f9005i.add(obj);
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f9005i.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f9005i.contains(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f9005i.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f9005i.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f9005i.iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        return this.f9005i.remove(obj);
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.f9005i.remove(collection);
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        return this.f9005i.retainAll(collection);
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f9005i.size();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return AbstractC3283g.m5892a(this);
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC3283g.m5893b(this, objArr);
    }
}
