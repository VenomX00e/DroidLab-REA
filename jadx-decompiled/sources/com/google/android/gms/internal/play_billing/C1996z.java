package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.z */
/* JADX INFO: loaded from: classes.dex */
public final class C1996z extends AbstractC1984v {

    /* JADX INFO: renamed from: k */
    public final transient C1866C f6730k;

    /* JADX INFO: renamed from: l */
    public final transient Object[] f6731l;

    /* JADX INFO: renamed from: m */
    public final transient int f6732m;

    public C1996z(C1866C c1866c, Object[] objArr, int i4) {
        this.f6730k = c1866c;
        this.f6731l = objArr;
        this.f6732m = i4;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1969q
    /* JADX INFO: renamed from: b */
    public final int mo3803b(Object[] objArr) {
        return mo3804f().mo3803b(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f6730k.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1984v
    /* JADX INFO: renamed from: i */
    public final AbstractC1978t mo4050i() {
        return new C1993y(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return mo3804f().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f6732m;
    }
}
