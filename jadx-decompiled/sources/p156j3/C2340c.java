package p156j3;

import java.util.ListIterator;
import java.util.NoSuchElementException;
import p005B.AbstractC0025a;

/* JADX INFO: renamed from: j3.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2340c extends C2339b implements ListIterator {

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ AbstractC2342e f8125l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2340c(AbstractC2342e abstractC2342e, int i4) {
        super(0, abstractC2342e);
        this.f8125l = abstractC2342e;
        int iMo1002b = abstractC2342e.mo1002b();
        if (i4 < 0 || i4 > iMo1002b) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, iMo1002b, "index: ", ", size: "));
        }
        this.f8123j = i4;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f8123j > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f8123j;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f8123j - 1;
        this.f8123j = i4;
        return this.f8125l.get(i4);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f8123j - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
