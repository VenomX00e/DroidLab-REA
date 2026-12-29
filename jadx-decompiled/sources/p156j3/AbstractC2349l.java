package p156j3;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import p005B.AbstractC0025a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: j3.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2349l extends AbstractC2355r {
    /* JADX INFO: renamed from: N */
    public static double m4542N(ArrayList arrayList) {
        int size = arrayList.size();
        double dFloatValue = 0.0d;
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            dFloatValue += (double) ((Number) obj).floatValue();
            i4++;
            if (i4 < 0) {
                throw new ArithmeticException("Count overflow has happened.");
            }
        }
        if (i4 == 0) {
            return Double.NaN;
        }
        return dFloatValue / ((double) i4);
    }

    /* JADX INFO: renamed from: O */
    public static boolean m4543O(Iterable iterable, Object obj) {
        int iIndexOf;
        AbstractC3284h.m5898e(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (iterable instanceof List) {
            iIndexOf = ((List) iterable).indexOf(obj);
        } else {
            int i4 = 0;
            for (Object obj2 : iterable) {
                if (i4 < 0) {
                    AbstractC2350m.m4568F();
                    throw null;
                }
                if (AbstractC3284h.m5894a(obj, obj2)) {
                    iIndexOf = i4;
                } else {
                    i4++;
                }
            }
            iIndexOf = -1;
        }
        return iIndexOf >= 0;
    }

    /* JADX INFO: renamed from: P */
    public static List m4544P(ArrayList arrayList) {
        return m4560f0(new LinkedHashSet(arrayList));
    }

    /* JADX INFO: renamed from: Q */
    public static ArrayList m4545Q(Iterable iterable) {
        AbstractC3284h.m5898e(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: R */
    public static Object m4546R(Iterable iterable) {
        AbstractC3284h.m5898e(iterable, "<this>");
        if (iterable instanceof List) {
            return m4547S((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    /* JADX INFO: renamed from: S */
    public static Object m4547S(List list) {
        AbstractC3284h.m5898e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: T */
    public static Object m4548T(List list) {
        AbstractC3284h.m5898e(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: U */
    public static Object m4549U(int i4, List list) {
        if (i4 < 0 || i4 >= list.size()) {
            return null;
        }
        return list.get(i4);
    }

    /* JADX INFO: renamed from: V */
    public static final void m4550V(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, InterfaceC3204c interfaceC3204c) {
        AbstractC3284h.m5898e(iterable, "<this>");
        sb.append(charSequence2);
        Iterator it = iterable.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i4++;
            if (i4 > 1) {
                sb.append(charSequence);
            }
            if (interfaceC3204c != null) {
                sb.append((CharSequence) interfaceC3204c.mo64h(next));
            } else {
                if (next != null ? next instanceof CharSequence : true) {
                    sb.append((CharSequence) next);
                } else if (next instanceof Character) {
                    sb.append(((Character) next).charValue());
                } else {
                    sb.append((CharSequence) next.toString());
                }
            }
        }
        sb.append(charSequence3);
    }

    /* JADX INFO: renamed from: W */
    public static String m4551W(Iterable iterable, String str, String str2, String str3, InterfaceC3204c interfaceC3204c, int i4) {
        if ((i4 & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i4 & 2) != 0 ? "" : str2;
        String str6 = (i4 & 4) != 0 ? "" : str3;
        if ((i4 & 32) != 0) {
            interfaceC3204c = null;
        }
        AbstractC3284h.m5898e(iterable, "<this>");
        StringBuilder sb = new StringBuilder();
        m4550V(iterable, sb, str4, str5, str6, "...", interfaceC3204c);
        return sb.toString();
    }

    /* JADX INFO: renamed from: X */
    public static Object m4552X(List list) {
        AbstractC3284h.m5898e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(AbstractC2350m.m4588q(list));
    }

    /* JADX INFO: renamed from: Y */
    public static Object m4553Y(List list) {
        AbstractC3284h.m5898e(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: Z */
    public static Comparable m4554Z(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    /* JADX INFO: renamed from: a0 */
    public static ArrayList m4555a0(Collection collection, Serializable serializable) {
        AbstractC3284h.m5898e(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(serializable);
        return arrayList;
    }

    /* JADX INFO: renamed from: b0 */
    public static ArrayList m4556b0(Collection collection, List list) {
        AbstractC3284h.m5898e(collection, "<this>");
        ArrayList arrayList = new ArrayList(list.size() + collection.size());
        arrayList.addAll(collection);
        arrayList.addAll(list);
        return arrayList;
    }

    /* JADX INFO: renamed from: c0 */
    public static List m4557c0(Iterable iterable, Comparator comparator) {
        ArrayList arrayListM4561g0;
        AbstractC3284h.m5898e(iterable, "<this>");
        boolean z4 = iterable instanceof Collection;
        if (!z4) {
            if (z4) {
                arrayListM4561g0 = m4561g0((Collection) iterable);
            } else {
                ArrayList arrayList = new ArrayList();
                m4559e0(iterable, arrayList);
                arrayListM4561g0 = arrayList;
            }
            AbstractC2354q.m4599K(arrayListM4561g0, comparator);
            return arrayListM4561g0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m4560f0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        AbstractC3284h.m5898e(array, "<this>");
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        return AbstractC2348k.m4531m0(array);
    }

    /* JADX INFO: renamed from: d0 */
    public static List m4558d0(int i4, List list) {
        if (i4 < 0) {
            throw new IllegalArgumentException(AbstractC0025a.m46h(i4, "Requested element count ", " is less than zero.").toString());
        }
        C2357t c2357t = C2357t.f8136i;
        if (i4 == 0) {
            return c2357t;
        }
        if (i4 >= list.size()) {
            return m4560f0(list);
        }
        if (i4 == 1) {
            return AbstractC2350m.m4591t(m4546R(list));
        }
        ArrayList arrayList = new ArrayList(i4);
        Iterator it = list.iterator();
        int i5 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i5++;
            if (i5 == i4) {
                break;
            }
        }
        int size = arrayList.size();
        if (size != 0) {
            return size != 1 ? arrayList : AbstractC2350m.m4591t(arrayList.get(0));
        }
        return c2357t;
    }

    /* JADX INFO: renamed from: e0 */
    public static final void m4559e0(Iterable iterable, AbstractCollection abstractCollection) {
        AbstractC3284h.m5898e(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    /* JADX INFO: renamed from: f0 */
    public static List m4560f0(Iterable iterable) {
        ArrayList arrayListM4561g0;
        AbstractC3284h.m5898e(iterable, "<this>");
        boolean z4 = iterable instanceof Collection;
        C2357t c2357t = C2357t.f8136i;
        if (z4) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                return c2357t;
            }
            if (size != 1) {
                return m4561g0(collection);
            }
            return AbstractC2350m.m4591t(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
        }
        if (z4) {
            arrayListM4561g0 = m4561g0((Collection) iterable);
        } else {
            ArrayList arrayList = new ArrayList();
            m4559e0(iterable, arrayList);
            arrayListM4561g0 = arrayList;
        }
        int size2 = arrayListM4561g0.size();
        if (size2 != 0) {
            return size2 != 1 ? arrayListM4561g0 : AbstractC2350m.m4591t(arrayListM4561g0.get(0));
        }
        return c2357t;
    }

    /* JADX INFO: renamed from: g0 */
    public static ArrayList m4561g0(Collection collection) {
        AbstractC3284h.m5898e(collection, "<this>");
        return new ArrayList(collection);
    }

    /* JADX INFO: renamed from: h0 */
    public static Set m4562h0(Iterable iterable) {
        AbstractC3284h.m5898e(iterable, "<this>");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size != 1) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC2360w.m4612k(collection.size()));
                    m4559e0(iterable, linkedHashSet);
                    return linkedHashSet;
                }
                Set setSingleton = Collections.singleton(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
                AbstractC3284h.m5897d(setSingleton, "singleton(...)");
                return setSingleton;
            }
        } else {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            m4559e0(iterable, linkedHashSet2);
            int size2 = linkedHashSet2.size();
            if (size2 != 0) {
                if (size2 != 1) {
                    return linkedHashSet2;
                }
                Set setSingleton2 = Collections.singleton(linkedHashSet2.iterator().next());
                AbstractC3284h.m5897d(setSingleton2, "singleton(...)");
                return setSingleton2;
            }
        }
        return C2359v.f8138i;
    }
}
