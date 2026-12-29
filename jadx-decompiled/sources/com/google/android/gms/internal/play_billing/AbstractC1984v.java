package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.v */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1984v extends AbstractC1969q implements Set {

    /* JADX INFO: renamed from: j */
    public transient AbstractC1978t f6720j;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                return size() == set.size() && containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1969q
    /* JADX INFO: renamed from: f */
    public AbstractC1978t mo3804f() {
        AbstractC1978t abstractC1978t = this.f6720j;
        if (abstractC1978t != null) {
            return abstractC1978t;
        }
        AbstractC1978t abstractC1978tMo4050i = mo4050i();
        this.f6720j = abstractC1978tMo4050i;
        return abstractC1978tMo4050i;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public AbstractC1978t mo4050i() {
        Object[] array = toArray(AbstractC1969q.f6693i);
        C1972r c1972r = AbstractC1978t.f6712j;
        return AbstractC1978t.m4040j(array.length, array);
    }
}
