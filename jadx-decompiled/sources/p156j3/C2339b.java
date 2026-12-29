package p156j3;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: j3.b */
/* JADX INFO: loaded from: classes.dex */
public class C2339b implements Iterator, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f8122i;

    /* JADX INFO: renamed from: j */
    public int f8123j;

    /* JADX INFO: renamed from: k */
    public final Object f8124k;

    public /* synthetic */ C2339b(int i4, Object obj) {
        this.f8122i = i4;
        this.f8124k = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f8122i) {
            case 0:
                return this.f8123j < ((AbstractC2342e) this.f8124k).mo1002b();
            default:
                return this.f8123j < ((Object[]) this.f8124k).length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f8122i) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                AbstractC2342e abstractC2342e = (AbstractC2342e) this.f8124k;
                int i4 = this.f8123j;
                this.f8123j = i4 + 1;
                return abstractC2342e.get(i4);
            default:
                try {
                    Object[] objArr = (Object[]) this.f8124k;
                    int i5 = this.f8123j;
                    this.f8123j = i5 + 1;
                    return objArr[i5];
                } catch (ArrayIndexOutOfBoundsException e2) {
                    this.f8123j--;
                    throw new NoSuchElementException(e2.getMessage());
                }
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f8122i) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
