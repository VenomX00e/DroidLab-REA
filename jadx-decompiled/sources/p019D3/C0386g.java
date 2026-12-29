package p019D3;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p152i3.C2246m;
import p171m3.C2548i;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p179o3.AbstractC2671h;
import p216w3.AbstractC3284h;
import p221x3.InterfaceC3340a;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D3.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0386g implements Iterator, InterfaceC2542c, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public int f1908i;

    /* JADX INFO: renamed from: j */
    public Object f1909j;

    /* JADX INFO: renamed from: k */
    public InterfaceC2542c f1910k;

    /* JADX INFO: renamed from: a */
    public final RuntimeException m896a() {
        int i4 = this.f1908i;
        if (i4 == 4) {
            return new NoSuchElementException();
        }
        if (i4 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f1908i);
    }

    /* JADX INFO: renamed from: b */
    public final void m897b(Object obj, AbstractC2671h abstractC2671h) {
        this.f1909j = obj;
        this.f1908i = 3;
        this.f1910k = abstractC2671h;
    }

    @Override // p171m3.InterfaceC2542c
    public final InterfaceC2547h getContext() {
        return C2548i.f8781i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i4;
        while (true) {
            i4 = this.f1908i;
            if (i4 != 0) {
                break;
            }
            this.f1908i = 5;
            InterfaceC2542c interfaceC2542c = this.f1910k;
            AbstractC3284h.m5895b(interfaceC2542c);
            this.f1910k = null;
            interfaceC2542c.resumeWith(C2246m.f7694a);
        }
        if (i4 == 1) {
            AbstractC3284h.m5895b(null);
            throw null;
        }
        if (i4 == 2 || i4 == 3) {
            return true;
        }
        if (i4 == 4) {
            return false;
        }
        throw m896a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i4 = this.f1908i;
        if (i4 == 0 || i4 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i4 == 2) {
            this.f1908i = 1;
            AbstractC3284h.m5895b(null);
            throw null;
        }
        if (i4 != 3) {
            throw m896a();
        }
        this.f1908i = 0;
        Object obj = this.f1909j;
        this.f1909j = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // p171m3.InterfaceC2542c
    public final void resumeWith(Object obj) {
        AbstractC3457a.m6026U(obj);
        this.f1908i = 4;
    }
}
