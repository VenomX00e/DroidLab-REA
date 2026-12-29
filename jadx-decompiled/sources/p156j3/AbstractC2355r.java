package p156j3;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3298v;
import p221x3.InterfaceC3340a;
import p221x3.InterfaceC3341b;

/* JADX INFO: renamed from: j3.r */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2355r extends AbstractC2354q {
    /* JADX INFO: renamed from: L */
    public static void m4600L(Iterable iterable, AbstractCollection abstractCollection) {
        AbstractC3284h.m5898e(abstractCollection, "<this>");
        AbstractC3284h.m5898e(iterable, "elements");
        if (iterable instanceof Collection) {
            abstractCollection.addAll((Collection) iterable);
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    /* JADX INFO: renamed from: M */
    public static void m4601M(List list, InterfaceC3204c interfaceC3204c) {
        int iM4588q;
        AbstractC3284h.m5898e(list, "<this>");
        if (!(list instanceof RandomAccess)) {
            if ((list instanceof InterfaceC3340a) && !(list instanceof InterfaceC3341b)) {
                AbstractC3298v.m5912f(list, "kotlin.collections.MutableIterable");
                throw null;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Boolean) interfaceC3204c.mo64h(it.next())).booleanValue()) {
                    it.remove();
                }
            }
            return;
        }
        int iM4588q2 = AbstractC2350m.m4588q(list);
        int i4 = 0;
        if (iM4588q2 >= 0) {
            int i5 = 0;
            while (true) {
                Object obj = list.get(i4);
                if (!((Boolean) interfaceC3204c.mo64h(obj)).booleanValue()) {
                    if (i5 != i4) {
                        list.set(i5, obj);
                    }
                    i5++;
                }
                if (i4 == iM4588q2) {
                    break;
                } else {
                    i4++;
                }
            }
            i4 = i5;
        }
        if (i4 >= list.size() || i4 > (iM4588q = AbstractC2350m.m4588q(list))) {
            return;
        }
        while (true) {
            list.remove(iM4588q);
            if (iM4588q == i4) {
                return;
            } else {
                iM4588q--;
            }
        }
    }
}
