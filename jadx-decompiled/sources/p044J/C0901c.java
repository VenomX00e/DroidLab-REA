package p044J;

import java.util.List;
import java.util.ListIterator;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: J.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0901c implements ListIterator, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public final Object f3515i;

    /* JADX INFO: renamed from: j */
    public int f3516j;

    public C0901c(int i4, List list) {
        this.f3515i = list;
        this.f3516j = i4;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final void add(Object obj) {
        this.f3515i.add(this.f3516j, obj);
        this.f3516j++;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f3516j < this.f3515i.size();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f3516j > 0;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i4 = this.f3516j;
        this.f3516j = i4 + 1;
        return this.f3515i.get(i4);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f3516j;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final Object previous() {
        int i4 = this.f3516j - 1;
        this.f3516j = i4;
        return this.f3515i.get(i4);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f3516j - 1;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i4 = this.f3516j - 1;
        this.f3516j = i4;
        this.f3515i.remove(i4);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final void set(Object obj) {
        this.f3515i.set(this.f3516j, obj);
    }
}
