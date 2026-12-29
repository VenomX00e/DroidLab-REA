package p054L;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: L.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1012i extends AbstractC1004a {

    /* JADX INFO: renamed from: k */
    public final C1010g f3833k;

    /* JADX INFO: renamed from: l */
    public int f3834l;

    /* JADX INFO: renamed from: m */
    public C1014k f3835m;

    /* JADX INFO: renamed from: n */
    public int f3836n;

    public C1012i(C1010g c1010g, int i4) {
        super(i4, c1010g.f3830p);
        this.f3833k = c1010g;
        this.f3834l = c1010g.m1849g();
        this.f3836n = -1;
        m1870b();
    }

    /* JADX INFO: renamed from: a */
    public final void m1869a() {
        if (this.f3834l != this.f3833k.m1849g()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // p054L.AbstractC1004a, java.util.ListIterator
    public final void add(Object obj) {
        m1869a();
        int i4 = this.f3812i;
        C1010g c1010g = this.f3833k;
        c1010g.add(i4, obj);
        this.f3812i++;
        this.f3813j = c1010g.mo1846b();
        this.f3834l = c1010g.m1849g();
        this.f3836n = -1;
        m1870b();
    }

    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX INFO: renamed from: b */
    public final void m1870b() {
        C1010g c1010g = this.f3833k;
        Object[] objArr = c1010g.f3828n;
        if (objArr == null) {
            this.f3835m = null;
            return;
        }
        int i4 = (c1010g.f3830p - 1) & (-32);
        int i5 = this.f3812i;
        if (i5 > i4) {
            i5 = i4;
        }
        int i6 = (c1010g.f3826l / 5) + 1;
        C1014k c1014k = this.f3835m;
        if (c1014k == null) {
            this.f3835m = new C1014k(objArr, i5, i4, i6);
            return;
        }
        c1014k.f3812i = i5;
        c1014k.f3813j = i4;
        c1014k.f3839k = i6;
        if (c1014k.f3840l.length < i6) {
            c1014k.f3840l = new Object[i6];
        }
        c1014k.f3840l[0] = objArr;
        ?? r6 = i5 == i4 ? 1 : 0;
        c1014k.f3841m = r6;
        c1014k.m1872b(i5 - r6, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        m1869a();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f3812i;
        this.f3836n = i4;
        C1014k c1014k = this.f3835m;
        C1010g c1010g = this.f3833k;
        if (c1014k == null) {
            Object[] objArr = c1010g.f3829o;
            this.f3812i = i4 + 1;
            return objArr[i4];
        }
        if (c1014k.hasNext()) {
            this.f3812i++;
            return c1014k.next();
        }
        Object[] objArr2 = c1010g.f3829o;
        int i5 = this.f3812i;
        this.f3812i = i5 + 1;
        return objArr2[i5 - c1014k.f3813j];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        m1869a();
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f3812i;
        this.f3836n = i4 - 1;
        C1014k c1014k = this.f3835m;
        C1010g c1010g = this.f3833k;
        if (c1014k == null) {
            Object[] objArr = c1010g.f3829o;
            int i5 = i4 - 1;
            this.f3812i = i5;
            return objArr[i5];
        }
        int i6 = c1014k.f3813j;
        if (i4 <= i6) {
            this.f3812i = i4 - 1;
            return c1014k.previous();
        }
        Object[] objArr2 = c1010g.f3829o;
        int i7 = i4 - 1;
        this.f3812i = i7;
        return objArr2[i7 - i6];
    }

    @Override // p054L.AbstractC1004a, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        m1869a();
        int i4 = this.f3836n;
        if (i4 == -1) {
            throw new IllegalStateException();
        }
        C1010g c1010g = this.f3833k;
        c1010g.mo1847c(i4);
        int i5 = this.f3836n;
        if (i5 < this.f3812i) {
            this.f3812i = i5;
        }
        this.f3813j = c1010g.mo1846b();
        this.f3834l = c1010g.m1849g();
        this.f3836n = -1;
        m1870b();
    }

    @Override // p054L.AbstractC1004a, java.util.ListIterator
    public final void set(Object obj) {
        m1869a();
        int i4 = this.f3836n;
        if (i4 == -1) {
            throw new IllegalStateException();
        }
        C1010g c1010g = this.f3833k;
        c1010g.set(i4, obj);
        this.f3834l = c1010g.m1849g();
        m1870b();
    }
}
