package p186q0;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import p079R.C1306x;
import p087T.AbstractC1363k;
import p156j3.AbstractC2350m;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3283g;
import p216w3.AbstractC3284h;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: q0.o */
/* JADX INFO: loaded from: classes.dex */
public final class C2789o implements List, InterfaceC3340a {

    /* JADX INFO: renamed from: l */
    public int f9555l;

    /* JADX INFO: renamed from: i */
    public Object[] f9552i = new Object[16];

    /* JADX INFO: renamed from: j */
    public long[] f9553j = new long[16];

    /* JADX INFO: renamed from: k */
    public int f9554k = -1;

    /* JADX INFO: renamed from: m */
    public boolean f9556m = true;

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i4, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: b */
    public final long m5426b() {
        long jM5277a = AbstractC2739D.m5277a(Float.POSITIVE_INFINITY, false);
        int i4 = this.f9554k + 1;
        int iM4588q = AbstractC2350m.m4588q(this);
        if (i4 <= iM4588q) {
            while (true) {
                long j4 = this.f9553j[i4];
                if (AbstractC2739D.m5284h(j4, jM5277a) < 0) {
                    jM5277a = j4;
                }
                if (Float.intBitsToFloat((int) (jM5277a >> 32)) < 0.0f && ((int) (4294967295L & jM5277a)) != 0) {
                    return jM5277a;
                }
                if (i4 != iM4588q) {
                    i4++;
                }
            }
        }
        return jM5277a;
    }

    /* JADX INFO: renamed from: c */
    public final void m5427c(AbstractC1363k abstractC1363k, float f, boolean z4, InterfaceC3202a interfaceC3202a) {
        int i4 = this.f9554k;
        int i5 = i4 + 1;
        this.f9554k = i5;
        Object[] objArr = this.f9552i;
        if (i5 >= objArr.length) {
            int length = objArr.length + 16;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, length);
            AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
            this.f9552i = objArrCopyOf;
            long[] jArrCopyOf = Arrays.copyOf(this.f9553j, length);
            AbstractC3284h.m5897d(jArrCopyOf, "copyOf(this, newSize)");
            this.f9553j = jArrCopyOf;
        }
        Object[] objArr2 = this.f9552i;
        int i6 = this.f9554k;
        objArr2[i6] = abstractC1363k;
        this.f9553j[i6] = AbstractC2739D.m5277a(f, z4);
        m5428d();
        interfaceC3202a.mo135a();
        this.f9554k = i4;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f9554k = -1;
        m5428d();
        this.f9556m = true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof AbstractC1363k) && indexOf((AbstractC1363k) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((AbstractC1363k) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m5428d() {
        int i4 = this.f9554k + 1;
        int iM4588q = AbstractC2350m.m4588q(this);
        if (i4 <= iM4588q) {
            while (true) {
                this.f9552i[i4] = null;
                if (i4 == iM4588q) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        this.f9555l = this.f9554k + 1;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        Object obj = this.f9552i[i4];
        AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (AbstractC1363k) obj;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof AbstractC1363k)) {
            return -1;
        }
        AbstractC1363k abstractC1363k = (AbstractC1363k) obj;
        int iM4588q = AbstractC2350m.m4588q(this);
        if (iM4588q >= 0) {
            int i4 = 0;
            while (!AbstractC3284h.m5894a(this.f9552i[i4], abstractC1363k)) {
                if (i4 != iM4588q) {
                    i4++;
                }
            }
            return i4;
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f9555l == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C1306x(this, 0, 7);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof AbstractC1363k)) {
            return -1;
        }
        AbstractC1363k abstractC1363k = (AbstractC1363k) obj;
        for (int iM4588q = AbstractC2350m.m4588q(this); -1 < iM4588q; iM4588q--) {
            if (AbstractC3284h.m5894a(this.f9552i[iM4588q], abstractC1363k)) {
                return iM4588q;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C1306x(this, 0, 7);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i4) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i4, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f9555l;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i4, int i5) {
        return new C2787n(this, i4, i5);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return AbstractC3283g.m5892a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i4) {
        return new C1306x(this, i4, 6);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC3283g.m5893b(this, objArr);
    }
}
