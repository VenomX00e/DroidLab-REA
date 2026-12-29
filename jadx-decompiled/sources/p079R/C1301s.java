package p079R;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p020E.C0395d;
import p035H.C0713d;
import p054L.AbstractC1006c;
import p054L.C1005b;
import p054L.C1010g;
import p054L.C1013j;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3283g;
import p216w3.AbstractC3284h;
import p221x3.InterfaceC3342c;

/* JADX INFO: renamed from: R.s */
/* JADX INFO: loaded from: classes.dex */
public final class C1301s implements InterfaceC1307y, List, RandomAccess, InterfaceC3342c {

    /* JADX INFO: renamed from: i */
    public C1300r f4718i;

    public C1301s() {
        C1013j c1013j = C1013j.f3837j;
        C1300r c1300r = new C1300r(c1013j);
        if (AbstractC1298p.f4704a.get() != null) {
            C1300r c1300r2 = new C1300r(c1013j);
            c1300r2.f4639a = 1;
            c1300r.f4640b = c1300r2;
        }
        this.f4718i = c1300r;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i4;
        AbstractC1006c abstractC1006c;
        boolean z4;
        AbstractC1290h abstractC1290hM2312k;
        do {
            Object obj2 = AbstractC1302t.f4719a;
            synchronized (obj2) {
                C1300r c1300r = this.f4718i;
                AbstractC3284h.m5896c(c1300r, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C1300r c1300r2 = (C1300r) AbstractC1298p.m2310i(c1300r);
                i4 = c1300r2.f4716d;
                abstractC1006c = c1300r2.f4715c;
            }
            AbstractC3284h.m5895b(abstractC1006c);
            AbstractC1006c abstractC1006cMo1823d = abstractC1006c.mo1823d(obj);
            z4 = false;
            if (abstractC1006cMo1823d.equals(abstractC1006c)) {
                return false;
            }
            C1300r c1300r3 = this.f4718i;
            AbstractC3284h.m5896c(c1300r3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC1298p.f4705b) {
                abstractC1290hM2312k = AbstractC1298p.m2312k();
                C1300r c1300r4 = (C1300r) AbstractC1298p.m2324w(c1300r3, this, abstractC1290hM2312k);
                synchronized (obj2) {
                    int i5 = c1300r4.f4716d;
                    if (i5 == i4) {
                        c1300r4.f4715c = abstractC1006cMo1823d;
                        c1300r4.f4717e++;
                        c1300r4.f4716d = i5 + 1;
                        z4 = true;
                    }
                }
            }
            AbstractC1298p.m2315n(abstractC1290hM2312k, this);
        } while (!z4);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        return m2327h(new C0395d(i4, collection));
    }

    @Override // p079R.InterfaceC1307y
    /* JADX INFO: renamed from: b */
    public final AbstractC1278A mo1290b() {
        return this.f4718i;
    }

    @Override // p079R.InterfaceC1307y
    /* JADX INFO: renamed from: c */
    public final void mo1291c(AbstractC1278A abstractC1278A) {
        abstractC1278A.f4640b = this.f4718i;
        this.f4718i = (C1300r) abstractC1278A;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        AbstractC1290h abstractC1290hM2312k;
        C1300r c1300r = this.f4718i;
        AbstractC3284h.m5896c(c1300r, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        synchronized (AbstractC1298p.f4705b) {
            abstractC1290hM2312k = AbstractC1298p.m2312k();
            C1300r c1300r2 = (C1300r) AbstractC1298p.m2324w(c1300r, this, abstractC1290hM2312k);
            synchronized (AbstractC1302t.f4719a) {
                c1300r2.f4715c = C1013j.f3837j;
                c1300r2.f4716d++;
                c1300r2.f4717e++;
            }
        }
        AbstractC1298p.m2315n(abstractC1290hM2312k, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return m2325f().f4715c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return m2325f().f4715c.containsAll(collection);
    }

    /* JADX INFO: renamed from: f */
    public final C1300r m2325f() {
        C1300r c1300r = this.f4718i;
        AbstractC3284h.m5896c(c1300r, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return (C1300r) AbstractC1298p.m2321t(c1300r, this);
    }

    /* JADX INFO: renamed from: g */
    public final int m2326g() {
        C1300r c1300r = this.f4718i;
        AbstractC3284h.m5896c(c1300r, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return ((C1300r) AbstractC1298p.m2310i(c1300r)).f4717e;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        return m2325f().f4715c.get(i4);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m2327h(InterfaceC3204c interfaceC3204c) {
        int i4;
        AbstractC1006c abstractC1006c;
        Object objMo64h;
        AbstractC1290h abstractC1290hM2312k;
        boolean z4;
        do {
            Object obj = AbstractC1302t.f4719a;
            synchronized (obj) {
                C1300r c1300r = this.f4718i;
                AbstractC3284h.m5896c(c1300r, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C1300r c1300r2 = (C1300r) AbstractC1298p.m2310i(c1300r);
                i4 = c1300r2.f4716d;
                abstractC1006c = c1300r2.f4715c;
            }
            AbstractC3284h.m5895b(abstractC1006c);
            C1010g c1010gMo1825g = abstractC1006c.mo1825g();
            objMo64h = interfaceC3204c.mo64h(c1010gMo1825g);
            AbstractC1006c abstractC1006cM1848d = c1010gMo1825g.m1848d();
            if (AbstractC3284h.m5894a(abstractC1006cM1848d, abstractC1006c)) {
                break;
            }
            C1300r c1300r3 = this.f4718i;
            AbstractC3284h.m5896c(c1300r3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC1298p.f4705b) {
                abstractC1290hM2312k = AbstractC1298p.m2312k();
                C1300r c1300r4 = (C1300r) AbstractC1298p.m2324w(c1300r3, this, abstractC1290hM2312k);
                synchronized (obj) {
                    int i5 = c1300r4.f4716d;
                    if (i5 == i4) {
                        c1300r4.f4715c = abstractC1006cM1848d;
                        c1300r4.f4716d = i5 + 1;
                        z4 = true;
                        c1300r4.f4717e++;
                    } else {
                        z4 = false;
                    }
                }
            }
            AbstractC1298p.m2315n(abstractC1290hM2312k, this);
        } while (!z4);
        return ((Boolean) objMo64h).booleanValue();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return m2325f().f4715c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return m2325f().f4715c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return m2325f().f4715c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C1306x(this, 0);
    }

    @Override // java.util.List
    public final Object remove(int i4) {
        int i5;
        AbstractC1006c abstractC1006c;
        AbstractC1290h abstractC1290hM2312k;
        boolean z4;
        Object obj = get(i4);
        do {
            Object obj2 = AbstractC1302t.f4719a;
            synchronized (obj2) {
                C1300r c1300r = this.f4718i;
                AbstractC3284h.m5896c(c1300r, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C1300r c1300r2 = (C1300r) AbstractC1298p.m2310i(c1300r);
                i5 = c1300r2.f4716d;
                abstractC1006c = c1300r2.f4715c;
            }
            AbstractC3284h.m5895b(abstractC1006c);
            AbstractC1006c abstractC1006cMo1827i = abstractC1006c.mo1827i(i4);
            if (abstractC1006cMo1827i.equals(abstractC1006c)) {
                break;
            }
            C1300r c1300r3 = this.f4718i;
            AbstractC3284h.m5896c(c1300r3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC1298p.f4705b) {
                abstractC1290hM2312k = AbstractC1298p.m2312k();
                C1300r c1300r4 = (C1300r) AbstractC1298p.m2324w(c1300r3, this, abstractC1290hM2312k);
                synchronized (obj2) {
                    int i6 = c1300r4.f4716d;
                    if (i6 == i5) {
                        c1300r4.f4715c = abstractC1006cMo1827i;
                        z4 = true;
                        c1300r4.f4717e++;
                        c1300r4.f4716d = i6 + 1;
                    } else {
                        z4 = false;
                    }
                }
            }
            AbstractC1298p.m2315n(abstractC1290hM2312k, this);
        } while (!z4);
        return obj;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i4;
        AbstractC1006c abstractC1006c;
        boolean z4;
        AbstractC1290h abstractC1290hM2312k;
        do {
            Object obj = AbstractC1302t.f4719a;
            synchronized (obj) {
                C1300r c1300r = this.f4718i;
                AbstractC3284h.m5896c(c1300r, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C1300r c1300r2 = (C1300r) AbstractC1298p.m2310i(c1300r);
                i4 = c1300r2.f4716d;
                abstractC1006c = c1300r2.f4715c;
            }
            AbstractC3284h.m5895b(abstractC1006c);
            z4 = false;
            AbstractC1006c abstractC1006cMo1826h = abstractC1006c.mo1826h(new C1005b(0, collection));
            if (AbstractC3284h.m5894a(abstractC1006cMo1826h, abstractC1006c)) {
                return false;
            }
            C1300r c1300r3 = this.f4718i;
            AbstractC3284h.m5896c(c1300r3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC1298p.f4705b) {
                abstractC1290hM2312k = AbstractC1298p.m2312k();
                C1300r c1300r4 = (C1300r) AbstractC1298p.m2324w(c1300r3, this, abstractC1290hM2312k);
                synchronized (obj) {
                    int i5 = c1300r4.f4716d;
                    if (i5 == i4) {
                        c1300r4.f4715c = abstractC1006cMo1826h;
                        c1300r4.f4717e++;
                        c1300r4.f4716d = i5 + 1;
                        z4 = true;
                    }
                }
            }
            AbstractC1298p.m2315n(abstractC1290hM2312k, this);
        } while (!z4);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return m2327h(new C1005b(2, collection));
    }

    @Override // java.util.List
    public final Object set(int i4, Object obj) {
        int i5;
        AbstractC1006c abstractC1006c;
        AbstractC1290h abstractC1290hM2312k;
        boolean z4;
        Object obj2 = get(i4);
        do {
            Object obj3 = AbstractC1302t.f4719a;
            synchronized (obj3) {
                C1300r c1300r = this.f4718i;
                AbstractC3284h.m5896c(c1300r, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C1300r c1300r2 = (C1300r) AbstractC1298p.m2310i(c1300r);
                i5 = c1300r2.f4716d;
                abstractC1006c = c1300r2.f4715c;
            }
            AbstractC3284h.m5895b(abstractC1006c);
            AbstractC1006c abstractC1006cMo1828j = abstractC1006c.mo1828j(i4, obj);
            if (abstractC1006cMo1828j.equals(abstractC1006c)) {
                break;
            }
            C1300r c1300r3 = this.f4718i;
            AbstractC3284h.m5896c(c1300r3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC1298p.f4705b) {
                abstractC1290hM2312k = AbstractC1298p.m2312k();
                C1300r c1300r4 = (C1300r) AbstractC1298p.m2324w(c1300r3, this, abstractC1290hM2312k);
                synchronized (obj3) {
                    int i6 = c1300r4.f4716d;
                    if (i6 == i5) {
                        c1300r4.f4715c = abstractC1006cMo1828j;
                        c1300r4.f4716d = i6 + 1;
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
            }
            AbstractC1298p.m2315n(abstractC1290hM2312k, this);
        } while (!z4);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return m2325f().f4715c.mo1002b();
    }

    @Override // java.util.List
    public final List subList(int i4, int i5) {
        if (i4 >= 0 && i4 <= i5 && i5 <= size()) {
            return new C1280C(this, i4, i5);
        }
        C0713d.m1377O("fromIndex or toIndex are out of bounds");
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return AbstractC3283g.m5892a(this);
    }

    public final String toString() {
        C1300r c1300r = this.f4718i;
        AbstractC3284h.m5896c(c1300r, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((C1300r) AbstractC1298p.m2310i(c1300r)).f4715c + ")@" + hashCode();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i4;
        AbstractC1006c abstractC1006c;
        boolean z4;
        AbstractC1290h abstractC1290hM2312k;
        do {
            Object obj = AbstractC1302t.f4719a;
            synchronized (obj) {
                C1300r c1300r = this.f4718i;
                AbstractC3284h.m5896c(c1300r, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C1300r c1300r2 = (C1300r) AbstractC1298p.m2310i(c1300r);
                i4 = c1300r2.f4716d;
                abstractC1006c = c1300r2.f4715c;
            }
            AbstractC3284h.m5895b(abstractC1006c);
            AbstractC1006c abstractC1006cMo1824f = abstractC1006c.mo1824f(collection);
            z4 = false;
            if (AbstractC3284h.m5894a(abstractC1006cMo1824f, abstractC1006c)) {
                return false;
            }
            C1300r c1300r3 = this.f4718i;
            AbstractC3284h.m5896c(c1300r3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC1298p.f4705b) {
                abstractC1290hM2312k = AbstractC1298p.m2312k();
                C1300r c1300r4 = (C1300r) AbstractC1298p.m2324w(c1300r3, this, abstractC1290hM2312k);
                synchronized (obj) {
                    int i5 = c1300r4.f4716d;
                    if (i5 == i4) {
                        c1300r4.f4715c = abstractC1006cMo1824f;
                        c1300r4.f4717e++;
                        c1300r4.f4716d = i5 + 1;
                        z4 = true;
                    }
                }
            }
            AbstractC1298p.m2315n(abstractC1290hM2312k, this);
        } while (!z4);
        return true;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i4) {
        return new C1306x(this, i4);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC3283g.m5893b(this, objArr);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0054 */
    @Override // java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void add(int i4, Object obj) {
        int i5;
        AbstractC1006c abstractC1006c;
        AbstractC1290h abstractC1290hM2312k;
        boolean z4;
        do {
            Object obj2 = AbstractC1302t.f4719a;
            synchronized (obj2) {
                C1300r c1300r = this.f4718i;
                AbstractC3284h.m5896c(c1300r, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C1300r c1300r2 = (C1300r) AbstractC1298p.m2310i(c1300r);
                i5 = c1300r2.f4716d;
                abstractC1006c = c1300r2.f4715c;
            }
            AbstractC3284h.m5895b(abstractC1006c);
            AbstractC1006c abstractC1006cMo1822c = abstractC1006c.mo1822c(i4, obj);
            if (abstractC1006cMo1822c.equals(abstractC1006c)) {
                return;
            }
            C1300r c1300r3 = this.f4718i;
            AbstractC3284h.m5896c(c1300r3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC1298p.f4705b) {
                abstractC1290hM2312k = AbstractC1298p.m2312k();
                C1300r c1300r4 = (C1300r) AbstractC1298p.m2324w(c1300r3, this, abstractC1290hM2312k);
                synchronized (obj2) {
                    try {
                        int i6 = c1300r4.f4716d;
                        if (i6 == i5) {
                            c1300r4.f4715c = abstractC1006cMo1822c;
                            z4 = true;
                            c1300r4.f4717e++;
                            c1300r4.f4716d = i6 + 1;
                        } else {
                            z4 = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            AbstractC1298p.m2315n(abstractC1290hM2312k, this);
        } while (!z4);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i4;
        AbstractC1006c abstractC1006c;
        boolean z4;
        AbstractC1290h abstractC1290hM2312k;
        do {
            Object obj2 = AbstractC1302t.f4719a;
            synchronized (obj2) {
                C1300r c1300r = this.f4718i;
                AbstractC3284h.m5896c(c1300r, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C1300r c1300r2 = (C1300r) AbstractC1298p.m2310i(c1300r);
                i4 = c1300r2.f4716d;
                abstractC1006c = c1300r2.f4715c;
            }
            AbstractC3284h.m5895b(abstractC1006c);
            int iIndexOf = abstractC1006c.indexOf(obj);
            AbstractC1006c abstractC1006cMo1827i = iIndexOf != -1 ? abstractC1006c.mo1827i(iIndexOf) : abstractC1006c;
            z4 = false;
            if (abstractC1006cMo1827i.equals(abstractC1006c)) {
                return false;
            }
            C1300r c1300r3 = this.f4718i;
            AbstractC3284h.m5896c(c1300r3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC1298p.f4705b) {
                abstractC1290hM2312k = AbstractC1298p.m2312k();
                C1300r c1300r4 = (C1300r) AbstractC1298p.m2324w(c1300r3, this, abstractC1290hM2312k);
                synchronized (obj2) {
                    int i5 = c1300r4.f4716d;
                    if (i5 == i4) {
                        c1300r4.f4715c = abstractC1006cMo1827i;
                        c1300r4.f4717e++;
                        c1300r4.f4716d = i5 + 1;
                        z4 = true;
                    }
                }
            }
            AbstractC1298p.m2315n(abstractC1290hM2312k, this);
        } while (!z4);
        return true;
    }
}
