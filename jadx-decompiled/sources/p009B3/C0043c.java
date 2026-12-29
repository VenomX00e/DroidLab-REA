package p009B3;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: B3.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0043c implements Iterator, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public final int f110i;

    /* JADX INFO: renamed from: j */
    public final int f111j;

    /* JADX INFO: renamed from: k */
    public boolean f112k;

    /* JADX INFO: renamed from: l */
    public int f113l;

    public C0043c(int i4, int i5, int i6) {
        this.f110i = i6;
        this.f111j = i5;
        boolean z4 = false;
        if (i6 <= 0 ? i4 >= i5 : i4 <= i5) {
            z4 = true;
        }
        this.f112k = z4;
        this.f113l = z4 ? i4 : i5;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f112k;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(nextInt());
    }

    public final int nextInt() {
        int i4 = this.f113l;
        if (i4 != this.f111j) {
            this.f113l = this.f110i + i4;
            return i4;
        }
        if (!this.f112k) {
            throw new NoSuchElementException();
        }
        this.f112k = false;
        return i4;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
