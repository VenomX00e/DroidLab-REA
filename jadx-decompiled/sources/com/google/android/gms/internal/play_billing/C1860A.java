package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.A */
/* JADX INFO: loaded from: classes.dex */
public final class C1860A extends AbstractC1984v {

    /* JADX INFO: renamed from: k */
    public final transient C1866C f6496k;

    /* JADX INFO: renamed from: l */
    public final transient C1863B f6497l;

    public C1860A(C1866C c1866c, C1863B c1863b) {
        this.f6496k = c1866c;
        this.f6497l = c1863b;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1969q
    /* JADX INFO: renamed from: b */
    public final int mo3803b(Object[] objArr) {
        return this.f6497l.mo3803b(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f6496k.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1984v, com.google.android.gms.internal.play_billing.AbstractC1969q
    /* JADX INFO: renamed from: f */
    public final AbstractC1978t mo3804f() {
        return this.f6497l;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f6497l.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f6496k.f6509n;
    }
}
