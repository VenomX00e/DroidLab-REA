package p176o;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import p019D3.C0384e;
import p216w3.AbstractC3283g;
import p216w3.AbstractC3284h;
import p221x3.InterfaceC3340a;
import p221x3.InterfaceC3344e;

/* JADX INFO: renamed from: o.C */
/* JADX INFO: loaded from: classes.dex */
public final class C2584C implements InterfaceC3344e, Set, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C2585D f8875i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C2585D f8876j;

    public C2584C(C2585D c2585d) {
        this.f8876j = c2585d;
        this.f8875i = c2585d;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.f8876j.m4985a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        AbstractC3284h.m5898e(collection, "elements");
        C2585D c2585d = this.f8876j;
        int i4 = c2585d.f8880d;
        for (Object obj : collection) {
            c2585d.f8878b[c2585d.m4988d(obj)] = obj;
        }
        return i4 != c2585d.f8880d;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f8876j.m4986b();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f8875i.m4987c(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        AbstractC3284h.m5898e(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.f8875i.m4987c(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f8875i.m4991g();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C0384e(this.f8876j);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f8876j.m4994j(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int iHashCode;
        int iNumberOfTrailingZeros;
        AbstractC3284h.m5898e(collection, "elements");
        C2585D c2585d = this.f8876j;
        int i4 = c2585d.f8880d;
        Iterator it = collection.iterator();
        while (true) {
            int i5 = 1;
            int i6 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next != null) {
                c2585d.getClass();
                iHashCode = next.hashCode();
            } else {
                iHashCode = 0;
            }
            int i7 = iHashCode * (-862048943);
            int i8 = i7 ^ (i7 << 16);
            int i9 = i8 & 127;
            int i10 = c2585d.f8879c;
            int i11 = (i8 >>> 7) & i10;
            while (true) {
                long[] jArr = c2585d.f8877a;
                int i12 = i11 >> 3;
                int i13 = (i11 & 7) << 3;
                int i14 = i5;
                int i15 = i6;
                long j4 = (((-i13) >> 63) & (jArr[i12 + i5] << (64 - i13))) | (jArr[i12] >>> i13);
                long j5 = (((long) i9) * 72340172838076673L) ^ j4;
                long j6 = -9187201950435737472L;
                long j7 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L);
                while (j7 != 0) {
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j7) >> 3) + i11) & i10;
                    long j8 = j6;
                    if (AbstractC3284h.m5894a(c2585d.f8878b[iNumberOfTrailingZeros], next)) {
                        break;
                    }
                    j7 &= j7 - 1;
                    j6 = j8;
                }
                if ((j4 & ((~j4) << 6) & j6) != 0) {
                    iNumberOfTrailingZeros = -1;
                    break;
                }
                i6 = i15 + 8;
                i11 = (i11 + i6) & i10;
                i5 = i14;
            }
            if (iNumberOfTrailingZeros >= 0) {
                c2585d.m4995k(iNumberOfTrailingZeros);
            }
        }
        return i4 != c2585d.f8880d;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        AbstractC3284h.m5898e(collection, "elements");
        C2585D c2585d = this.f8876j;
        long[] jArr = c2585d.f8877a;
        int length = jArr.length - 2;
        if (length < 0) {
            return false;
        }
        int i4 = 0;
        boolean z4 = false;
        while (true) {
            long j4 = jArr[i4];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8 - ((~(i4 - length)) >>> 31);
                for (int i6 = 0; i6 < i5; i6++) {
                    if ((255 & j4) < 128) {
                        int i7 = (i4 << 3) + i6;
                        if (!collection.contains(c2585d.f8878b[i7])) {
                            c2585d.m4995k(i7);
                            z4 = true;
                        }
                    }
                    j4 >>= 8;
                }
                if (i5 != 8) {
                    return z4;
                }
            }
            if (i4 == length) {
                return z4;
            }
            i4++;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f8875i.f8880d;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return AbstractC3283g.m5892a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        AbstractC3284h.m5898e(objArr, "array");
        return AbstractC3283g.m5893b(this, objArr);
    }
}
