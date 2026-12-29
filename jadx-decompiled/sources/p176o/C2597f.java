package p176o;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2349l;
import p180p.AbstractC2673a;
import p216w3.AbstractC3284h;
import p221x3.InterfaceC3341b;
import p221x3.InterfaceC3344e;

/* JADX INFO: renamed from: o.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2597f implements Collection, Set, InterfaceC3341b, InterfaceC3344e {

    /* JADX INFO: renamed from: i */
    public int[] f8906i = AbstractC2673a.f9075a;

    /* JADX INFO: renamed from: j */
    public Object[] f8907j = AbstractC2673a.f9077c;

    /* JADX INFO: renamed from: k */
    public int f8908k;

    public C2597f(int i4) {
        if (i4 > 0) {
            AbstractC2605n.m5025a(this, i4);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i4;
        int iM5026b;
        int i5 = this.f8908k;
        if (obj == null) {
            iM5026b = AbstractC2605n.m5026b(this, null, 0);
            i4 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i4 = iHashCode;
            iM5026b = AbstractC2605n.m5026b(this, obj, iHashCode);
        }
        if (iM5026b >= 0) {
            return false;
        }
        int i6 = ~iM5026b;
        int[] iArr = this.f8906i;
        if (i5 >= iArr.length) {
            int i7 = 8;
            if (i5 >= 8) {
                i7 = (i5 >> 1) + i5;
            } else if (i5 < 4) {
                i7 = 4;
            }
            Object[] objArr = this.f8907j;
            int[] iArr2 = new int[i7];
            this.f8906i = iArr2;
            this.f8907j = new Object[i7];
            if (i5 != this.f8908k) {
                throw new ConcurrentModificationException();
            }
            if (iArr2.length != 0) {
                AbstractC2348k.m4534p0(0, iArr.length, 6, iArr, iArr2);
                AbstractC2348k.m4535q0(objArr, this.f8907j, 0, objArr.length, 6);
            }
        }
        if (i6 < i5) {
            int[] iArr3 = this.f8906i;
            int i8 = i6 + 1;
            AbstractC2348k.m4532n0(i8, i6, i5, iArr3, iArr3);
            Object[] objArr2 = this.f8907j;
            AbstractC2348k.m4533o0(objArr2, objArr2, i8, i6, i5);
        }
        int i9 = this.f8908k;
        if (i5 == i9) {
            int[] iArr4 = this.f8906i;
            if (i6 < iArr4.length) {
                iArr4[i6] = i4;
                this.f8907j[i6] = obj;
                this.f8908k = i9 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        AbstractC3284h.m5898e(collection, "elements");
        int size = collection.size() + this.f8908k;
        int i4 = this.f8908k;
        int[] iArr = this.f8906i;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f8907j;
            int[] iArr2 = new int[size];
            this.f8906i = iArr2;
            this.f8907j = new Object[size];
            if (i4 > 0) {
                AbstractC2348k.m4534p0(0, i4, 6, iArr, iArr2);
                AbstractC2348k.m4535q0(objArr, this.f8907j, 0, this.f8908k, 6);
            }
        }
        if (this.f8908k != i4) {
            throw new ConcurrentModificationException();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    /* JADX INFO: renamed from: b */
    public final Object m5016b(int i4) {
        int i5 = this.f8908k;
        Object[] objArr = this.f8907j;
        Object obj = objArr[i4];
        if (i5 <= 1) {
            clear();
            return obj;
        }
        int i6 = i5 - 1;
        int[] iArr = this.f8906i;
        if (iArr.length <= 8 || i5 >= iArr.length / 3) {
            if (i4 < i6) {
                int i7 = i4 + 1;
                AbstractC2348k.m4532n0(i4, i7, i5, iArr, iArr);
                Object[] objArr2 = this.f8907j;
                AbstractC2348k.m4533o0(objArr2, objArr2, i4, i7, i5);
            }
            this.f8907j[i6] = null;
        } else {
            int i8 = i5 > 8 ? i5 + (i5 >> 1) : 8;
            int[] iArr2 = new int[i8];
            this.f8906i = iArr2;
            this.f8907j = new Object[i8];
            if (i4 > 0) {
                AbstractC2348k.m4534p0(0, i4, 6, iArr, iArr2);
                AbstractC2348k.m4535q0(objArr, this.f8907j, 0, i4, 6);
            }
            if (i4 < i6) {
                int i9 = i4 + 1;
                AbstractC2348k.m4532n0(i4, i9, i5, iArr, this.f8906i);
                AbstractC2348k.m4533o0(objArr, this.f8907j, i4, i9, i5);
            }
        }
        if (i5 != this.f8908k) {
            throw new ConcurrentModificationException();
        }
        this.f8908k = i6;
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f8908k != 0) {
            this.f8906i = AbstractC2673a.f9075a;
            this.f8907j = AbstractC2673a.f9077c;
            this.f8908k = 0;
        }
        if (this.f8908k != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? AbstractC2605n.m5026b(this, null, 0) : AbstractC2605n.m5026b(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        AbstractC3284h.m5898e(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.f8908k != ((Set) obj).size()) {
            return false;
        }
        try {
            int i4 = this.f8908k;
            for (int i5 = 0; i5 < i4; i5++) {
                if (!((Set) obj).contains(this.f8907j[i5])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f8906i;
        int i4 = this.f8908k;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            i5 += iArr[i6];
        }
        return i5;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f8908k <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C2592a(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iM5026b = obj == null ? AbstractC2605n.m5026b(this, null, 0) : AbstractC2605n.m5026b(this, obj, obj.hashCode());
        if (iM5026b < 0) {
            return false;
        }
        m5016b(iM5026b);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        AbstractC3284h.m5898e(collection, "elements");
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        AbstractC3284h.m5898e(collection, "elements");
        boolean z4 = false;
        for (int i4 = this.f8908k - 1; -1 < i4; i4--) {
            if (!AbstractC2349l.m4543O(collection, this.f8907j[i4])) {
                m5016b(i4);
                z4 = true;
            }
        }
        return z4;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f8908k;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return AbstractC2348k.m4536r0(this.f8907j, 0, this.f8908k);
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f8908k * 14);
        sb.append('{');
        int i4 = this.f8908k;
        for (int i5 = 0; i5 < i4; i5++) {
            if (i5 > 0) {
                sb.append(", ");
            }
            Object obj = this.f8907j[i5];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        AbstractC3284h.m5897d(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        AbstractC3284h.m5898e(objArr, "array");
        int i4 = this.f8908k;
        if (objArr.length < i4) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i4);
        } else if (objArr.length > i4) {
            objArr[i4] = null;
        }
        AbstractC2348k.m4533o0(this.f8907j, objArr, 0, 0, this.f8908k);
        return objArr;
    }
}
