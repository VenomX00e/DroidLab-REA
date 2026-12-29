package p176o;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: o.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2592a implements Iterator, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public int f8892i;

    /* JADX INFO: renamed from: j */
    public int f8893j;

    /* JADX INFO: renamed from: k */
    public boolean f8894k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f8895l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f8896m;

    public C2592a(int i4) {
        this.f8892i = i4;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8893j < this.f8892i;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objM5006e;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f8893j;
        switch (this.f8895l) {
            case 0:
                objM5006e = ((C2596e) this.f8896m).m5006e(i4);
                break;
            case 1:
                objM5006e = ((C2596e) this.f8896m).m5009h(i4);
                break;
            default:
                objM5006e = ((C2597f) this.f8896m).f8907j[i4];
                break;
        }
        this.f8893j++;
        this.f8894k = true;
        return objM5006e;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f8894k) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i4 = this.f8893j - 1;
        this.f8893j = i4;
        switch (this.f8895l) {
            case 0:
                ((C2596e) this.f8896m).m5007f(i4);
                break;
            case 1:
                ((C2596e) this.f8896m).m5007f(i4);
                break;
            default:
                ((C2597f) this.f8896m).m5016b(i4);
                break;
        }
        this.f8892i--;
        this.f8894k = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2592a(C2597f c2597f) {
        this(c2597f.f8908k);
        this.f8895l = 2;
        this.f8896m = c2597f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2592a(C2596e c2596e, int i4) {
        this(c2596e.f8888k);
        this.f8895l = i4;
        switch (i4) {
            case 1:
                this.f8896m = c2596e;
                this(c2596e.f8888k);
                break;
            default:
                this.f8896m = c2596e;
                break;
        }
    }
}
