package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.r */
/* JADX INFO: loaded from: classes.dex */
public final class C1972r implements ListIterator, Iterator {

    /* JADX INFO: renamed from: i */
    public final int f6695i;

    /* JADX INFO: renamed from: j */
    public int f6696j;

    /* JADX INFO: renamed from: k */
    public final AbstractC1978t f6697k;

    public C1972r(AbstractC1978t abstractC1978t, int i4) {
        int size = abstractC1978t.size();
        AbstractC1541a.m2820b0(i4, size);
        this.f6695i = size;
        this.f6696j = i4;
        this.f6697k = abstractC1978t;
    }

    /* JADX INFO: renamed from: a */
    public final Object m4038a(int i4) {
        return this.f6697k.get(i4);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f6696j < this.f6695i;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f6696j > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f6696j;
        this.f6696j = i4 + 1;
        return m4038a(i4);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f6696j;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f6696j - 1;
        this.f6696j = i4;
        return m4038a(i4);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f6696j - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
