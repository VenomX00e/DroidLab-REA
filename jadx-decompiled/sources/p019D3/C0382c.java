package p019D3;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p018D2.C0344r;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: D3.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0382c implements Iterator, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public final Iterator f1897i;

    /* JADX INFO: renamed from: j */
    public int f1898j = -1;

    /* JADX INFO: renamed from: k */
    public Object f1899k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0383d f1900l;

    public C0382c(C0383d c0383d) {
        this.f1900l = c0383d;
        this.f1897i = new C0391l((C0383d) c0383d.f1902b);
    }

    /* JADX INFO: renamed from: a */
    public final void m894a() {
        Object next;
        do {
            Iterator it = this.f1897i;
            if (!it.hasNext()) {
                this.f1898j = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) ((C0344r) this.f1900l.f1903c).mo64h(next)).booleanValue());
        this.f1899k = next;
        this.f1898j = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f1898j == -1) {
            m894a();
        }
        return this.f1898j == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f1898j == -1) {
            m894a();
        }
        if (this.f1898j == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.f1899k;
        this.f1899k = null;
        this.f1898j = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
