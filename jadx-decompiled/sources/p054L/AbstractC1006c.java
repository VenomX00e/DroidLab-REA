package p054L;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p049K.C0964a;
import p156j3.AbstractC2342e;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: L.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1006c extends AbstractC2342e implements List, Collection, InterfaceC3340a {
    /* JADX INFO: renamed from: c */
    public abstract AbstractC1006c mo1822c(int i4, Object obj);

    @Override // p156j3.AbstractC2338a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // p156j3.AbstractC2338a, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public abstract AbstractC1006c mo1823d(Object obj);

    /* JADX INFO: renamed from: f */
    public AbstractC1006c mo1824f(Collection collection) {
        C1010g c1010gMo1825g = mo1825g();
        c1010gMo1825g.addAll(collection);
        return c1010gMo1825g.m1848d();
    }

    /* JADX INFO: renamed from: g */
    public abstract C1010g mo1825g();

    /* JADX INFO: renamed from: h */
    public abstract AbstractC1006c mo1826h(C1005b c1005b);

    /* JADX INFO: renamed from: i */
    public abstract AbstractC1006c mo1827i(int i4);

    @Override // p156j3.AbstractC2342e, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: j */
    public abstract AbstractC1006c mo1828j(int i4, Object obj);

    @Override // p156j3.AbstractC2342e, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // p156j3.AbstractC2342e, java.util.List
    public final List subList(int i4, int i5) {
        return new C0964a(this, i4, i5);
    }
}
