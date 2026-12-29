package p156j3;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: j3.x */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2361x extends AbstractC2362y {
    /* JADX INFO: renamed from: o */
    public static LinkedHashSet m4628o(Set set, Iterable iterable) {
        int size;
        Integer numValueOf = iterable instanceof Collection ? Integer.valueOf(((Collection) iterable).size()) : null;
        if (numValueOf != null) {
            size = set.size() + numValueOf.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC2360w.m4612k(size));
        linkedHashSet.addAll(set);
        AbstractC2355r.m4600L(iterable, linkedHashSet);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: p */
    public static Set m4629p(Object... objArr) {
        int length = objArr.length;
        if (length == 0) {
            return C2359v.f8138i;
        }
        if (length == 1) {
            Set setSingleton = Collections.singleton(objArr[0]);
            AbstractC3284h.m5897d(setSingleton, "singleton(...)");
            return setSingleton;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC2360w.m4612k(objArr.length));
        for (Object obj : objArr) {
            linkedHashSet.add(obj);
        }
        return linkedHashSet;
    }
}
