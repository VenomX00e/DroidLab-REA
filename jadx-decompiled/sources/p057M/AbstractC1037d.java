package p057M;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p216w3.AbstractC3284h;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: M.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1037d implements Iterator, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public final AbstractC1047n[] f3889i;

    /* JADX INFO: renamed from: j */
    public int f3890j;

    /* JADX INFO: renamed from: k */
    public boolean f3891k = true;

    public AbstractC1037d(C1046m c1046m, AbstractC1047n[] abstractC1047nArr) {
        this.f3889i = abstractC1047nArr;
        abstractC1047nArr[0].m1931a(c1046m.f3907d, Integer.bitCount(c1046m.f3904a) * 2, 0);
        this.f3890j = 0;
        m1904a();
    }

    /* JADX INFO: renamed from: a */
    public final void m1904a() {
        int i4 = this.f3890j;
        AbstractC1047n[] abstractC1047nArr = this.f3889i;
        AbstractC1047n abstractC1047n = abstractC1047nArr[i4];
        if (abstractC1047n.f3910k < abstractC1047n.f3909j) {
            return;
        }
        while (-1 < i4) {
            int iM1905b = m1905b(i4);
            if (iM1905b == -1) {
                AbstractC1047n abstractC1047n2 = abstractC1047nArr[i4];
                int i5 = abstractC1047n2.f3910k;
                Object[] objArr = abstractC1047n2.f3908i;
                if (i5 < objArr.length) {
                    int length = objArr.length;
                    abstractC1047n2.f3910k = i5 + 1;
                    iM1905b = m1905b(i4);
                }
            }
            if (iM1905b != -1) {
                this.f3890j = iM1905b;
                return;
            }
            if (i4 > 0) {
                AbstractC1047n abstractC1047n3 = abstractC1047nArr[i4 - 1];
                int i6 = abstractC1047n3.f3910k;
                int length2 = abstractC1047n3.f3908i.length;
                abstractC1047n3.f3910k = i6 + 1;
            }
            abstractC1047nArr[i4].m1931a(C1046m.f3903e.f3907d, 0, 0);
            i4--;
        }
        this.f3891k = false;
    }

    /* JADX INFO: renamed from: b */
    public final int m1905b(int i4) {
        AbstractC1047n[] abstractC1047nArr = this.f3889i;
        AbstractC1047n abstractC1047n = abstractC1047nArr[i4];
        int i5 = abstractC1047n.f3910k;
        if (i5 < abstractC1047n.f3909j) {
            return i4;
        }
        Object[] objArr = abstractC1047n.f3908i;
        if (i5 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i5];
        AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        C1046m c1046m = (C1046m) obj;
        if (i4 == 6) {
            AbstractC1047n abstractC1047n2 = abstractC1047nArr[i4 + 1];
            Object[] objArr2 = c1046m.f3907d;
            abstractC1047n2.m1931a(objArr2, objArr2.length, 0);
        } else {
            abstractC1047nArr[i4 + 1].m1931a(c1046m.f3907d, Integer.bitCount(c1046m.f3904a) * 2, 0);
        }
        return m1905b(i4 + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3891k;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f3891k) {
            throw new NoSuchElementException();
        }
        Object next = this.f3889i[this.f3890j].next();
        m1904a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
