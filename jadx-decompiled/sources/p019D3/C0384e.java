package p019D3;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import p062N.C1099a;
import p176o.C2583B;
import p176o.C2585D;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: D3.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0384e implements Iterator, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1904i;

    /* JADX INFO: renamed from: j */
    public Object f1905j;

    /* JADX INFO: renamed from: k */
    public int f1906k;

    /* JADX INFO: renamed from: l */
    public final Object f1907l;

    public C0384e(Object obj, Map map) {
        this.f1904i = 1;
        this.f1905j = obj;
        this.f1907l = map;
    }

    /* JADX INFO: renamed from: a */
    public void m895a() {
        Object objMo64h;
        C0383d c0383d = (C0383d) this.f1907l;
        if (this.f1906k == -2) {
            objMo64h = ((InterfaceC3202a) c0383d.f1902b).mo135a();
        } else {
            InterfaceC3204c interfaceC3204c = (InterfaceC3204c) c0383d.f1903c;
            Object obj = this.f1905j;
            AbstractC3284h.m5895b(obj);
            objMo64h = interfaceC3204c.mo64h(obj);
        }
        this.f1905j = objMo64h;
        this.f1906k = objMo64h == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1904i) {
            case 0:
                if (this.f1906k < 0) {
                    m895a();
                }
                return this.f1906k == 1;
            case 1:
                return this.f1906k < ((Map) this.f1907l).size();
            default:
                return ((C0386g) this.f1905j).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f1904i) {
            case 0:
                if (this.f1906k < 0) {
                    m895a();
                }
                if (this.f1906k == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f1905j;
                AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
                this.f1906k = -1;
                return obj;
            case 1:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.f1905j;
                this.f1906k++;
                Object obj3 = ((Map) this.f1907l).get(obj2);
                if (obj3 != null) {
                    this.f1905j = ((C1099a) obj3).f4089b;
                    return obj2;
                }
                throw new ConcurrentModificationException("Hash code of an element (" + obj2 + ") has changed after it was added to the persistent set.");
            default:
                return ((C0386g) this.f1905j).next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f1904i) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                int i4 = this.f1906k;
                if (i4 != -1) {
                    ((C2585D) this.f1907l).m4995k(i4);
                    this.f1906k = -1;
                    return;
                }
                return;
        }
    }

    public C0384e(C0383d c0383d) {
        this.f1904i = 0;
        this.f1907l = c0383d;
        this.f1906k = -2;
    }

    public C0384e(C2585D c2585d) {
        this.f1904i = 2;
        this.f1907l = c2585d;
        this.f1906k = -1;
        this.f1905j = AbstractC0388i.m904C(new C2583B(c2585d, this, null));
    }
}
