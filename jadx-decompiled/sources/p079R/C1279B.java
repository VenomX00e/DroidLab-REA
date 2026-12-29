package p079R;

import java.util.ListIterator;
import p216w3.C3293q;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: R.B */
/* JADX INFO: loaded from: classes.dex */
public final class C1279B implements ListIterator, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C3293q f4641i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C1280C f4642j;

    public C1279B(C3293q c3293q, C1280C c1280c) {
        this.f4641i = c3293q;
        this.f4642j = c1280c;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f4641i.f11162i < this.f4642j.f4646l - 1;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f4641i.f11162i >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        C3293q c3293q = this.f4641i;
        int i4 = c3293q.f11162i + 1;
        C1280C c1280c = this.f4642j;
        AbstractC1302t.m2328a(i4, c1280c.f4646l);
        c3293q.f11162i = i4;
        return c1280c.get(i4);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f4641i.f11162i + 1;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        C3293q c3293q = this.f4641i;
        int i4 = c3293q.f11162i;
        C1280C c1280c = this.f4642j;
        AbstractC1302t.m2328a(i4, c1280c.f4646l);
        c3293q.f11162i = i4 - 1;
        return c1280c.get(i4);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f4641i.f11162i;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }
}
