package com.google.android.gms.internal.play_billing;

import java.util.AbstractMap;
import java.util.Objects;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.y */
/* JADX INFO: loaded from: classes.dex */
public final class C1993y extends AbstractC1978t {

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C1996z f6729k;

    public C1993y(C1996z c1996z) {
        this.f6729k = c1996z;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1969q
    /* JADX INFO: renamed from: g */
    public final boolean mo3807g() {
        return true;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i4) {
        C1996z c1996z = this.f6729k;
        AbstractC1541a.m2817Z(i4, c1996z.f6732m);
        Object[] objArr = c1996z.f6731l;
        int i5 = i4 + i4;
        Object obj = objArr[i5];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i5 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6729k.f6732m;
    }
}
