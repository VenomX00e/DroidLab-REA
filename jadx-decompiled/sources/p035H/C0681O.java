package p035H;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: H.O */
/* JADX INFO: loaded from: classes.dex */
public final class C0681O implements Iterator, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2854i = 0;

    /* JADX INFO: renamed from: j */
    public final C0674K0 f2855j;

    /* JADX INFO: renamed from: k */
    public final int f2856k;

    /* JADX INFO: renamed from: l */
    public int f2857l;

    /* JADX INFO: renamed from: m */
    public int f2858m;

    public C0681O(C0674K0 c0674k0, int i4, int i5) {
        this.f2855j = c0674k0;
        this.f2856k = i5;
        this.f2857l = i4;
        this.f2858m = c0674k0.f2818o;
        if (c0674k0.f2817n) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f2854i) {
            case 0:
                return this.f2857l < this.f2856k;
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f2854i) {
            case 0:
                C0674K0 c0674k0 = this.f2855j;
                int i4 = c0674k0.f2818o;
                int i5 = this.f2858m;
                if (i4 != i5) {
                    throw new ConcurrentModificationException();
                }
                int i6 = this.f2857l;
                this.f2857l = C0713d.m1389i(c0674k0.f2812i, i6) + i6;
                return new C0676L0(c0674k0, i6, i5);
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f2854i) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C0681O(C0674K0 c0674k0, int i4, AbstractC0683P abstractC0683P, C0713d c0713d) {
        this.f2855j = c0674k0;
        this.f2856k = i4;
        this.f2857l = c0674k0.f2818o;
    }
}
