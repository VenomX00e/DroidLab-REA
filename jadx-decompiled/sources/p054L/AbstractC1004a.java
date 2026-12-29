package p054L;

import java.util.ListIterator;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: L.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1004a implements ListIterator, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public int f3812i;

    /* JADX INFO: renamed from: j */
    public int f3813j;

    public AbstractC1004a(int i4, int i5) {
        this.f3812i = i4;
        this.f3813j = i5;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f3812i < this.f3813j;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f3812i > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f3812i;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f3812i - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
