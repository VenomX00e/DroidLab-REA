package p054L;

import java.util.NoSuchElementException;
import p019D3.AbstractC0388i;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: L.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1014k extends AbstractC1004a {

    /* JADX INFO: renamed from: k */
    public int f3839k;

    /* JADX INFO: renamed from: l */
    public Object[] f3840l;

    /* JADX INFO: renamed from: m */
    public boolean f3841m;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public C1014k(Object[] objArr, int i4, int i5, int i6) {
        super(i4, i5);
        this.f3839k = i6;
        Object[] objArr2 = new Object[i6];
        this.f3840l = objArr2;
        ?? r5 = i4 == i5 ? 1 : 0;
        this.f3841m = r5;
        objArr2[0] = objArr;
        m1872b(i4 - r5, 1);
    }

    /* JADX INFO: renamed from: a */
    public final Object m1871a() {
        int i4 = this.f3812i & 31;
        Object obj = this.f3840l[this.f3839k - 1];
        AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return ((Object[]) obj)[i4];
    }

    /* JADX INFO: renamed from: b */
    public final void m1872b(int i4, int i5) {
        int i6 = (this.f3839k - i5) * 5;
        while (i5 < this.f3839k) {
            Object[] objArr = this.f3840l;
            Object obj = objArr[i5 - 1];
            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr[i5] = ((Object[]) obj)[AbstractC0388i.m902A(i4, i6)];
            i6 -= 5;
            i5++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1873c(int i4) {
        int i5 = 0;
        while (AbstractC0388i.m902A(this.f3812i, i5) == i4) {
            i5 += 5;
        }
        if (i5 > 0) {
            m1872b(this.f3812i, ((this.f3839k - 1) - (i5 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objM1871a = m1871a();
        int i4 = this.f3812i + 1;
        this.f3812i = i4;
        if (i4 == this.f3813j) {
            this.f3841m = true;
            return objM1871a;
        }
        m1873c(0);
        return objM1871a;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f3812i--;
        if (this.f3841m) {
            this.f3841m = false;
            return m1871a();
        }
        m1873c(31);
        return m1871a();
    }
}
