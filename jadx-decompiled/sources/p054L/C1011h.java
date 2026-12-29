package p054L;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: L.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1011h extends AbstractC1004a {

    /* JADX INFO: renamed from: k */
    public final Object[] f3831k;

    /* JADX INFO: renamed from: l */
    public final C1014k f3832l;

    public C1011h(Object[] objArr, Object[] objArr2, int i4, int i5, int i6) {
        super(i4, i5);
        this.f3831k = objArr2;
        int i7 = (i5 - 1) & (-32);
        this.f3832l = new C1014k(objArr, i4 > i7 ? i7 : i4, i7, i6);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        C1014k c1014k = this.f3832l;
        if (c1014k.hasNext()) {
            this.f3812i++;
            return c1014k.next();
        }
        int i4 = this.f3812i;
        this.f3812i = i4 + 1;
        return this.f3831k[i4 - c1014k.f3813j];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f3812i;
        C1014k c1014k = this.f3832l;
        int i5 = c1014k.f3813j;
        if (i4 <= i5) {
            this.f3812i = i4 - 1;
            return c1014k.previous();
        }
        int i6 = i4 - 1;
        this.f3812i = i6;
        return this.f3831k[i6 - i5];
    }
}
